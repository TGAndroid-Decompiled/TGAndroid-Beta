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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class iz0 implements kx0 {
    public boolean a;
    public final Context b;
    public final krd c;
    public final nz0 d;

    public iz0(nz0 nz0Var, Context context, krd krdVar) {
        this.d = nz0Var;
        this.b = context;
        this.c = krdVar;
    }

    @Override
    public final ou0 A() {
        nz0 nz0Var = this.d;
        if (nz0Var.G0 == null) {
            ou0 ou0Var = new ou0(this.b);
            nz0Var.G0 = ou0Var;
            ou0Var.k = nz0Var.H.getWebView();
        }
        return nz0Var.G0;
    }

    @Override
    public final void a() {
        nz0 nz0Var = this.d;
        TLRPC.User b2 = kq7.w1(nz0Var.L).b2(Long.valueOf(nz0Var.M));
        sa7 sa7Var = new sa7((byte) 10);
        sa7Var.b = new gz0(this, (byte) 0);
        q51 V = new x51(nz0Var.u0, nz0Var.J).V(Arrays.asList(b2), an.X2(qo6.a0(null, null, 2131753042, zfe.r(b2))), null, sa7Var);
        V.j = 5000;
        V.k(true);
    }

    @Override
    public final void b() {
        this.d.m(true);
    }

    @Override
    public final void c() {
        nz0 nz0Var = this.d;
        if (nz0Var.I0 != null) {
            p01 P = LaunchActivity.N1.P();
            if (P != null) {
                P.e(nz0Var.I0);
            }
            nz0Var.I0 = null;
        }
    }

    @Override
    public final void d(TLRPC.Document document) {
        nz0 nz0Var = this.d;
        new x51(nz0Var.u0, nz0Var.J).q(document, qo6.M0(2131753030, null)).k(true);
    }

    @Override
    public final void e(String str) {
        nz0 nz0Var = this.d;
        if (!nz0Var.o() && nz0Var.O == 0 && !this.a) {
            this.a = true;
            ?? tLMethod = new TLMethod();
            tLMethod.bot = kq7.w1(nz0Var.L).s1(nz0Var.M);
            tLMethod.random_id = Utilities.b.nextLong();
            tLMethod.button_text = nz0Var.R;
            tLMethod.data = str;
            ConnectionsManager.getInstance(nz0Var.L).sendRequest(tLMethod, new hz0(this, (byte) 0));
        }
    }

    @Override
    public final void f(ArrayList arrayList) {
        String G;
        int size = arrayList.size();
        nz0 nz0Var = this.d;
        if (size == 1) {
            G = qo6.a0(null, null, 2131752916, kq7.w1(nz0Var.L).E1(((Long) arrayList.get(0)).longValue(), false));
        } else {
            G = qo6.G(arrayList.size(), "BotSharedToMany", new Object[0]);
        }
        new x51(nz0Var.u0, nz0Var.J).Q(2131624029, 36, an.X2(G)).k(true);
    }

    @Override
    public final String g(boolean z, boolean z2) {
        nz0 nz0Var = this.d;
        boolean z3 = nz0Var.i0;
        if (z3 == z) {
            if (!z3) {
                return null;
            }
            return "ALREADY_FULLSCREEN";
        }
        nz0Var.C(z, true, z2);
        return null;
    }

    @Override
    public final boolean h() {
        nz0 nz0Var = this.d;
        if (!nz0Var.o()) {
            if (q57.e0(nz0Var.L).m(nz0Var.M) || kq7.w1(nz0Var.L).Y3.contains(Long.valueOf(nz0Var.M))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void i(boolean z) {
        int i;
        nz0 nz0Var = this.d;
        ImageView backButton = nz0Var.b0.getBackButton();
        nz0Var.B0 = z;
        if (z) {
            i = 2131231249;
        } else {
            i = 2131231278;
        }
        an.Q3(backButton, i);
        ss0 ss0Var = nz0Var.r0;
        if (ss0Var != null) {
            ss0Var.O = z;
            ss0Var.invalidate();
        }
    }

    @Override
    public final void j() {
        z();
    }

    @Override
    public final void k(boolean z) {
        this.d.w0 = z;
    }

    @Override
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
        nz0 nz0Var = this.d;
        jz0 jz0Var = nz0Var.q0;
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
        int totalHeight = jz0Var.getTotalHeight();
        jz0Var.e.d = obj;
        tr0.b(jz0Var.f[1].l, obj, true);
        jz0Var.invalidate();
        if (totalHeight != jz0Var.getTotalHeight() && jz0Var.r != null) {
            int totalHeight2 = jz0Var.getTotalHeight();
            Runnable runnable = jz0Var.r;
            if (totalHeight < totalHeight2) {
                an.i3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (nz0Var.i0) {
            nz0Var.I();
            nz0Var.L();
        }
    }

    @Override
    public final void m(int i) {
        this.d.A(i, true);
    }

    @Override
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        nz0 nz0Var = this.d;
        ez0 ez0Var = nz0Var.x;
        mz0 mz0Var = nz0Var.f;
        e lastFragment = ((LaunchActivity) nz0Var.p0).O().getLastFragment();
        p pVar = null;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            an.x1(mz0Var);
            df dfVar = new df(3, null, nz0Var.getContext());
            dfVar.r(150L);
            sgb.v(nz0Var.L, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new ge(dfVar, (byte) 4), new x0(this, str, (byte) 9));
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            kq7.w1(nz0Var.L).q4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, lastFragment);
        } else if (tLObject instanceof doc) {
            pVar = new p((doc) tLObject);
        }
        if (pVar != null) {
            ez0Var.d(ez0Var.getTopActionBarOffsetY() + (-ez0Var.getOffsetY()));
            an.x1(mz0Var);
            xa8 xa8Var = new xa8(this.b);
            xa8Var.show();
            pVar.d1 = new dg(this, xa8Var, str, (byte) 7);
            pVar.c1 = this.c;
            xa8Var.c(pVar);
        }
    }

    @Override
    public final void p(boolean z) {
        this.d.t(z);
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        nz0 nz0Var = this.d;
        jz0 jz0Var = nz0Var.q0;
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
        int totalHeight = jz0Var.getTotalHeight();
        jz0Var.e.c = obj;
        rr0[] rr0VarArr = jz0Var.f;
        rr0VarArr[0].l.a();
        if (obj.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) obj.e);
            spannableStringBuilder.setSpan(new ao(obj.f, 1.4f, rr0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            rr0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            rr0VarArr[0].l.t(obj.e, true, true);
        }
        jz0Var.invalidate();
        if (totalHeight != jz0Var.getTotalHeight() && jz0Var.r != null) {
            int totalHeight2 = jz0Var.getTotalHeight();
            Runnable runnable = jz0Var.r;
            if (totalHeight < totalHeight2) {
                an.i3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (nz0Var.i0) {
            nz0Var.I();
            nz0Var.L();
        }
    }

    @Override
    public final void r(int i) {
        this.d.D(i, true);
    }

    @Override
    public final void s() {
        ez0 ez0Var = this.d.x;
        if (ez0Var.c) {
            return;
        }
        ez0Var.d(ez0Var.getTopActionBarOffsetY() + (-ez0Var.getOffsetY()));
    }

    @Override
    public final void t(boolean z) {
        this.d.g0 = z;
    }

    @Override
    public final void u(int i, int i2, boolean z) {
        nz0 nz0Var = this.d;
        nz0Var.z0 = i;
        nz0Var.y(i2, z, true);
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        nz0 nz0Var = this.d;
        if (isEmpty) {
            Activity activity = nz0Var.p0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                if (lastFragment instanceof rx1) {
                    eu1 eu1Var = ((rx1) lastFragment).e0;
                    eu1Var.setFieldText("@" + zfe.p(user) + " " + str);
                    nz0Var.m(false);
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
        zp3 zp3Var = new zp3(bundle);
        an.x1(nz0Var.f);
        xa8 xa8Var = new xa8(this.b);
        zp3Var.H2 = new mv((Object) this, (Object) user, (Object) xa8Var, str, (byte) 2);
        xa8Var.show();
        xa8Var.c(zp3Var);
    }

    @Override
    public final void w(boolean z) {
        nz0 nz0Var = this.d;
        krd krdVar = nz0Var.J;
        FrameLayout frameLayout = nz0Var.u0;
        TLRPC.User b2 = kq7.w1(nz0Var.L).b2(Long.valueOf(nz0Var.M));
        if (z) {
            sa7 sa7Var = new sa7((byte) 10);
            qo6.M0(2131743334, null);
            sa7Var.b = new gz0(this, (byte) 1);
            q51 V = new x51(frameLayout, krdVar).V(Arrays.asList(b2), an.X2(qo6.a0(null, null, 2131753000, zfe.r(b2))), null, sa7Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        qz6.u(null, null, 2131753002, new Object[]{zfe.r(b2)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) an.I2(an.m2(qo6.M0(2131753001, null), new gz0(this, (byte) 2)), true));
        q51 P = new x51(frameLayout, krdVar).P(2131624012, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override
    public final void x(int i) {
        r(i);
    }

    @Override
    public final void y(boolean z) {
        ez0 ez0Var = this.d.x;
        if (ez0Var != null) {
            ez0Var.setAllowSwipes(z);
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
