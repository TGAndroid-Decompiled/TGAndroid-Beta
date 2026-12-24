package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ct2 extends e implements hg4 {
    public final fp0 a;
    public long b;
    public FrameLayout c;
    public yuc d;
    public p22 e;
    public LinearLayout f;
    public f81 h;
    public f81 n;
    public omb r;
    public TLRPC.ChatFull s;
    public yt2 w;
    public int x;

    public ct2(Bundle bundle) {
        super(bundle);
        this.a = new fp0(0, this, m93.h, 320L, false);
    }

    @Override
    public final View createView(Context context) {
        boolean z = true;
        setHasOwnBackground(true);
        yt2 yt2Var = new yt2(getParentActivity(), this.resourceProvider, d61.b0(this), this.currentAccount, this.b);
        this.w = yt2Var;
        yt2Var.h = new n4a(this, (byte) 24);
        yt2Var.d();
        this.w.e();
        this.actionBar.setBackButtonDrawable(new ag0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 3));
        this.actionBar.setTitle(xo6.M0(2131751818, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = l8c.U6;
        n9c.h(i, null, frameLayout);
        yuc yucVar = new yuc(this, new pc2(this, (byte) 9), new zs2(this), new gs2(this, (byte) 1));
        this.d = yucVar;
        yucVar.setClipToPadding(false);
        yuc yucVar2 = this.d;
        yucVar2.j3.r = false;
        yucVar2.z1();
        this.d.l(new bt2(this, (byte) 0));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, mgf.c(-1.0f, -1));
        p22 p22Var = new p22(context);
        this.e = p22Var;
        p22Var.setupColorKey(i);
        this.e.setFadeZoneBottom(cn.M(72.0f));
        this.e.setFadeHeightBottom(cn.M(24.0f));
        this.c.addView(this.e, mgf.g());
        this.c.addView(this.actionBar, mgf.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(cn.M(7.0f), 0, cn.M(7.0f), cn.M(12.0f));
        f81 f81Var = new f81(this.resourceProvider, context, true);
        this.n = f81Var;
        f81Var.e();
        f81 f81Var2 = this.n;
        int f = or2.f(0.125f, getThemedColor(l8c.X5), getThemedColor(l8c.A6));
        this.x = f;
        f81Var2.setColor(f);
        this.n.setText(xo6.M0(2131751823, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final ct2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ct2 ct2Var = this.b;
                switch (b) {
                    case 0:
                        ct2Var.w.f(false, true);
                        return;
                    default:
                        ct2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.n, mgf.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        f81 f81Var3 = new f81(this.resourceProvider, context, true);
        this.h = f81Var3;
        f81Var3.setText(xo6.M0(2131751825, null));
        this.h.f();
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final ct2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ct2 ct2Var = this.b;
                switch (b) {
                    case 0:
                        ct2Var.w.f(false, true);
                        return;
                    default:
                        ct2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.h, mgf.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, mgf.e(-1, -2, 80));
        omb ombVar = new omb(getParentActivity(), null, 16, this.resourceProvider);
        this.r = ombVar;
        ombVar.d.setText(xo6.M0(2131747791, null));
        this.r.e.setText(xo6.M0(2131747790, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, mgf.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        g0(0);
        FrameLayout frameLayout2 = this.c;
        zs2 zs2Var = new zs2(this);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(frameLayout2, zs2Var);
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

    public final void h0(htc htcVar) {
        Object obj = htcVar.H;
        if (obj instanceof ws2) {
            ws2 ws2Var = (ws2) obj;
            long j = ws2Var.a;
            TLRPC.Chat N0 = pq7.v1(this.currentAccount).N0(Long.valueOf(-j));
            TLRPC.User a2 = pq7.v1(this.currentAccount).a2(Long.valueOf(j));
            if (a2 != null) {
                presentFragment(yx1.na(a2.id));
            } else if (!hh2.t0(N0) && !hh2.j0(N0)) {
                new rs2(getParentActivity(), N0, new ke2(this, ws2Var, (byte) 21)).show();
            } else {
                presentFragment(yx1.na(-N0.id));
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
        getMessagesController().N0(Long.valueOf(this.b));
        this.s = getMessagesController().O0(this.b);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt2 yt2Var = this.w;
        wt2 wt2Var = yt2Var.i;
        if (wt2Var != null) {
            wt2Var.run();
        }
        yt2Var.i = null;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = or2.f(0.125f, getThemedColor(l8c.X5), getThemedColor(l8c.A6));
            f81 f81Var = this.n;
            if (f81Var != null && f != this.x) {
                this.x = f;
                f81Var.setColor(f);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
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
        omb ombVar = this.r;
        if (f > 0.0f) {
            i3 = 0;
        }
        ombVar.setVisibility(i3);
    }

    @Override
    public final void v0(float f, int i) {
    }
}
