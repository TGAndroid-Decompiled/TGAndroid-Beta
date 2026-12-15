package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public class nwa extends FrameLayout implements xxb {
    public static final int T = 0;
    public float E;
    public int F;
    public boolean G;
    public final gr5 H;
    public kb I;
    public int J;
    public boolean K;
    public nxa L;
    public kwa M;
    public lwa N;
    public kwa O;
    public boolean P;
    public float Q;
    public final xn7 R;
    public final afa S;
    public final Rect a;
    public Drawable b;
    public boolean c;
    public Drawable d;
    public boolean e;
    public int f;
    public int h;
    public mwa n;
    public final ArrayList r;
    public boolean s;
    public r6d w;
    public float x;
    public float y;

    public nwa(Context context, gr5 gr5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.E = 1.0f;
        this.G = true;
        this.Q = 1.0f;
        this.R = new Object();
        this.S = new afa(this, (byte) 16);
        setWillNotDraw(false);
        this.H = gr5Var;
        this.I = null;
    }

    public static void O(View view, int i, int i2) {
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

    public final void E() {
        int i;
        if (this.M != null) {
            Drawable drawable = this.b;
            if ((drawable instanceof yn7) && ((yn7) drawable).l() && this.w == null && this.d == null && this.L == null) {
                i = 2;
            } else {
                i = 0;
            }
            if (this.M.getLayerType() != i) {
                this.M.setLayerType(i, null);
            }
        }
    }

    public final void F() {
        if (!this.e && !this.c) {
            r6d r6dVar = this.w;
            if (r6dVar != null) {
                r6dVar.b(false);
                this.w = null;
                this.E = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        } else {
            if (this.w == null) {
                r6d r6dVar2 = new r6d(getContext());
                this.w = r6dVar2;
                r6dVar2.n = new npa(this, (byte) 2);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    r6d r6dVar3 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    r6dVar3.getClass();
                    this.E = r6d.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.G) {
                this.w.b(true);
            }
        }
        bm.f3(this.S);
    }

    public final void G(Canvas canvas) {
        if (this.M != null && eyb.E1 && ze6.e(32)) {
            if (this.L == null) {
                nxa nxaVar = new nxa(1);
                this.L = nxaVar;
                nxaVar.g = -1;
                nxaVar.c();
            }
            this.L.b(canvas, this.M);
        }
    }

    public boolean H() {
        return !(this instanceof zg1);
    }

    public boolean I() {
        return !(this instanceof zg1);
    }

    public int J() {
        int i;
        View rootView = getRootView();
        Rect rect = this.a;
        getWindowVisibleDisplayFrame(rect);
        if (rect.bottom == 0 && rect.top == 0) {
            return 0;
        }
        int height = rootView.getHeight();
        if (rect.top != 0) {
            i = bm.m;
        } else {
            i = 0;
        }
        int max = Math.max(0, ((height - i) - bm.r1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void K() {
        boolean z;
        if (this.w != null) {
            this.E = r6d.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = J();
        Point point = bm.q;
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        post(new ic8((byte) 12, this, z));
    }

    public final void P(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.M == null) {
            kwa kwaVar = new kwa(this, getContext(), (byte) 0);
            this.M = kwaVar;
            addView(kwaVar, 0, j3f.c(-1.0f, -1));
            lwa lwaVar = new lwa(this, getContext());
            this.N = lwaVar;
            addView(lwaVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.O = this.N.a;
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof yn7) {
            ((yn7) drawable2).s(null);
            ((yn7) this.b).r(null);
        }
        if (drawable instanceof yn7) {
            yn7 yn7Var = (yn7) drawable;
            yn7Var.t(this.M);
            yn7Var.s(this.S);
            yn7Var.r(this.O);
        }
        if (this.P) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof ba2) {
                ((ba2) drawable3).g(this.M);
            }
        }
        this.b = drawable;
        if (this.P && (drawable instanceof ba2)) {
            ((ba2) drawable).f(this.M);
        }
        if (this.P) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof yn7) {
                ((yn7) drawable4).n();
            }
        }
        if (this.P) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof yn7) {
                ((yn7) drawable5).m();
            }
        }
        N(this.b);
        F();
        this.M.invalidate();
        E();
    }

    public boolean Q() {
        return !(this instanceof tda);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        int i;
        if (this.b instanceof ba2) {
            i = this.F;
        } else {
            i = 0;
        }
        return getMeasuredHeight() - i;
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof yn7) {
            return this.F;
        }
        if (drawable instanceof ba2) {
            return this.F;
        }
        return 0;
    }

    public int getBottomPadding() {
        return 0;
    }

    public int getHeightWithKeyboard() {
        return getMeasuredHeight() + this.f;
    }

    public int getKeyboardHeight() {
        return this.f;
    }

    public Drawable getNewDrawable() {
        return eyb.q0();
    }

    public boolean getNewDrawableMotion() {
        return eyb.f0;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
        Drawable drawable = this.b;
        if (drawable instanceof yn7) {
            ((yn7) drawable).s(this.S);
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof ba2) {
            ((ba2) drawable2).f(this.M);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof yn7) {
            ((yn7) drawable3).m();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof ba2) {
            ((ba2) drawable4).f(this.M);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof yn7) {
            ((yn7) drawable5).m();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.P = false;
        Drawable drawable = this.b;
        if (drawable instanceof yn7) {
            ((yn7) drawable).s(null);
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof ba2) {
            ((ba2) drawable2).g(this.M);
        }
        Drawable drawable3 = this.d;
        if (drawable3 instanceof ba2) {
            ((ba2) drawable3).g(this.M);
        }
        Drawable drawable4 = this.b;
        if (drawable4 instanceof yn7) {
            ((yn7) drawable4).n();
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof yn7) {
            ((yn7) drawable5).n();
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        K();
    }

    public void setBackgroundTranslation(int i) {
        if (i != this.F) {
            this.F = i;
            kwa kwaVar = this.M;
            if (kwaVar != null) {
                kwaVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            kwa kwaVar = this.M;
            if (kwaVar != null) {
                kwaVar.invalidate();
            }
        }
    }

    public void setDelegate(mwa mwaVar) {
        this.n = mwaVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.J != i) {
            this.J = i;
            kwa kwaVar = this.M;
            if (kwaVar != null) {
                kwaVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.K != z) {
            this.K = z;
            kwa kwaVar = this.M;
            if (kwaVar != null) {
                kwaVar.invalidate();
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

    public void L() {
    }

    public void N(Drawable drawable) {
    }

    public void addColorKeys(HashSet hashSet) {
    }

    public void updateColors() {
    }
}
