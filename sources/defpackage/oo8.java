package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class oo8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, bwb {
    public final int[] E;
    public final Rect F;
    public ViewTreeObserver G;
    public int H;
    public final on0 I;
    public final on0 J;
    public final zz a;
    public final cp4 b;
    public final po8 c;
    public final hw1 d;
    public final FrameLayout.LayoutParams e;
    public final kua f;
    public qo8 h;
    public td2 n;
    public int r;
    public po1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public oo8(hw1 hw1Var, ewb ewbVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        e68 e68Var = new e68(this, (byte) 9);
        r63 r63Var = r63.h;
        this.I = new on0(0, e68Var, r63Var, 380L, false);
        this.J = new on0(0, new e68(this, (byte) 9), r63Var, 380L, false);
        this.d = hw1Var;
        this.y = hw1Var.getMessagesController().n4.V.f();
        zz zzVar = new zz(this, activity, ewbVar, (byte) 1);
        this.a = zzVar;
        zzVar.setAllowTextEntitiesIntersection(true);
        hxb.X(zzVar, jwb.G6, ewbVar);
        hxb.G(zzVar, jwb.Xc, ewbVar);
        hxb.D(zzVar, jwb.H6, ewbVar);
        zzVar.setHint(jh6.M0(2131746841, null));
        zzVar.setTextSize(1, 15.0f);
        zzVar.setMaxLines(Integer.MAX_VALUE);
        zzVar.setBackground(null);
        zzVar.setImeOptions(268435462);
        zzVar.setInputType(zzVar.getInputType() | 16384);
        zzVar.addTextChangedListener(new rl6(this, (byte) 9));
        cp4 cp4Var = new cp4(activity);
        this.b = cp4Var;
        int i = jwb.Ki;
        pg0 f0 = jwb.f0(jwb.w0(i, ewbVar), 1, -1);
        dxb M = hxb.M(i);
        cp4Var.setBackground(f0);
        hxb.j(cp4Var, f0, null, M, ewbVar);
        n7f.a(cp4Var);
        po8 po8Var = new po8(getContext(), 36);
        this.c = po8Var;
        pg0 f02 = jwb.f0(jwb.w0(i, ewbVar), 1, -1);
        dxb M2 = hxb.M(i);
        po8Var.setBackground(f02);
        hxb.j(po8Var, f02, null, M2, ewbVar);
        po8Var.setOnClickListener(new gx5(this, hw1Var, (byte) 26));
        n7f.a(po8Var);
        kua kuaVar = new kua(getContext());
        this.f = kuaVar;
        kuaVar.setTextSize(13);
        kuaVar.setGravity(17);
        kuaVar.setTranslationY(am.M(44.0f));
        kuaVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, b1f.c(-2.0f, -1));
        b6Var2.addView(kuaVar, b1f.e(54, 24, 53));
        b6Var2.addView(cp4Var, b1f.e(44, 44, 51));
        b6Var2.addView(po8Var, b1f.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(zzVar, b1f.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        zzVar.setPadding(am.M(5.0f), am.M(11.0f), am.M(5.0f), am.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.p7));
    }

    public qo8 getAttachedMedia() {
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
        zd2 zd2Var;
        no8 no8Var;
        td2 td2Var = this.n;
        if (td2Var != null) {
            int f1 = td2Var.getMessageObject().f1();
            if (this.n.isAttachedToWindow() && this.r == f1 && (zd2Var = this.n.w2) != null && (no8Var = zd2Var.l) != null && zd2Var.s) {
                Rect bounds = no8Var.getBounds();
                Rect rect = this.F;
                rect.set(bounds);
                td2 td2Var2 = this.n;
                int[] iArr = this.E;
                td2Var2.getLocationInWindow(iArr);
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
                b6Var.setTranslationY(am.M(0.66f) + rect.top);
                return true;
            }
            po1 po1Var = this.s;
            if (po1Var != null) {
                po1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(td2 td2Var) {
        this.n = td2Var;
        this.r = td2Var.getMessageObject().f1();
    }

    public void setColor(int i) {
        if (this.H != i) {
            this.H = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            cp4 cp4Var = this.b;
            ((Drawable) cp4Var.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) cp4Var.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            zz zzVar = this.a;
            zzVar.setCursorColor(i);
            zzVar.setHandlesColor(i);
            zzVar.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        hw1 hw1Var;
        try {
            kua kuaVar = this.f;
            if (kuaVar != null && (hw1Var = this.d) != null) {
                kuaVar.setTextColor(vo2.f(this.J.e, jwb.w0(jwb.A6, hw1Var.getResourceProvider()), jwb.w0(jwb.p7, hw1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
