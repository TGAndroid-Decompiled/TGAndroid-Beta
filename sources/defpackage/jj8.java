package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class jj8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, tqb {
    public final int[] E;
    public final Rect F;
    public ViewTreeObserver G;
    public int H;
    public final fn0 I;
    public final fn0 J;
    public final pz a;
    public final zc b;
    public final kj8 c;
    public final zv1 d;
    public final FrameLayout.LayoutParams e;
    public final yoa f;
    public lj8 h;
    public bd2 n;
    public int r;
    public go1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public jj8(zv1 zv1Var, wqb wqbVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        ez7 ez7Var = new ez7(this, (byte) 11);
        r53 r53Var = r53.h;
        this.I = new fn0(0, ez7Var, r53Var, 380L, false);
        this.J = new fn0(0, new ez7(this, (byte) 11), r53Var, 380L, false);
        this.d = zv1Var;
        this.y = zv1Var.getMessagesController().m4.T.f();
        pz pzVar = new pz(this, activity, wqbVar, (byte) 1);
        this.a = pzVar;
        pzVar.setAllowTextEntitiesIntersection(true);
        asb.X(pzVar, brb.G6, wqbVar);
        asb.G(pzVar, brb.Xc, wqbVar);
        asb.D(pzVar, brb.H6, wqbVar);
        pzVar.setHint(nd6.M0(2131746878, null));
        pzVar.setTextSize(1, 15.0f);
        pzVar.setMaxLines(Integer.MAX_VALUE);
        pzVar.setBackground(null);
        pzVar.setImeOptions(268435462);
        pzVar.setInputType(pzVar.getInputType() | 16384);
        pzVar.addTextChangedListener(new ti6(this, (byte) 8));
        zc zcVar = new zc(activity);
        this.b = zcVar;
        int i = brb.Mi;
        hg0 f0 = brb.f0(brb.v0(i, wqbVar), 1, -1);
        wrb M = asb.M(i);
        zcVar.setBackground(f0);
        asb.j(zcVar, f0, null, M, wqbVar);
        s1f.a(zcVar);
        kj8 kj8Var = new kj8(getContext(), 36);
        this.c = kj8Var;
        hg0 f02 = brb.f0(brb.v0(i, wqbVar), 1, -1);
        wrb M2 = asb.M(i);
        kj8Var.setBackground(f02);
        asb.j(kj8Var, f02, null, M2, wqbVar);
        kj8Var.setOnClickListener(new qx5(this, zv1Var, (byte) 22));
        s1f.a(kj8Var);
        yoa yoaVar = new yoa(getContext());
        this.f = yoaVar;
        yoaVar.setTextSize(13);
        yoaVar.setGravity(17);
        yoaVar.setTranslationY(hm.L(44.0f));
        yoaVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, dve.c(-2.0f, -1));
        b6Var2.addView(yoaVar, dve.e(54, 24, 53));
        b6Var2.addView(zcVar, dve.e(44, 44, 51));
        b6Var2.addView(kj8Var, dve.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(pzVar, dve.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        pzVar.setPadding(hm.L(5.0f), hm.L(11.0f), hm.L(5.0f), hm.L(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.p7));
    }

    public lj8 getAttachedMedia() {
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
        hd2 hd2Var;
        ij8 ij8Var;
        bd2 bd2Var = this.n;
        if (bd2Var != null) {
            int e1 = bd2Var.getMessageObject().e1();
            if (this.n.isAttachedToWindow() && this.r == e1 && (hd2Var = this.n.x2) != null && (ij8Var = hd2Var.l) != null && hd2Var.s) {
                Rect bounds = ij8Var.getBounds();
                Rect rect = this.F;
                rect.set(bounds);
                bd2 bd2Var2 = this.n;
                int[] iArr = this.E;
                bd2Var2.getLocationInWindow(iArr);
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
                b6Var.setTranslationY(hm.L(0.66f) + rect.top);
                return true;
            }
            go1 go1Var = this.s;
            if (go1Var != null) {
                go1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(bd2 bd2Var) {
        this.n = bd2Var;
        this.r = bd2Var.getMessageObject().e1();
    }

    public void setColor(int i) {
        if (this.H != i) {
            this.H = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            zc zcVar = this.b;
            ((Drawable) zcVar.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) zcVar.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            pz pzVar = this.a;
            pzVar.setCursorColor(i);
            pzVar.setHandlesColor(i);
            pzVar.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        zv1 zv1Var;
        try {
            yoa yoaVar = this.f;
            if (yoaVar != null && (zv1Var = this.d) != null) {
                yoaVar.setTextColor(co2.f(this.J.e, brb.v0(brb.A6, zv1Var.getResourceProvider()), brb.v0(brb.p7, zv1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
