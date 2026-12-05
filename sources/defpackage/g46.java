package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class g46 implements ll3, nd {
    public final int a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public g46(n52 n52Var, jv0 jv0Var, int i, t79 t79Var, TextView textView, fkc fkcVar) {
        this.b = n52Var;
        this.c = jv0Var;
        this.a = i;
        this.d = t79Var;
        this.e = textView;
        this.f = fkcVar;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void n(qd qdVar, int i) {
        int i2;
        n52 n52Var = (n52) this.b;
        jv0 jv0Var = (jv0) this.c;
        t79 t79Var = (t79) this.d;
        TextView textView = (TextView) this.e;
        fkc fkcVar = (fkc) this.f;
        String obj = n52Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            u79 f = u79.f(this.a);
            if (t79Var == null) {
                i2 = -1;
            } else {
                i2 = t79Var.a;
            }
            t79 d = f.d(obj);
            if (d != null && d.a != i2) {
                pl.B3(n52Var);
                textView.setText(ag6.M0(2131752635, null));
                jv0Var.a(Boolean.TRUE);
                return;
            }
            fkcVar.a(obj);
            qdVar.dismiss();
            return;
        }
        pl.B3(n52Var);
        jv0Var.a(Boolean.FALSE);
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str2 = (String) this.d;
        final String str3 = (String) this.e;
        final rl3 rl3Var2 = (rl3) this.f;
        String str4 = LaunchActivity.C1;
        final long j = ((zj7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = kh7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
            kh7.s1(i3).I(M0, user, new yg7() {
                @Override
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str5) {
                    String str6 = LaunchActivity.C1;
                    pl.e3(new c56(LaunchActivity.this, str2, tL_chatAdminRights2, z3, str3, i3, M0, rl3Var2, user, j, str5));
                }
            });
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = ag6.M0(2131754456, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M02;
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            qdVar.U = pl.U2(ag6.a0("AddMembersAlertNamesText", null, 2131754392, bjc.r(user), str));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            alertDialog$Builder.j(ag6.M0(2131754456, null), new nd() {
                @Override
                public final void n(qd qdVar2, int i4) {
                    String str5 = LaunchActivity.C1;
                    Bundle l = zt2.l("scrollToTopOnResume", true);
                    long j2 = -j;
                    l.putLong("chat_id", j2);
                    bw1 bw1Var = new bw1(l);
                    int i5 = i3;
                    rt7.f(i5).k(rt7.s, new Object[0]);
                    kh7.s1(i5).k(j2, user, str3, bw1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).U(bw1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        }
        return true;
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    public g46(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, rl3 rl3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = rl3Var;
    }
}
