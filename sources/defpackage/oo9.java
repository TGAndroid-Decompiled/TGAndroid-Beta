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
public final class oo9 extends FrameLayout implements zxb, iwb {
    public final cyb a;
    public final sz8 b;
    public final AnimatedArrowDrawable c;
    public final bp9 d;
    public final Paint e;
    public wl0 f;
    public vq9 h;
    public boolean n;

    public oo9(Context context, cyb cybVar) {
        super(context);
        this.e = new Paint();
        this.a = cybVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(gyb.u0(gyb.ml, cybVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new ko(this, (byte) 9));
        sz8 sz8Var = new sz8((byte) 2, context, this);
        this.b = sz8Var;
        sz8Var.setOnClickListener(new su8(this, (byte) 12));
        addView(sz8Var, l3f.e(53, -1, 51));
        bp9 bp9Var = new bp9(context, cybVar);
        this.d = bp9Var;
        bp9Var.setAllowNewlines(false);
        bp9Var.setTextSize(1, joa.S0);
        bp9Var.setHint(ki6.M0(2131754003, null));
        bp9Var.setPadding(0, bm.M(14.0f), 0, bm.M(12.66f));
        bp9Var.setListener(new lo9(this));
        bp9Var.setDelegate(new wn9(this, (byte) 1));
        addView(bp9Var, l3f.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.ml));
        hashSet.add(Integer.valueOf(gyb.ol));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        jwb jwbVar;
        vq9 vq9Var = this.h;
        if (vq9Var != null) {
            jwbVar = vq9Var.a.getTextSelectionHelper();
        } else {
            jwbVar = null;
        }
        if (jwbVar != null) {
            bp9 bp9Var = this.d;
            if (bp9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(bp9Var.getPaddingLeft() + bp9Var.getLeft(), bp9Var.getPaddingTop() + bp9Var.getTop());
                jwbVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public bp9 getEditText() {
        return this.d;
    }

    public wl0 getRow() {
        return this.f;
    }

    @Override
    public final void j(ArrayList arrayList) {
        bp9 bp9Var = this.d;
        Layout layout = bp9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new mo9(this, layout, bp9Var.getPaddingLeft() + bp9Var.getLeft(), bp9Var.getPaddingTop() + bp9Var.getTop()));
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
        int i = gyb.ml;
        cyb cybVar = this.a;
        int u0 = gyb.u0(i, cybVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(gyb.u0(gyb.ol, cybVar));
    }
}
