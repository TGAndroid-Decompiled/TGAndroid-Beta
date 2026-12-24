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
public class oya extends FrameLayout implements h0c {
    public static final int T = 0;
    public float E;
    public int F;
    public boolean G;
    public final tr5 H;
    public kb I;
    public int J;
    public boolean K;
    public nza L;
    public lya M;
    public mya N;
    public lya O;
    public boolean P;
    public float Q;
    public final bp7 R;
    public final jha S;
    public final Rect a;
    public Drawable b;
    public boolean c;
    public Drawable d;
    public boolean e;
    public int f;
    public int h;
    public nya n;
    public final ArrayList r;
    public boolean s;
    public aad w;
    public float x;
    public float y;

    public oya(Context context, tr5 tr5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.E = 1.0f;
        this.G = true;
        this.Q = 1.0f;
        this.R = new Object();
        this.S = new jha(this, (byte) 14);
        setWillNotDraw(false);
        this.H = tr5Var;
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
            if ((drawable instanceof cp7) && ((cp7) drawable).l() && this.w == null && this.d == null && this.L == null) {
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
            aad aadVar = this.w;
            if (aadVar != null) {
                aadVar.b(false);
                this.w = null;
                this.E = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        } else {
            if (this.w == null) {
                aad aadVar2 = new aad(getContext());
                this.w = aadVar2;
                aadVar2.n = new eea(this, (byte) 6);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    aad aadVar3 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    aadVar3.getClass();
                    this.E = aad.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.G) {
                this.w.b(true);
            }
        }
        bm.g3(this.S);
    }

    public final void G(Canvas canvas) {
        if (this.M != null && p0c.E1 && nf6.e(32)) {
            if (this.L == null) {
                nza nzaVar = new nza(1);
                this.L = nzaVar;
                nzaVar.g = -1;
                nzaVar.c();
            }
            this.L.b(canvas, this.M);
        }
    }

    public boolean H() {
        return !(this instanceof wg1);
    }

    public boolean I() {
        return !(this instanceof wg1);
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
        int max = Math.max(0, ((height - i) - bm.s1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void K() {
        boolean z;
        if (this.w != null) {
            this.E = aad.a(getMeasuredWidth(), getMeasuredHeight());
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
        post(new n68((byte) 13, this, z));
    }

    public final void P(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.M == null) {
            lya lyaVar = new lya(this, getContext(), (byte) 0);
            this.M = lyaVar;
            addView(lyaVar, 0, n6f.c(-1.0f, -1));
            mya myaVar = new mya(this, getContext());
            this.N = myaVar;
            addView(myaVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.O = this.N.a;
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof cp7) {
            ((cp7) drawable2).s(null);
            ((cp7) this.b).r(null);
        }
        if (drawable instanceof cp7) {
            cp7 cp7Var = (cp7) drawable;
            cp7Var.t(this.M);
            cp7Var.s(this.S);
            cp7Var.r(this.O);
        }
        if (this.P) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof aa2) {
                ((aa2) drawable3).g(this.M);
            }
        }
        this.b = drawable;
        if (this.P && (drawable instanceof aa2)) {
            ((aa2) drawable).f(this.M);
        }
        if (this.P) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof cp7) {
                ((cp7) drawable4).n();
            }
        }
        if (this.P) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof cp7) {
                ((cp7) drawable5).m();
            }
        }
        N(this.b);
        F();
        this.M.invalidate();
        E();
    }

    public boolean Q() {
        return !(this instanceof rfa);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        int i;
        if (this.b instanceof aa2) {
            i = this.F;
        } else {
            i = 0;
        }
        return getMeasuredHeight() - i;
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof cp7) {
            return this.F;
        }
        if (drawable instanceof aa2) {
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

    public int getIndexAboveBackground() {
        View childAt;
        int i = 0;
        while (i < getChildCount() && (childAt = getChildAt(i)) != null && (childAt == this.M || childAt == this.N)) {
            i++;
        }
        return i;
    }

    public int getKeyboardHeight() {
        return this.f;
    }

    public Drawable getNewDrawable() {
        return p0c.r0();
    }

    public boolean getNewDrawableMotion() {
        return p0c.f0;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
        Drawable drawable = this.b;
        if (drawable instanceof cp7) {
            ((cp7) drawable).s(this.S);
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof aa2) {
            ((aa2) drawable2).f(this.M);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof cp7) {
            ((cp7) drawable3).m();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof aa2) {
            ((aa2) drawable4).f(this.M);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof cp7) {
            ((cp7) drawable5).m();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.P = false;
        Drawable drawable = this.b;
        if (drawable instanceof cp7) {
            ((cp7) drawable).s(null);
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof aa2) {
            ((aa2) drawable2).g(this.M);
        }
        Drawable drawable3 = this.d;
        if (drawable3 instanceof aa2) {
            ((aa2) drawable3).g(this.M);
        }
        Drawable drawable4 = this.b;
        if (drawable4 instanceof cp7) {
            ((cp7) drawable4).n();
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof cp7) {
            ((cp7) drawable5).n();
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
            lya lyaVar = this.M;
            if (lyaVar != null) {
                lyaVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            lya lyaVar = this.M;
            if (lyaVar != null) {
                lyaVar.invalidate();
            }
        }
    }

    public void setDelegate(nya nyaVar) {
        this.n = nyaVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.J != i) {
            this.J = i;
            lya lyaVar = this.M;
            if (lyaVar != null) {
                lyaVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.K != z) {
            this.K = z;
            lya lyaVar = this.M;
            if (lyaVar != null) {
                lyaVar.invalidate();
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

    public void M() {
    }

    public void updateColors() {
    }

    public void N(Drawable drawable) {
    }

    public void addColorKeys(HashSet hashSet) {
    }
}
