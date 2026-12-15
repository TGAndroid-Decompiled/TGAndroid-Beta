package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class ol6 extends TextView implements xxb {
    public final xv9 a;
    public final oh6 b;
    public int c;
    public final lo6 d;

    public ol6(lo6 lo6Var, Context context) {
        super(context);
        this.d = lo6Var;
        int i = eyb.C6;
        xv9 c0 = eyb.c0(eyb.p1(0.1f, eyb.v0(null, i, false)), 7, -1);
        this.a = c0;
        oh6 oh6Var = new oh6();
        this.b = oh6Var;
        fzb fzbVar = gzb.a;
        this.c = eyb.p1(0.1f, eyb.v0(null, i, false));
        c0.setCallback(this);
        oh6Var.D = true;
        oh6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.C6));
        hashSet.add(Integer.valueOf(eyb.we));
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
        wc6 wc6Var = new wc6(true);
        wc6Var.q = bm.M(3.0f);
        wc6Var.r = bm.M(6.0f);
        int length = text.length();
        wc6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, wc6Var);
        RectF rectF = bm.P;
        rectF.set(wc6Var.s, wc6Var.u, wc6Var.t, wc6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        oh6 oh6Var = this.b;
        oh6Var.m(wc6Var);
        oh6Var.k(4.0f);
        int themedColor = this.d.getThemedColor(eyb.we);
        oh6Var.h(eyb.p1(0.85f, themedColor), eyb.p1(2.0f, themedColor), eyb.p1(3.5f, themedColor), eyb.p1(6.0f, themedColor));
        oh6Var.l();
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
        oh6 oh6Var = this.b;
        if (!a && !oh6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        oh6Var.draw(canvas);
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
        xv9 xv9Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            xv9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            xv9Var.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            xv9Var.setState(new int[0]);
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
            int p1 = eyb.p1(0.1f, eyb.v0(null, eyb.C6, false));
            xv9 xv9Var = this.a;
            if (xv9Var != null && p1 != this.c) {
                eyb.F1(xv9Var, p1, true);
            }
            this.c = p1;
            oh6 oh6Var = this.b;
            if (oh6Var != null) {
                int themedColor = this.d.getThemedColor(eyb.we);
                oh6Var.h(eyb.p1(0.85f, themedColor), eyb.p1(2.0f, themedColor), eyb.p1(3.5f, themedColor), eyb.p1(6.0f, themedColor));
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
