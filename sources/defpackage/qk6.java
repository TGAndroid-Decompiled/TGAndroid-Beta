package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class qk6 extends TextView implements fwb {
    public final pg0 a;
    public final qg6 b;
    public int c;
    public final nn6 d;

    public qk6(nn6 nn6Var, Context context) {
        super(context);
        this.d = nn6Var;
        int i = nwb.I6;
        pg0 f0 = nwb.f0(nwb.r1(0.1f, nwb.x0(null, i, false)), 7, -1);
        this.a = f0;
        qg6 qg6Var = new qg6();
        this.b = qg6Var;
        kxb kxbVar = lxb.a;
        this.c = nwb.r1(0.1f, nwb.x0(null, i, false));
        f0.setCallback(this);
        qg6Var.D = true;
        qg6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.I6));
        hashSet.add(Integer.valueOf(nwb.Ce));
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
        yb6 yb6Var = new yb6(true);
        yb6Var.q = bm.M(3.0f);
        yb6Var.r = bm.M(6.0f);
        int length = text.length();
        yb6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, yb6Var);
        RectF rectF = bm.P;
        rectF.set(yb6Var.s, yb6Var.u, yb6Var.t, yb6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        qg6 qg6Var = this.b;
        qg6Var.l(yb6Var);
        qg6Var.j(4.0f);
        int themedColor = this.d.getThemedColor(nwb.Ce);
        qg6Var.g(nwb.r1(0.85f, themedColor), nwb.r1(2.0f, themedColor), nwb.r1(3.5f, themedColor), nwb.r1(6.0f, themedColor));
        qg6Var.k();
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
        qg6 qg6Var = this.b;
        if (!a && !qg6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        qg6Var.draw(canvas);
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
        pg0 pg0Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            pg0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            pg0Var.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            pg0Var.setState(new int[0]);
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
            int r1 = nwb.r1(0.1f, nwb.x0(null, nwb.I6, false));
            pg0 pg0Var = this.a;
            if (pg0Var != null && r1 != this.c) {
                nwb.H1(pg0Var, r1, true);
            }
            this.c = r1;
            qg6 qg6Var = this.b;
            if (qg6Var != null) {
                int themedColor = this.d.getThemedColor(nwb.Ce);
                qg6Var.g(nwb.r1(0.85f, themedColor), nwb.r1(2.0f, themedColor), nwb.r1(3.5f, themedColor), nwb.r1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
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
