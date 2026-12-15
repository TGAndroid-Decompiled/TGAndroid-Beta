package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class bc7 extends View implements vxb {
    public final io a;
    public final yxb b;
    public final xb7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public bc7(Context context, int i, String str, int i2, String str2, yxb yxbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = yxbVar;
        int i3 = cyb.c6;
        wv9 c0 = cyb.c0(cyb.u0(i3, yxbVar), 2, -1);
        azb M = ezb.M(i3);
        setBackground(c0);
        ezb.j(this, c0, null, M, yxbVar);
        io ioVar = new io(true, true, true);
        this.a = ioVar;
        ioVar.n(0.35f, 300L, f73.h);
        ioVar.w(bm.M(16.0f));
        ioVar.u(cyb.u0(cyb.y8, yxbVar));
        ioVar.setCallback(this);
        ioVar.q(!hi6.a0);
        if (hi6.a0) {
            ioVar.b = 5;
        }
        TextPaint textPaint = ioVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + bm.M(77.0f));
        this.n = max;
        ioVar.N = max;
        xb7 xb7Var = new xb7((byte) 0);
        db9 db9Var = new db9(i, bm.M(24.0f), bm.M(24.0f));
        xb7Var.c = db9Var;
        db9Var.N(this);
        db9Var.F(true);
        db9Var.h = true;
        db9Var.G(0);
        db9 db9Var2 = new db9(i2, bm.M(24.0f), bm.M(24.0f));
        xb7Var.d = db9Var2;
        db9Var2.N(this);
        db9Var2.F(true);
        db9Var2.h = true;
        db9Var2.G(0);
        xb7Var.e = db9Var;
        this.c = xb7Var;
        ezb.x(this, xb7Var, cyb.z8, yxbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        db9 db9Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !hi6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        io ioVar = this.a;
        ioVar.t(str, z3, true);
        xb7 xb7Var = this.c;
        db9 db9Var2 = (db9) xb7Var.d;
        db9 db9Var3 = (db9) xb7Var.c;
        xb7Var.b = z;
        if (z2) {
            if (z) {
                db9Var = db9Var3;
            } else {
                db9Var = db9Var2;
            }
            xb7Var.e = db9Var;
            db9Var3.I(0);
            db9Var2.I(0);
            ((db9) xb7Var.e).start();
        } else {
            if (z) {
                db9Var2 = db9Var3;
            }
            xb7Var.e = db9Var2;
            db9Var2.I(db9Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(ioVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.y8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = hi6.a0;
        io ioVar = this.a;
        xb7 xb7Var = this.c;
        if (z) {
            xb7Var.setBounds(getMeasuredWidth() - bm.M(41.0f), ct8.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - bm.M(17.0f), (bm.M(24.0f) + getMeasuredHeight()) / 2);
            ioVar.setBounds(0, 0, getMeasuredWidth() - bm.M(59.0f), getMeasuredHeight());
        } else {
            xb7Var.setBounds(bm.M(17.0f), ct8.E(24.0f, getMeasuredHeight(), 2), bm.M(41.0f), (bm.M(24.0f) + getMeasuredHeight()) / 2);
            ioVar.setBounds(bm.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        ioVar.draw(canvas);
        xb7Var.draw(canvas);
    }

    public boolean getState() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min;
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.n;
        if (mode == 1073741824) {
            min = Math.max(View.MeasureSpec.getSize(i), i3);
        } else {
            min = Math.min(View.MeasureSpec.getSize(i), i3);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, mode), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getVisibility() == 0 && getAlpha() >= 0.5f) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            io ioVar = this.a;
            if (ioVar != null) {
                ioVar.u(cyb.u0(cyb.y8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            bg4.g(e, true);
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
