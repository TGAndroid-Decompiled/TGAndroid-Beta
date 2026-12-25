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
public class j5b extends FrameLayout implements w6c {
    public static final int W = 0;
    public float H;
    public int I;
    public boolean J;
    public final dx5 K;
    public kb L;
    public int M;
    public boolean N;
    public i6b O;
    public g5b P;
    public h5b Q;
    public g5b R;
    public boolean S;
    public float T;
    public final ou7 U;
    public final kia V;
    public final Rect a;
    public Drawable b;
    public boolean c;
    public Drawable d;
    public boolean e;
    public int f;
    public int h;
    public i5b n;
    public final ArrayList r;
    public boolean s;
    public hid w;
    public float x;
    public float y;

    public j5b(Context context, dx5 dx5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.H = 1.0f;
        this.J = true;
        this.T = 1.0f;
        this.U = new Object();
        this.V = new kia(this, (byte) 27);
        setWillNotDraw(false);
        this.K = dx5Var;
        this.L = null;
    }

    public static void N(View view, int i, int i2) {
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
        if (this.P != null) {
            Drawable drawable = this.b;
            if ((drawable instanceof pu7) && ((pu7) drawable).l() && this.w == null && this.d == null && this.O == null) {
                i = 2;
            } else {
                i = 0;
            }
            if (this.P.getLayerType() != i) {
                this.P.setLayerType(i, null);
            }
        }
    }

    public final void F() {
        if (!this.e && !this.c) {
            hid hidVar = this.w;
            if (hidVar != null) {
                hidVar.b(false);
                this.w = null;
                this.H = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        } else {
            if (this.w == null) {
                hid hidVar2 = new hid(getContext());
                this.w = hidVar2;
                hidVar2.n = new cka(this, (byte) 7);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    hid hidVar3 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    hidVar3.getClass();
                    this.H = hid.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.J) {
                this.w.b(true);
            }
        }
        cn.g3(this.V);
    }

    public final void G(Canvas canvas) {
        if (this.P != null && d7c.E1 && ml6.e(32)) {
            if (this.O == null) {
                i6b i6bVar = new i6b(1);
                this.O = i6bVar;
                i6bVar.g = -1;
                i6bVar.c();
            }
            this.O.b(canvas, this.P);
        }
    }

    public boolean H() {
        return !(this instanceof pi1);
    }

    public boolean I() {
        return !(this instanceof pi1);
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
            i = cn.m;
        } else {
            i = 0;
        }
        int max = Math.max(0, ((height - i) - cn.s1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void K() {
        boolean z;
        if (this.w != null) {
            this.H = hid.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = J();
        Point point = cn.q;
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        post(new mj8((byte) 11, this, z));
    }

    public final void O(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.P == null) {
            g5b g5bVar = new g5b(this, getContext(), (byte) 0);
            this.P = g5bVar;
            addView(g5bVar, 0, eff.c(-1.0f, -1));
            h5b h5bVar = new h5b(this, getContext());
            this.Q = h5bVar;
            addView(h5bVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.R = this.Q.a;
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof pu7) {
            ((pu7) drawable2).s(null);
            ((pu7) this.b).r(null);
        }
        if (drawable instanceof pu7) {
            pu7 pu7Var = (pu7) drawable;
            pu7Var.t(this.P);
            pu7Var.s(this.V);
            pu7Var.r(this.R);
        }
        if (this.S) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof dc2) {
                ((dc2) drawable3).g(this.P);
            }
        }
        this.b = drawable;
        if (this.S && (drawable instanceof dc2)) {
            ((dc2) drawable).f(this.P);
        }
        if (this.S) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof pu7) {
                ((pu7) drawable4).n();
            }
        }
        if (this.S) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof pu7) {
                ((pu7) drawable5).m();
            }
        }
        M(this.b);
        F();
        this.P.invalidate();
        E();
    }

    public boolean P() {
        return !(this instanceof hma);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        int i;
        if (this.b instanceof dc2) {
            i = this.I;
        } else {
            i = 0;
        }
        return getMeasuredHeight() - i;
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof pu7) {
            return this.I;
        }
        if (drawable instanceof dc2) {
            return this.I;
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
        while (i < getChildCount() && (childAt = getChildAt(i)) != null && (childAt == this.P || childAt == this.Q)) {
            i++;
        }
        return i;
    }

    public int getKeyboardHeight() {
        return this.f;
    }

    public Drawable getNewDrawable() {
        return d7c.r0();
    }

    public boolean getNewDrawableMotion() {
        return d7c.f0;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        Drawable drawable = this.b;
        if (drawable instanceof pu7) {
            ((pu7) drawable).s(this.V);
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof dc2) {
            ((dc2) drawable2).f(this.P);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof pu7) {
            ((pu7) drawable3).m();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof dc2) {
            ((dc2) drawable4).f(this.P);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof pu7) {
            ((pu7) drawable5).m();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.S = false;
        Drawable drawable = this.b;
        if (drawable instanceof pu7) {
            ((pu7) drawable).s(null);
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof dc2) {
            ((dc2) drawable2).g(this.P);
        }
        Drawable drawable3 = this.d;
        if (drawable3 instanceof dc2) {
            ((dc2) drawable3).g(this.P);
        }
        Drawable drawable4 = this.b;
        if (drawable4 instanceof pu7) {
            ((pu7) drawable4).n();
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof pu7) {
            ((pu7) drawable5).n();
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        K();
    }

    public void setBackgroundTranslation(int i) {
        if (i != this.I) {
            this.I = i;
            g5b g5bVar = this.P;
            if (g5bVar != null) {
                g5bVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            g5b g5bVar = this.P;
            if (g5bVar != null) {
                g5bVar.invalidate();
            }
        }
    }

    public void setDelegate(i5b i5bVar) {
        this.n = i5bVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.M != i) {
            this.M = i;
            g5b g5bVar = this.P;
            if (g5bVar != null) {
                g5bVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.N != z) {
            this.N = z;
            g5b g5bVar = this.P;
            if (g5bVar != null) {
                g5bVar.invalidate();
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

    @Override
    public void updateColors() {
    }

    public void M(Drawable drawable) {
    }

    @Override
    public void addColorKeys(HashSet hashSet) {
    }
}
