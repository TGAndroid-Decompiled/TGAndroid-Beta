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
public final class rx0 implements uv0 {
    public boolean a;
    public final Context b;
    public final wqb c;
    public final wx0 d;

    public rx0(wx0 wx0Var, Context context, wqb wqbVar) {
        this.d = wx0Var;
        this.b = context;
        this.c = wqbVar;
    }

    @Override
    public final xs0 A() {
        wx0 wx0Var = this.d;
        if (wx0Var.D0 == null) {
            xs0 xs0Var = new xs0(this.b);
            wx0Var.D0 = xs0Var;
            xs0Var.k = wx0Var.E.getWebView();
        }
        return wx0Var.D0;
    }

    @Override
    public final void a() {
        wx0 wx0Var = this.d;
        TLRPC.User Y1 = ye7.t1(wx0Var.I).Y1(Long.valueOf(wx0Var.J));
        si2 si2Var = new si2((byte) 12, false);
        si2Var.b = new px0(this, (byte) 0);
        v31 V = new d41(wx0Var.r0, wx0Var.G).V(Arrays.asList(Y1), hm.S2(nd6.a0(null, null, 2131753048, nec.r(Y1))), null, si2Var);
        V.j = 5000;
        V.k(true);
    }

    @Override
    public final void b() {
        this.d.m(true);
    }

    @Override
    public final void c() {
        wx0 wx0Var = this.d;
        if (wx0Var.F0 != null) {
            yy0 O = LaunchActivity.H1.O();
            if (O != null) {
                O.e(wx0Var.F0);
            }
            wx0Var.F0 = null;
        }
    }

    @Override
    public final void d(TLRPC.Document document) {
        wx0 wx0Var = this.d;
        new d41(wx0Var.r0, wx0Var.G).q(document, nd6.M0(2131753036, null)).k(true);
    }

    @Override
    public final void e(String str) {
        wx0 wx0Var = this.d;
        if (!wx0Var.o() && wx0Var.L == 0 && !this.a) {
            this.a = true;
            TLRPC.TL_messages_sendWebViewData tL_messages_sendWebViewData = new TLRPC.TL_messages_sendWebViewData();
            tL_messages_sendWebViewData.bot = ye7.t1(wx0Var.I).p1(wx0Var.J);
            tL_messages_sendWebViewData.random_id = Utilities.b.nextLong();
            tL_messages_sendWebViewData.button_text = wx0Var.O;
            tL_messages_sendWebViewData.data = str;
            ConnectionsManager.getInstance(wx0Var.I).sendRequest(tL_messages_sendWebViewData, new qx0(this, (byte) 0));
        }
    }

    @Override
    public final void f(ArrayList arrayList) {
        String G;
        int size = arrayList.size();
        wx0 wx0Var = this.d;
        if (size == 1) {
            G = nd6.a0(null, null, 2131752922, ye7.t1(wx0Var.I).B1(((Long) arrayList.get(0)).longValue(), false));
        } else {
            G = nd6.G(arrayList.size(), "BotSharedToMany", new Object[0]);
        }
        new d41(wx0Var.r0, wx0Var.G).Q(2131624029, 36, hm.S2(G)).k(true);
    }

    @Override
    public final String g(boolean z, boolean z2) {
        wx0 wx0Var = this.d;
        boolean z3 = wx0Var.f0;
        if (z3 == z) {
            if (!z3) {
                return null;
            }
            return "ALREADY_FULLSCREEN";
        }
        wx0Var.C(z, true, z2);
        return null;
    }

    @Override
    public final boolean h() {
        wx0 wx0Var = this.d;
        if (!wx0Var.o()) {
            if (iu6.d0(wx0Var.I).l(wx0Var.J) || ye7.t1(wx0Var.I).T3.contains(Long.valueOf(wx0Var.J))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void i(boolean z) {
        int i;
        wx0 wx0Var = this.d;
        ImageView backButton = wx0Var.Y.getBackButton();
        wx0Var.y0 = z;
        if (z) {
            i = 2131231244;
        } else {
            i = 2131231273;
        }
        hm.L3(backButton, i);
        yq0 yq0Var = wx0Var.o0;
        if (yq0Var != null) {
            yq0Var.L = z;
            yq0Var.invalidate();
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
        wx0 wx0Var = this.d;
        sx0 sx0Var = wx0Var.n0;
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
        int totalHeight = sx0Var.getTotalHeight();
        sx0Var.e.d = obj;
        zp0.b(sx0Var.f[1].l, obj, true);
        sx0Var.invalidate();
        if (totalHeight != sx0Var.getTotalHeight() && sx0Var.r != null) {
            int totalHeight2 = sx0Var.getTotalHeight();
            Runnable runnable = sx0Var.r;
            if (totalHeight < totalHeight2) {
                hm.d3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (wx0Var.f0) {
            wx0Var.I();
            wx0Var.L();
        }
    }

    @Override
    public final void m(int i) {
        this.d.A(i, true);
    }

    @Override
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        wx0 wx0Var = this.d;
        nx0 nx0Var = wx0Var.x;
        vx0 vx0Var = wx0Var.f;
        e lastFragment = ((LaunchActivity) wx0Var.m0).N().getLastFragment();
        p pVar = null;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            hm.t1(vx0Var);
            ie ieVar = new ie(3, null, wx0Var.getContext());
            ieVar.q(150L);
            e0b.v(wx0Var.I, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new ud(ieVar, (byte) 3), new y0(this, str, (byte) 8));
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            ye7.t1(wx0Var.I).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, lastFragment);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            nx0Var.d(nx0Var.getTopActionBarOffsetY() + (-nx0Var.getOffsetY()));
            hm.t1(vx0Var);
            rw7 rw7Var = new rw7(this.b);
            rw7Var.show();
            pVar.a1 = new jf(this, rw7Var, str, (byte) 7);
            pVar.Z0 = this.c;
            rw7Var.c(pVar);
        }
    }

    @Override
    public final void p(boolean z) {
        this.d.t(z);
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        wx0 wx0Var = this.d;
        sx0 sx0Var = wx0Var.n0;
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
        int totalHeight = sx0Var.getTotalHeight();
        sx0Var.e.c = obj;
        xp0[] xp0VarArr = sx0Var.f;
        xp0VarArr[0].l.a();
        if (obj.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) obj.e);
            spannableStringBuilder.setSpan(new hn(obj.f, 1.4f, xp0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            xp0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            xp0VarArr[0].l.t(obj.e, true, true);
        }
        sx0Var.invalidate();
        if (totalHeight != sx0Var.getTotalHeight() && sx0Var.r != null) {
            int totalHeight2 = sx0Var.getTotalHeight();
            Runnable runnable = sx0Var.r;
            if (totalHeight < totalHeight2) {
                hm.d3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (wx0Var.f0) {
            wx0Var.I();
            wx0Var.L();
        }
    }

    @Override
    public final void r(int i) {
        this.d.D(i, true);
    }

    @Override
    public final void s() {
        nx0 nx0Var = this.d.x;
        if (nx0Var.c) {
            return;
        }
        nx0Var.d(nx0Var.getTopActionBarOffsetY() + (-nx0Var.getOffsetY()));
    }

    @Override
    public final void t(boolean z) {
        this.d.d0 = z;
    }

    @Override
    public final void u(int i, int i2, boolean z) {
        wx0 wx0Var = this.d;
        wx0Var.w0 = i;
        wx0Var.y(i2, z, true);
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        wx0 wx0Var = this.d;
        if (isEmpty) {
            Activity activity = wx0Var.m0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                if (lastFragment instanceof zv1) {
                    ns1 ns1Var = ((zv1) lastFragment).a0;
                    ns1Var.setFieldText("@" + nec.p(user) + " " + str);
                    wx0Var.m(false);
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
        bl3 bl3Var = new bl3(bundle);
        hm.t1(wx0Var.f);
        rw7 rw7Var = new rw7(this.b);
        bl3Var.E2 = new ou((Object) this, (Object) user, (Object) rw7Var, str, (byte) 2);
        rw7Var.show();
        rw7Var.c(bl3Var);
    }

    @Override
    public final void w(boolean z) {
        wx0 wx0Var = this.d;
        wqb wqbVar = wx0Var.G;
        FrameLayout frameLayout = wx0Var.r0;
        TLRPC.User Y1 = ye7.t1(wx0Var.I).Y1(Long.valueOf(wx0Var.J));
        if (z) {
            si2 si2Var = new si2((byte) 12, false);
            nd6.M0(2131743508, null);
            si2Var.b = new px0(this, (byte) 1);
            v31 V = new d41(frameLayout, wqbVar).V(Arrays.asList(Y1), hm.S2(nd6.a0(null, null, 2131753006, nec.r(Y1))), null, si2Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ow6.s(null, null, 2131753008, new Object[]{nec.r(Y1)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) hm.D2(hm.i2(nd6.M0(2131753007, null), new px0(this, (byte) 2)), true));
        v31 P = new d41(frameLayout, wqbVar).P(2131624012, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override
    public final void x(int i) {
        r(i);
    }

    @Override
    public final void y(boolean z) {
        nx0 nx0Var = this.d.x;
        if (nx0Var != null) {
            nx0Var.setAllowSwipes(z);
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
