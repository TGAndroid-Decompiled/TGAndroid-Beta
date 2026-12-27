package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class us2 extends e implements ag4 {
    public final bp0 a;
    public long b;
    public FrameLayout c;
    public cee d;
    public i22 e;
    public LinearLayout f;
    public z71 h;
    public z71 n;
    public hmb r;
    public TLRPC.ChatFull s;
    public qt2 w;
    public int x;

    public us2(Bundle bundle) {
        super(bundle);
        this.a = new bp0(0, this, d93.h, 320L, false);
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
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
        hmb hmbVar = this.r;
        if (f > 0.0f) {
            i3 = 0;
        }
        hmbVar.setVisibility(i3);
    }

    @Override
    public final View createView(Context context) {
        boolean z = true;
        setHasOwnBackground(true);
        qt2 qt2Var = new qt2(getParentActivity(), this.resourceProvider, x51.b0(this), this.currentAccount, this.b);
        this.w = qt2Var;
        qt2Var.h = new kb5(this);
        qt2Var.d();
        this.w.e();
        this.actionBar.setBackButtonDrawable(new yf0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 3));
        this.actionBar.setTitle(qo6.M0(2131751818, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = ord.U6;
        qsd.h(i, null, frameLayout);
        cee ceeVar = new cee(this, new hc2(this, (byte) 9), new rs2(this), new yr2(this, (byte) 1));
        this.d = ceeVar;
        ceeVar.setClipToPadding(false);
        cee ceeVar2 = this.d;
        ceeVar2.j3.r = false;
        ceeVar2.z1();
        this.d.l(new ts2(this, (byte) 0));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, tzg.c(-1.0f, -1));
        i22 i22Var = new i22(context);
        this.e = i22Var;
        i22Var.setupColorKey(i);
        this.e.setFadeZoneBottom(an.M(72.0f));
        this.e.setFadeHeightBottom(an.M(24.0f));
        this.c.addView(this.e, tzg.g());
        this.c.addView(this.actionBar, tzg.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(an.M(7.0f), 0, an.M(7.0f), an.M(12.0f));
        z71 z71Var = new z71(this.resourceProvider, context, true);
        this.n = z71Var;
        z71Var.e();
        z71 z71Var2 = this.n;
        int f = gr2.f(0.125f, getThemedColor(ord.X5), getThemedColor(ord.A6));
        this.x = f;
        z71Var2.setColor(f);
        this.n.setText(qo6.M0(2131751823, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final us2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                us2 us2Var = this.b;
                switch (b) {
                    case 0:
                        us2Var.w.f(false, true);
                        return;
                    default:
                        us2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.n, tzg.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        z71 z71Var3 = new z71(this.resourceProvider, context, true);
        this.h = z71Var3;
        z71Var3.setText(qo6.M0(2131751825, null));
        this.h.f();
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final us2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                us2 us2Var = this.b;
                switch (b) {
                    case 0:
                        us2Var.w.f(false, true);
                        return;
                    default:
                        us2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.h, tzg.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, tzg.e(-1, -2, 80));
        hmb hmbVar = new hmb(getParentActivity(), null, 16, this.resourceProvider);
        this.r = hmbVar;
        hmbVar.d.setText(qo6.M0(2131747794, null));
        this.r.e.setText(qo6.M0(2131747793, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, tzg.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        h0(0);
        FrameLayout frameLayout2 = this.c;
        rs2 rs2Var = new rs2(this);
        WeakHashMap weakHashMap = sne.a;
        kne.i(frameLayout2, rs2Var);
        setBulletinDelegate(new d10((byte) 5));
        FrameLayout frameLayout3 = this.c;
        this.fragmentView = frameLayout3;
        return frameLayout3;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void h0(int i) {
        this.d.setPadding(0, 0, 0, an.M(60.0f) + i);
        this.f.setPadding(an.M(7.0f), 0, an.M(7.0f), an.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(an.M(72.0f) + i);
    }

    public final void i0(lce lceVar) {
        Object obj = lceVar.H;
        if (obj instanceof os2) {
            os2 os2Var = (os2) obj;
            long j = os2Var.a;
            TLRPC.Chat O0 = kq7.w1(this.currentAccount).O0(Long.valueOf(-j));
            TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(j));
            if (b2 != null) {
                presentFragment(rx1.ra(b2.id));
            } else if (!yg2.t0(O0) && !yg2.j0(O0)) {
                new js2(getParentActivity(), O0, new ce2(this, os2Var, (byte) 21)).show();
            } else {
                presentFragment(rx1.ra(-O0.id));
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
        qt2 qt2Var = this.w;
        ot2 ot2Var = qt2Var.i;
        if (ot2Var != null) {
            ot2Var.run();
        }
        qt2Var.i = null;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = gr2.f(0.125f, getThemedColor(ord.X5), getThemedColor(ord.A6));
            z71 z71Var = this.n;
            if (z71Var != null && f != this.x) {
                this.x = f;
                z71Var.setColor(f);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void e0(float f, int i) {
    }
}
