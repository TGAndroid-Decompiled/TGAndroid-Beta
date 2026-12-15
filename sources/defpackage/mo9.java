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
public final class mo9 extends FrameLayout implements xxb, gwb {
    public final ayb a;
    public final qz8 b;
    public final AnimatedArrowDrawable c;
    public final zo9 d;
    public final Paint e;
    public wl0 f;
    public tq9 h;
    public boolean n;

    public mo9(Context context, ayb aybVar) {
        super(context);
        this.e = new Paint();
        this.a = aybVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(eyb.u0(eyb.ml, aybVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new ko(this, (byte) 9));
        qz8 qz8Var = new qz8((byte) 2, context, this);
        this.b = qz8Var;
        qz8Var.setOnClickListener(new qu8(this, (byte) 12));
        addView(qz8Var, j3f.e(53, -1, 51));
        zo9 zo9Var = new zo9(context, aybVar);
        this.d = zo9Var;
        zo9Var.setAllowNewlines(false);
        zo9Var.setTextSize(1, hoa.S0);
        zo9Var.setHint(ii6.M0(2131754003, null));
        zo9Var.setPadding(0, bm.M(14.0f), 0, bm.M(12.66f));
        zo9Var.setListener(new jo9(this));
        zo9Var.setDelegate(new un9(this, (byte) 1));
        addView(zo9Var, j3f.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.ml));
        hashSet.add(Integer.valueOf(eyb.ol));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hwb hwbVar;
        tq9 tq9Var = this.h;
        if (tq9Var != null) {
            hwbVar = tq9Var.a.getTextSelectionHelper();
        } else {
            hwbVar = null;
        }
        if (hwbVar != null) {
            zo9 zo9Var = this.d;
            if (zo9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(zo9Var.getPaddingLeft() + zo9Var.getLeft(), zo9Var.getPaddingTop() + zo9Var.getTop());
                hwbVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public zo9 getEditText() {
        return this.d;
    }

    public wl0 getRow() {
        return this.f;
    }

    @Override
    public final void j(ArrayList arrayList) {
        zo9 zo9Var = this.d;
        Layout layout = zo9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new ko9(this, layout, zo9Var.getPaddingLeft() + zo9Var.getLeft(), zo9Var.getPaddingTop() + zo9Var.getTop()));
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
        int i = eyb.ml;
        ayb aybVar = this.a;
        int u0 = eyb.u0(i, aybVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(eyb.u0(eyb.ol, aybVar));
    }
}
