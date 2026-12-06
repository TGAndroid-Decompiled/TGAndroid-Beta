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
public class kua extends FrameLayout implements kvb {
    public float E;
    public int F;
    public boolean G;
    public final fp5 H;
    public jb I;
    public int J;
    public boolean K;
    public kva L;
    public hua M;
    public iua N;
    public hua O;
    public boolean P;
    public float Q;
    public final dm7 R;
    public final kna S;
    public final Rect a;
    public Drawable b;
    public boolean c;
    public Drawable d;
    public boolean e;
    public int f;
    public int h;
    public jua n;
    public final ArrayList r;
    public boolean s;
    public b4d w;
    public float x;
    public float y;

    public kua(Context context, fp5 fp5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.E = 1.0f;
        this.G = true;
        this.Q = 1.0f;
        this.R = new Object();
        this.S = new kna(this, (byte) 9);
        setWillNotDraw(false);
        this.H = fp5Var;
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
            if ((drawable instanceof em7) && ((em7) drawable).k() && this.w == null && this.d == null && this.L == null) {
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
            b4d b4dVar = this.w;
            if (b4dVar != null) {
                b4dVar.b(false);
                this.w = null;
                this.E = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        } else {
            if (this.w == null) {
                b4d b4dVar2 = new b4d(getContext());
                this.w = b4dVar2;
                b4dVar2.n = new rqa(this, (byte) 1);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    b4d b4dVar3 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    b4dVar3.getClass();
                    this.E = b4d.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.G) {
                this.w.b(true);
            }
        }
        ul.e3(this.S);
    }

    public final void G(Canvas canvas) {
        if (this.M != null && svb.G1 && wc6.e(32)) {
            if (this.L == null) {
                kva kvaVar = new kva(1);
                this.L = kvaVar;
                kvaVar.g = -1;
                kvaVar.c();
            }
            this.L.b(canvas, this.M);
        }
    }

    public boolean H() {
        return !(this instanceof tg1);
    }

    public boolean I() {
        return !(this instanceof tg1);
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
            i = ul.m;
        } else {
            i = 0;
        }
        int max = Math.max(0, ((height - i) - ul.q1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void K() {
        boolean z;
        if (this.w != null) {
            this.E = b4d.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = J();
        Point point = ul.q;
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        post(new ga8((byte) 12, this, z));
    }

    public final void P(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.M == null) {
            hua huaVar = new hua(this, getContext(), (byte) 0);
            this.M = huaVar;
            addView(huaVar, 0, n0f.c(-1.0f, -1));
            iua iuaVar = new iua(this, getContext());
            this.N = iuaVar;
            addView(iuaVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.O = this.N.a;
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof em7) {
            ((em7) drawable2).r(null);
            ((em7) this.b).q(null);
        }
        if (drawable instanceof em7) {
            em7 em7Var = (em7) drawable;
            em7Var.s(this.M);
            em7Var.r(this.S);
            em7Var.q(this.O);
        }
        if (this.P) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof z92) {
                ((z92) drawable3).g(this.M);
            }
        }
        this.b = drawable;
        if (this.P && (drawable instanceof z92)) {
            ((z92) drawable).f(this.M);
        }
        if (this.P) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof em7) {
                ((em7) drawable4).m();
            }
        }
        if (this.P) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof em7) {
                ((em7) drawable5).l();
            }
        }
        N(this.b);
        F();
        this.M.invalidate();
        E();
    }

    public boolean Q() {
        return !(this instanceof yba);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        int i;
        if (this.b instanceof z92) {
            i = this.F;
        } else {
            i = 0;
        }
        return getMeasuredHeight() - i;
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof em7) {
            return this.F;
        }
        if (drawable instanceof z92) {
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
        return svb.s0();
    }

    public boolean getNewDrawableMotion() {
        return svb.h0;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
        Drawable drawable = this.b;
        if (drawable instanceof em7) {
            ((em7) drawable).r(this.S);
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof z92) {
            ((z92) drawable2).f(this.M);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof em7) {
            ((em7) drawable3).l();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof z92) {
            ((z92) drawable4).f(this.M);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof em7) {
            ((em7) drawable5).l();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.P = false;
        Drawable drawable = this.b;
        if (drawable instanceof em7) {
            ((em7) drawable).r(null);
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof z92) {
            ((z92) drawable2).g(this.M);
        }
        Drawable drawable3 = this.d;
        if (drawable3 instanceof z92) {
            ((z92) drawable3).g(this.M);
        }
        Drawable drawable4 = this.b;
        if (drawable4 instanceof em7) {
            ((em7) drawable4).m();
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof em7) {
            ((em7) drawable5).m();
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
            hua huaVar = this.M;
            if (huaVar != null) {
                huaVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            hua huaVar = this.M;
            if (huaVar != null) {
                huaVar.invalidate();
            }
        }
    }

    public void setDelegate(jua juaVar) {
        this.n = juaVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.J != i) {
            this.J = i;
            hua huaVar = this.M;
            if (huaVar != null) {
                huaVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.K != z) {
            this.K = z;
            hua huaVar = this.M;
            if (huaVar != null) {
                huaVar.invalidate();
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
