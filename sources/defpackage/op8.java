package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class op8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, oxb {
    public final int[] E;
    public final Rect F;
    public ViewTreeObserver G;
    public int H;
    public final on0 I;
    public final on0 J;
    public final a00 a;
    public final ls1 b;
    public final pp8 c;
    public final gw1 d;
    public final FrameLayout.LayoutParams e;
    public final sva f;
    public qp8 h;
    public yd2 n;
    public int r;
    public oo1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public op8(gw1 gw1Var, rxb rxbVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        u78 u78Var = new u78(this, (byte) 8);
        f73 f73Var = f73.h;
        this.I = new on0(0, u78Var, f73Var, 380L, false);
        this.J = new on0(0, new u78(this, (byte) 8), f73Var, 380L, false);
        this.d = gw1Var;
        this.y = gw1Var.getMessagesController().n4.V.f();
        a00 a00Var = new a00(this, activity, rxbVar, (byte) 1);
        this.a = a00Var;
        a00Var.setAllowTextEntitiesIntersection(true);
        xyb.X(a00Var, vxb.A6, rxbVar);
        xyb.G(a00Var, vxb.Rc, rxbVar);
        xyb.D(a00Var, vxb.B6, rxbVar);
        a00Var.setHint(fi6.M0(2131746825, null));
        a00Var.setTextSize(1, 15.0f);
        a00Var.setMaxLines(Integer.MAX_VALUE);
        a00Var.setBackground(null);
        a00Var.setImeOptions(268435462);
        a00Var.setInputType(a00Var.getInputType() | 16384);
        a00Var.addTextChangedListener(new nm6(this, (byte) 9));
        ls1 ls1Var = new ls1(activity);
        this.b = ls1Var;
        int i = vxb.Ei;
        tv9 c0 = vxb.c0(vxb.u0(i, rxbVar), 1, -1);
        tyb M = xyb.M(i);
        ls1Var.setBackground(c0);
        xyb.j(ls1Var, c0, null, M, rxbVar);
        h9f.a(ls1Var);
        pp8 pp8Var = new pp8(getContext(), 36);
        this.c = pp8Var;
        tv9 c02 = vxb.c0(vxb.u0(i, rxbVar), 1, -1);
        tyb M2 = xyb.M(i);
        pp8Var.setBackground(c02);
        xyb.j(pp8Var, c02, null, M2, rxbVar);
        pp8Var.setOnClickListener(new cy5(this, gw1Var, (byte) 26));
        h9f.a(pp8Var);
        sva svaVar = new sva(getContext());
        this.f = svaVar;
        svaVar.setTextSize(13);
        svaVar.setGravity(17);
        svaVar.setTranslationY(bm.M(44.0f));
        svaVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, x2f.c(-2.0f, -1));
        b6Var2.addView(svaVar, x2f.e(54, 24, 53));
        b6Var2.addView(ls1Var, x2f.e(44, 44, 51));
        b6Var2.addView(pp8Var, x2f.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(a00Var, x2f.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        a00Var.setPadding(bm.M(5.0f), bm.M(11.0f), bm.M(5.0f), bm.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.u6));
        hashSet.add(Integer.valueOf(vxb.j7));
    }

    public qp8 getAttachedMedia() {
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
        np8 np8Var;
        yd2 yd2Var = this.n;
        if (yd2Var != null) {
            int f1 = yd2Var.getMessageObject().f1();
            if (this.n.isAttachedToWindow() && this.r == f1 && (ee2Var = this.n.x2) != null && (np8Var = ee2Var.l) != null && ee2Var.s) {
                Rect bounds = np8Var.getBounds();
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
            oo1 oo1Var = this.s;
            if (oo1Var != null) {
                oo1Var.run();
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
        this.r = yd2Var.getMessageObject().f1();
    }

    public void setColor(int i) {
        if (this.H != i) {
            this.H = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            ls1 ls1Var = this.b;
            ((Drawable) ls1Var.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) ls1Var.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            a00 a00Var = this.a;
            a00Var.setCursorColor(i);
            a00Var.setHandlesColor(i);
            a00Var.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        gw1 gw1Var;
        try {
            sva svaVar = this.f;
            if (svaVar != null && (gw1Var = this.d) != null) {
                svaVar.setTextColor(hp2.f(this.J.e, vxb.u0(vxb.u6, gw1Var.getResourceProvider()), vxb.u0(vxb.j7, gw1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
