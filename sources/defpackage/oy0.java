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
public final class oy0 implements qw0 {
    public boolean a;
    public final Context b;
    public final f6c c;
    public final ty0 d;

    public oy0(ty0 ty0Var, Context context, f6c f6cVar) {
        this.d = ty0Var;
        this.b = context;
        this.c = f6cVar;
    }

    @Override
    public final tt0 A() {
        ty0 ty0Var = this.d;
        if (ty0Var.G0 == null) {
            tt0 tt0Var = new tt0(this.b);
            ty0Var.G0 = tt0Var;
            tt0Var.k = ty0Var.H.getWebView();
        }
        return ty0Var.G0;
    }

    @Override
    public final void a() {
        ty0 ty0Var = this.d;
        TLRPC.User X1 = ep7.s1(ty0Var.L).X1(Long.valueOf(ty0Var.M));
        yk2 yk2Var = new yk2((byte) 11);
        yk2Var.b = new my0(this, (byte) 0);
        w41 V = new d51(ty0Var.u0, ty0Var.J).V(Arrays.asList(X1), cm.V2(on6.a0(null, null, 2131753074, muc.r(X1))), null, yk2Var);
        V.j = 5000;
        V.k(true);
    }

    @Override
    public final void b() {
        this.d.m(true);
    }

    @Override
    public final void c() {
        ty0 ty0Var = this.d;
        if (ty0Var.I0 != null) {
            vz0 O = LaunchActivity.L1.O();
            if (O != null) {
                O.e(ty0Var.I0);
            }
            ty0Var.I0 = null;
        }
    }

    @Override
    public final void d(TLRPC.Document document) {
        ty0 ty0Var = this.d;
        new d51(ty0Var.u0, ty0Var.J).q(document, on6.M0(2131753062, null)).k(true);
    }

    @Override
    public final void e(String str) {
        ty0 ty0Var = this.d;
        if (!ty0Var.o() && ty0Var.O == 0 && !this.a) {
            this.a = true;
            TLRPC.TL_messages_sendWebViewData tL_messages_sendWebViewData = new TLRPC.TL_messages_sendWebViewData();
            tL_messages_sendWebViewData.bot = ep7.s1(ty0Var.L).o1(ty0Var.M);
            tL_messages_sendWebViewData.random_id = Utilities.b.nextLong();
            tL_messages_sendWebViewData.button_text = ty0Var.R;
            tL_messages_sendWebViewData.data = str;
            ConnectionsManager.getInstance(ty0Var.L).sendRequest(tL_messages_sendWebViewData, new ny0(this, (byte) 0));
        }
    }

    @Override
    public final void f(ArrayList arrayList) {
        String G;
        int size = arrayList.size();
        ty0 ty0Var = this.d;
        if (size == 1) {
            G = on6.a0(null, null, 2131752948, ep7.s1(ty0Var.L).A1(((Long) arrayList.get(0)).longValue(), false));
        } else {
            G = on6.G(arrayList.size(), "BotSharedToMany", new Object[0]);
        }
        new d51(ty0Var.u0, ty0Var.J).Q(2131624029, 36, cm.V2(G)).k(true);
    }

    @Override
    public final String g(boolean z, boolean z2) {
        ty0 ty0Var = this.d;
        boolean z3 = ty0Var.i0;
        if (z3 == z) {
            if (!z3) {
                return null;
            }
            return "ALREADY_FULLSCREEN";
        }
        ty0Var.C(z, true, z2);
        return null;
    }

    @Override
    public final boolean h() {
        ty0 ty0Var = this.d;
        if (!ty0Var.o()) {
            if (l47.d0(ty0Var.L).l(ty0Var.M) || ep7.s1(ty0Var.L).Y3.contains(Long.valueOf(ty0Var.M))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void i(boolean z) {
        int i;
        ty0 ty0Var = this.d;
        ImageView backButton = ty0Var.b0.getBackButton();
        ty0Var.B0 = z;
        if (z) {
            i = 2131231248;
        } else {
            i = 2131231277;
        }
        cm.O3(backButton, i);
        xr0 xr0Var = ty0Var.r0;
        if (xr0Var != null) {
            xr0Var.O = z;
            xr0Var.invalidate();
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
        ty0 ty0Var = this.d;
        py0 py0Var = ty0Var.q0;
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
        int totalHeight = py0Var.getTotalHeight();
        py0Var.e.d = obj;
        yq0.b(py0Var.f[1].l, obj, true);
        py0Var.invalidate();
        if (totalHeight != py0Var.getTotalHeight() && py0Var.r != null) {
            int totalHeight2 = py0Var.getTotalHeight();
            Runnable runnable = py0Var.r;
            if (totalHeight < totalHeight2) {
                cm.g3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (ty0Var.i0) {
            ty0Var.I();
            ty0Var.L();
        }
    }

    @Override
    public final void m(int i) {
        this.d.A(i, true);
    }

    @Override
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        ty0 ty0Var = this.d;
        ky0 ky0Var = ty0Var.x;
        sy0 sy0Var = ty0Var.f;
        e lastFragment = ((LaunchActivity) ty0Var.p0).N().getLastFragment();
        p pVar = null;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            cm.w1(sy0Var);
            ee eeVar = new ee(3, null, ty0Var.getContext());
            eeVar.r(150L);
            afb.v(ty0Var.L, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new fd(eeVar, (byte) 4), new x0(this, str, (byte) 8));
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            ep7.s1(ty0Var.L).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, lastFragment);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            ky0Var.d(ky0Var.getTopActionBarOffsetY() + (-ky0Var.getOffsetY()));
            cm.w1(sy0Var);
            m98 m98Var = new m98(this.b);
            m98Var.show();
            pVar.d1 = new df(this, m98Var, str, (byte) 7);
            pVar.c1 = this.c;
            m98Var.c(pVar);
        }
    }

    @Override
    public final void p(boolean z) {
        this.d.t(z);
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        ty0 ty0Var = this.d;
        py0 py0Var = ty0Var.q0;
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
        int totalHeight = py0Var.getTotalHeight();
        py0Var.e.c = obj;
        wq0[] wq0VarArr = py0Var.f;
        wq0VarArr[0].l.a();
        if (obj.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) obj.e);
            spannableStringBuilder.setSpan(new cn(obj.f, 1.4f, wq0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            wq0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            wq0VarArr[0].l.t(obj.e, true, true);
        }
        py0Var.invalidate();
        if (totalHeight != py0Var.getTotalHeight() && py0Var.r != null) {
            int totalHeight2 = py0Var.getTotalHeight();
            Runnable runnable = py0Var.r;
            if (totalHeight < totalHeight2) {
                cm.g3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (ty0Var.i0) {
            ty0Var.I();
            ty0Var.L();
        }
    }

    @Override
    public final void r(int i) {
        this.d.D(i, true);
    }

    @Override
    public final void s() {
        ky0 ky0Var = this.d.x;
        if (ky0Var.c) {
            return;
        }
        ky0Var.d(ky0Var.getTopActionBarOffsetY() + (-ky0Var.getOffsetY()));
    }

    @Override
    public final void t(boolean z) {
        this.d.g0 = z;
    }

    @Override
    public final void u(int i, int i2, boolean z) {
        ty0 ty0Var = this.d;
        ty0Var.z0 = i;
        ty0Var.y(i2, z, true);
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        ty0 ty0Var = this.d;
        if (isEmpty) {
            Activity activity = ty0Var.p0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                if (lastFragment instanceof zw1) {
                    ot1 ot1Var = ((zw1) lastFragment).d0;
                    ot1Var.setFieldText("@" + muc.p(user) + " " + str);
                    ty0Var.m(false);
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
        bp3 bp3Var = new bp3(bundle);
        cm.w1(ty0Var.f);
        m98 m98Var = new m98(this.b);
        bp3Var.H2 = new ou((Object) this, (Object) user, (Object) m98Var, str, (byte) 2);
        m98Var.show();
        m98Var.c(bp3Var);
    }

    @Override
    public final void w(boolean z) {
        ty0 ty0Var = this.d;
        f6c f6cVar = ty0Var.J;
        FrameLayout frameLayout = ty0Var.u0;
        TLRPC.User X1 = ep7.s1(ty0Var.L).X1(Long.valueOf(ty0Var.M));
        if (z) {
            yk2 yk2Var = new yk2((byte) 11);
            on6.M0(2131743407, null);
            yk2Var.b = new my0(this, (byte) 1);
            w41 V = new d51(frameLayout, f6cVar).V(Arrays.asList(X1), cm.V2(on6.a0(null, null, 2131753032, muc.r(X1))), null, yk2Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ny6.t(null, null, 2131753034, new Object[]{muc.r(X1)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) cm.G2(cm.l2(on6.M0(2131753033, null), new my0(this, (byte) 2)), true));
        w41 P = new d51(frameLayout, f6cVar).P(2131624012, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override
    public final void x(int i) {
        r(i);
    }

    @Override
    public final void y(boolean z) {
        ky0 ky0Var = this.d.x;
        if (ky0Var != null) {
            ky0Var.setAllowSwipes(z);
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
