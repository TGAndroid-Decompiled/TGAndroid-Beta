package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ProfileActivity;
public final class a69 extends View {
    public final HashSet H;
    public byte I;
    public boolean J;
    public boolean K;
    public x59 L;
    public x59 M;
    public x59 N;
    public final float O;
    public final float P;
    public final float Q;
    public int R;
    public boolean S;
    public RadialGradient T;
    public final Matrix U;
    public int V;
    public PorterDuffColorFilter W;
    public final ArrayList a;
    public x59 a0;
    public final Paint b;
    public float b0;
    public final Paint c;
    public float c0;
    public float d;
    public long d0;
    public boolean e;
    public w4 e0;
    public float f;
    public go0 h;
    public final ArrayList n;
    public int r;
    public int s;
    public final int w;
    public float x;
    public z59 y;

    public a69(Context context, int i) {
        super(context);
        this.a = new ArrayList();
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint();
        this.e = true;
        this.f = -1.0f;
        this.n = new ArrayList();
        this.s = 0;
        this.x = 0.0f;
        this.y = null;
        this.H = new HashSet();
        this.I = (byte) 6;
        this.L = null;
        this.R = 0;
        this.U = new Matrix();
        this.a0 = null;
        paint.setColor(-16777216);
        paint.setAlpha(40);
        this.O = an.O(14.0f);
        float O = an.O(12.0f);
        this.P = O;
        float O2 = an.O(8.0f);
        this.Q = O2;
        this.w = (int) ((i - O) - O2);
        setBackgroundColor(0);
        setImportantForAccessibility(1);
    }

    private float getItemWidth() {
        int measuredWidth = getMeasuredWidth();
        float f = this.O;
        int i = this.s;
        return ((measuredWidth - ((f / 2.0f) * (i - 1))) - (f * 2.0f)) / i;
    }

    public static x59 i(int i, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            x59 x59Var = (x59) arrayList.get(i2);
            if (!x59Var.o && x59Var.a == i) {
                return x59Var;
            }
        }
        return null;
    }

    public final void a() {
        x59 x59Var = new x59(this, y59.M);
        x59Var.a = (byte) 14;
        this.a.add(x59Var);
    }

    public final void b() {
        x59 x59Var = new x59(this, y59.N);
        x59Var.a = (byte) 16;
        this.a.add(x59Var);
    }

    public final void c() {
        x59 x59Var = new x59(this, y59.O);
        x59Var.a = (byte) 17;
        this.a.add(x59Var);
    }

    public final void d() {
        boolean z;
        if (this.J) {
            return;
        }
        if (this.I == 6) {
            this.s = this.a.size();
            invalidate();
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = this.H;
        if (hashSet.contains(7) && !hashSet.contains(9)) {
            z = true;
        } else {
            z = false;
        }
        byte b = this.I;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3 && b != 4) {
                        if (b == 5) {
                            m(0, arrayList);
                            m(1, arrayList);
                        }
                    } else {
                        if (z) {
                            m(7, arrayList);
                        } else {
                            m(0, arrayList);
                        }
                        m(1, arrayList);
                        if (z) {
                            arrayList.add(j(8));
                        } else {
                            m(10, arrayList);
                            n(11, 10, arrayList);
                            m(12, arrayList);
                            m(9, arrayList);
                        }
                    }
                } else {
                    m(0, arrayList);
                    m(1, arrayList);
                    m(4, arrayList);
                    arrayList.add(j(13));
                }
            } else {
                if (z) {
                    m(7, arrayList);
                } else {
                    m(10, arrayList);
                    n(11, 10, arrayList);
                }
                m(1, arrayList);
                if (!z) {
                    m(2, arrayList);
                    if (hashSet.contains(3) && !hashSet.contains(2) && !hashSet.contains(12)) {
                        arrayList.add(j(3));
                    }
                }
                n(4, 12, arrayList);
                if (z) {
                    arrayList.add(j(8));
                } else {
                    m(12, arrayList);
                    n(9, 12, arrayList);
                }
            }
        } else {
            m(0, arrayList);
            m(1, arrayList);
            m(5, arrayList);
            m(6, arrayList);
            n(3, 6, arrayList);
        }
        an.h3(new g49(this, arrayList, (byte) 4));
    }

    public final void e() {
        this.J = true;
    }

    public final boolean f() {
        byte b = this.I;
        if (b == 1 || b == 3) {
            return true;
        }
        return false;
    }

    public final void g() {
        float f;
        int i = this.R;
        if (i != 0) {
            if (!this.S) {
                this.b.setColor(i);
                return;
            }
            int measuredWidth = getMeasuredWidth();
            if (measuredWidth <= 0) {
                return;
            }
            float f2 = this.O;
            float max = ((measuredWidth - ((f2 / 2.0f) * Math.max(0, this.s - 1))) - (f2 * 2.0f)) / Math.max(1, this.s);
            float f3 = max / 2.0f;
            float f4 = this.w / 2.0f;
            if (this.S) {
                f = max * 0.65f;
            } else {
                f = 1.0f;
            }
            RadialGradient radialGradient = new RadialGradient(f3, f4, f, ord.q1(0.8f, this.R), this.R, Shader.TileMode.CLAMP);
            this.T = radialGradient;
            this.c.setShader(radialGradient);
        }
    }

    @Override
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        w4 w4Var = this.e0;
        if (w4Var == null) {
            w4 w4Var2 = new w4(this);
            this.e0 = w4Var2;
            return w4Var2;
        }
        return w4Var;
    }

    public float getRoundRadius() {
        return an.M(16.0f);
    }

    public final void h(Canvas canvas, Drawable drawable, float f) {
        if (drawable == null) {
            return;
        }
        drawable.setColorFilter(this.W);
        drawable.setAlpha((int) (f * 255.0f));
        drawable.draw(canvas);
    }

    public final x59 j(int i) {
        x59 i2 = i(i, this.a);
        if (i2 != null) {
            if (i == 1) {
                p(i2, false);
            }
            return i2;
        }
        switch (i) {
            case 0:
                i2 = new x59(this, y59.d);
                break;
            case 1:
                i2 = new x59(this);
                p(i2, false);
                break;
            case 2:
                i2 = new x59(this, y59.h);
                break;
            case 3:
                i2 = new x59(this, y59.n);
                i2.t = true;
                i2.x = (short) 200;
                break;
            case 4:
                i2 = new x59(this, y59.r);
                break;
            case 5:
                i2 = new x59(this, y59.s);
                this.L = i2;
                i2.t = true;
                i2.x = (short) 500;
                break;
            case 6:
                i2 = new x59(this, y59.w);
                i2.t = true;
                i2.x = (short) 500;
                break;
            case 7:
                i2 = new x59(this, y59.x);
                i2.t = true;
                i2.v = (short) 300;
                break;
            case 8:
                i2 = new x59(this, y59.y);
                i2.t = true;
                i2.x = (short) 500;
                break;
            case 9:
                i2 = new x59(this, y59.H);
                i2.t = true;
                i2.u = 2131624183;
                i2.x = (short) 300;
                break;
            case 10:
                i2 = new x59(this, y59.I);
                i2.t = true;
                i2.u = 2131624186;
                i2.x = (short) 500;
                break;
            case 11:
                i2 = new x59(this, y59.J);
                i2.t = true;
                i2.u = 2131624186;
                i2.x = (short) 500;
                break;
            case 12:
                i2 = new x59(this, y59.K);
                break;
            case 13:
                i2 = new x59(this, y59.L);
                i2.t = true;
                i2.x = (short) 300;
                break;
        }
        if (i2 != null) {
            i2.a = i;
        }
        return i2;
    }

    public final boolean k() {
        if (this.H.contains(5) && this.L != null) {
            return true;
        }
        return false;
    }

    public final void l() {
        int i = this.r;
        while (true) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                eo0 eo0Var = (eo0) arrayList.get(i);
                if (!eo0Var.getBounds().isEmpty()) {
                    eo0Var.setBounds(0, 0, 0, 0);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void m(int i, ArrayList arrayList) {
        if (this.H.contains(Integer.valueOf(i))) {
            arrayList.add(j(i));
        }
    }

    public final void n(int i, int i2, ArrayList arrayList) {
        Integer valueOf = Integer.valueOf(i);
        HashSet hashSet = this.H;
        if (hashSet.contains(valueOf) && !hashSet.contains(Integer.valueOf(i2))) {
            arrayList.add(j(i));
        }
    }

    public final void o(int i, boolean z) {
        boolean remove;
        HashSet hashSet = this.H;
        if (z) {
            remove = hashSet.add(Integer.valueOf(i));
        } else {
            remove = hashSet.remove(Integer.valueOf(i));
        }
        if (remove) {
            d();
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a69.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.makeMeasureSpec((int) (this.w + this.Q + this.P), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        x59 x59Var;
        if (this.x >= an.M(8.0f)) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                this.a0 = null;
                ArrayList arrayList = this.a;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    x59 x59Var2 = (x59) arrayList.get(i);
                    if (!x59Var2.o && x59Var2.d.contains(x, y)) {
                        this.a0 = x59Var2;
                        this.b0 = x;
                        this.c0 = y;
                        this.d0 = System.currentTimeMillis();
                        this.a0.b.c(true);
                        break;
                    }
                    i++;
                }
            } else if (action == 2) {
                if (this.a0 != null && (Math.abs(x - this.b0) > 20.0f || Math.abs(y - this.c0) > 20.0f)) {
                    this.a0.b.c(false);
                    this.a0 = null;
                }
            } else if ((action == 1 || action == 3) && (x59Var = this.a0) != null) {
                x59Var.b.c(false);
                if (action == 1 && this.a0.d.contains(x, y)) {
                    if (System.currentTimeMillis() - this.d0 > 250) {
                        try {
                            performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                    x59 x59Var3 = this.a0;
                    if (x59Var3.t && !x59Var3.s) {
                        x59Var3.s = true;
                        invalidate();
                    }
                    x59 x59Var4 = this.a0;
                    int i2 = x59Var4.u;
                    if (i2 != 0) {
                        x59Var4.d(i2, 0, 0);
                    }
                    this.a0.w = System.currentTimeMillis();
                    x59 x59Var5 = this.a0;
                    z59 z59Var = this.y;
                    if (z59Var != null) {
                        short s = x59Var5.v;
                        if (s == 0) {
                            byte b = x59Var5.a;
                            RectF rectF = x59Var5.d;
                            float f = rectF.left;
                            float f2 = rectF.top;
                            ProfileActivity profileActivity = ((b69) z59Var).b;
                            RectF rectF2 = ProfileActivity.o7;
                            profileActivity.Q2(f, f2, b);
                        } else {
                            postDelayed(new g49(this, x59Var5, (byte) 5), s);
                        }
                    }
                }
                this.a0 = null;
                return true;
            }
            if (this.a0 != null) {
                return true;
            }
        }
        return false;
    }

    public final void p(x59 x59Var, boolean z) {
        y59 y59Var;
        boolean z2 = this.K;
        if (z) {
            if (z2) {
                x59Var.c(qo6.M0(2131746251, null));
                x59Var.d(2131624185, 2131231161, 2131232526);
                return;
            }
            x59Var.c(qo6.M0(2131746250, null));
            x59Var.d(2131624184, 2131231167, 2131232531);
            return;
        }
        if (z2) {
            y59Var = y59.e;
        } else {
            y59Var = y59.f;
        }
        x59Var.d(0, y59Var.b, y59Var.c);
        x59Var.c(qo6.M0(y59Var.a, null));
    }

    public void setGlassFactory(go0 go0Var) {
        this.h = go0Var;
        this.n.clear();
        this.r = 0;
        invalidate();
    }

    public void setNotifications(boolean z) {
        boolean z2;
        if (this.K != z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.K = z;
        x59 i = i(1, this.a);
        if (i != null) {
            p(i, z2);
            invalidate();
            return;
        }
        this.H.add(1);
        d();
    }

    public void setOnActionClickListener(z59 z59Var) {
        this.y = z59Var;
    }

    public void setParentExpanded(float f) {
        if (this.d != f) {
            this.d = f;
            invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && !(drawable instanceof wn6)) {
            return false;
        }
        return true;
    }
}
