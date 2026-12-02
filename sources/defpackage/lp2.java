package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lp2 extends e implements y94 {
    public final qm0 a;
    public long b;
    public FrameLayout c;
    public vec d;
    public xz1 e;
    public LinearLayout f;
    public o51 h;
    public o51 n;
    public a8b r;
    public TLRPC.ChatFull s;
    public iq2 w;
    public int x;

    public lp2(Bundle bundle) {
        super(bundle);
        this.a = new qm0(0, this, q53.h, 320L, false);
    }

    public final void Z(int i) {
        this.d.setPadding(0, 0, 0, gl.M(60.0f) + i);
        this.f.setPadding(gl.M(7.0f), 0, gl.M(7.0f), gl.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(gl.M(72.0f) + i);
    }

    public final void a0(hdc hdcVar) {
        Object obj = hdcVar.H;
        if (obj instanceof gp2) {
            gp2 gp2Var = (gp2) obj;
            long j = gp2Var.a;
            TLRPC.Chat M0 = fg7.s1(this.currentAccount).M0(Long.valueOf(-j));
            TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(j));
            if (X1 != null) {
                presentFragment(ov1.ga(X1.id));
            } else if (!ae2.t0(M0) && !ae2.j0(M0)) {
                new bp2(getParentActivity(), M0, new kb2(this, gp2Var, (byte) 20)).show();
            } else {
                presentFragment(ov1.ga(-M0.id));
            }
        }
    }

    @Override
    public final View createView(Context context) {
        boolean z = true;
        setHasOwnBackground(true);
        iq2 iq2Var = new iq2(getParentActivity(), this.resourceProvider, p31.b0(this), this.currentAccount, this.b);
        this.w = iq2Var;
        iq2Var.h = new xl6(this, (byte) 20);
        iq2Var.d();
        this.w.e();
        this.actionBar.setBackButtonDrawable(new qd0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 2));
        this.actionBar.setTitle(ue6.M0(2131751852, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = etb.a7;
        cub.h(i, null, frameLayout);
        vec vecVar = new vec(this, new o92(this, (byte) 9), new jp2(this), new x22(this, (byte) 28));
        this.d = vecVar;
        vecVar.setClipToPadding(false);
        vec vecVar2 = this.d;
        vecVar2.g3.r = false;
        vecVar2.x1();
        this.d.j(new y(this, (byte) 29));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, vxe.c(-1.0f, -1));
        xz1 xz1Var = new xz1(context);
        this.e = xz1Var;
        xz1Var.setupColorKey(i);
        this.e.setFadeZoneBottom(gl.M(72.0f));
        this.e.setFadeHeightBottom(gl.M(24.0f));
        this.c.addView(this.e, vxe.g());
        this.c.addView(this.actionBar, vxe.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(gl.M(7.0f), 0, gl.M(7.0f), gl.M(12.0f));
        o51 o51Var = new o51(this.resourceProvider, context, true);
        this.n = o51Var;
        o51Var.e();
        o51 o51Var2 = this.n;
        int f = yn2.f(0.125f, getThemedColor(etb.d6), getThemedColor(etb.G6));
        this.x = f;
        o51Var2.setColor(f);
        this.n.setText(ue6.M0(2131751857, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final lp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lp2 lp2Var = this.b;
                switch (b) {
                    case 0:
                        lp2Var.w.f(false, true);
                        return;
                    default:
                        lp2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.n, vxe.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        o51 o51Var3 = new o51(this.resourceProvider, context, true);
        this.h = o51Var3;
        o51Var3.setText(ue6.M0(2131751859, null));
        this.h.f();
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final lp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lp2 lp2Var = this.b;
                switch (b) {
                    case 0:
                        lp2Var.w.f(false, true);
                        return;
                    default:
                        lp2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.h, vxe.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, vxe.e(-1, -2, 80));
        a8b a8bVar = new a8b(getParentActivity(), null, 16, this.resourceProvider);
        this.r = a8bVar;
        a8bVar.d.setText(ue6.M0(2131747943, null));
        this.r.e.setText(ue6.M0(2131747942, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, vxe.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        Z(0);
        FrameLayout frameLayout2 = this.c;
        jp2 jp2Var = new jp2(this);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(frameLayout2, jp2Var);
        setBulletinDelegate(new az((byte) 6));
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
        iq2 iq2Var = this.w;
        gq2 gq2Var = iq2Var.i;
        if (gq2Var != null) {
            gq2Var.run();
        }
        iq2Var.i = null;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = yn2.f(0.125f, getThemedColor(etb.d6), getThemedColor(etb.G6));
            o51 o51Var = this.n;
            if (o51Var != null && f != this.x) {
                this.x = f;
                o51Var.setColor(f);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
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
        a8b a8bVar = this.r;
        if (f > 0.0f) {
            i3 = 0;
        }
        a8bVar.setVisibility(i3);
    }

    @Override
    public final void D(float f, int i) {
    }
}
