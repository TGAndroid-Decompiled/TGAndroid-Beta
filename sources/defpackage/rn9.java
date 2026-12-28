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
public final class rn9 extends FrameLayout implements tie, bhe {
    public final wie a;
    public final cu8 b;
    public final AnimatedArrowDrawable c;
    public final do9 d;
    public final Paint e;
    public nm0 f;
    public vp9 h;
    public boolean n;

    public rn9(Context context, wie wieVar) {
        super(context);
        this.e = new Paint();
        this.a = wieVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(aje.u0(aje.ml, wieVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new wo(this, (byte) 9));
        cu8 cu8Var = new cu8((byte) 3, context, this);
        this.b = cu8Var;
        cu8Var.setOnClickListener(new fr8(this, (byte) 15));
        addView(cu8Var, nqh.e(53, -1, 51));
        do9 do9Var = new do9(context, wieVar);
        this.d = do9Var;
        do9Var.setAllowNewlines(false);
        do9Var.setTextSize(1, fna.S0);
        do9Var.setHint(ki6.M0(2131753971, null));
        do9Var.setPadding(0, nm.M(14.0f), 0, nm.M(12.66f));
        do9Var.setListener(new on9(this));
        do9Var.setDelegate(new tb9(this, (byte) 5));
        addView(do9Var, nqh.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.ml));
        hashSet.add(Integer.valueOf(aje.ol));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        che cheVar;
        vp9 vp9Var = this.h;
        if (vp9Var != null) {
            cheVar = vp9Var.a.getTextSelectionHelper();
        } else {
            cheVar = null;
        }
        if (cheVar != null) {
            do9 do9Var = this.d;
            if (do9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(do9Var.getPaddingLeft() + do9Var.getLeft(), do9Var.getPaddingTop() + do9Var.getTop());
                cheVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public do9 getEditText() {
        return this.d;
    }

    public nm0 getRow() {
        return this.f;
    }

    @Override
    public final void h(ArrayList arrayList) {
        do9 do9Var = this.d;
        Layout layout = do9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new pn9(this, layout, do9Var.getPaddingLeft() + do9Var.getLeft(), do9Var.getPaddingTop() + do9Var.getTop()));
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
        int i = aje.ml;
        wie wieVar = this.a;
        int u0 = aje.u0(i, wieVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(aje.u0(aje.ol, wieVar));
    }
}
