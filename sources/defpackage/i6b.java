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
public class i6b extends FrameLayout implements e8c {
    public static final int W = 0;
    public float H;
    public int I;
    public boolean J;
    public final hx5 K;
    public kb L;
    public int M;
    public boolean N;
    public h7b O;
    public f6b P;
    public g6b Q;
    public f6b R;
    public boolean S;
    public float T;
    public final cv7 U;
    public final fka V;
    public final Rect a;
    public Drawable b;
    public boolean c;
    public Drawable d;
    public boolean e;
    public int f;
    public int h;
    public h6b n;
    public final ArrayList r;
    public boolean s;
    public qjd w;
    public float x;
    public float y;

    public i6b(Context context, hx5 hx5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.H = 1.0f;
        this.J = true;
        this.T = 1.0f;
        this.U = new Object();
        this.V = new fka(this, (byte) 25);
        setWillNotDraw(false);
        this.K = hx5Var;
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
            if ((drawable instanceof dv7) && ((dv7) drawable).l() && this.w == null && this.d == null && this.O == null) {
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
            qjd qjdVar = this.w;
            if (qjdVar != null) {
                qjdVar.b(false);
                this.w = null;
                this.H = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        } else {
            if (this.w == null) {
                qjd qjdVar2 = new qjd(getContext());
                this.w = qjdVar2;
                qjdVar2.n = new wka(this, (byte) 8);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    qjd qjdVar3 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    qjdVar3.getClass();
                    this.H = qjd.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.J) {
                this.w.b(true);
            }
        }
        cn.g3(this.V);
    }

    public final void G(Canvas canvas) {
        if (this.P != null && l8c.E1 && ol6.e(32)) {
            if (this.O == null) {
                h7b h7bVar = new h7b(1);
                this.O = h7bVar;
                h7bVar.g = -1;
                h7bVar.c();
            }
            this.O.b(canvas, this.P);
        }
    }

    public boolean H() {
        return !(this instanceof ri1);
    }

    public boolean I() {
        return !(this instanceof ri1);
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
            this.H = qjd.a(getMeasuredWidth(), getMeasuredHeight());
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
        post(new ad8((byte) 12, this, z));
    }

    public final void O(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.P == null) {
            f6b f6bVar = new f6b(this, getContext(), (byte) 0);
            this.P = f6bVar;
            addView(f6bVar, 0, mgf.c(-1.0f, -1));
            g6b g6bVar = new g6b(this, getContext());
            this.Q = g6bVar;
            addView(g6bVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.R = this.Q.a;
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof dv7) {
            ((dv7) drawable2).s(null);
            ((dv7) this.b).r(null);
        }
        if (drawable instanceof dv7) {
            dv7 dv7Var = (dv7) drawable;
            dv7Var.t(this.P);
            dv7Var.s(this.V);
            dv7Var.r(this.R);
        }
        if (this.S) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof fc2) {
                ((fc2) drawable3).g(this.P);
            }
        }
        this.b = drawable;
        if (this.S && (drawable instanceof fc2)) {
            ((fc2) drawable).f(this.P);
        }
        if (this.S) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof dv7) {
                ((dv7) drawable4).n();
            }
        }
        if (this.S) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof dv7) {
                ((dv7) drawable5).m();
            }
        }
        M(this.b);
        F();
        this.P.invalidate();
        E();
    }

    public boolean P() {
        return !(this instanceof hna);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        int i;
        if (this.b instanceof fc2) {
            i = this.I;
        } else {
            i = 0;
        }
        return getMeasuredHeight() - i;
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof dv7) {
            return this.I;
        }
        if (drawable instanceof fc2) {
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
        return l8c.r0();
    }

    public boolean getNewDrawableMotion() {
        return l8c.f0;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        Drawable drawable = this.b;
        if (drawable instanceof dv7) {
            ((dv7) drawable).s(this.V);
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof fc2) {
            ((fc2) drawable2).f(this.P);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof dv7) {
            ((dv7) drawable3).m();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof fc2) {
            ((fc2) drawable4).f(this.P);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof dv7) {
            ((dv7) drawable5).m();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.S = false;
        Drawable drawable = this.b;
        if (drawable instanceof dv7) {
            ((dv7) drawable).s(null);
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof fc2) {
            ((fc2) drawable2).g(this.P);
        }
        Drawable drawable3 = this.d;
        if (drawable3 instanceof fc2) {
            ((fc2) drawable3).g(this.P);
        }
        Drawable drawable4 = this.b;
        if (drawable4 instanceof dv7) {
            ((dv7) drawable4).n();
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof dv7) {
            ((dv7) drawable5).n();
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
            f6b f6bVar = this.P;
            if (f6bVar != null) {
                f6bVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            f6b f6bVar = this.P;
            if (f6bVar != null) {
                f6bVar.invalidate();
            }
        }
    }

    public void setDelegate(h6b h6bVar) {
        this.n = h6bVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.M != i) {
            this.M = i;
            f6b f6bVar = this.P;
            if (f6bVar != null) {
                f6bVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.N != z) {
            this.N = z;
            f6b f6bVar = this.P;
            if (f6bVar != null) {
                f6bVar.invalidate();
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

    public void updateColors() {
    }

    public void M(Drawable drawable) {
    }

    @Override
    public void addColorKeys(HashSet hashSet) {
    }
}
