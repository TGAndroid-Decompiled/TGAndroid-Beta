package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class ui6 extends TextView implements otb {
    public final eg0 a;
    public final ue6 b;
    public int c;
    public final rl6 d;

    public ui6(rl6 rl6Var, Context context) {
        super(context);
        this.d = rl6Var;
        int i = wtb.I6;
        eg0 f0 = wtb.f0(wtb.p1(0.1f, wtb.w0(null, i, false)), 7, -1);
        this.a = f0;
        ue6 ue6Var = new ue6();
        this.b = ue6Var;
        tub tubVar = uub.a;
        this.c = wtb.p1(0.1f, wtb.w0(null, i, false));
        f0.setCallback(this);
        ue6Var.D = true;
        ue6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.Ce));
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
        ca6 ca6Var = new ca6(true);
        ca6Var.q = ol.M(3.0f);
        ca6Var.r = ol.M(6.0f);
        int length = text.length();
        ca6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, ca6Var);
        RectF rectF = ol.P;
        rectF.set(ca6Var.s, ca6Var.u, ca6Var.t, ca6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        ue6 ue6Var = this.b;
        ue6Var.l(ca6Var);
        ue6Var.j(4.0f);
        int themedColor = this.d.getThemedColor(wtb.Ce);
        ue6Var.g(wtb.p1(0.85f, themedColor), wtb.p1(2.0f, themedColor), wtb.p1(3.5f, themedColor), wtb.p1(6.0f, themedColor));
        ue6Var.k();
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
        ue6 ue6Var = this.b;
        if (!a && !ue6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        ue6Var.draw(canvas);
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
        eg0 eg0Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            eg0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            eg0Var.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            eg0Var.setState(new int[0]);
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
            int p1 = wtb.p1(0.1f, wtb.w0(null, wtb.I6, false));
            eg0 eg0Var = this.a;
            if (eg0Var != null && p1 != this.c) {
                wtb.F1(eg0Var, p1, true);
            }
            this.c = p1;
            ue6 ue6Var = this.b;
            if (ue6Var != null) {
                int themedColor = this.d.getThemedColor(wtb.Ce);
                ue6Var.g(wtb.p1(0.85f, themedColor), wtb.p1(2.0f, themedColor), wtb.p1(3.5f, themedColor), wtb.p1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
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
