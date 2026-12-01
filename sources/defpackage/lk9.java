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
public final class lk9 extends FrameLayout implements xsb, frb {
    public final atb a;
    public final iv8 b;
    public final AnimatedArrowDrawable c;
    public final xk9 d;
    public final Paint e;
    public xk0 f;
    public rm9 h;
    public boolean n;

    public lk9(Context context, atb atbVar) {
        super(context);
        this.e = new Paint();
        this.a = atbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(etb.v0(etb.ul, atbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new in(this, (byte) 9));
        iv8 iv8Var = new iv8((byte) 1, context, this);
        this.b = iv8Var;
        iv8Var.setOnClickListener(new is8(this, (byte) 9));
        addView(iv8Var, vxe.e(53, -1, 51));
        xk9 xk9Var = new xk9(context, atbVar);
        this.d = xk9Var;
        xk9Var.setAllowNewlines(false);
        xk9Var.setTextSize(1, wja.S0);
        xk9Var.setHint(ue6.M0(2131754003, null));
        xk9Var.setPadding(0, gl.M(14.0f), 0, gl.M(12.66f));
        xk9Var.setListener(new ik9(this));
        xk9Var.setDelegate(new tj9(this, (byte) 1));
        addView(xk9Var, vxe.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.ul));
        hashSet.add(Integer.valueOf(etb.wl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        grb grbVar;
        rm9 rm9Var = this.h;
        if (rm9Var != null) {
            grbVar = rm9Var.a.getTextSelectionHelper();
        } else {
            grbVar = null;
        }
        if (grbVar != null) {
            xk9 xk9Var = this.d;
            if (xk9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(xk9Var.getPaddingLeft() + xk9Var.getLeft(), xk9Var.getPaddingTop() + xk9Var.getTop());
                grbVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public xk9 getEditText() {
        return this.d;
    }

    public xk0 getRow() {
        return this.f;
    }

    @Override
    public final void k(ArrayList arrayList) {
        xk9 xk9Var = this.d;
        Layout layout = xk9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new jk9(this, layout, xk9Var.getPaddingLeft() + xk9Var.getLeft(), xk9Var.getPaddingTop() + xk9Var.getTop()));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        xk0 xk0Var = this.f;
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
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
        int i = etb.ul;
        atb atbVar = this.a;
        int v0 = etb.v0(i, atbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(etb.v0(etb.wl, atbVar));
    }
}
