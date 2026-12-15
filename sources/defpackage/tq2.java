package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class tq2 extends e implements qb4 {
    public final on0 a;
    public long b;
    public FrameLayout c;
    public akc d;
    public q02 e;
    public LinearLayout f;
    public o61 h;
    public o61 n;
    public zcb r;
    public TLRPC.ChatFull s;
    public qr2 w;
    public int x;

    public tq2(Bundle bundle) {
        super(bundle);
        this.a = new on0(0, this, f73.h, 320L, false);
    }

    public final void a0(int i) {
        this.d.setPadding(0, 0, 0, bm.M(60.0f) + i);
        this.f.setPadding(bm.M(7.0f), 0, bm.M(7.0f), bm.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(bm.M(72.0f) + i);
    }

    public final void b0(kic kicVar) {
        Object obj = kicVar.H;
        if (obj instanceof oq2) {
            oq2 oq2Var = (oq2) obj;
            long j = oq2Var.a;
            TLRPC.Chat M0 = oj7.s1(this.currentAccount).M0(Long.valueOf(-j));
            TLRPC.User X1 = oj7.s1(this.currentAccount).X1(Long.valueOf(j));
            if (X1 != null) {
                presentFragment(gw1.da(X1.id));
            } else if (!bf2.t0(M0) && !bf2.j0(M0)) {
                new jq2(getParentActivity(), M0, new kc2(this, oq2Var, (byte) 19)).show();
            } else {
                presentFragment(gw1.da(-M0.id));
            }
        }
    }

    @Override
    public final View createView(Context context) {
        boolean z = true;
        setHasOwnBackground(true);
        qr2 qr2Var = new qr2(getParentActivity(), this.resourceProvider, m41.b0(this), this.currentAccount, this.b);
        this.w = qr2Var;
        qr2Var.h = new ekd(this);
        qr2Var.d();
        this.w.e();
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 3));
        this.actionBar.setTitle(ki6.M0(2131751854, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = gyb.U6;
        izb.h(i, null, frameLayout);
        akc akcVar = new akc(this, new la2(this, (byte) 9), new rq2(this), new p32(this, (byte) 28));
        this.d = akcVar;
        akcVar.setClipToPadding(false);
        akc akcVar2 = this.d;
        akcVar2.h3.r = false;
        akcVar2.y1();
        this.d.k(new y(this, (byte) 29));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, l3f.c(-1.0f, -1));
        q02 q02Var = new q02(context);
        this.e = q02Var;
        q02Var.setupColorKey(i);
        this.e.setFadeZoneBottom(bm.M(72.0f));
        this.e.setFadeHeightBottom(bm.M(24.0f));
        this.c.addView(this.e, l3f.g());
        this.c.addView(this.actionBar, l3f.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(bm.M(7.0f), 0, bm.M(7.0f), bm.M(12.0f));
        o61 o61Var = new o61(this.resourceProvider, context, true);
        this.n = o61Var;
        o61Var.e();
        o61 o61Var2 = this.n;
        int f = hp2.f(0.125f, getThemedColor(gyb.X5), getThemedColor(gyb.A6));
        this.x = f;
        o61Var2.setColor(f);
        this.n.setText(ki6.M0(2131751859, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final tq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                tq2 tq2Var = this.b;
                switch (b) {
                    case 0:
                        tq2Var.w.f(false, true);
                        return;
                    default:
                        tq2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.n, l3f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        o61 o61Var3 = new o61(this.resourceProvider, context, true);
        this.h = o61Var3;
        o61Var3.setText(ki6.M0(2131751861, null));
        this.h.f();
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final tq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                tq2 tq2Var = this.b;
                switch (b) {
                    case 0:
                        tq2Var.w.f(false, true);
                        return;
                    default:
                        tq2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.h, l3f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, l3f.e(-1, -2, 80));
        zcb zcbVar = new zcb(getParentActivity(), null, 16, this.resourceProvider);
        this.r = zcbVar;
        zcbVar.d.setText(ki6.M0(2131747871, null));
        this.r.e.setText(ki6.M0(2131747870, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, l3f.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        a0(0);
        FrameLayout frameLayout2 = this.c;
        rq2 rq2Var = new rq2(this);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(frameLayout2, rq2Var);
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
        qr2 qr2Var = this.w;
        or2 or2Var = qr2Var.i;
        if (or2Var != null) {
            or2Var.run();
        }
        qr2Var.i = null;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = hp2.f(0.125f, getThemedColor(gyb.X5), getThemedColor(gyb.A6));
            o61 o61Var = this.n;
            if (o61Var != null && f != this.x) {
                this.x = f;
                o61Var.setColor(f);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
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
        zcb zcbVar = this.r;
        if (f > 0.0f) {
            i3 = 0;
        }
        zcbVar.setVisibility(i3);
    }

    @Override
    public final void E(float f, int i) {
    }
}
