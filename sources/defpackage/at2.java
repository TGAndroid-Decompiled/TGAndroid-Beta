package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class at2 extends e implements fg4 {
    public final ep0 a;
    public long b;
    public FrameLayout c;
    public ptc d;
    public n22 e;
    public LinearLayout f;
    public d81 h;
    public d81 n;
    public plb r;
    public TLRPC.ChatFull s;
    public wt2 w;
    public int x;

    public at2(Bundle bundle) {
        super(bundle);
        this.a = new ep0(0, this, k93.h, 320L, false);
    }

    @Override
    public final View createView(Context context) {
        boolean z = true;
        setHasOwnBackground(true);
        wt2 wt2Var = new wt2(getParentActivity(), this.resourceProvider, b61.b0(this), this.currentAccount, this.b);
        this.w = wt2Var;
        wt2Var.h = new m3a(this, (byte) 24);
        wt2Var.d();
        this.w.e();
        this.actionBar.setBackButtonDrawable(new ag0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 3));
        this.actionBar.setTitle(uo6.M0(2131751818, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = d7c.U6;
        f8c.h(i, null, frameLayout);
        ptc ptcVar = new ptc(this, new nc2(this, (byte) 9), new xs2(this), new es2(this, (byte) 1));
        this.d = ptcVar;
        ptcVar.setClipToPadding(false);
        ptc ptcVar2 = this.d;
        ptcVar2.j3.r = false;
        ptcVar2.z1();
        this.d.l(new zs2(this, (byte) 0));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, eff.c(-1.0f, -1));
        n22 n22Var = new n22(context);
        this.e = n22Var;
        n22Var.setupColorKey(i);
        this.e.setFadeZoneBottom(cn.M(72.0f));
        this.e.setFadeHeightBottom(cn.M(24.0f));
        this.c.addView(this.e, eff.g());
        this.c.addView(this.actionBar, eff.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(cn.M(7.0f), 0, cn.M(7.0f), cn.M(12.0f));
        d81 d81Var = new d81(this.resourceProvider, context, true);
        this.n = d81Var;
        d81Var.e();
        d81 d81Var2 = this.n;
        int f = mr2.f(0.125f, getThemedColor(d7c.X5), getThemedColor(d7c.A6));
        this.x = f;
        d81Var2.setColor(f);
        this.n.setText(uo6.M0(2131751823, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final at2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                at2 at2Var = this.b;
                switch (b) {
                    case 0:
                        at2Var.w.f(false, true);
                        return;
                    default:
                        at2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.n, eff.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        d81 d81Var3 = new d81(this.resourceProvider, context, true);
        this.h = d81Var3;
        d81Var3.setText(uo6.M0(2131751825, null));
        this.h.f();
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final at2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                at2 at2Var = this.b;
                switch (b) {
                    case 0:
                        at2Var.w.f(false, true);
                        return;
                    default:
                        at2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.h, eff.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, eff.e(-1, -2, 80));
        plb plbVar = new plb(getParentActivity(), null, 16, this.resourceProvider);
        this.r = plbVar;
        plbVar.d.setText(uo6.M0(2131747794, null));
        this.r.e.setText(uo6.M0(2131747793, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, eff.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        g0(0);
        FrameLayout frameLayout2 = this.c;
        xs2 xs2Var = new xs2(this);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(frameLayout2, xs2Var);
        setBulletinDelegate(new f10((byte) 5));
        FrameLayout frameLayout3 = this.c;
        this.fragmentView = frameLayout3;
        return frameLayout3;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void g0(int i) {
        this.d.setPadding(0, 0, 0, cn.M(60.0f) + i);
        this.f.setPadding(cn.M(7.0f), 0, cn.M(7.0f), cn.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(cn.M(72.0f) + i);
    }

    public final void h0(yrc yrcVar) {
        Object obj = yrcVar.H;
        if (obj instanceof us2) {
            us2 us2Var = (us2) obj;
            long j = us2Var.a;
            TLRPC.Chat O0 = cq7.w1(this.currentAccount).O0(Long.valueOf(-j));
            TLRPC.User b2 = cq7.w1(this.currentAccount).b2(Long.valueOf(j));
            if (b2 != null) {
                presentFragment(wx1.oa(b2.id));
            } else if (!fh2.t0(O0) && !fh2.j0(O0)) {
                new ps2(getParentActivity(), O0, new je2(this, us2Var, (byte) 21)).show();
            } else {
                presentFragment(wx1.oa(-O0.id));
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
        wt2 wt2Var = this.w;
        ut2 ut2Var = wt2Var.i;
        if (ut2Var != null) {
            ut2Var.run();
        }
        wt2Var.i = null;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = mr2.f(0.125f, getThemedColor(d7c.X5), getThemedColor(d7c.A6));
            d81 d81Var = this.n;
            if (d81Var != null && f != this.x) {
                this.x = f;
                d81Var.setColor(f);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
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
        plb plbVar = this.r;
        if (f > 0.0f) {
            i3 = 0;
        }
        plbVar.setVisibility(i3);
    }

    @Override
    public final void u0(float f, int i) {
    }
}
