package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class rn8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, kvb {
    public final int[] E;
    public final Rect F;
    public ViewTreeObserver G;
    public int H;
    public final in0 I;
    public final in0 J;
    public final uz a;
    public final yo4 b;
    public final sn8 c;
    public final gw1 d;
    public final FrameLayout.LayoutParams e;
    public final tta f;
    public tn8 h;
    public qd2 n;
    public int r;
    public no1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public rn8(gw1 gw1Var, nvb nvbVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        z58 z58Var = new z58(this, (byte) 8);
        n63 n63Var = n63.h;
        this.I = new in0(0, z58Var, n63Var, 380L, false);
        this.J = new in0(0, new z58(this, (byte) 8), n63Var, 380L, false);
        this.d = gw1Var;
        this.y = gw1Var.getMessagesController().n4.V.f();
        uz uzVar = new uz(this, activity, nvbVar, (byte) 1);
        this.a = uzVar;
        uzVar.setAllowTextEntitiesIntersection(true);
        qwb.X(uzVar, svb.G6, nvbVar);
        qwb.G(uzVar, svb.Xc, nvbVar);
        qwb.D(uzVar, svb.H6, nvbVar);
        uzVar.setHint(fg6.M0(2131746858, null));
        uzVar.setTextSize(1, 15.0f);
        uzVar.setMaxLines(Integer.MAX_VALUE);
        uzVar.setBackground(null);
        uzVar.setImeOptions(268435462);
        uzVar.setInputType(uzVar.getInputType() | 16384);
        uzVar.addTextChangedListener(new fm6(this, (byte) 7));
        yo4 yo4Var = new yo4(activity);
        this.b = yo4Var;
        int i = svb.Ki;
        kg0 f0 = svb.f0(svb.w0(i, nvbVar), 1, -1);
        mwb M = qwb.M(i);
        yo4Var.setBackground(f0);
        qwb.j(yo4Var, f0, null, M, nvbVar);
        b7f.a(yo4Var);
        sn8 sn8Var = new sn8(getContext(), 36);
        this.c = sn8Var;
        kg0 f02 = svb.f0(svb.w0(i, nvbVar), 1, -1);
        mwb M2 = qwb.M(i);
        sn8Var.setBackground(f02);
        qwb.j(sn8Var, f02, null, M2, nvbVar);
        sn8Var.setOnClickListener(new hy5(this, gw1Var, (byte) 24));
        b7f.a(sn8Var);
        tta ttaVar = new tta(getContext());
        this.f = ttaVar;
        ttaVar.setTextSize(13);
        ttaVar.setGravity(17);
        ttaVar.setTranslationY(ul.M(44.0f));
        ttaVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, n0f.c(-2.0f, -1));
        b6Var2.addView(ttaVar, n0f.e(54, 24, 53));
        b6Var2.addView(yo4Var, n0f.e(44, 44, 51));
        b6Var2.addView(sn8Var, n0f.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(uzVar, n0f.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        uzVar.setPadding(ul.M(5.0f), ul.M(11.0f), ul.M(5.0f), ul.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.p7));
    }

    public tn8 getAttachedMedia() {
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
        wd2 wd2Var;
        qn8 qn8Var;
        qd2 qd2Var = this.n;
        if (qd2Var != null) {
            int f1 = qd2Var.getMessageObject().f1();
            if (this.n.isAttachedToWindow() && this.r == f1 && (wd2Var = this.n.w2) != null && (qn8Var = wd2Var.l) != null && wd2Var.s) {
                Rect bounds = qn8Var.getBounds();
                Rect rect = this.F;
                rect.set(bounds);
                qd2 qd2Var2 = this.n;
                int[] iArr = this.E;
                qd2Var2.getLocationInWindow(iArr);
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
                b6Var.setTranslationY(ul.M(0.66f) + rect.top);
                return true;
            }
            no1 no1Var = this.s;
            if (no1Var != null) {
                no1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(qd2 qd2Var) {
        this.n = qd2Var;
        this.r = qd2Var.getMessageObject().f1();
    }

    public void setColor(int i) {
        if (this.H != i) {
            this.H = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            yo4 yo4Var = this.b;
            ((Drawable) yo4Var.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) yo4Var.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            uz uzVar = this.a;
            uzVar.setCursorColor(i);
            uzVar.setHandlesColor(i);
            uzVar.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        gw1 gw1Var;
        try {
            tta ttaVar = this.f;
            if (ttaVar != null && (gw1Var = this.d) != null) {
                ttaVar.setTextColor(qo2.f(this.J.e, svb.w0(svb.A6, gw1Var.getResourceProvider()), svb.w0(svb.p7, gw1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
