package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class up8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, zxb {
    public final int[] E;
    public final Rect F;
    public ViewTreeObserver G;
    public int H;
    public final on0 I;
    public final on0 J;
    public final a00 a;
    public final ls1 b;
    public final vp8 c;
    public final gw1 d;
    public final FrameLayout.LayoutParams e;
    public final yva f;
    public wp8 h;
    public yd2 n;
    public int r;
    public oo1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public up8(gw1 gw1Var, cyb cybVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        a88 a88Var = new a88(this, (byte) 8);
        f73 f73Var = f73.h;
        this.I = new on0(0, a88Var, f73Var, 380L, false);
        this.J = new on0(0, new a88(this, (byte) 8), f73Var, 380L, false);
        this.d = gw1Var;
        this.y = gw1Var.getMessagesController().n4.V.f();
        a00 a00Var = new a00(this, activity, cybVar, (byte) 1);
        this.a = a00Var;
        a00Var.setAllowTextEntitiesIntersection(true);
        izb.X(a00Var, gyb.A6, cybVar);
        izb.G(a00Var, gyb.Rc, cybVar);
        izb.D(a00Var, gyb.B6, cybVar);
        a00Var.setHint(ki6.M0(2131746825, null));
        a00Var.setTextSize(1, 15.0f);
        a00Var.setMaxLines(Integer.MAX_VALUE);
        a00Var.setBackground(null);
        a00Var.setImeOptions(268435462);
        a00Var.setInputType(a00Var.getInputType() | 16384);
        a00Var.addTextChangedListener(new sm6(this, (byte) 9));
        ls1 ls1Var = new ls1(activity);
        this.b = ls1Var;
        int i = gyb.Ei;
        zv9 c0 = gyb.c0(gyb.u0(i, cybVar), 1, -1);
        ezb M = izb.M(i);
        ls1Var.setBackground(c0);
        izb.j(ls1Var, c0, null, M, cybVar);
        v9f.a(ls1Var);
        vp8 vp8Var = new vp8(getContext(), 36);
        this.c = vp8Var;
        zv9 c02 = gyb.c0(gyb.u0(i, cybVar), 1, -1);
        ezb M2 = izb.M(i);
        vp8Var.setBackground(c02);
        izb.j(vp8Var, c02, null, M2, cybVar);
        vp8Var.setOnClickListener(new hy5(this, gw1Var, (byte) 26));
        v9f.a(vp8Var);
        yva yvaVar = new yva(getContext());
        this.f = yvaVar;
        yvaVar.setTextSize(13);
        yvaVar.setGravity(17);
        yvaVar.setTranslationY(bm.M(44.0f));
        yvaVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, l3f.c(-2.0f, -1));
        b6Var2.addView(yvaVar, l3f.e(54, 24, 53));
        b6Var2.addView(ls1Var, l3f.e(44, 44, 51));
        b6Var2.addView(vp8Var, l3f.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(a00Var, l3f.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        a00Var.setPadding(bm.M(5.0f), bm.M(11.0f), bm.M(5.0f), bm.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.u6));
        hashSet.add(Integer.valueOf(gyb.j7));
    }

    public wp8 getAttachedMedia() {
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
        tp8 tp8Var;
        yd2 yd2Var = this.n;
        if (yd2Var != null) {
            int f1 = yd2Var.getMessageObject().f1();
            if (this.n.isAttachedToWindow() && this.r == f1 && (ee2Var = this.n.x2) != null && (tp8Var = ee2Var.l) != null && ee2Var.s) {
                Rect bounds = tp8Var.getBounds();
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
            yva yvaVar = this.f;
            if (yvaVar != null && (gw1Var = this.d) != null) {
                yvaVar.setTextColor(hp2.f(this.J.e, gyb.u0(gyb.u6, gw1Var.getResourceProvider()), gyb.u0(gyb.j7, gw1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
