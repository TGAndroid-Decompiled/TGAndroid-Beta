package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class qx0 implements tv0 {
    public boolean a;
    public final Context b;
    public final hvb c;
    public final vx0 d;

    public qx0(vx0 vx0Var, Context context, hvb hvbVar) {
        this.d = vx0Var;
        this.b = context;
        this.c = hvbVar;
    }

    @Override
    public final vs0 A() {
        vx0 vx0Var = this.d;
        if (vx0Var.D0 == null) {
            vs0 vs0Var = new vs0(this.b);
            vx0Var.D0 = vs0Var;
            vs0Var.k = vx0Var.E.getWebView();
        }
        return vx0Var.D0;
    }

    @Override
    public final void a() {
        vx0 vx0Var = this.d;
        TLRPC.User X1 = kh7.s1(vx0Var.I).X1(Long.valueOf(vx0Var.J));
        y17 y17Var = new y17((byte) 10, false);
        y17Var.b = new ox0(this, (byte) 0);
        u31 V = new c41(vx0Var.r0, vx0Var.G).V(Arrays.asList(X1), pl.U2(ag6.a0(null, null, 2131753072, bjc.r(X1))), null, y17Var);
        V.j = 5000;
        V.k(true);
    }

    @Override
    public final void b() {
        this.d.m(true);
    }

    @Override
    public final void c() {
        vx0 vx0Var = this.d;
        if (vx0Var.F0 != null) {
            xy0 O = LaunchActivity.H1.O();
            if (O != null) {
                O.e(vx0Var.F0);
            }
            vx0Var.F0 = null;
        }
    }

    @Override
    public final void d(TLRPC.Document document) {
        vx0 vx0Var = this.d;
        new c41(vx0Var.r0, vx0Var.G).q(document, ag6.M0(2131753060, null)).k(true);
    }

    @Override
    public final void e(String str) {
        vx0 vx0Var = this.d;
        if (!vx0Var.o() && vx0Var.L == 0 && !this.a) {
            this.a = true;
            TLRPC.TL_messages_sendWebViewData tL_messages_sendWebViewData = new TLRPC.TL_messages_sendWebViewData();
            tL_messages_sendWebViewData.bot = kh7.s1(vx0Var.I).o1(vx0Var.J);
            tL_messages_sendWebViewData.random_id = Utilities.b.nextLong();
            tL_messages_sendWebViewData.button_text = vx0Var.O;
            tL_messages_sendWebViewData.data = str;
            ConnectionsManager.getInstance(vx0Var.I).sendRequest(tL_messages_sendWebViewData, new px0(this, (byte) 0));
        }
    }

    @Override
    public final void f(ArrayList arrayList) {
        String G;
        int size = arrayList.size();
        vx0 vx0Var = this.d;
        if (size == 1) {
            G = ag6.a0(null, null, 2131752946, kh7.s1(vx0Var.I).A1(((Long) arrayList.get(0)).longValue(), false));
        } else {
            G = ag6.G(arrayList.size(), "BotSharedToMany", new Object[0]);
        }
        new c41(vx0Var.r0, vx0Var.G).Q(2131624029, 36, pl.U2(G)).k(true);
    }

    @Override
    public final String g(boolean z, boolean z2) {
        vx0 vx0Var = this.d;
        boolean z3 = vx0Var.f0;
        if (z3 == z) {
            if (!z3) {
                return null;
            }
            return "ALREADY_FULLSCREEN";
        }
        vx0Var.C(z, true, z2);
        return null;
    }

    @Override
    public final boolean h() {
        vx0 vx0Var = this.d;
        if (!vx0Var.o()) {
            if (sw6.d0(vx0Var.I).l(vx0Var.J) || kh7.s1(vx0Var.I).V3.contains(Long.valueOf(vx0Var.J))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void i(boolean z) {
        int i;
        vx0 vx0Var = this.d;
        ImageView backButton = vx0Var.Y.getBackButton();
        vx0Var.y0 = z;
        if (z) {
            i = 2131231246;
        } else {
            i = 2131231275;
        }
        pl.N3(backButton, i);
        wq0 wq0Var = vx0Var.o0;
        if (wq0Var != null) {
            wq0Var.L = z;
            wq0Var.invalidate();
        }
    }

    @Override
    public final void j() {
        z();
    }

    @Override
    public final void k(boolean z) {
        this.d.t0 = z;
    }

    @Override
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
        vx0 vx0Var = this.d;
        rx0 rx0Var = vx0Var.n0;
        ?? obj = new Object();
        obj.a = z;
        obj.b = z2;
        obj.c = z3;
        obj.d = z4;
        obj.e = str;
        obj.f = j;
        obj.g = i;
        obj.h = i2;
        obj.i = str2;
        int totalHeight = rx0Var.getTotalHeight();
        rx0Var.e.d = obj;
        xp0.b(rx0Var.f[1].l, obj, true);
        rx0Var.invalidate();
        if (totalHeight != rx0Var.getTotalHeight() && rx0Var.r != null) {
            int totalHeight2 = rx0Var.getTotalHeight();
            Runnable runnable = rx0Var.r;
            if (totalHeight < totalHeight2) {
                pl.f3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (vx0Var.f0) {
            vx0Var.I();
            vx0Var.L();
        }
    }

    @Override
    public final void m(int i) {
        this.d.A(i, true);
    }

    @Override
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        vx0 vx0Var = this.d;
        mx0 mx0Var = vx0Var.x;
        ux0 ux0Var = vx0Var.f;
        e lastFragment = ((LaunchActivity) vx0Var.m0).N().getLastFragment();
        p pVar = null;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            pl.v1(ux0Var);
            qd qdVar = new qd(3, null, vx0Var.getContext());
            qdVar.q(150L);
            o4b.v(vx0Var.I, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new cd(qdVar, (byte) 3), new y0(this, str, (byte) 7));
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            kh7.s1(vx0Var.I).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, lastFragment);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            mx0Var.d(mx0Var.getTopActionBarOffsetY() + (-mx0Var.getOffsetY()));
            pl.v1(ux0Var);
            r08 r08Var = new r08(this.b);
            r08Var.show();
            pVar.a1 = new qe(this, r08Var, str, (byte) 7);
            pVar.Z0 = this.c;
            r08Var.c(pVar);
        }
    }

    @Override
    public final void p(boolean z) {
        this.d.t(z);
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        vx0 vx0Var = this.d;
        rx0 rx0Var = vx0Var.n0;
        ?? obj = new Object();
        obj.a = z;
        obj.b = z2;
        obj.c = z3;
        obj.d = z4;
        obj.e = str;
        obj.f = j;
        obj.g = i;
        obj.h = i2;
        obj.i = null;
        int totalHeight = rx0Var.getTotalHeight();
        rx0Var.e.c = obj;
        vp0[] vp0VarArr = rx0Var.f;
        vp0VarArr[0].l.a();
        if (obj.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) obj.e);
            spannableStringBuilder.setSpan(new pm(obj.f, 1.4f, vp0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            vp0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            vp0VarArr[0].l.t(obj.e, true, true);
        }
        rx0Var.invalidate();
        if (totalHeight != rx0Var.getTotalHeight() && rx0Var.r != null) {
            int totalHeight2 = rx0Var.getTotalHeight();
            Runnable runnable = rx0Var.r;
            if (totalHeight < totalHeight2) {
                pl.f3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (vx0Var.f0) {
            vx0Var.I();
            vx0Var.L();
        }
    }

    @Override
    public final void r(int i) {
        this.d.D(i, true);
    }

    @Override
    public final void s() {
        mx0 mx0Var = this.d.x;
        if (mx0Var.c) {
            return;
        }
        mx0Var.d(mx0Var.getTopActionBarOffsetY() + (-mx0Var.getOffsetY()));
    }

    @Override
    public final void t(boolean z) {
        this.d.d0 = z;
    }

    @Override
    public final void u(int i, int i2, boolean z) {
        vx0 vx0Var = this.d;
        vx0Var.w0 = i;
        vx0Var.y(i2, z, true);
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        vx0 vx0Var = this.d;
        if (isEmpty) {
            Activity activity = vx0Var.m0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                if (lastFragment instanceof bw1) {
                    ns1 ns1Var = ((bw1) lastFragment).a0;
                    ns1Var.setFieldText("@" + bjc.p(user) + " " + str);
                    vx0Var.m(false);
                    return;
                }
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("dialogsType", 14);
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("allowGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowMegagroups", arrayList.contains("groups"));
        bundle.putBoolean("allowLegacyGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowUsers", arrayList.contains("users"));
        bundle.putBoolean("allowChannels", arrayList.contains("channels"));
        bundle.putBoolean("allowBots", arrayList.contains("bots"));
        rl3 rl3Var = new rl3(bundle);
        pl.v1(vx0Var.f);
        r08 r08Var = new r08(this.b);
        rl3Var.E2 = new bu((Object) this, (Object) user, (Object) r08Var, str, (byte) 2);
        r08Var.show();
        r08Var.c(rl3Var);
    }

    @Override
    public final void w(boolean z) {
        vx0 vx0Var = this.d;
        hvb hvbVar = vx0Var.G;
        FrameLayout frameLayout = vx0Var.r0;
        TLRPC.User X1 = kh7.s1(vx0Var.I).X1(Long.valueOf(vx0Var.J));
        if (z) {
            y17 y17Var = new y17((byte) 10, false);
            ag6.M0(2131743481, null);
            y17Var.b = new ox0(this, (byte) 1);
            u31 V = new c41(frameLayout, hvbVar).V(Arrays.asList(X1), pl.U2(ag6.a0(null, null, 2131753030, bjc.r(X1))), null, y17Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        wx6.t(null, null, 2131753032, new Object[]{bjc.r(X1)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) pl.F2(pl.k2(ag6.M0(2131753031, null), new ox0(this, (byte) 2)), true));
        u31 P = new c41(frameLayout, hvbVar).P(2131624012, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override
    public final void x(int i) {
        r(i);
    }

    @Override
    public final void y(boolean z) {
        mx0 mx0Var = this.d.x;
        if (mx0Var != null) {
            mx0Var.setAllowSwipes(z);
        }
    }

    @Override
    public final void z() {
        this.d.m(false);
    }

    @Override
    public final void o(int i, boolean z) {
    }
}
