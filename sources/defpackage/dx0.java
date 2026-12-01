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
public final class dx0 implements gv0 {
    public boolean a;
    public final Context b;
    public final atb c;
    public final ix0 d;

    public dx0(ix0 ix0Var, Context context, atb atbVar) {
        this.d = ix0Var;
        this.b = context;
        this.c = atbVar;
    }

    @Override
    public final is0 A() {
        ix0 ix0Var = this.d;
        if (ix0Var.D0 == null) {
            is0 is0Var = new is0(this.b);
            ix0Var.D0 = is0Var;
            is0Var.k = ix0Var.E.getWebView();
        }
        return ix0Var.D0;
    }

    @Override
    public final void a() {
        ix0 ix0Var = this.d;
        TLRPC.User X1 = fg7.s1(ix0Var.I).X1(Long.valueOf(ix0Var.J));
        t07 t07Var = new t07((byte) 10, false);
        t07Var.b = new bx0(this, (byte) 0);
        h31 V = new p31(ix0Var.r0, ix0Var.G).V(Arrays.asList(X1), gl.T2(ue6.a0(null, null, 2131753072, rgc.r(X1))), null, t07Var);
        V.j = 5000;
        V.k(true);
    }

    @Override
    public final void b() {
        this.d.m(true);
    }

    @Override
    public final void c() {
        ix0 ix0Var = this.d;
        if (ix0Var.F0 != null) {
            ky0 O = LaunchActivity.H1.O();
            if (O != null) {
                O.e(ix0Var.F0);
            }
            ix0Var.F0 = null;
        }
    }

    @Override
    public final void d(TLRPC.Document document) {
        ix0 ix0Var = this.d;
        new p31(ix0Var.r0, ix0Var.G).q(document, ue6.M0(2131753060, null)).k(true);
    }

    @Override
    public final void e(String str) {
        ix0 ix0Var = this.d;
        if (!ix0Var.o() && ix0Var.L == 0 && !this.a) {
            this.a = true;
            TLRPC.TL_messages_sendWebViewData tL_messages_sendWebViewData = new TLRPC.TL_messages_sendWebViewData();
            tL_messages_sendWebViewData.bot = fg7.s1(ix0Var.I).o1(ix0Var.J);
            tL_messages_sendWebViewData.random_id = Utilities.b.nextLong();
            tL_messages_sendWebViewData.button_text = ix0Var.O;
            tL_messages_sendWebViewData.data = str;
            ConnectionsManager.getInstance(ix0Var.I).sendRequest(tL_messages_sendWebViewData, new cx0(this, (byte) 0));
        }
    }

    @Override
    public final void f(ArrayList arrayList) {
        String G;
        int size = arrayList.size();
        ix0 ix0Var = this.d;
        if (size == 1) {
            G = ue6.a0(null, null, 2131752946, fg7.s1(ix0Var.I).A1(((Long) arrayList.get(0)).longValue(), false));
        } else {
            G = ue6.G(arrayList.size(), "BotSharedToMany", new Object[0]);
        }
        new p31(ix0Var.r0, ix0Var.G).Q(2131624029, 36, gl.T2(G)).k(true);
    }

    @Override
    public final String g(boolean z, boolean z2) {
        ix0 ix0Var = this.d;
        boolean z3 = ix0Var.f0;
        if (z3 == z) {
            if (!z3) {
                return null;
            }
            return "ALREADY_FULLSCREEN";
        }
        ix0Var.C(z, true, z2);
        return null;
    }

    @Override
    public final boolean h() {
        ix0 ix0Var = this.d;
        if (!ix0Var.o()) {
            if (nv6.d0(ix0Var.I).l(ix0Var.J) || fg7.s1(ix0Var.I).T3.contains(Long.valueOf(ix0Var.J))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void i(boolean z) {
        int i;
        ix0 ix0Var = this.d;
        ImageView backButton = ix0Var.Y.getBackButton();
        ix0Var.y0 = z;
        if (z) {
            i = 2131231246;
        } else {
            i = 2131231275;
        }
        gl.M3(backButton, i);
        jq0 jq0Var = ix0Var.o0;
        if (jq0Var != null) {
            jq0Var.L = z;
            jq0Var.invalidate();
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
        ix0 ix0Var = this.d;
        ex0 ex0Var = ix0Var.n0;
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
        int totalHeight = ex0Var.getTotalHeight();
        ex0Var.e.d = obj;
        kp0.b(ex0Var.f[1].l, obj, true);
        ex0Var.invalidate();
        if (totalHeight != ex0Var.getTotalHeight() && ex0Var.r != null) {
            int totalHeight2 = ex0Var.getTotalHeight();
            Runnable runnable = ex0Var.r;
            if (totalHeight < totalHeight2) {
                gl.e3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (ix0Var.f0) {
            ix0Var.I();
            ix0Var.L();
        }
    }

    @Override
    public final void m(int i) {
        this.d.A(i, true);
    }

    @Override
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        ix0 ix0Var = this.d;
        zw0 zw0Var = ix0Var.x;
        hx0 hx0Var = ix0Var.f;
        e lastFragment = ((LaunchActivity) ix0Var.m0).N().getLastFragment();
        p pVar = null;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            gl.u1(hx0Var);
            hd hdVar = new hd(3, null, ix0Var.getContext());
            hdVar.q(150L);
            j2b.v(ix0Var.I, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new tc(hdVar, (byte) 3), new y0(this, str, (byte) 7));
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            fg7.s1(ix0Var.I).j4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, lastFragment);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            zw0Var.d(zw0Var.getTopActionBarOffsetY() + (-zw0Var.getOffsetY()));
            gl.u1(hx0Var);
            ty7 ty7Var = new ty7(this.b);
            ty7Var.show();
            pVar.a1 = new he(this, ty7Var, str, (byte) 7);
            pVar.Z0 = this.c;
            ty7Var.c(pVar);
        }
    }

    @Override
    public final void p(boolean z) {
        this.d.t(z);
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        ix0 ix0Var = this.d;
        ex0 ex0Var = ix0Var.n0;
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
        int totalHeight = ex0Var.getTotalHeight();
        ex0Var.e.c = obj;
        ip0[] ip0VarArr = ex0Var.f;
        ip0VarArr[0].l.a();
        if (obj.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) obj.e);
            spannableStringBuilder.setSpan(new gm(obj.f, 1.4f, ip0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            ip0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            ip0VarArr[0].l.t(obj.e, true, true);
        }
        ex0Var.invalidate();
        if (totalHeight != ex0Var.getTotalHeight() && ex0Var.r != null) {
            int totalHeight2 = ex0Var.getTotalHeight();
            Runnable runnable = ex0Var.r;
            if (totalHeight < totalHeight2) {
                gl.e3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (ix0Var.f0) {
            ix0Var.I();
            ix0Var.L();
        }
    }

    @Override
    public final void r(int i) {
        this.d.D(i, true);
    }

    @Override
    public final void s() {
        zw0 zw0Var = this.d.x;
        if (zw0Var.c) {
            return;
        }
        zw0Var.d(zw0Var.getTopActionBarOffsetY() + (-zw0Var.getOffsetY()));
    }

    @Override
    public final void t(boolean z) {
        this.d.d0 = z;
    }

    @Override
    public final void u(int i, int i2, boolean z) {
        ix0 ix0Var = this.d;
        ix0Var.w0 = i;
        ix0Var.y(i2, z, true);
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        ix0 ix0Var = this.d;
        if (isEmpty) {
            Activity activity = ix0Var.m0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                if (lastFragment instanceof ov1) {
                    as1 as1Var = ((ov1) lastFragment).a0;
                    as1Var.setFieldText("@" + rgc.p(user) + " " + str);
                    ix0Var.m(false);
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
        yk3 yk3Var = new yk3(bundle);
        gl.u1(ix0Var.f);
        ty7 ty7Var = new ty7(this.b);
        yk3Var.E2 = new nt((Object) this, (Object) user, (Object) ty7Var, str, (byte) 2);
        ty7Var.show();
        ty7Var.c(yk3Var);
    }

    @Override
    public final void w(boolean z) {
        ix0 ix0Var = this.d;
        atb atbVar = ix0Var.G;
        FrameLayout frameLayout = ix0Var.r0;
        TLRPC.User X1 = fg7.s1(ix0Var.I).X1(Long.valueOf(ix0Var.J));
        if (z) {
            t07 t07Var = new t07((byte) 10, false);
            ue6.M0(2131743530, null);
            t07Var.b = new bx0(this, (byte) 1);
            h31 V = new p31(frameLayout, atbVar).V(Arrays.asList(X1), gl.T2(ue6.a0(null, null, 2131753030, rgc.r(X1))), null, t07Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        rw6.t(null, null, 2131753032, new Object[]{rgc.r(X1)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) gl.E2(gl.j2(ue6.M0(2131753031, null), new bx0(this, (byte) 2)), true));
        h31 P = new p31(frameLayout, atbVar).P(2131624012, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override
    public final void x(int i) {
        r(i);
    }

    @Override
    public final void y(boolean z) {
        zw0 zw0Var = this.d.x;
        if (zw0Var != null) {
            zw0Var.setAllowSwipes(z);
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
