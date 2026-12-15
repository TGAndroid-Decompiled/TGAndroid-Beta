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
public final class io9 extends FrameLayout implements oxb, xvb {
    public final rxb a;
    public final lz8 b;
    public final AnimatedArrowDrawable c;
    public final vo9 d;
    public final Paint e;
    public wl0 f;
    public pq9 h;
    public boolean n;

    public io9(Context context, rxb rxbVar) {
        super(context);
        this.e = new Paint();
        this.a = rxbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(vxb.u0(vxb.ml, rxbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new ko(this, (byte) 9));
        lz8 lz8Var = new lz8((byte) 2, context, this);
        this.b = lz8Var;
        lz8Var.setOnClickListener(new mu8(this, (byte) 12));
        addView(lz8Var, x2f.e(53, -1, 51));
        vo9 vo9Var = new vo9(context, rxbVar);
        this.d = vo9Var;
        vo9Var.setAllowNewlines(false);
        vo9Var.setTextSize(1, doa.S0);
        vo9Var.setHint(fi6.M0(2131754003, null));
        vo9Var.setPadding(0, bm.M(14.0f), 0, bm.M(12.66f));
        vo9Var.setListener(new fo9(this));
        vo9Var.setDelegate(new qn9(this, (byte) 1));
        addView(vo9Var, x2f.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.ml));
        hashSet.add(Integer.valueOf(vxb.ol));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yvb yvbVar;
        pq9 pq9Var = this.h;
        if (pq9Var != null) {
            yvbVar = pq9Var.a.getTextSelectionHelper();
        } else {
            yvbVar = null;
        }
        if (yvbVar != null) {
            vo9 vo9Var = this.d;
            if (vo9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(vo9Var.getPaddingLeft() + vo9Var.getLeft(), vo9Var.getPaddingTop() + vo9Var.getTop());
                yvbVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public vo9 getEditText() {
        return this.d;
    }

    public wl0 getRow() {
        return this.f;
    }

    @Override
    public final void j(ArrayList arrayList) {
        vo9 vo9Var = this.d;
        Layout layout = vo9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new go9(this, layout, vo9Var.getPaddingLeft() + vo9Var.getLeft(), vo9Var.getPaddingTop() + vo9Var.getTop()));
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
        int i = vxb.ml;
        rxb rxbVar = this.a;
        int u0 = vxb.u0(i, rxbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(vxb.u0(vxb.ol, rxbVar));
    }
}
