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
public class bua extends FrameLayout implements evb {
    public static boolean p0;
    public float E;
    public int F;
    public boolean G;
    public final zo5 H;
    public hb I;
    public int J;
    public boolean K;
    public cva L;
    public vta M;
    public xta N;
    public vta O;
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
    public final xl7 g0;
    public int h;
    public final uta h0;
    public float i0;
    public float j0;
    public RenderNode[] k0;
    public final boolean[] l0;
    public final boolean[] m0;
    public aua n;
    public final ArrayList n0;
    public final ArrayList o0;
    public final ArrayList r;
    public boolean s;
    public u3d w;
    public float x;
    public float y;

    public bua(Context context, zo5 zo5Var) {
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
        this.h0 = new uta(this, (byte) 0);
        new wqa(this, (byte) 2);
        this.l0 = new boolean[2];
        this.m0 = new boolean[2];
        this.n0 = new ArrayList();
        this.o0 = new ArrayList();
        setWillNotDraw(false);
        this.H = zo5Var;
        this.I = null;
    }

    public static boolean E() {
        if (Build.VERSION.SDK_INT >= 31 && tla.W) {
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
        int o = tla.o();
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
        int o = tla.o();
        if (o != 1) {
            if (o != 2) {
                M = pl.M(15.0f);
            } else {
                return pl.p;
            }
        } else {
            M = pl.M(12.0f);
        }
        return M;
    }

    public final void F() {
        int i;
        if (this.M != null) {
            Drawable drawable = this.b;
            if ((drawable instanceof yl7) && ((yl7) drawable).k() && this.w == null && this.d == null && this.L == null) {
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
            u3d u3dVar = this.w;
            if (u3dVar != null) {
                u3dVar.b(false);
                this.w = null;
                this.E = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        } else {
            if (this.w == null) {
                u3d u3dVar2 = new u3d(getContext());
                this.w = u3dVar2;
                u3dVar2.n = new eqa(this, (byte) 1);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    u3d u3dVar3 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    u3dVar3.getClass();
                    this.E = u3d.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.G) {
                this.w.b(true);
            }
        }
        pl.e3(this.h0);
    }

    public final void H(Canvas canvas) {
        if (this.M != null && lvb.G1 && rc6.e(32)) {
            if (this.L == null) {
                cva cvaVar = new cva(1);
                this.L = cvaVar;
                cvaVar.g = -1;
                cvaVar.c();
            }
            this.L.b(canvas, this.M);
        }
    }

    public void I(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        int i;
        if (E() && tla.o() == 2) {
            i = lvb.og;
        } else {
            i = lvb.pg;
        }
        J(canvas, f, rect, paint, z, Color.alpha(lvb.v0(i, getResourceProvider())));
    }

    public final void J(android.graphics.Canvas r22, float r23, android.graphics.Rect r24, android.graphics.Paint r25, boolean r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bua.J(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint, boolean, int):void");
    }

    public void L() {
        tla.f();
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
            i = pl.m;
        } else {
            i = 0;
        }
        int max = Math.max(0, ((height - i) - pl.q1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void S() {
        boolean z;
        if (this.w != null) {
            this.E = u3d.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = R();
        Point point = pl.q;
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        post(new z98((byte) 12, this, z));
    }

    public final void W(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.M == null) {
            vta vtaVar = new vta(this, getContext(), (byte) 0);
            this.M = vtaVar;
            addView(vtaVar, 0, j0f.c(-1.0f, -1));
            xta xtaVar = new xta(this, getContext());
            this.N = xtaVar;
            addView(xtaVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.O = this.N.a;
            F();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof yl7) {
            ((yl7) drawable2).r(null);
            ((yl7) this.b).q(null);
        }
        if (drawable instanceof yl7) {
            yl7 yl7Var = (yl7) drawable;
            yl7Var.s(this.M);
            yl7Var.r(this.h0);
            yl7Var.q(this.O);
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
            if (drawable4 instanceof yl7) {
                ((yl7) drawable4).m();
            }
        }
        if (this.P) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof yl7) {
                ((yl7) drawable5).l();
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
        return !(this instanceof nba);
    }

    @Override
    public void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.pg));
        hashSet.add(Integer.valueOf(lvb.og));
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
        if (drawable instanceof yl7) {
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
        return lvb.s0();
    }

    public boolean getNewDrawableMotion() {
        return lvb.h0;
    }

    public hvb getResourceProvider() {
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
        if (drawable instanceof yl7) {
            ((yl7) drawable).r(this.h0);
            F();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof u92) {
            ((u92) drawable2).f(this.M);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof yl7) {
            ((yl7) drawable3).l();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof u92) {
            ((u92) drawable4).f(this.M);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof yl7) {
            ((yl7) drawable5).l();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        this.P = false;
        Drawable drawable = this.b;
        if (drawable instanceof yl7) {
            ((yl7) drawable).r(null);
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
                    ((wta) arrayList.get(i)).getClass();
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
                if (drawable4 instanceof yl7) {
                    ((yl7) drawable4).m();
                }
                Drawable drawable5 = this.d;
                if (drawable5 instanceof yl7) {
                    ((yl7) drawable5).m();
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
            vta vtaVar = this.M;
            if (vtaVar != null) {
                vtaVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            vta vtaVar = this.M;
            if (vtaVar != null) {
                vtaVar.invalidate();
            }
        }
    }

    public void setDelegate(aua auaVar) {
        this.n = auaVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.J != i) {
            this.J = i;
            vta vtaVar = this.M;
            if (vtaVar != null) {
                vtaVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.K != z) {
            this.K = z;
            vta vtaVar = this.M;
            if (vtaVar != null) {
                vtaVar.invalidate();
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

    @Override
    public void updateColors() {
    }

    public void K(Canvas canvas, ArrayList arrayList) {
    }
}
