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
    public final cn0 I;
    public final cn0 J;
    public final oz a;
    public final oo4 b;
    public final em8 c;
    public final bw1 d;
    public final FrameLayout.LayoutParams e;
    public final ura f;
    public fm8 h;
    public ld2 n;
    public int r;
    public ho1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public dm8(bw1 bw1Var, stb stbVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        i48 i48Var = new i48(this, (byte) 8);
        j63 j63Var = j63.h;
        this.I = new cn0(0, i48Var, j63Var, 380L, false);
        this.J = new cn0(0, new i48(this, (byte) 8), j63Var, 380L, false);
        this.d = bw1Var;
        this.y = bw1Var.getMessagesController().l4.T.f();
        oz ozVar = new oz(this, activity, stbVar, (byte) 1);
        this.a = ozVar;
        ozVar.setAllowTextEntitiesIntersection(true);
        vub.X(ozVar, xtb.G6, stbVar);
        vub.G(ozVar, xtb.Xc, stbVar);
        vub.D(ozVar, xtb.H6, stbVar);
        ozVar.setHint(pf6.M0(2131746897, null));
        ozVar.setTextSize(1, 15.0f);
        ozVar.setMaxLines(Integer.MAX_VALUE);
        ozVar.setBackground(null);
        ozVar.setImeOptions(268435462);
        ozVar.setInputType(ozVar.getInputType() | 16384);
        ozVar.addTextChangedListener(new pl6(this, (byte) 7));
        oo4 oo4Var = new oo4(activity);
        this.b = oo4Var;
        int i = xtb.Mi;
        eg0 f0 = xtb.f0(xtb.v0(i, stbVar), 1, -1);
        rub M = vub.M(i);
        oo4Var.setBackground(f0);
        vub.j(oo4Var, f0, null, M, stbVar);
        e5f.a(oo4Var);
        em8 em8Var = new em8(getContext(), 36);
        this.c = em8Var;
        eg0 f02 = xtb.f0(xtb.v0(i, stbVar), 1, -1);
        rub M2 = vub.M(i);
        em8Var.setBackground(f02);
        vub.j(em8Var, f02, null, M2, stbVar);
        em8Var.setOnClickListener(new rz5(this, bw1Var, (byte) 23));
        e5f.a(em8Var);
        ura uraVar = new ura(getContext());
        this.f = uraVar;
        uraVar.setTextSize(13);
        uraVar.setGravity(17);
        uraVar.setTranslationY(ol.M(44.0f));
        uraVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, tye.c(-2.0f, -1));
        b6Var2.addView(uraVar, tye.e(54, 24, 53));
        b6Var2.addView(oo4Var, tye.e(44, 44, 51));
        b6Var2.addView(em8Var, tye.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(ozVar, tye.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        ozVar.setPadding(ol.M(5.0f), ol.M(11.0f), ol.M(5.0f), ol.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.A6));
        hashSet.add(Integer.valueOf(xtb.p7));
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
        rd2 rd2Var;
        cm8 cm8Var;
        ld2 ld2Var = this.n;
        if (ld2Var != null) {
            int e1 = ld2Var.getMessageObject().e1();
            if (this.n.isAttachedToWindow() && this.r == e1 && (rd2Var = this.n.x2) != null && (cm8Var = rd2Var.l) != null && rd2Var.s) {
                Rect bounds = cm8Var.getBounds();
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
                b6Var.setTranslationY(ol.M(0.66f) + rect.top);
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
        this.r = ld2Var.getMessageObject().e1();
    }

    public void setColor(int i) {
        if (this.H != i) {
            this.H = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            oo4 oo4Var = this.b;
            ((Drawable) oo4Var.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) oo4Var.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            oz ozVar = this.a;
            ozVar.setCursorColor(i);
            ozVar.setHandlesColor(i);
            ozVar.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        bw1 bw1Var;
        try {
            ura uraVar = this.f;
            if (uraVar != null && (bw1Var = this.d) != null) {
                uraVar.setTextColor(lo2.f(this.J.e, xtb.v0(xtb.A6, bw1Var.getResourceProvider()), xtb.v0(xtb.p7, bw1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
