package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class bs6 extends TextView implements w6c {
    public final k3a a;
    public final ao6 b;
    public int c;
    public final bv6 d;

    public bs6(bv6 bv6Var, Context context) {
        super(context);
        this.d = bv6Var;
        int i = d7c.C6;
        k3a d0 = d7c.d0(d7c.q1(0.1f, d7c.v0(null, i, false)), 7, -1);
        this.a = d0;
        ao6 ao6Var = new ao6();
        this.b = ao6Var;
        e8c e8cVar = f8c.a;
        this.c = d7c.q1(0.1f, d7c.v0(null, i, false));
        d0.setCallback(this);
        ao6Var.D = true;
        ao6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.we));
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
        jj6 jj6Var = new jj6(true);
        jj6Var.q = cn.M(3.0f);
        jj6Var.r = cn.M(6.0f);
        int length = text.length();
        jj6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, jj6Var);
        RectF rectF = cn.P;
        rectF.set(jj6Var.s, jj6Var.u, jj6Var.t, jj6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        ao6 ao6Var = this.b;
        ao6Var.m(jj6Var);
        ao6Var.k(4.0f);
        int themedColor = this.d.getThemedColor(d7c.we);
        ao6Var.h(d7c.q1(0.85f, themedColor), d7c.q1(2.0f, themedColor), d7c.q1(3.5f, themedColor), d7c.q1(6.0f, themedColor));
        ao6Var.l();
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
        ao6 ao6Var = this.b;
        if (!a && !ao6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        ao6Var.draw(canvas);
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
        k3a k3aVar = this.a;
        if (b && motionEvent.getAction() == 0) {
            k3aVar.setHotspot(motionEvent.getX(), motionEvent.getY());
            k3aVar.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            k3aVar.setState(new int[0]);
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
            int q1 = d7c.q1(0.1f, d7c.v0(null, d7c.C6, false));
            k3a k3aVar = this.a;
            if (k3aVar != null && q1 != this.c) {
                d7c.G1(k3aVar, q1, true);
            }
            this.c = q1;
            ao6 ao6Var = this.b;
            if (ao6Var != null) {
                int themedColor = this.d.getThemedColor(d7c.we);
                ao6Var.h(d7c.q1(0.85f, themedColor), d7c.q1(2.0f, themedColor), d7c.q1(3.5f, themedColor), d7c.q1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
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
