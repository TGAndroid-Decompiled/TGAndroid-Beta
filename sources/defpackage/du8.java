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
public final class du8 extends View {
    public final HashSet H;
    public byte I;
    public boolean J;
    public boolean K;
    public au8 L;
    public au8 M;
    public au8 N;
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
    public au8 a0;
    public final Paint b;
    public float b0;
    public final Paint c;
    public float c0;
    public float d;
    public long d0;
    public boolean e;
    public y4 e0;
    public float f;
    public en0 h;
    public final ArrayList n;
    public int r;
    public int s;
    public final int w;
    public float x;
    public cu8 y;

    public du8(Context context, int i) {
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
        this.O = pm.O(14.0f);
        float O = pm.O(12.0f);
        this.P = O;
        float O2 = pm.O(8.0f);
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

    public static au8 i(int i, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            au8 au8Var = (au8) arrayList.get(i2);
            if (!au8Var.o && au8Var.a == i) {
                return au8Var;
            }
        }
        return null;
    }

    public final void a() {
        au8 au8Var = new au8(this, bu8.M);
        au8Var.a = (byte) 14;
        this.a.add(au8Var);
    }

    public final void b() {
        au8 au8Var = new au8(this, bu8.N);
        au8Var.a = (byte) 16;
        this.a.add(au8Var);
    }

    public final void c() {
        au8 au8Var = new au8(this, bu8.O);
        au8Var.a = (byte) 17;
        this.a.add(au8Var);
    }

    public final void d() {
        boolean z;
        byte b;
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
        byte b2 = this.I;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3 && b2 != 4) {
                        if (b2 == 5) {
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
            b = 6;
        } else {
            m(0, arrayList);
            m(1, arrayList);
            m(5, arrayList);
            b = 6;
            m(6, arrayList);
            n(3, 6, arrayList);
        }
        pm.h3(new as8(this, arrayList, b));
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
            RadialGradient radialGradient = new RadialGradient(f3, f4, f, ave.q1(0.8f, this.R), this.R, Shader.TileMode.CLAMP);
            this.T = radialGradient;
            this.c.setShader(radialGradient);
        }
    }

    @Override
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        y4 y4Var = this.e0;
        if (y4Var == null) {
            y4 y4Var2 = new y4(this);
            this.e0 = y4Var2;
            return y4Var2;
        }
        return y4Var;
    }

    public float getRoundRadius() {
        return pm.M(16.0f);
    }

    public final void h(Canvas canvas, Drawable drawable, float f) {
        if (drawable == null) {
            return;
        }
        drawable.setColorFilter(this.W);
        drawable.setAlpha((int) (f * 255.0f));
        drawable.draw(canvas);
    }

    public final au8 j(int i) {
        au8 i2 = i(i, this.a);
        if (i2 != null) {
            if (i == 1) {
                p(i2, false);
            }
            return i2;
        }
        switch (i) {
            case 0:
                i2 = new au8(this, bu8.d);
                break;
            case 1:
                i2 = new au8(this);
                p(i2, false);
                break;
            case 2:
                i2 = new au8(this, bu8.h);
                break;
            case 3:
                i2 = new au8(this, bu8.n);
                i2.t = true;
                i2.x = (short) 200;
                break;
            case 4:
                i2 = new au8(this, bu8.r);
                break;
            case 5:
                i2 = new au8(this, bu8.s);
                this.L = i2;
                i2.t = true;
                i2.x = (short) 500;
                break;
            case 6:
                i2 = new au8(this, bu8.w);
                i2.t = true;
                i2.x = (short) 500;
                break;
            case 7:
                i2 = new au8(this, bu8.x);
                i2.t = true;
                i2.v = (short) 300;
                break;
            case 8:
                i2 = new au8(this, bu8.y);
                i2.t = true;
                i2.x = (short) 500;
                break;
            case 9:
                i2 = new au8(this, bu8.H);
                i2.t = true;
                i2.u = 2131624183;
                i2.x = (short) 300;
                break;
            case 10:
                i2 = new au8(this, bu8.I);
                i2.t = true;
                i2.u = 2131624186;
                i2.x = (short) 500;
                break;
            case 11:
                i2 = new au8(this, bu8.J);
                i2.t = true;
                i2.u = 2131624186;
                i2.x = (short) 500;
                break;
            case 12:
                i2 = new au8(this, bu8.K);
                break;
            case 13:
                i2 = new au8(this, bu8.L);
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
                cn0 cn0Var = (cn0) arrayList.get(i);
                if (!cn0Var.getBounds().isEmpty()) {
                    cn0Var.setBounds(0, 0, 0, 0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.du8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.makeMeasureSpec((int) (this.w + this.Q + this.P), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        au8 au8Var;
        if (this.x >= pm.M(8.0f)) {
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
                    au8 au8Var2 = (au8) arrayList.get(i);
                    if (!au8Var2.o && au8Var2.d.contains(x, y)) {
                        this.a0 = au8Var2;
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
            } else if ((action == 1 || action == 3) && (au8Var = this.a0) != null) {
                au8Var.b.c(false);
                if (action == 1 && this.a0.d.contains(x, y)) {
                    if (System.currentTimeMillis() - this.d0 > 250) {
                        try {
                            performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                    au8 au8Var3 = this.a0;
                    if (au8Var3.t && !au8Var3.s) {
                        au8Var3.s = true;
                        invalidate();
                    }
                    au8 au8Var4 = this.a0;
                    int i2 = au8Var4.u;
                    if (i2 != 0) {
                        au8Var4.d(i2, 0, 0);
                    }
                    this.a0.w = System.currentTimeMillis();
                    au8 au8Var5 = this.a0;
                    cu8 cu8Var = this.y;
                    if (cu8Var != null) {
                        short s = au8Var5.v;
                        if (s == 0) {
                            byte b = au8Var5.a;
                            RectF rectF = au8Var5.d;
                            float f = rectF.left;
                            float f2 = rectF.top;
                            ProfileActivity profileActivity = ((eu8) cu8Var).b;
                            RectF rectF2 = ProfileActivity.o7;
                            profileActivity.Q2(f, f2, b);
                        } else {
                            postDelayed(new as8(this, au8Var5, (byte) 7), s);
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

    public final void p(au8 au8Var, boolean z) {
        bu8 bu8Var;
        boolean z2 = this.K;
        if (z) {
            if (z2) {
                au8Var.c(rf6.M0(2131746218, null));
                au8Var.d(2131624185, 2131231161, 2131232526);
                return;
            }
            au8Var.c(rf6.M0(2131746217, null));
            au8Var.d(2131624184, 2131231167, 2131232531);
            return;
        }
        if (z2) {
            bu8Var = bu8.e;
        } else {
            bu8Var = bu8.f;
        }
        au8Var.d(0, bu8Var.b, bu8Var.c);
        au8Var.c(rf6.M0(bu8Var.a, null));
    }

    public void setGlassFactory(en0 en0Var) {
        this.h = en0Var;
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
        au8 i = i(1, this.a);
        if (i != null) {
            p(i, z2);
            invalidate();
            return;
        }
        this.H.add(1);
        d();
    }

    public void setOnActionClickListener(cu8 cu8Var) {
        this.y = cu8Var;
    }

    public void setParentExpanded(float f) {
        if (this.d != f) {
            this.d = f;
            invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && !(drawable instanceof ge6)) {
            return false;
        }
        return true;
    }
}
