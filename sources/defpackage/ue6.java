package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class ue6 implements aq3, we {
    public final int a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ue6(r72 r72Var, gx0 gx0Var, int i, ui9 ui9Var, TextView textView, kyc kycVar) {
        this.b = r72Var;
        this.c = gx0Var;
        this.a = i;
        this.d = ui9Var;
        this.e = textView;
        this.f = kycVar;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str2 = (String) this.d;
        final String str3 = (String) this.e;
        final gq3 gq3Var2 = (gq3) this.f;
        String str4 = LaunchActivity.J1;
        final long j = ((dt7) arrayList.get(0)).a;
        final TLRPC.Chat N0 = pq7.v1(launchActivity.S).N0(Long.valueOf(-j));
        final int i3 = this.a;
        if (N0 != null && (N0.creator || ((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
            pq7.v1(i3).I(N0, user, new dq7() {
                @Override
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str5) {
                    String str6 = LaunchActivity.J1;
                    cn.g3(new vd6(LaunchActivity.this, str2, tL_chatAdminRights2, z3, str3, i3, N0, gq3Var2, user, j, str5));
                }
            });
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = xo6.M0(2131754456, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (N0 == null) {
                str = "";
            } else {
                str = N0.title;
            }
            efVar.X = cn.W2(xo6.a0("AddMembersAlertNamesText", null, 2131754392, uwc.r(user), str));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            alertDialog$Builder.j(xo6.M0(2131754456, null), new we() {
                @Override
                public final void y(ef efVar2, int i4) {
                    String str5 = LaunchActivity.J1;
                    Bundle m = ax2.m("scrollToTopOnResume", true);
                    long j2 = -j;
                    m.putLong("chat_id", j2);
                    yx1 yx1Var = new yx1(m);
                    int i5 = i3;
                    j38.f(i5).k(j38.s, new Object[0]);
                    pq7.v1(i5).k(j2, user, str3, yx1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.O()).U(yx1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        }
        return true;
    }

    @Override
    public final boolean v(gq3 gq3Var) {
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
        int i2;
        r72 r72Var = (r72) this.b;
        gx0 gx0Var = (gx0) this.c;
        ui9 ui9Var = (ui9) this.d;
        TextView textView = (TextView) this.e;
        kyc kycVar = (kyc) this.f;
        String obj = r72Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            vi9 f = vi9.f(this.a);
            if (ui9Var == null) {
                i2 = -1;
            } else {
                i2 = ui9Var.a;
            }
            ui9 d = f.d(obj);
            if (d != null && d.a != i2) {
                cn.D3(r72Var);
                textView.setText(xo6.M0(2131752605, null));
                gx0Var.a(Boolean.TRUE);
                return;
            }
            kycVar.a(obj);
            efVar.dismiss();
            return;
        }
        cn.D3(r72Var);
        gx0Var.a(Boolean.FALSE);
    }

    public ue6(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, gq3 gq3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = gq3Var;
    }
}
