package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class ql6 extends TextView implements zxb {
    public final zv9 a;
    public final qh6 b;
    public int c;
    public final no6 d;

    public ql6(no6 no6Var, Context context) {
        super(context);
        this.d = no6Var;
        int i = gyb.C6;
        zv9 c0 = gyb.c0(gyb.p1(0.1f, gyb.v0(null, i, false)), 7, -1);
        this.a = c0;
        qh6 qh6Var = new qh6();
        this.b = qh6Var;
        hzb hzbVar = izb.a;
        this.c = gyb.p1(0.1f, gyb.v0(null, i, false));
        c0.setCallback(this);
        qh6Var.D = true;
        qh6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.C6));
        hashSet.add(Integer.valueOf(gyb.we));
    }

    public boolean b() {
        return true;
    }

    public final void c() {
        CharSequence text;
        Layout layout = getLayout();
        if (layout == null || (text = layout.getText()) == null) {
            return;
        }
        yc6 yc6Var = new yc6(true);
        yc6Var.q = bm.M(3.0f);
        yc6Var.r = bm.M(6.0f);
        int length = text.length();
        yc6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, yc6Var);
        RectF rectF = bm.P;
        rectF.set(yc6Var.s, yc6Var.u, yc6Var.t, yc6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        qh6 qh6Var = this.b;
        qh6Var.m(yc6Var);
        qh6Var.k(4.0f);
        int themedColor = this.d.getThemedColor(gyb.we);
        qh6Var.h(gyb.p1(0.85f, themedColor), gyb.p1(2.0f, themedColor), gyb.p1(3.5f, themedColor), gyb.p1(6.0f, themedColor));
        qh6Var.l();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float paddingTop;
        canvas.save();
        if ((getGravity() & 16) != 0 && getLayout() != null) {
            paddingTop = ((((getHeight() - getPaddingTop()) - getPaddingBottom()) - getLayout().getHeight()) / 2.0f) + getPaddingTop();
        } else {
            paddingTop = getPaddingTop();
        }
        canvas.translate(getPaddingLeft(), paddingTop);
        this.a.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        boolean a = a();
        qh6 qh6Var = this.b;
        if (!a && !qh6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        qh6Var.draw(canvas);
        canvas.restore();
        invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        c();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean b = b();
        zv9 zv9Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            zv9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            zv9Var.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            zv9Var.setState(new int[0]);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        c();
    }

    @Override
    public final void updateColors() {
        try {
            int p1 = gyb.p1(0.1f, gyb.v0(null, gyb.C6, false));
            zv9 zv9Var = this.a;
            if (zv9Var != null && p1 != this.c) {
                gyb.F1(zv9Var, p1, true);
            }
            this.c = p1;
            qh6 qh6Var = this.b;
            if (qh6Var != null) {
                int themedColor = this.d.getThemedColor(gyb.we);
                qh6Var.h(gyb.p1(0.85f, themedColor), gyb.p1(2.0f, themedColor), gyb.p1(3.5f, themedColor), gyb.p1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
