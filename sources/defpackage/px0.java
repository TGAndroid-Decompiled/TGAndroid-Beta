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
public final class px0 implements sv0 {
    public boolean a;
    public final Context b;
    public final rtb c;
    public final ux0 d;

    public px0(ux0 ux0Var, Context context, rtb rtbVar) {
        this.d = ux0Var;
        this.b = context;
        this.c = rtbVar;
    }

    @Override
    public final us0 A() {
        ux0 ux0Var = this.d;
        if (ux0Var.D0 == null) {
            us0 us0Var = new us0(this.b);
            ux0Var.D0 = us0Var;
            us0Var.k = ux0Var.E.getWebView();
        }
        return ux0Var.D0;
    }

    @Override
    public final void a() {
        ux0 ux0Var = this.d;
        TLRPC.User X1 = yg7.s1(ux0Var.I).X1(Long.valueOf(ux0Var.J));
        m17 m17Var = new m17((byte) 10, false);
        m17Var.b = new nx0(this, (byte) 0);
        t31 V = new b41(ux0Var.r0, ux0Var.G).V(Arrays.asList(X1), ol.T2(of6.a0(null, null, 2131753072, lhc.r(X1))), null, m17Var);
        V.j = 5000;
        V.k(true);
    }

    @Override
    public final void b() {
        this.d.m(true);
    }

    @Override
    public final void c() {
        ux0 ux0Var = this.d;
        if (ux0Var.F0 != null) {
            wy0 O = LaunchActivity.H1.O();
            if (O != null) {
                O.e(ux0Var.F0);
            }
            ux0Var.F0 = null;
        }
    }

    @Override
    public final void d(TLRPC.Document document) {
        ux0 ux0Var = this.d;
        new b41(ux0Var.r0, ux0Var.G).q(document, of6.M0(2131753060, null)).k(true);
    }

    @Override
    public final void e(String str) {
        ux0 ux0Var = this.d;
        if (!ux0Var.o() && ux0Var.L == 0 && !this.a) {
            this.a = true;
            TLRPC.TL_messages_sendWebViewData tL_messages_sendWebViewData = new TLRPC.TL_messages_sendWebViewData();
            tL_messages_sendWebViewData.bot = yg7.s1(ux0Var.I).o1(ux0Var.J);
            tL_messages_sendWebViewData.random_id = Utilities.b.nextLong();
            tL_messages_sendWebViewData.button_text = ux0Var.O;
            tL_messages_sendWebViewData.data = str;
            ConnectionsManager.getInstance(ux0Var.I).sendRequest(tL_messages_sendWebViewData, new ox0(this, (byte) 0));
        }
    }

    @Override
    public final void f(ArrayList arrayList) {
        String G;
        int size = arrayList.size();
        ux0 ux0Var = this.d;
        if (size == 1) {
            G = of6.a0(null, null, 2131752946, yg7.s1(ux0Var.I).A1(((Long) arrayList.get(0)).longValue(), false));
        } else {
            G = of6.G(arrayList.size(), "BotSharedToMany", new Object[0]);
        }
        new b41(ux0Var.r0, ux0Var.G).Q(2131624029, 36, ol.T2(G)).k(true);
    }

    @Override
    public final String g(boolean z, boolean z2) {
        ux0 ux0Var = this.d;
        boolean z3 = ux0Var.f0;
        if (z3 == z) {
            if (!z3) {
                return null;
            }
            return "ALREADY_FULLSCREEN";
        }
        ux0Var.C(z, true, z2);
        return null;
    }

    @Override
    public final boolean h() {
        ux0 ux0Var = this.d;
        if (!ux0Var.o()) {
            if (gw6.d0(ux0Var.I).l(ux0Var.J) || yg7.s1(ux0Var.I).T3.contains(Long.valueOf(ux0Var.J))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void i(boolean z) {
        int i;
        ux0 ux0Var = this.d;
        ImageView backButton = ux0Var.Y.getBackButton();
        ux0Var.y0 = z;
        if (z) {
            i = 2131231246;
        } else {
            i = 2131231275;
        }
        ol.M3(backButton, i);
        vq0 vq0Var = ux0Var.o0;
        if (vq0Var != null) {
            vq0Var.L = z;
            vq0Var.invalidate();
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
        ux0 ux0Var = this.d;
        qx0 qx0Var = ux0Var.n0;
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
        int totalHeight = qx0Var.getTotalHeight();
        qx0Var.e.d = obj;
        wp0.b(qx0Var.f[1].l, obj, true);
        qx0Var.invalidate();
        if (totalHeight != qx0Var.getTotalHeight() && qx0Var.r != null) {
            int totalHeight2 = qx0Var.getTotalHeight();
            Runnable runnable = qx0Var.r;
            if (totalHeight < totalHeight2) {
                ol.e3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (ux0Var.f0) {
            ux0Var.I();
            ux0Var.L();
        }
    }

    @Override
    public final void m(int i) {
        this.d.A(i, true);
    }

    @Override
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        ux0 ux0Var = this.d;
        lx0 lx0Var = ux0Var.x;
        tx0 tx0Var = ux0Var.f;
        e lastFragment = ((LaunchActivity) ux0Var.m0).N().getLastFragment();
        p pVar = null;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            ol.u1(tx0Var);
            pd pdVar = new pd(3, null, ux0Var.getContext());
            pdVar.q(150L);
            b3b.v(ux0Var.I, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new bd(pdVar, (byte) 3), new y0(this, str, (byte) 7));
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            yg7.s1(ux0Var.I).i4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, lastFragment);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            lx0Var.d(lx0Var.getTopActionBarOffsetY() + (-lx0Var.getOffsetY()));
            ol.u1(tx0Var);
            iz7 iz7Var = new iz7(this.b);
            iz7Var.show();
            pVar.a1 = new pe(this, iz7Var, str, (byte) 7);
            pVar.Z0 = this.c;
            iz7Var.c(pVar);
        }
    }

    @Override
    public final void p(boolean z) {
        this.d.t(z);
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        ux0 ux0Var = this.d;
        qx0 qx0Var = ux0Var.n0;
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
        int totalHeight = qx0Var.getTotalHeight();
        qx0Var.e.c = obj;
        up0[] up0VarArr = qx0Var.f;
        up0VarArr[0].l.a();
        if (obj.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) obj.e);
            spannableStringBuilder.setSpan(new om(obj.f, 1.4f, up0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            up0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            up0VarArr[0].l.t(obj.e, true, true);
        }
        qx0Var.invalidate();
        if (totalHeight != qx0Var.getTotalHeight() && qx0Var.r != null) {
            int totalHeight2 = qx0Var.getTotalHeight();
            Runnable runnable = qx0Var.r;
            if (totalHeight < totalHeight2) {
                ol.e3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (ux0Var.f0) {
            ux0Var.I();
            ux0Var.L();
        }
    }

    @Override
    public final void r(int i) {
        this.d.D(i, true);
    }

    @Override
    public final void s() {
        lx0 lx0Var = this.d.x;
        if (lx0Var.c) {
            return;
        }
        lx0Var.d(lx0Var.getTopActionBarOffsetY() + (-lx0Var.getOffsetY()));
    }

    @Override
    public final void t(boolean z) {
        this.d.d0 = z;
    }

    @Override
    public final void u(int i, int i2, boolean z) {
        ux0 ux0Var = this.d;
        ux0Var.w0 = i;
        ux0Var.y(i2, z, true);
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        ux0 ux0Var = this.d;
        if (isEmpty) {
            Activity activity = ux0Var.m0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                if (lastFragment instanceof bw1) {
                    ns1 ns1Var = ((bw1) lastFragment).a0;
                    ns1Var.setFieldText("@" + lhc.p(user) + " " + str);
                    ux0Var.m(false);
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
        ol.u1(ux0Var.f);
        iz7 iz7Var = new iz7(this.b);
        rl3Var.E2 = new au((Object) this, (Object) user, (Object) iz7Var, str, (byte) 2);
        iz7Var.show();
        iz7Var.c(rl3Var);
    }

    @Override
    public final void w(boolean z) {
        ux0 ux0Var = this.d;
        rtb rtbVar = ux0Var.G;
        FrameLayout frameLayout = ux0Var.r0;
        TLRPC.User X1 = yg7.s1(ux0Var.I).X1(Long.valueOf(ux0Var.J));
        if (z) {
            m17 m17Var = new m17((byte) 10, false);
            of6.M0(2131743526, null);
            m17Var.b = new nx0(this, (byte) 1);
            t31 V = new b41(frameLayout, rtbVar).V(Arrays.asList(X1), ol.T2(of6.a0(null, null, 2131753030, lhc.r(X1))), null, m17Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        my6.s(null, null, 2131753032, new Object[]{lhc.r(X1)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) ol.E2(ol.j2(of6.M0(2131753031, null), new nx0(this, (byte) 2)), true));
        t31 P = new b41(frameLayout, rtbVar).P(2131624012, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override
    public final void x(int i) {
        r(i);
    }

    @Override
    public final void y(boolean z) {
        lx0 lx0Var = this.d.x;
        if (lx0Var != null) {
            lx0Var.setAllowSwipes(z);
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
