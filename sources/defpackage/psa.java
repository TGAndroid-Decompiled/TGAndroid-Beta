package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public class psa extends FrameLayout implements ptb {
    public static boolean p0;
    public float E;
    public int F;
    public boolean G;
    public final ro5 H;
    public hb I;
    public int J;
    public boolean K;
    public pta L;
    public jsa M;
    public lsa N;
    public jsa O;
    public boolean P;
    public final ArrayList Q;
    public final ArrayList R;
    public final Matrix S;
    public final Matrix T;
    public final Paint U;
    public final Paint V;
    public final Paint W;
    public final Rect a;
    public final Paint a0;
    public Drawable b;
    public Paint b0;
    public boolean c;
    public Paint c0;
    public Drawable d;
    public int d0;
    public boolean e;
    public int e0;
    public int f;
    public float f0;
    public final ml7 g0;
    public int h;
    public final isa h0;
    public float i0;
    public float j0;
    public RenderNode[] k0;
    public final boolean[] l0;
    public final boolean[] m0;
    public osa n;
    public final ArrayList n0;
    public final ArrayList o0;
    public final ArrayList r;
    public boolean s;
    public e2d w;
    public float x;
    public float y;

    public psa(Context context, ro5 ro5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.E = 1.0f;
        this.G = true;
        this.Q = new ArrayList(10);
        this.R = new ArrayList();
        this.S = new Matrix();
        this.T = new Matrix();
        this.U = new Paint();
        this.V = new Paint();
        this.W = new Paint();
        this.a0 = new Paint();
        this.f0 = 1.0f;
        this.g0 = new Object();
        this.h0 = new isa(this, (byte) 0);
        new ppa(this, (byte) 2);
        this.l0 = new boolean[2];
        this.m0 = new boolean[2];
        this.n0 = new ArrayList();
        this.o0 = new ArrayList();
        setWillNotDraw(false);
        this.H = ro5Var;
        this.I = null;
    }

    public static boolean E() {
        if (Build.VERSION.SDK_INT >= 31 && mka.W) {
            return true;
        }
        return false;
    }

    public static void V(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.width == i && layoutParams.height == i2 && view.getWidth() == i && view.getHeight() == i2) {
            return;
        }
        layoutParams.width = i;
        layoutParams.height = i2;
        view.requestLayout();
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(view.getLeft(), view.getTop(), view.getLeft() + i, view.getTop() + i2);
    }

    public static float getBlurRadius() {
        int o = mka.o();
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
        int o = mka.o();
        if (o != 1) {
            if (o != 2) {
                M = ol.M(15.0f);
            } else {
                return ol.p;
            }
        } else {
            M = ol.M(12.0f);
        }
        return M;
    }

    public final void F() {
        int i;
        if (this.M != null) {
            Drawable drawable = this.b;
            if ((drawable instanceof nl7) && ((nl7) drawable).k() && this.w == null && this.d == null && this.L == null) {
                i = 2;
            } else {
                i = 0;
            }
            if (this.M.getLayerType() != i) {
                this.M.setLayerType(i, null);
            }
        }
    }

    public final void G() {
        if (!this.e && !this.c) {
            e2d e2dVar = this.w;
            if (e2dVar != null) {
                e2dVar.b(false);
                this.w = null;
                this.E = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        } else {
            if (this.w == null) {
                e2d e2dVar2 = new e2d(getContext());
                this.w = e2dVar2;
                e2dVar2.n = new xoa(this, (byte) 1);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    e2d e2dVar3 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    e2dVar3.getClass();
                    this.E = e2d.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.G) {
                this.w.b(true);
            }
        }
        ol.d3(this.h0);
    }

    public final void H(Canvas canvas) {
        if (this.M != null && xtb.G1 && gc6.e(32)) {
            if (this.L == null) {
                pta ptaVar = new pta(1);
                this.L = ptaVar;
                ptaVar.g = -1;
                ptaVar.c();
            }
            this.L.b(canvas, this.M);
        }
    }

    public void I(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        int i;
        if (E() && mka.o() == 2) {
            i = xtb.og;
        } else {
            i = xtb.pg;
        }
        J(canvas, f, rect, paint, z, Color.alpha(xtb.v0(i, getResourceProvider())));
    }

    public final void J(android.graphics.Canvas r22, float r23, android.graphics.Rect r24, android.graphics.Paint r25, boolean r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.psa.J(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint, boolean, int):void");
    }

    public void L() {
        mka.f();
    }

    public final void N() {
        boolean[] zArr = this.m0;
        int i = 0;
        zArr[0] = true;
        zArr[1] = true;
        while (true) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                ((View) arrayList.get(i)).invalidate();
                i++;
            } else {
                return;
            }
        }
    }

    public boolean O() {
        return this instanceof pu1;
    }

    public boolean P() {
        return !(this instanceof ng1);
    }

    public boolean Q() {
        return !(this instanceof ng1);
    }

    public int R() {
        int i;
        View rootView = getRootView();
        Rect rect = this.a;
        getWindowVisibleDisplayFrame(rect);
        if (rect.bottom == 0 && rect.top == 0) {
            return 0;
        }
        int height = rootView.getHeight();
        if (rect.top != 0) {
            i = ol.m;
        } else {
            i = 0;
        }
        int max = Math.max(0, ((height - i) - ol.p1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void S() {
        boolean z;
        if (this.w != null) {
            this.E = e2d.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = R();
        Point point = ol.q;
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        post(new r88((byte) 15, this, z));
    }

    public final void W(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.M == null) {
            jsa jsaVar = new jsa(this, getContext(), (byte) 0);
            this.M = jsaVar;
            addView(jsaVar, 0, tye.c(-1.0f, -1));
            lsa lsaVar = new lsa(this, getContext());
            this.N = lsaVar;
            addView(lsaVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.O = this.N.a;
            F();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof nl7) {
            ((nl7) drawable2).r(null);
            ((nl7) this.b).q(null);
        }
        if (drawable instanceof nl7) {
            nl7 nl7Var = (nl7) drawable;
            nl7Var.s(this.M);
            nl7Var.r(this.h0);
            nl7Var.q(this.O);
        }
        if (this.P) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof u92) {
                ((u92) drawable3).g(this.M);
            }
        }
        this.b = drawable;
        if (this.P && (drawable instanceof u92)) {
            ((u92) drawable).f(this.M);
        }
        if (this.P) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof nl7) {
                ((nl7) drawable4).m();
            }
        }
        if (this.P) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof nl7) {
                ((nl7) drawable5).l();
            }
        }
        U(this.b);
        G();
        this.M.invalidate();
        F();
    }

    public void X() {
        if (E()) {
            N();
        }
    }

    public boolean Y() {
        return !(this instanceof faa);
    }

    public void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.pg));
        hashSet.add(Integer.valueOf(xtb.og));
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        boolean[] zArr = this.l0;
        zArr[0] = false;
        zArr[1] = false;
        super.dispatchDraw(canvas);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        int i;
        if (this.b instanceof u92) {
            i = this.F;
        } else {
            i = 0;
        }
        return getMeasuredHeight() - i;
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof nl7) {
            return this.F;
        }
        if (drawable instanceof u92) {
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
        return xtb.s0();
    }

    public boolean getNewDrawableMotion() {
        return xtb.h0;
    }

    public stb getResourceProvider() {
        return null;
    }

    public int getScrollOffset() {
        return 0;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
        Drawable drawable = this.b;
        if (drawable instanceof nl7) {
            ((nl7) drawable).r(this.h0);
            F();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof u92) {
            ((u92) drawable2).f(this.M);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof nl7) {
            ((nl7) drawable3).l();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof u92) {
            ((u92) drawable4).f(this.M);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof nl7) {
            ((nl7) drawable5).l();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        this.P = false;
        Drawable drawable = this.b;
        if (drawable instanceof nl7) {
            ((nl7) drawable).r(null);
        }
        this.U.setShader(null);
        this.V.setShader(null);
        this.W.setShader(null);
        this.a0.setShader(null);
        while (true) {
            ArrayList arrayList = this.Q;
            if (i < arrayList.size()) {
                if (arrayList.get(i) == null) {
                    i++;
                } else {
                    ((ksa) arrayList.get(i)).getClass();
                    throw null;
                }
            } else {
                arrayList.clear();
                Drawable drawable2 = this.b;
                if (drawable2 instanceof u92) {
                    ((u92) drawable2).g(this.M);
                }
                Drawable drawable3 = this.d;
                if (drawable3 instanceof u92) {
                    ((u92) drawable3).g(this.M);
                }
                Drawable drawable4 = this.b;
                if (drawable4 instanceof nl7) {
                    ((nl7) drawable4).m();
                }
                Drawable drawable5 = this.d;
                if (drawable5 instanceof nl7) {
                    ((nl7) drawable5).m();
                    return;
                }
                return;
            }
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        S();
    }

    public void setBackgroundTranslation(int i) {
        if (i != this.F) {
            this.F = i;
            jsa jsaVar = this.M;
            if (jsaVar != null) {
                jsaVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            jsa jsaVar = this.M;
            if (jsaVar != null) {
                jsaVar.invalidate();
            }
        }
    }

    public void setDelegate(osa osaVar) {
        this.n = osaVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.J != i) {
            this.J = i;
            jsa jsaVar = this.M;
            if (jsaVar != null) {
                jsaVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.K != z) {
            this.K = z;
            jsa jsaVar = this.M;
            if (jsaVar != null) {
                jsaVar.invalidate();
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

    public void T() {
    }

    public void U(Drawable drawable) {
    }

    public void updateColors() {
    }

    public void K(Canvas canvas, ArrayList arrayList) {
    }
}
