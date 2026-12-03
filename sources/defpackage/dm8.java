package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class dm8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, ptb {
    public final int[] E;
    public final Rect F;
    public ViewTreeObserver G;
    public int H;
    public final dn0 I;
    public final dn0 J;
    public final pz a;
    public final po4 b;
    public final em8 c;
    public final cw1 d;
    public final FrameLayout.LayoutParams e;
    public final ura f;
    public fm8 h;
    public md2 n;
    public int r;
    public no1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public dm8(cw1 cw1Var, stb stbVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        i48 i48Var = new i48(this, (byte) 8);
        k63 k63Var = k63.h;
        this.I = new dn0(0, i48Var, k63Var, 380L, false);
        this.J = new dn0(0, new i48(this, (byte) 8), k63Var, 380L, false);
        this.d = cw1Var;
        this.y = cw1Var.getMessagesController().n4.U.f();
        pz pzVar = new pz(this, activity, stbVar, (byte) 1);
        this.a = pzVar;
        pzVar.setAllowTextEntitiesIntersection(true);
        uub.X(pzVar, wtb.G6, stbVar);
        uub.G(pzVar, wtb.Xc, stbVar);
        uub.D(pzVar, wtb.H6, stbVar);
        pzVar.setHint(qf6.M0(2131746897, null));
        pzVar.setTextSize(1, 15.0f);
        pzVar.setMaxLines(Integer.MAX_VALUE);
        pzVar.setBackground(null);
        pzVar.setImeOptions(268435462);
        pzVar.setInputType(pzVar.getInputType() | 16384);
        pzVar.addTextChangedListener(new ql6(this, (byte) 7));
        po4 po4Var = new po4(activity);
        this.b = po4Var;
        int i = wtb.Mi;
        fg0 f0 = wtb.f0(wtb.v0(i, stbVar), 1, -1);
        qub M = uub.M(i);
        po4Var.setBackground(f0);
        uub.j(po4Var, f0, null, M, stbVar);
        d5f.a(po4Var);
        em8 em8Var = new em8(getContext(), 36);
        this.c = em8Var;
        fg0 f02 = wtb.f0(wtb.v0(i, stbVar), 1, -1);
        qub M2 = uub.M(i);
        em8Var.setBackground(f02);
        uub.j(em8Var, f02, null, M2, stbVar);
        em8Var.setOnClickListener(new sz5(this, cw1Var, (byte) 23));
        d5f.a(em8Var);
        ura uraVar = new ura(getContext());
        this.f = uraVar;
        uraVar.setTextSize(13);
        uraVar.setGravity(17);
        uraVar.setTranslationY(pl.M(44.0f));
        uraVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, sye.c(-2.0f, -1));
        b6Var2.addView(uraVar, sye.e(54, 24, 53));
        b6Var2.addView(po4Var, sye.e(44, 44, 51));
        b6Var2.addView(em8Var, sye.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(pzVar, sye.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        pzVar.setPadding(pl.M(5.0f), pl.M(11.0f), pl.M(5.0f), pl.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.p7));
    }

    public fm8 getAttachedMedia() {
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
        sd2 sd2Var;
        cm8 cm8Var;
        md2 md2Var = this.n;
        if (md2Var != null) {
            int f1 = md2Var.getMessageObject().f1();
            if (this.n.isAttachedToWindow() && this.r == f1 && (sd2Var = this.n.x2) != null && (cm8Var = sd2Var.l) != null && sd2Var.s) {
                Rect bounds = cm8Var.getBounds();
                Rect rect = this.F;
                rect.set(bounds);
                md2 md2Var2 = this.n;
                int[] iArr = this.E;
                md2Var2.getLocationInWindow(iArr);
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
                b6Var.setTranslationY(pl.M(0.66f) + rect.top);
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

    public void setCellToWatch(md2 md2Var) {
        this.n = md2Var;
        this.r = md2Var.getMessageObject().f1();
    }

    public void setColor(int i) {
        if (this.H != i) {
            this.H = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            po4 po4Var = this.b;
            ((Drawable) po4Var.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) po4Var.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            pz pzVar = this.a;
            pzVar.setCursorColor(i);
            pzVar.setHandlesColor(i);
            pzVar.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        cw1 cw1Var;
        try {
            ura uraVar = this.f;
            if (uraVar != null && (cw1Var = this.d) != null) {
                uraVar.setTextColor(mo2.f(this.J.e, wtb.v0(wtb.A6, cw1Var.getResourceProvider()), wtb.v0(wtb.p7, cw1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
