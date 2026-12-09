package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class iq2 extends e implements ab4 {
    public final nn0 a;
    public long b;
    public FrameLayout c;
    public gic d;
    public t02 e;
    public LinearLayout f;
    public l61 h;
    public l61 n;
    public kbb r;
    public TLRPC.ChatFull s;
    public fr2 w;
    public int x;

    public iq2(Bundle bundle) {
        super(bundle);
        this.a = new nn0(0, this, t63.h, 320L, false);
    }

    public final void Z(int i) {
        this.d.setPadding(0, 0, 0, bm.M(60.0f) + i);
        this.f.setPadding(bm.M(7.0f), 0, bm.M(7.0f), bm.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(bm.M(72.0f) + i);
    }

    public final void a0(sgc sgcVar) {
        Object obj = sgcVar.H;
        if (obj instanceof dq2) {
            dq2 dq2Var = (dq2) obj;
            long j = dq2Var.a;
            TLRPC.Chat M0 = xi7.s1(this.currentAccount).M0(Long.valueOf(-j));
            TLRPC.User X1 = xi7.s1(this.currentAccount).X1(Long.valueOf(j));
            if (X1 != null) {
                presentFragment(kw1.ga(X1.id));
            } else if (!we2.t0(M0) && !we2.j0(M0)) {
                new yp2(getParentActivity(), M0, new dc2(this, dq2Var, (byte) 21)).show();
            } else {
                presentFragment(kw1.ga(-M0.id));
            }
        }
    }

    @Override
    public final View createView(Context context) {
        boolean z = true;
        setHasOwnBackground(true);
        fr2 fr2Var = new fr2(getParentActivity(), this.resourceProvider, m41.b0(this), this.currentAccount, this.b);
        this.w = fr2Var;
        fr2Var.h = new a55(this, (byte) 18);
        fr2Var.d();
        this.w.e();
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 2));
        this.actionBar.setTitle(kh6.M0(2131751853, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = nwb.a7;
        lxb.h(i, null, frameLayout);
        gic gicVar = new gic(this, new ka2(this, (byte) 9), new gq2(this), new t32(this, (byte) 28));
        this.d = gicVar;
        gicVar.setClipToPadding(false);
        gic gicVar2 = this.d;
        gicVar2.h3.r = false;
        gicVar2.y1();
        this.d.j(new y(this, (byte) 29));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, k1f.c(-1.0f, -1));
        t02 t02Var = new t02(context);
        this.e = t02Var;
        t02Var.setupColorKey(i);
        this.e.setFadeZoneBottom(bm.M(72.0f));
        this.e.setFadeHeightBottom(bm.M(24.0f));
        this.c.addView(this.e, k1f.g());
        this.c.addView(this.actionBar, k1f.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(bm.M(7.0f), 0, bm.M(7.0f), bm.M(12.0f));
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.n = l61Var;
        l61Var.e();
        l61 l61Var2 = this.n;
        int f = vo2.f(0.125f, getThemedColor(nwb.d6), getThemedColor(nwb.G6));
        this.x = f;
        l61Var2.setColor(f);
        this.n.setText(kh6.M0(2131751858, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final iq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                iq2 iq2Var = this.b;
                switch (b) {
                    case 0:
                        iq2Var.w.f(false, true);
                        return;
                    default:
                        iq2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.n, k1f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        l61 l61Var3 = new l61(this.resourceProvider, context, true);
        this.h = l61Var3;
        l61Var3.setText(kh6.M0(2131751860, null));
        this.h.f();
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final iq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                iq2 iq2Var = this.b;
                switch (b) {
                    case 0:
                        iq2Var.w.f(false, true);
                        return;
                    default:
                        iq2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.h, k1f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, k1f.e(-1, -2, 80));
        kbb kbbVar = new kbb(getParentActivity(), null, 16, this.resourceProvider);
        this.r = kbbVar;
        kbbVar.d.setText(kh6.M0(2131747895, null));
        this.r.e.setText(kh6.M0(2131747894, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, k1f.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        Z(0);
        FrameLayout frameLayout2 = this.c;
        gq2 gq2Var = new gq2(this);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(frameLayout2, gq2Var);
        setBulletinDelegate(new zz((byte) 6));
        FrameLayout frameLayout3 = this.c;
        this.fragmentView = frameLayout3;
        return frameLayout3;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("community_id", 0L);
        getMessagesController().M0(Long.valueOf(this.b));
        this.s = getMessagesController().N0(this.b);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        fr2 fr2Var = this.w;
        dr2 dr2Var = fr2Var.i;
        if (dr2Var != null) {
            dr2Var.run();
        }
        fr2Var.i = null;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = vo2.f(0.125f, getThemedColor(nwb.d6), getThemedColor(nwb.G6));
            l61 l61Var = this.n;
            if (l61Var != null && f != this.x) {
                this.x = f;
                l61Var.setColor(f);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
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
        kbb kbbVar = this.r;
        if (f > 0.0f) {
            i3 = 0;
        }
        kbbVar.setVisibility(i3);
    }

    @Override
    public final void D(float f, int i) {
    }
}
