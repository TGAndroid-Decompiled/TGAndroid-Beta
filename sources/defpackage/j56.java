package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class j56 implements ul3, ud {
    public final int a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public j56(s52 s52Var, tv0 tv0Var, int i, y89 y89Var, TextView textView, xkc xkcVar) {
        this.b = s52Var;
        this.c = tv0Var;
        this.a = i;
        this.d = y89Var;
        this.e = textView;
        this.f = xkcVar;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        int i2;
        s52 s52Var = (s52) this.b;
        tv0 tv0Var = (tv0) this.c;
        y89 y89Var = (y89) this.d;
        TextView textView = (TextView) this.e;
        xkc xkcVar = (xkc) this.f;
        String obj = s52Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            z89 f = z89.f(this.a);
            if (y89Var == null) {
                i2 = -1;
            } else {
                i2 = y89Var.a;
            }
            y89 d = f.d(obj);
            if (d != null && d.a != i2) {
                am.C3(s52Var);
                textView.setText(jh6.M0(2131752637, null));
                tv0Var.a(Boolean.TRUE);
                return;
            }
            xkcVar.a(obj);
            ceVar.dismiss();
            return;
        }
        am.C3(s52Var);
        tv0Var.a(Boolean.FALSE);
    }

    @Override
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str2 = (String) this.d;
        final String str3 = (String) this.e;
        final am3 am3Var2 = (am3) this.f;
        String str4 = LaunchActivity.D1;
        final long j = ((yk7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = li7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
            li7.s1(i3).I(M0, user, new yh7() {
                @Override
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str5) {
                    String str6 = LaunchActivity.D1;
                    am.f3(new c66(LaunchActivity.this, str2, tL_chatAdminRights2, z3, str3, i3, M0, am3Var2, user, j, str5));
                }
            });
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = jh6.M0(2131754456, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M02;
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            ceVar.U = am.V2(jh6.a0("AddMembersAlertNamesText", null, 2131754392, rjc.r(user), str));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            alertDialog$Builder.j(jh6.M0(2131754456, null), new ud() {
                @Override
                public final void p(ce ceVar2, int i4) {
                    String str5 = LaunchActivity.D1;
                    Bundle k = ku2.k("scrollToTopOnResume", true);
                    long j2 = -j;
                    k.putLong("chat_id", j2);
                    hw1 hw1Var = new hw1(k);
                    int i5 = i3;
                    ru7.f(i5).k(ru7.s, new Object[0]);
                    li7.s1(i5).k(j2, user, str3, hw1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).T(hw1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        }
        return true;
    }

    @Override
    public final boolean u(am3 am3Var) {
        return false;
    }

    public j56(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, am3 am3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = am3Var;
    }
}
