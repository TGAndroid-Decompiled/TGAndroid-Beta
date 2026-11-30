package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public class jpa extends FrameLayout implements hqb {
    public static boolean f0;
    public float E;
    public int F;
    public boolean G;
    public final vl5 H;
    public gb I;
    public int J;
    public boolean K;
    public jqa L;
    public vs8 M;
    public boolean N;
    public final ArrayList O;
    public final ArrayList P;
    public final Paint Q;
    public final Paint R;
    public final Paint S;
    public final Paint T;
    public float U;
    public float V;
    public float W;
    public final Rect a;
    public RenderNode[] a0;
    public Drawable b;
    public final boolean[] b0;
    public boolean c;
    public final boolean[] c0;
    public Drawable d;
    public final ArrayList d0;
    public boolean e;
    public final ArrayList e0;
    public int f;
    public int h;
    public ipa n;
    public final ArrayList r;
    public boolean s;
    public kyc w;
    public float x;
    public float y;

    public jpa(Context context, vl5 vl5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.E = 1.0f;
        this.G = true;
        this.O = new ArrayList(10);
        this.P = new ArrayList();
        this.Q = new Paint();
        this.R = new Paint();
        this.S = new Paint();
        this.T = new Paint();
        this.U = 1.0f;
        this.b0 = new boolean[2];
        this.c0 = new boolean[2];
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        setWillNotDraw(false);
        this.H = vl5Var;
        this.I = null;
    }

    public static boolean E() {
        if (Build.VERSION.SDK_INT >= 31 && kha.X) {
            return true;
        }
        return false;
    }

    public static float getBlurRadius() {
        int o = kha.o();
        if (o != 1) {
            if (o != 2) {
                return 3.0f;
            }
            return 60.0f;
        }
        return 4.0f;
    }

    public static float getRenderNodeScale() {
        int M;
        int o = kha.o();
        if (o != 1) {
            if (o != 2) {
                M = gl.M(15.0f);
            } else {
                return gl.p;
            }
        } else {
            M = gl.M(12.0f);
        }
        return M;
    }

    public final void F() {
        if (!this.e && !this.c) {
            kyc kycVar = this.w;
            if (kycVar != null) {
                kycVar.b(false);
                this.w = null;
                this.E = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
                return;
            }
            return;
        }
        if (this.w == null) {
            kyc kycVar2 = new kyc(getContext());
            this.w = kycVar2;
            kycVar2.n = new qia(this, (byte) 2);
            if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                kyc kycVar3 = this.w;
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                kycVar3.getClass();
                this.E = kyc.a(measuredWidth, measuredHeight);
            }
        }
        if (!this.G) {
            this.w.b(true);
        }
    }

    public final void G(Canvas canvas) {
        if (this.M != null && pqb.G1 && l96.e(32)) {
            if (this.L == null) {
                jqa jqaVar = new jqa(1);
                this.L = jqaVar;
                jqaVar.g = -1;
                jqaVar.c();
            }
            this.L.b(canvas, this.M);
        }
    }

    public void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        int i;
        if (E() && kha.o() == 2) {
            i = pqb.og;
        } else {
            i = pqb.pg;
        }
        I(canvas, f, rect, paint, z, Color.alpha(pqb.v0(i, getResourceProvider())));
    }

    public final void I(android.graphics.Canvas r21, float r22, android.graphics.Rect r23, android.graphics.Paint r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jpa.I(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint, boolean, int):void");
    }

    public void L() {
        kha.f();
    }

    public final void M() {
        boolean[] zArr = this.c0;
        int i = 0;
        zArr[0] = true;
        zArr[1] = true;
        while (true) {
            ArrayList arrayList = this.P;
            if (i < arrayList.size()) {
                ((View) arrayList.get(i)).invalidate();
                i++;
            } else {
                return;
            }
        }
    }

    public boolean N() {
        return this instanceof qt1;
    }

    public boolean O() {
        return !(this instanceof of1);
    }

    public boolean P() {
        return !(this instanceof of1);
    }

    public int Q() {
        int i;
        View rootView = getRootView();
        Rect rect = this.a;
        getWindowVisibleDisplayFrame(rect);
        if (rect.bottom == 0 && rect.top == 0) {
            return 0;
        }
        int height = rootView.getHeight();
        if (rect.top != 0) {
            i = gl.m;
        } else {
            i = 0;
        }
        int max = Math.max(0, ((height - i) - gl.p1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void R() {
        boolean z;
        if (this.w != null) {
            this.E = kyc.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = Q();
        Point point = gl.q;
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        post(new q58((byte) 15, this, z));
    }

    public final void U(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.M == null) {
            vs8 vs8Var = new vs8((byte) 9, getContext(), this);
            this.M = vs8Var;
            addView(vs8Var, 0, que.c(-1.0f, -1));
        }
        if (drawable instanceof pi7) {
            ((pi7) drawable).p(this.M);
        }
        if (this.N) {
            Drawable drawable2 = this.b;
            if (drawable2 instanceof m82) {
                ((m82) drawable2).g(this.M);
            }
        }
        this.b = drawable;
        if (this.N && (drawable instanceof m82)) {
            ((m82) drawable).f(this.M);
        }
        if (this.N) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof pi7) {
                ((pi7) drawable3).l();
            }
        }
        if (this.N) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof pi7) {
                ((pi7) drawable4).k();
            }
        }
        T(this.b);
        F();
        this.M.invalidate();
    }

    public void V() {
        if (E()) {
            M();
        }
    }

    public boolean W() {
        return !(this instanceof f7a);
    }

    public void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.pg));
        hashSet.add(Integer.valueOf(pqb.og));
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        boolean[] zArr = this.b0;
        zArr[0] = false;
        zArr[1] = false;
        super.dispatchDraw(canvas);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        int i;
        if (this.b instanceof m82) {
            i = this.F;
        } else {
            i = 0;
        }
        return getMeasuredHeight() - i;
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof pi7) {
            return this.F;
        }
        if (drawable instanceof m82) {
            return this.F;
        }
        return 0;
    }

    public float getBlurRadiusInternal() {
        return getBlurRadius();
    }

    public float getBottomOffset() {
        return getMeasuredHeight();
    }

    public int getBottomPadding() {
        return 0;
    }

    public float getBottomTranslation() {
        return 0.0f;
    }

    public int getHeightWithKeyboard() {
        return getMeasuredHeight() + this.f;
    }

    public int getKeyboardHeight() {
        return this.f;
    }

    public float getListTranslationY() {
        return 0.0f;
    }

    public Drawable getNewDrawable() {
        return pqb.s0();
    }

    public boolean getNewDrawableMotion() {
        return pqb.h0;
    }

    public kqb getResourceProvider() {
        return null;
    }

    public int getScrollOffset() {
        return 0;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
        Drawable drawable = this.b;
        if (drawable instanceof m82) {
            ((m82) drawable).f(this.M);
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof pi7) {
            ((pi7) drawable2).k();
        }
        Drawable drawable3 = this.d;
        if (drawable3 instanceof m82) {
            ((m82) drawable3).f(this.M);
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof pi7) {
            ((pi7) drawable4).k();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        this.N = false;
        this.Q.setShader(null);
        this.R.setShader(null);
        this.S.setShader(null);
        this.T.setShader(null);
        while (true) {
            ArrayList arrayList = this.O;
            if (i < arrayList.size()) {
                if (arrayList.get(i) == null) {
                    i++;
                } else {
                    ((fpa) arrayList.get(i)).getClass();
                    throw null;
                }
            } else {
                arrayList.clear();
                Drawable drawable = this.b;
                if (drawable instanceof m82) {
                    ((m82) drawable).g(this.M);
                }
                Drawable drawable2 = this.d;
                if (drawable2 instanceof m82) {
                    ((m82) drawable2).g(this.M);
                }
                Drawable drawable3 = this.b;
                if (drawable3 instanceof pi7) {
                    ((pi7) drawable3).l();
                }
                Drawable drawable4 = this.d;
                if (drawable4 instanceof pi7) {
                    ((pi7) drawable4).l();
                    return;
                }
                return;
            }
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        R();
    }

    public void setBackgroundTranslation(int i) {
        if (i != this.F) {
            this.F = i;
            vs8 vs8Var = this.M;
            if (vs8Var != null) {
                vs8Var.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            vs8 vs8Var = this.M;
            if (vs8Var != null) {
                vs8Var.invalidate();
            }
        }
    }

    public void setDelegate(ipa ipaVar) {
        this.n = ipaVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.J != i) {
            this.J = i;
            vs8 vs8Var = this.M;
            if (vs8Var != null) {
                vs8Var.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.K != z) {
            this.K = z;
            vs8 vs8Var = this.M;
            if (vs8Var != null) {
                vs8Var.invalidate();
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != getBackgroundImage() && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public void S() {
    }

    public void updateColors() {
    }

    public void T(Drawable drawable) {
    }

    public void J(Canvas canvas, ArrayList arrayList) {
    }
}
