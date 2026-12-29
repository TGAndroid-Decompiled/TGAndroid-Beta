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
public final class kp9 extends FrameLayout implements rle, xje {
    public final ule a;
    public final vv8 b;
    public final AnimatedArrowDrawable c;
    public final wp9 d;
    public final Paint e;
    public nm0 f;
    public or9 h;
    public boolean n;

    public kp9(Context context, ule uleVar) {
        super(context);
        this.e = new Paint();
        this.a = uleVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(yle.u0(yle.ml, uleVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new wo(this, (byte) 9));
        vv8 vv8Var = new vv8((byte) 3, context, this);
        this.b = vv8Var;
        vv8Var.setOnClickListener(new xs8(this, (byte) 15));
        addView(vv8Var, euh.e(53, -1, 51));
        wp9 wp9Var = new wp9(context, uleVar);
        this.d = wp9Var;
        wp9Var.setAllowNewlines(false);
        wp9Var.setTextSize(1, apa.S0);
        wp9Var.setHint(fj6.M0(2131753971, null));
        wp9Var.setPadding(0, nm.M(14.0f), 0, nm.M(12.66f));
        wp9Var.setListener(new hp9(this));
        wp9Var.setDelegate(new o79(this, (byte) 9));
        addView(wp9Var, euh.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.ml));
        hashSet.add(Integer.valueOf(yle.ol));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yje yjeVar;
        or9 or9Var = this.h;
        if (or9Var != null) {
            yjeVar = or9Var.a.getTextSelectionHelper();
        } else {
            yjeVar = null;
        }
        if (yjeVar != null) {
            wp9 wp9Var = this.d;
            if (wp9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(wp9Var.getPaddingLeft() + wp9Var.getLeft(), wp9Var.getPaddingTop() + wp9Var.getTop());
                yjeVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public wp9 getEditText() {
        return this.d;
    }

    public nm0 getRow() {
        return this.f;
    }

    @Override
    public final void h(ArrayList arrayList) {
        wp9 wp9Var = this.d;
        Layout layout = wp9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new ip9(this, layout, wp9Var.getPaddingLeft() + wp9Var.getLeft(), wp9Var.getPaddingTop() + wp9Var.getTop()));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        nm0 nm0Var = this.f;
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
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
        int i = yle.ml;
        ule uleVar = this.a;
        int u0 = yle.u0(i, uleVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(yle.u0(yle.ol, uleVar));
    }
}
