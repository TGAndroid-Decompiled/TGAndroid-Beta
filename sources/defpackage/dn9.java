package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class dn9 extends FrameLayout implements bwb, kub {
    public final ewb a;
    public final ly8 b;
    public final AnimatedArrowDrawable c;
    public final pn9 d;
    public final Paint e;
    public wl0 f;
    public kp9 h;
    public boolean n;

    public dn9(Context context, ewb ewbVar) {
        super(context);
        this.e = new Paint();
        this.a = ewbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(jwb.w0(jwb.sl, ewbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new jo(this, (byte) 9));
        ly8 ly8Var = new ly8((byte) 2, context, this);
        this.b = ly8Var;
        ly8Var.setOnClickListener(new mt8(this, (byte) 13));
        addView(ly8Var, b1f.e(53, -1, 51));
        pn9 pn9Var = new pn9(context, ewbVar);
        this.d = pn9Var;
        pn9Var.setAllowNewlines(false);
        pn9Var.setTextSize(1, uma.R0);
        pn9Var.setHint(jh6.M0(2131754003, null));
        pn9Var.setPadding(0, am.M(14.0f), 0, am.M(12.66f));
        pn9Var.setListener(new an9(this));
        pn9Var.setDelegate(new hj9(this, (byte) 2));
        addView(pn9Var, b1f.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.sl));
        hashSet.add(Integer.valueOf(jwb.ul));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        lub lubVar;
        kp9 kp9Var = this.h;
        if (kp9Var != null) {
            lubVar = kp9Var.a.getTextSelectionHelper();
        } else {
            lubVar = null;
        }
        if (lubVar != null) {
            pn9 pn9Var = this.d;
            if (pn9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(pn9Var.getPaddingLeft() + pn9Var.getLeft(), pn9Var.getPaddingTop() + pn9Var.getTop());
                lubVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public pn9 getEditText() {
        return this.d;
    }

    public wl0 getRow() {
        return this.f;
    }

    @Override
    public final void j(ArrayList arrayList) {
        pn9 pn9Var = this.d;
        Layout layout = pn9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new bn9(this, layout, pn9Var.getPaddingLeft() + pn9Var.getLeft(), pn9Var.getPaddingTop() + pn9Var.getTop()));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        wl0 wl0Var = this.f;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockDetails) && ((TL_iv.pageBlockDetails) pageBlock).open) {
                return;
            }
        }
        int measuredHeight = getMeasuredHeight();
        canvas.drawRect(0.0f, measuredHeight - 1, getMeasuredWidth(), measuredHeight, this.e);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setLocked(boolean z) {
        this.d.setLocked(z);
    }

    @Override
    public final void updateColors() {
        this.d.updateColors();
        int i = jwb.sl;
        ewb ewbVar = this.a;
        int w0 = jwb.w0(i, ewbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(w0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(jwb.w0(jwb.ul, ewbVar));
    }
}
