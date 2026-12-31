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
public class cqa extends FrameLayout implements tue {
    public static final int W = 0;
    public float H;
    public int I;
    public boolean J;
    public final fo5 K;
    public kb L;
    public int M;
    public boolean N;
    public bra O;
    public zpa P;
    public aqa Q;
    public zpa R;
    public boolean S;
    public float T;
    public final uk7 U;
    public final d5a V;
    public final Rect a;
    public Drawable b;
    public boolean c;
    public Drawable d;
    public boolean e;
    public int f;
    public int h;
    public bqa n;
    public final ArrayList r;
    public boolean s;
    public w4g w;
    public float x;
    public float y;

    public cqa(Context context, fo5 fo5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.H = 1.0f;
        this.J = true;
        this.T = 1.0f;
        this.U = new Object();
        this.V = new d5a(this, (byte) 27);
        setWillNotDraw(false);
        this.K = fo5Var;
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
            if ((drawable instanceof vk7) && ((vk7) drawable).l() && this.w == null && this.d == null && this.O == null) {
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
            w4g w4gVar = this.w;
            if (w4gVar != null) {
                w4gVar.b(false);
                this.w = null;
                this.H = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        } else {
            if (this.w == null) {
                w4g w4gVar2 = new w4g(getContext());
                this.w = w4gVar2;
                w4gVar2.n = new uv9(this, (byte) 13);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    w4g w4gVar3 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    w4gVar3.getClass();
                    this.H = w4g.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.J) {
                this.w.b(true);
            }
        }
        pm.h3(this.V);
    }

    public final void G(Canvas canvas) {
        if (this.P != null && ave.E1 && a3i.e(32)) {
            if (this.O == null) {
                bra braVar = new bra(1);
                this.O = braVar;
                braVar.g = -1;
                braVar.c();
            }
            this.O.b(canvas, this.P);
        }
    }

    public boolean H() {
        return !(this instanceof ng1);
    }

    public boolean I() {
        return !(this instanceof ng1);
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
            i = pm.m;
        } else {
            i = 0;
        }
        int max = Math.max(0, ((height - i) - pm.s1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void K() {
        boolean z;
        if (this.w != null) {
            this.H = w4g.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = J();
        Point point = pm.q;
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        post(new xw7(this, z, (byte) 13));
    }

    public final void O(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.P == null) {
            zpa zpaVar = new zpa(this, getContext(), (byte) 0);
            this.P = zpaVar;
            addView(zpaVar, 0, g2i.c(-1.0f, -1));
            aqa aqaVar = new aqa(this, getContext());
            this.Q = aqaVar;
            addView(aqaVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.R = this.Q.a;
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof vk7) {
            ((vk7) drawable2).s(null);
            ((vk7) this.b).r(null);
        }
        if (drawable instanceof vk7) {
            vk7 vk7Var = (vk7) drawable;
            vk7Var.t(this.P);
            vk7Var.s(this.V);
            vk7Var.r(this.R);
        }
        if (this.S) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof p82) {
                ((p82) drawable3).g(this.P);
            }
        }
        this.b = drawable;
        if (this.S && (drawable instanceof p82)) {
            ((p82) drawable).f(this.P);
        }
        if (this.S) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof vk7) {
                ((vk7) drawable4).n();
            }
        }
        if (this.S) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof vk7) {
                ((vk7) drawable5).m();
            }
        }
        M(this.b);
        F();
        this.P.invalidate();
        E();
    }

    public boolean Q() {
        return !(this instanceof o8a);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        int i;
        if (this.b instanceof p82) {
            i = this.I;
        } else {
            i = 0;
        }
        return getMeasuredHeight() - i;
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof vk7) {
            return this.I;
        }
        if (drawable instanceof p82) {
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
        return ave.r0();
    }

    public boolean getNewDrawableMotion() {
        return ave.f0;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        Drawable drawable = this.b;
        if (drawable instanceof vk7) {
            ((vk7) drawable).s(this.V);
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof p82) {
            ((p82) drawable2).f(this.P);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof vk7) {
            ((vk7) drawable3).m();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof p82) {
            ((p82) drawable4).f(this.P);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof vk7) {
            ((vk7) drawable5).m();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.S = false;
        Drawable drawable = this.b;
        if (drawable instanceof vk7) {
            ((vk7) drawable).s(null);
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof p82) {
            ((p82) drawable2).g(this.P);
        }
        Drawable drawable3 = this.d;
        if (drawable3 instanceof p82) {
            ((p82) drawable3).g(this.P);
        }
        Drawable drawable4 = this.b;
        if (drawable4 instanceof vk7) {
            ((vk7) drawable4).n();
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof vk7) {
            ((vk7) drawable5).n();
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
            zpa zpaVar = this.P;
            if (zpaVar != null) {
                zpaVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            zpa zpaVar = this.P;
            if (zpaVar != null) {
                zpaVar.invalidate();
            }
        }
    }

    public void setDelegate(bqa bqaVar) {
        this.n = bqaVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.M != i) {
            this.M = i;
            zpa zpaVar = this.P;
            if (zpaVar != null) {
                zpaVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.N != z) {
            this.N = z;
            zpa zpaVar = this.P;
            if (zpaVar != null) {
                zpaVar.invalidate();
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
