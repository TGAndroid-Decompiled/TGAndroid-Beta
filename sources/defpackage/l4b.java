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
public class l4b extends FrameLayout implements c6c {
    public static final int W = 0;
    public float H;
    public int I;
    public boolean J;
    public final aw5 K;
    public kb L;
    public int M;
    public boolean N;
    public l5b O;
    public i4b P;
    public j4b Q;
    public i4b R;
    public boolean S;
    public float T;
    public final qt7 U;
    public final cla V;
    public final Rect a;
    public Drawable b;
    public boolean c;
    public Drawable d;
    public boolean e;
    public int f;
    public int h;
    public k4b n;
    public final ArrayList r;
    public boolean s;
    public bhd w;
    public float x;
    public float y;

    public l4b(Context context, aw5 aw5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.H = 1.0f;
        this.J = true;
        this.T = 1.0f;
        this.U = new Object();
        this.V = new cla(this, (byte) 22);
        setWillNotDraw(false);
        this.K = aw5Var;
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
            if ((drawable instanceof rt7) && ((rt7) drawable).l() && this.w == null && this.d == null && this.O == null) {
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
            bhd bhdVar = this.w;
            if (bhdVar != null) {
                bhdVar.b(false);
                this.w = null;
                this.H = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        } else {
            if (this.w == null) {
                bhd bhdVar2 = new bhd(getContext());
                this.w = bhdVar2;
                bhdVar2.n = new uva(this, (byte) 4);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    bhd bhdVar3 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    bhdVar3.getClass();
                    this.H = bhd.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.J) {
                this.w.b(true);
            }
        }
        cm.f3(this.V);
    }

    public final void G(Canvas canvas) {
        if (this.P != null && j6c.E1 && fk6.e(32)) {
            if (this.O == null) {
                l5b l5bVar = new l5b(1);
                this.O = l5bVar;
                l5bVar.g = -1;
                l5bVar.c();
            }
            this.O.b(canvas, this.P);
        }
    }

    public boolean H() {
        return !(this instanceof th1);
    }

    public boolean I() {
        return !(this instanceof th1);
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
            i = cm.m;
        } else {
            i = 0;
        }
        int max = Math.max(0, ((height - i) - cm.r1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void K() {
        boolean z;
        if (this.w != null) {
            this.H = bhd.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = J();
        Point point = cm.q;
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        post(new lb8((byte) 12, this, z));
    }

    public final void O(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.P == null) {
            i4b i4bVar = new i4b(this, getContext(), (byte) 0);
            this.P = i4bVar;
            addView(i4bVar, 0, zdf.c(-1.0f, -1));
            j4b j4bVar = new j4b(this, getContext());
            this.Q = j4bVar;
            addView(j4bVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.R = this.Q.a;
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof rt7) {
            ((rt7) drawable2).s(null);
            ((rt7) this.b).r(null);
        }
        if (drawable instanceof rt7) {
            rt7 rt7Var = (rt7) drawable;
            rt7Var.t(this.P);
            rt7Var.s(this.V);
            rt7Var.r(this.R);
        }
        if (this.S) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof eb2) {
                ((eb2) drawable3).g(this.P);
            }
        }
        this.b = drawable;
        if (this.S && (drawable instanceof eb2)) {
            ((eb2) drawable).f(this.P);
        }
        if (this.S) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof rt7) {
                ((rt7) drawable4).n();
            }
        }
        if (this.S) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof rt7) {
                ((rt7) drawable5).m();
            }
        }
        M(this.b);
        F();
        this.P.invalidate();
        E();
    }

    public boolean P() {
        return !(this instanceof qla);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        int i;
        if (this.b instanceof eb2) {
            i = this.I;
        } else {
            i = 0;
        }
        return getMeasuredHeight() - i;
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof rt7) {
            return this.I;
        }
        if (drawable instanceof eb2) {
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
        return j6c.q0();
    }

    public boolean getNewDrawableMotion() {
        return j6c.f0;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        Drawable drawable = this.b;
        if (drawable instanceof rt7) {
            ((rt7) drawable).s(this.V);
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof eb2) {
            ((eb2) drawable2).f(this.P);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof rt7) {
            ((rt7) drawable3).m();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof eb2) {
            ((eb2) drawable4).f(this.P);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof rt7) {
            ((rt7) drawable5).m();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.S = false;
        Drawable drawable = this.b;
        if (drawable instanceof rt7) {
            ((rt7) drawable).s(null);
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof eb2) {
            ((eb2) drawable2).g(this.P);
        }
        Drawable drawable3 = this.d;
        if (drawable3 instanceof eb2) {
            ((eb2) drawable3).g(this.P);
        }
        Drawable drawable4 = this.b;
        if (drawable4 instanceof rt7) {
            ((rt7) drawable4).n();
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof rt7) {
            ((rt7) drawable5).n();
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
            i4b i4bVar = this.P;
            if (i4bVar != null) {
                i4bVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            i4b i4bVar = this.P;
            if (i4bVar != null) {
                i4bVar.invalidate();
            }
        }
    }

    public void setDelegate(k4b k4bVar) {
        this.n = k4bVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.M != i) {
            this.M = i;
            i4b i4bVar = this.P;
            if (i4bVar != null) {
                i4bVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.N != z) {
            this.N = z;
            i4b i4bVar = this.P;
            if (i4bVar != null) {
                i4bVar.invalidate();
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

    public void addColorKeys(HashSet hashSet) {
    }
}
