package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class kn8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, evb {
    public final int[] E;
    public final Rect F;
    public ViewTreeObserver G;
    public int H;
    public final dn0 I;
    public final dn0 J;
    public final pz a;
    public final xo4 b;
    public final ln8 c;
    public final bw1 d;
    public final FrameLayout.LayoutParams e;
    public final gta f;
    public mn8 h;
    public ld2 n;
    public int r;
    public ho1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public kn8(bw1 bw1Var, hvb hvbVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        r58 r58Var = new r58(this, (byte) 8);
        j63 j63Var = j63.h;
        this.I = new dn0(0, r58Var, j63Var, 380L, false);
        this.J = new dn0(0, new r58(this, (byte) 8), j63Var, 380L, false);
        this.d = bw1Var;
        this.y = bw1Var.getMessagesController().n4.V.f();
        pz pzVar = new pz(this, activity, hvbVar, (byte) 1);
        this.a = pzVar;
        pzVar.setAllowTextEntitiesIntersection(true);
        jwb.X(pzVar, lvb.G6, hvbVar);
        jwb.G(pzVar, lvb.Xc, hvbVar);
        jwb.D(pzVar, lvb.H6, hvbVar);
        pzVar.setHint(ag6.M0(2131746857, null));
        pzVar.setTextSize(1, 15.0f);
        pzVar.setMaxLines(Integer.MAX_VALUE);
        pzVar.setBackground(null);
        pzVar.setImeOptions(268435462);
        pzVar.setInputType(pzVar.getInputType() | 16384);
        pzVar.addTextChangedListener(new am6(this, (byte) 7));
        xo4 xo4Var = new xo4(activity);
        this.b = xo4Var;
        int i = lvb.Mi;
        fg0 f0 = lvb.f0(lvb.v0(i, hvbVar), 1, -1);
        fwb M = jwb.M(i);
        xo4Var.setBackground(f0);
        jwb.j(xo4Var, f0, null, M, hvbVar);
        x6f.a(xo4Var);
        ln8 ln8Var = new ln8(getContext(), 36);
        this.c = ln8Var;
        fg0 f02 = lvb.f0(lvb.v0(i, hvbVar), 1, -1);
        fwb M2 = jwb.M(i);
        ln8Var.setBackground(f02);
        jwb.j(ln8Var, f02, null, M2, hvbVar);
        ln8Var.setOnClickListener(new cy5(this, bw1Var, (byte) 24));
        x6f.a(ln8Var);
        gta gtaVar = new gta(getContext());
        this.f = gtaVar;
        gtaVar.setTextSize(13);
        gtaVar.setGravity(17);
        gtaVar.setTranslationY(pl.M(44.0f));
        gtaVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, j0f.c(-2.0f, -1));
        b6Var2.addView(gtaVar, j0f.e(54, 24, 53));
        b6Var2.addView(xo4Var, j0f.e(44, 44, 51));
        b6Var2.addView(ln8Var, j0f.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(pzVar, j0f.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        pzVar.setPadding(pl.M(5.0f), pl.M(11.0f), pl.M(5.0f), pl.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.A6));
        hashSet.add(Integer.valueOf(lvb.p7));
    }

    public mn8 getAttachedMedia() {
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
        rd2 rd2Var;
        jn8 jn8Var;
        ld2 ld2Var = this.n;
        if (ld2Var != null) {
            int f1 = ld2Var.getMessageObject().f1();
            if (this.n.isAttachedToWindow() && this.r == f1 && (rd2Var = this.n.x2) != null && (jn8Var = rd2Var.l) != null && rd2Var.s) {
                Rect bounds = jn8Var.getBounds();
                Rect rect = this.F;
                rect.set(bounds);
                ld2 ld2Var2 = this.n;
                int[] iArr = this.E;
                ld2Var2.getLocationInWindow(iArr);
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
            ho1 ho1Var = this.s;
            if (ho1Var != null) {
                ho1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(ld2 ld2Var) {
        this.n = ld2Var;
        this.r = ld2Var.getMessageObject().f1();
    }

    public void setColor(int i) {
        if (this.H != i) {
            this.H = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            xo4 xo4Var = this.b;
            ((Drawable) xo4Var.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) xo4Var.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            pz pzVar = this.a;
            pzVar.setCursorColor(i);
            pzVar.setHandlesColor(i);
            pzVar.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        bw1 bw1Var;
        try {
            gta gtaVar = this.f;
            if (gtaVar != null && (bw1Var = this.d) != null) {
                gtaVar.setTextColor(mo2.f(this.J.e, lvb.v0(lvb.A6, bw1Var.getResourceProvider()), lvb.v0(lvb.p7, bw1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
