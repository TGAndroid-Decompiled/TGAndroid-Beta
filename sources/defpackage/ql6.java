package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class ql6 extends TextView implements tie {
    public final wu9 a;
    public final qh6 b;
    public int c;
    public final po6 d;

    public ql6(po6 po6Var, Context context) {
        super(context);
        this.d = po6Var;
        int i = aje.C6;
        wu9 d0 = aje.d0(aje.q1(0.1f, aje.v0(null, i, false)), 7, -1);
        this.a = d0;
        qh6 qh6Var = new qh6();
        this.b = qh6Var;
        bke bkeVar = cke.a;
        this.c = aje.q1(0.1f, aje.v0(null, i, false));
        d0.setCallback(this);
        qh6Var.D = true;
        qh6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.we));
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
        ad6 ad6Var = new ad6(true);
        ad6Var.q = nm.M(3.0f);
        ad6Var.r = nm.M(6.0f);
        int length = text.length();
        ad6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, ad6Var);
        RectF rectF = nm.P;
        rectF.set(ad6Var.s, ad6Var.u, ad6Var.t, ad6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        qh6 qh6Var = this.b;
        qh6Var.m(ad6Var);
        qh6Var.k(4.0f);
        int themedColor = this.d.getThemedColor(aje.we);
        qh6Var.h(aje.q1(0.85f, themedColor), aje.q1(2.0f, themedColor), aje.q1(3.5f, themedColor), aje.q1(6.0f, themedColor));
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
        wu9 wu9Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            wu9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            wu9Var.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            wu9Var.setState(new int[0]);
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
            int q1 = aje.q1(0.1f, aje.v0(null, aje.C6, false));
            wu9 wu9Var = this.a;
            if (wu9Var != null && q1 != this.c) {
                aje.G1(wu9Var, q1, true);
            }
            this.c = q1;
            qh6 qh6Var = this.b;
            if (qh6Var != null) {
                int themedColor = this.d.getThemedColor(aje.we);
                qh6Var.h(aje.q1(0.85f, themedColor), aje.q1(2.0f, themedColor), aje.q1(3.5f, themedColor), aje.q1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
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
