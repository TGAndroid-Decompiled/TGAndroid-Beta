package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class ro2 extends e implements ka4 {
    public final zn0 a;
    public long b;
    public FrameLayout c;
    public pgf d;
    public kz1 e;
    public LinearLayout f;
    public k61 h;
    public k61 n;
    public r5b r;
    public lqb s;
    public np2 w;
    public int x;

    public ro2(Bundle bundle) {
        super(bundle);
        this.a = new zn0(0, this, t43.h, 320L, false);
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        int i2;
        float f3 = 1.0f - f;
        this.f.setAlpha(f3);
        LinearLayout linearLayout = this.f;
        int i3 = 8;
        if (f3 > 0.0f) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
        this.r.setAlpha(f);
        r5b r5bVar = this.r;
        if (f > 0.0f) {
            i3 = 0;
        }
        r5bVar.setVisibility(i3);
    }

    @Override
    public final View createView(Context context) {
        boolean z = true;
        setHasOwnBackground(true);
        np2 np2Var = new np2(getParentActivity(), this.resourceProvider, j41.b0(this), this.currentAccount, this.b);
        this.w = np2Var;
        np2Var.h = new dig(this);
        np2Var.d();
        this.w.e();
        this.actionBar.setBackButtonDrawable(new ze0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 3));
        this.actionBar.setTitle(rf6.M0(2131751818, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = ave.U6;
        bwe.h(i, null, frameLayout);
        pgf pgfVar = new pgf(this, new z82(this, (byte) 9), new oo2(this), new wn2(this, (byte) 1));
        this.d = pgfVar;
        pgfVar.setClipToPadding(false);
        pgf pgfVar2 = this.d;
        pgfVar2.j3.r = false;
        pgfVar2.z1();
        this.d.l(new qo2(this, (byte) 0));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, g2i.c(-1.0f, -1));
        kz1 kz1Var = new kz1(context);
        this.e = kz1Var;
        kz1Var.setupColorKey(i);
        this.e.setFadeZoneBottom(pm.M(72.0f));
        this.e.setFadeHeightBottom(pm.M(24.0f));
        this.c.addView(this.e, g2i.g());
        this.c.addView(this.actionBar, g2i.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(pm.M(7.0f), 0, pm.M(7.0f), pm.M(12.0f));
        k61 k61Var = new k61(this.resourceProvider, context, true);
        this.n = k61Var;
        k61Var.e();
        k61 k61Var2 = this.n;
        int f = en2.f(0.125f, getThemedColor(ave.X5), getThemedColor(ave.A6));
        this.x = f;
        k61Var2.setColor(f);
        this.n.setText(rf6.M0(2131751823, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final ro2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ro2 ro2Var = this.b;
                switch (b) {
                    case 0:
                        ro2Var.w.f(false, true);
                        return;
                    default:
                        ro2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.n, g2i.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        k61 k61Var3 = new k61(this.resourceProvider, context, true);
        this.h = k61Var3;
        k61Var3.setText(rf6.M0(2131751825, null));
        this.h.f();
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final ro2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ro2 ro2Var = this.b;
                switch (b) {
                    case 0:
                        ro2Var.w.f(false, true);
                        return;
                    default:
                        ro2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.h, g2i.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, g2i.e(-1, -2, 80));
        r5b r5bVar = new r5b(getParentActivity(), null, 16, this.resourceProvider);
        this.r = r5bVar;
        r5bVar.d.setText(rf6.M0(2131747761, null));
        this.r.e.setText(rf6.M0(2131747760, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, g2i.e(-2, -2, 17));
        lqb lqbVar = this.s;
        if (lqbVar != null && lqbVar.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        e0(0);
        FrameLayout frameLayout2 = this.c;
        oo2 oo2Var = new oo2(this);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(frameLayout2, oo2Var);
        setBulletinDelegate(new k00((byte) 5));
        FrameLayout frameLayout3 = this.c;
        this.fragmentView = frameLayout3;
        return frameLayout3;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0(int i) {
        this.d.setPadding(0, 0, 0, pm.M(60.0f) + i);
        this.f.setPadding(pm.M(7.0f), 0, pm.M(7.0f), pm.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(pm.M(72.0f) + i);
    }

    public final void f0(aff affVar) {
        Object obj = affVar.H;
        if (obj instanceof lo2) {
            lo2 lo2Var = (lo2) obj;
            long j = lo2Var.a;
            iqb O0 = gg7.w1(this.currentAccount).O0(Long.valueOf(-j));
            s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(j));
            if (b2 != null) {
                presentFragment(wu1.ra(b2.id));
            } else if (!gd2.t0(O0) && !gd2.j0(O0)) {
                new ho2(getParentActivity(), O0, new sa2(this, lo2Var, (byte) 21)).show();
            } else {
                presentFragment(wu1.ra(-O0.id));
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("community_id", 0L);
        getMessagesController().O0(Long.valueOf(this.b));
        this.s = getMessagesController().P0(this.b);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        np2 np2Var = this.w;
        lp2 lp2Var = np2Var.i;
        if (lp2Var != null) {
            lp2Var.run();
        }
        np2Var.i = null;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = en2.f(0.125f, getThemedColor(ave.X5), getThemedColor(ave.A6));
            k61 k61Var = this.n;
            if (k61Var != null && f != this.x) {
                this.x = f;
                k61Var.setColor(f);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void G0(float f, int i) {
    }
}
