package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class kr8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, h0c {
    public final int[] E;
    public final Rect F;
    public ViewTreeObserver G;
    public int H;
    public final mn0 I;
    public final mn0 J;
    public final b00 a;
    public final es1 b;
    public final lr8 c;
    public final zv1 d;
    public final FrameLayout.LayoutParams e;
    public final xxa f;
    public mr8 h;
    public yd2 n;
    public int r;
    public ko1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public kr8(zv1 zv1Var, k0c k0cVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        e78 e78Var = new e78(this, (byte) 11);
        a73 a73Var = a73.h;
        this.I = new mn0(0, e78Var, a73Var, 380L, false);
        this.J = new mn0(0, new e78(this, (byte) 11), a73Var, 380L, false);
        this.d = zv1Var;
        this.y = zv1Var.getMessagesController().n4.a0.f();
        b00 b00Var = new b00(this, activity, k0cVar, (byte) 1);
        this.a = b00Var;
        b00Var.setAllowTextEntitiesIntersection(true);
        r1c.X(b00Var, p0c.A6, k0cVar);
        r1c.G(b00Var, p0c.Rc, k0cVar);
        r1c.D(b00Var, p0c.B6, k0cVar);
        b00Var.setHint(wi6.M0(2131746775, null));
        b00Var.setTextSize(1, 15.0f);
        b00Var.setMaxLines(Integer.MAX_VALUE);
        b00Var.setBackground(null);
        b00Var.setImeOptions(268435462);
        b00Var.setInputType(b00Var.getInputType() | 16384);
        b00Var.addTextChangedListener(new fn6(this, (byte) 9));
        es1 es1Var = new es1(activity);
        this.b = es1Var;
        int i = p0c.Ei;
        tx9 d0 = p0c.d0(p0c.u0(i, k0cVar), 1, -1);
        n1c M = r1c.M(i);
        es1Var.setBackground(d0);
        r1c.j(es1Var, d0, null, M, k0cVar);
        bdf.a(es1Var);
        lr8 lr8Var = new lr8(getContext(), 36);
        this.c = lr8Var;
        tx9 d02 = p0c.d0(p0c.u0(i, k0cVar), 1, -1);
        n1c M2 = r1c.M(i);
        lr8Var.setBackground(d02);
        r1c.j(lr8Var, d02, null, M2, k0cVar);
        lr8Var.setOnClickListener(new sy5(this, zv1Var, (byte) 26));
        bdf.a(lr8Var);
        xxa xxaVar = new xxa(getContext());
        this.f = xxaVar;
        xxaVar.setTextSize(13);
        xxaVar.setGravity(17);
        xxaVar.setTranslationY(bm.M(44.0f));
        xxaVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, n6f.c(-2.0f, -1));
        b6Var2.addView(xxaVar, n6f.e(54, 24, 53));
        b6Var2.addView(es1Var, n6f.e(44, 44, 51));
        b6Var2.addView(lr8Var, n6f.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(b00Var, n6f.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        b00Var.setPadding(bm.M(5.0f), bm.M(11.0f), bm.M(5.0f), bm.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.j7));
    }

    public mr8 getAttachedMedia() {
        return this.h;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.G = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.G;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.G.removeOnPreDrawListener(this);
        }
        this.G = null;
        super.onDetachedFromWindow();
    }

    @Override
    public final boolean onPreDraw() {
        ee2 ee2Var;
        jr8 jr8Var;
        yd2 yd2Var = this.n;
        if (yd2Var != null) {
            int i1 = yd2Var.getMessageObject().i1();
            if (this.n.isAttachedToWindow() && this.r == i1 && (ee2Var = this.n.x2) != null && (jr8Var = ee2Var.l) != null && ee2Var.s) {
                Rect bounds = jr8Var.getBounds();
                Rect rect = this.F;
                rect.set(bounds);
                yd2 yd2Var2 = this.n;
                int[] iArr = this.E;
                yd2Var2.getLocationInWindow(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                getLocationInWindow(iArr);
                rect.offset(i - iArr[0], i2 - iArr[1]);
                int width = rect.width();
                FrameLayout.LayoutParams layoutParams = this.e;
                int i3 = layoutParams.width;
                b6 b6Var = this.x;
                if (i3 != width) {
                    layoutParams.width = width;
                    b6Var.setLayoutParams(layoutParams);
                }
                b6Var.setTranslationX(rect.left);
                b6Var.setTranslationY(bm.M(0.66f) + rect.top);
                return true;
            }
            ko1 ko1Var = this.s;
            if (ko1Var != null) {
                ko1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(yd2 yd2Var) {
        this.n = yd2Var;
        this.r = yd2Var.getMessageObject().i1();
    }

    public void setColor(int i) {
        if (this.H != i) {
            this.H = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            es1 es1Var = this.b;
            ((Drawable) es1Var.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) es1Var.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            b00 b00Var = this.a;
            b00Var.setCursorColor(i);
            b00Var.setHandlesColor(i);
            b00Var.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        zv1 zv1Var;
        try {
            xxa xxaVar = this.f;
            if (xxaVar != null && (zv1Var = this.d) != null) {
                xxaVar.setTextColor(fp2.f(this.J.e, p0c.u0(p0c.u6, zv1Var.getResourceProvider()), p0c.u0(p0c.j7, zv1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
