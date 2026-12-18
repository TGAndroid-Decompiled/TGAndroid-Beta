package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class vq6 extends TextView implements c6c {
    public final w2a a;
    public final um6 b;
    public int c;
    public final ut6 d;

    public vq6(ut6 ut6Var, Context context) {
        super(context);
        this.d = ut6Var;
        int i = j6c.C6;
        w2a c0 = j6c.c0(j6c.p1(0.1f, j6c.v0(null, i, false)), 7, -1);
        this.a = c0;
        um6 um6Var = new um6();
        this.b = um6Var;
        l7c l7cVar = m7c.a;
        this.c = j6c.p1(0.1f, j6c.v0(null, i, false));
        c0.setCallback(this);
        um6Var.D = true;
        um6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.we));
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
        ci6 ci6Var = new ci6(true);
        ci6Var.q = cm.M(3.0f);
        ci6Var.r = cm.M(6.0f);
        int length = text.length();
        ci6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, ci6Var);
        RectF rectF = cm.P;
        rectF.set(ci6Var.s, ci6Var.u, ci6Var.t, ci6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        um6 um6Var = this.b;
        um6Var.m(ci6Var);
        um6Var.k(4.0f);
        int themedColor = this.d.getThemedColor(j6c.we);
        um6Var.h(j6c.p1(0.85f, themedColor), j6c.p1(2.0f, themedColor), j6c.p1(3.5f, themedColor), j6c.p1(6.0f, themedColor));
        um6Var.l();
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
        um6 um6Var = this.b;
        if (!a && !um6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        um6Var.draw(canvas);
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
        w2a w2aVar = this.a;
        if (b && motionEvent.getAction() == 0) {
            w2aVar.setHotspot(motionEvent.getX(), motionEvent.getY());
            w2aVar.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            w2aVar.setState(new int[0]);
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
            int p1 = j6c.p1(0.1f, j6c.v0(null, j6c.C6, false));
            w2a w2aVar = this.a;
            if (w2aVar != null && p1 != this.c) {
                j6c.F1(w2aVar, p1, true);
            }
            this.c = p1;
            um6 um6Var = this.b;
            if (um6Var != null) {
                int themedColor = this.d.getThemedColor(j6c.we);
                um6Var.h(j6c.p1(0.85f, themedColor), j6c.p1(2.0f, themedColor), j6c.p1(3.5f, themedColor), j6c.p1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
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
