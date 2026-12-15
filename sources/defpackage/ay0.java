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
public final class ay0 implements cw0 {
    public boolean a;
    public final Context b;
    public final yxb c;
    public final fy0 d;

    public ay0(fy0 fy0Var, Context context, yxb yxbVar) {
        this.d = fy0Var;
        this.b = context;
        this.c = yxbVar;
    }

    @Override
    public final ft0 A() {
        fy0 fy0Var = this.d;
        if (fy0Var.D0 == null) {
            ft0 ft0Var = new ft0(this.b);
            fy0Var.D0 = ft0Var;
            ft0Var.k = fy0Var.E.getWebView();
        }
        return fy0Var.D0;
    }

    @Override
    public final void a() {
        fy0 fy0Var = this.d;
        TLRPC.User X1 = lj7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J));
        u37 u37Var = new u37((byte) 9, false);
        u37Var.b = new yx0(this, (byte) 0);
        e41 V = new m41(fy0Var.r0, fy0Var.G).V(Arrays.asList(X1), bm.V2(hi6.a0(null, null, 2131753074, rlc.r(X1))), null, u37Var);
        V.j = 5000;
        V.k(true);
    }

    @Override
    public final void b() {
        this.d.m(true);
    }

    @Override
    public final void c() {
        fy0 fy0Var = this.d;
        if (fy0Var.F0 != null) {
            hz0 O = LaunchActivity.I1.O();
            if (O != null) {
                O.e(fy0Var.F0);
            }
            fy0Var.F0 = null;
        }
    }

    @Override
    public final void d(TLRPC.Document document) {
        fy0 fy0Var = this.d;
        new m41(fy0Var.r0, fy0Var.G).q(document, hi6.M0(2131753062, null)).k(true);
    }

    @Override
    public final void e(String str) {
        fy0 fy0Var = this.d;
        if (!fy0Var.o() && fy0Var.L == 0 && !this.a) {
            this.a = true;
            TLRPC.TL_messages_sendWebViewData tL_messages_sendWebViewData = new TLRPC.TL_messages_sendWebViewData();
            tL_messages_sendWebViewData.bot = lj7.s1(fy0Var.I).o1(fy0Var.J);
            tL_messages_sendWebViewData.random_id = Utilities.b.nextLong();
            tL_messages_sendWebViewData.button_text = fy0Var.O;
            tL_messages_sendWebViewData.data = str;
            ConnectionsManager.getInstance(fy0Var.I).sendRequest(tL_messages_sendWebViewData, new zx0(this, (byte) 0));
        }
    }

    @Override
    public final void f(ArrayList arrayList) {
        String G;
        int size = arrayList.size();
        fy0 fy0Var = this.d;
        if (size == 1) {
            G = hi6.a0(null, null, 2131752948, lj7.s1(fy0Var.I).A1(((Long) arrayList.get(0)).longValue(), false));
        } else {
            G = hi6.G(arrayList.size(), "BotSharedToMany", new Object[0]);
        }
        new m41(fy0Var.r0, fy0Var.G).Q(2131624029, 36, bm.V2(G)).k(true);
    }

    @Override
    public final String g(boolean z, boolean z2) {
        fy0 fy0Var = this.d;
        boolean z3 = fy0Var.f0;
        if (z3 == z) {
            if (!z3) {
                return null;
            }
            return "ALREADY_FULLSCREEN";
        }
        fy0Var.C(z, true, z2);
        return null;
    }

    @Override
    public final boolean h() {
        fy0 fy0Var = this.d;
        if (!fy0Var.o()) {
            if (py6.d0(fy0Var.I).l(fy0Var.J) || lj7.s1(fy0Var.I).V3.contains(Long.valueOf(fy0Var.J))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void i(boolean z) {
        int i;
        fy0 fy0Var = this.d;
        ImageView backButton = fy0Var.Y.getBackButton();
        fy0Var.y0 = z;
        if (z) {
            i = 2131231246;
        } else {
            i = 2131231275;
        }
        bm.O3(backButton, i);
        hr0 hr0Var = fy0Var.o0;
        if (hr0Var != null) {
            hr0Var.L = z;
            hr0Var.invalidate();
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
        fy0 fy0Var = this.d;
        by0 by0Var = fy0Var.n0;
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
        int totalHeight = by0Var.getTotalHeight();
        by0Var.e.d = obj;
        iq0.b(by0Var.f[1].l, obj, true);
        by0Var.invalidate();
        if (totalHeight != by0Var.getTotalHeight() && by0Var.r != null) {
            int totalHeight2 = by0Var.getTotalHeight();
            Runnable runnable = by0Var.r;
            if (totalHeight < totalHeight2) {
                bm.g3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (fy0Var.f0) {
            fy0Var.I();
            fy0Var.L();
        }
    }

    @Override
    public final void m(int i) {
        this.d.A(i, true);
    }

    @Override
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        fy0 fy0Var = this.d;
        wx0 wx0Var = fy0Var.x;
        ey0 ey0Var = fy0Var.f;
        e lastFragment = ((LaunchActivity) fy0Var.m0).N().getLastFragment();
        p pVar = null;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            bm.w1(ey0Var);
            de deVar = new de(3, null, fy0Var.getContext());
            deVar.r(150L);
            d7b.v(fy0Var.I, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new fd(deVar, (byte) 4), new y0(this, str, (byte) 8));
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            lj7.s1(fy0Var.I).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, lastFragment);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            wx0Var.d(wx0Var.getTopActionBarOffsetY() + (-wx0Var.getOffsetY()));
            bm.w1(ey0Var);
            y28 y28Var = new y28(this.b);
            y28Var.show();
            pVar.a1 = new cf(this, y28Var, str, (byte) 7);
            pVar.Z0 = this.c;
            y28Var.c(pVar);
        }
    }

    @Override
    public final void p(boolean z) {
        this.d.t(z);
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        fy0 fy0Var = this.d;
        by0 by0Var = fy0Var.n0;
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
        int totalHeight = by0Var.getTotalHeight();
        by0Var.e.c = obj;
        gq0[] gq0VarArr = by0Var.f;
        gq0VarArr[0].l.a();
        if (obj.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) obj.e);
            spannableStringBuilder.setSpan(new bn(obj.f, 1.4f, gq0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            gq0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            gq0VarArr[0].l.t(obj.e, true, true);
        }
        by0Var.invalidate();
        if (totalHeight != by0Var.getTotalHeight() && by0Var.r != null) {
            int totalHeight2 = by0Var.getTotalHeight();
            Runnable runnable = by0Var.r;
            if (totalHeight < totalHeight2) {
                bm.g3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (fy0Var.f0) {
            fy0Var.I();
            fy0Var.L();
        }
    }

    @Override
    public final void r(int i) {
        this.d.D(i, true);
    }

    @Override
    public final void s() {
        wx0 wx0Var = this.d.x;
        if (wx0Var.c) {
            return;
        }
        wx0Var.d(wx0Var.getTopActionBarOffsetY() + (-wx0Var.getOffsetY()));
    }

    @Override
    public final void t(boolean z) {
        this.d.d0 = z;
    }

    @Override
    public final void u(int i, int i2, boolean z) {
        fy0 fy0Var = this.d;
        fy0Var.w0 = i;
        fy0Var.y(i2, z, true);
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        fy0 fy0Var = this.d;
        if (isEmpty) {
            Activity activity = fy0Var.m0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                if (lastFragment instanceof gw1) {
                    ws1 ws1Var = ((gw1) lastFragment).a0;
                    ws1Var.setFieldText("@" + rlc.p(user) + " " + str);
                    fy0Var.m(false);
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
        om3 om3Var = new om3(bundle);
        bm.w1(fy0Var.f);
        y28 y28Var = new y28(this.b);
        om3Var.E2 = new mu((Object) this, (Object) user, (Object) y28Var, str, (byte) 2);
        y28Var.show();
        y28Var.c(om3Var);
    }

    @Override
    public final void w(boolean z) {
        fy0 fy0Var = this.d;
        yxb yxbVar = fy0Var.G;
        FrameLayout frameLayout = fy0Var.r0;
        TLRPC.User X1 = lj7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J));
        if (z) {
            u37 u37Var = new u37((byte) 9, false);
            hi6.M0(2131743443, null);
            u37Var.b = new yx0(this, (byte) 1);
            e41 V = new m41(frameLayout, yxbVar).V(Arrays.asList(X1), bm.V2(hi6.a0(null, null, 2131753032, rlc.r(X1))), null, u37Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        d37.s(null, null, 2131753034, new Object[]{rlc.r(X1)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) bm.G2(bm.l2(hi6.M0(2131753033, null), new yx0(this, (byte) 2)), true));
        e41 P = new m41(frameLayout, yxbVar).P(2131624012, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override
    public final void x(int i) {
        r(i);
    }

    @Override
    public final void y(boolean z) {
        wx0 wx0Var = this.d.x;
        if (wx0Var != null) {
            wx0Var.setAllowSwipes(z);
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
