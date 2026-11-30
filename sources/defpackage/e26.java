package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class e26 implements ak3, fd {
    public final int a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public e26(k42 k42Var, ku0 ku0Var, int i, o49 o49Var, TextView textView, ngc ngcVar) {
        this.b = k42Var;
        this.c = ku0Var;
        this.a = i;
        this.d = o49Var;
        this.e = textView;
        this.f = ngcVar;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str2 = (String) this.d;
        final String str3 = (String) this.e;
        final gk3 gk3Var2 = (gk3) this.f;
        String str4 = LaunchActivity.C1;
        final long j = ((th7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = ef7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
            ef7.s1(i3).I(M0, user, new se7() {
                @Override
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str5) {
                    String str6 = LaunchActivity.C1;
                    hl.d3(new a36(LaunchActivity.this, str2, tL_chatAdminRights2, z3, str3, i3, M0, gk3Var2, user, j, str5));
                }
            });
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = xd6.M0(2131754456, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M02;
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            idVar.U = hl.T2(xd6.a0("AddMembersAlertNamesText", null, 2131754392, jfc.r(user), str));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            alertDialog$Builder.j(xd6.M0(2131754456, null), new fd() {
                @Override
                public final void u(id idVar2, int i4) {
                    String str5 = LaunchActivity.C1;
                    Bundle l = ls2.l("scrollToTopOnResume", true);
                    long j2 = -j;
                    l.putLong("chat_id", j2);
                    cv1 cv1Var = new cv1(l);
                    int i5 = i3;
                    lq7.f(i5).k(lq7.s, new Object[0]);
                    ef7.s1(i5).k(j2, user, str3, cv1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).U(cv1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        }
        return true;
    }

    @Override
    public final boolean s(gk3 gk3Var) {
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        int i2;
        k42 k42Var = (k42) this.b;
        ku0 ku0Var = (ku0) this.c;
        o49 o49Var = (o49) this.d;
        TextView textView = (TextView) this.e;
        ngc ngcVar = (ngc) this.f;
        String obj = k42Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            p49 f = p49.f(this.a);
            if (o49Var == null) {
                i2 = -1;
            } else {
                i2 = o49Var.a;
            }
            o49 d = f.d(obj);
            if (d != null && d.a != i2) {
                hl.A3(k42Var);
                textView.setText(xd6.M0(2131752635, null));
                ku0Var.a(Boolean.TRUE);
                return;
            }
            ngcVar.a(obj);
            idVar.dismiss();
            return;
        }
        hl.A3(k42Var);
        ku0Var.a(Boolean.FALSE);
    }

    public e26(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, gk3 gk3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = gk3Var;
    }
}
