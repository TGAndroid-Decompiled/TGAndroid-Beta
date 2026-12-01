package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class c36 implements sk3, ed {
    public final int a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public c36(a52 a52Var, wu0 wu0Var, int i, q59 q59Var, TextView textView, shc shcVar) {
        this.b = a52Var;
        this.c = wu0Var;
        this.a = i;
        this.d = q59Var;
        this.e = textView;
        this.f = shcVar;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, w4c w4cVar) {
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str2 = (String) this.d;
        final String str3 = (String) this.e;
        final yk3 yk3Var2 = (yk3) this.f;
        String str4 = LaunchActivity.C1;
        final long j = ((ui7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = fg7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
            fg7.s1(i3).I(M0, user, new tf7() {
                @Override
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str5) {
                    String str6 = LaunchActivity.C1;
                    gl.d3(new y36(LaunchActivity.this, str2, tL_chatAdminRights2, z3, str3, i3, M0, yk3Var2, user, j, str5));
                }
            });
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = ve6.M0(2131754456, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M02;
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            hdVar.U = gl.T2(ve6.a0("AddMembersAlertNamesText", null, 2131754392, ogc.r(user), str));
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            alertDialog$Builder.j(ve6.M0(2131754456, null), new ed() {
                @Override
                public final void r(hd hdVar2, int i4) {
                    String str5 = LaunchActivity.C1;
                    Bundle l = et2.l("scrollToTopOnResume", true);
                    long j2 = -j;
                    l.putLong("chat_id", j2);
                    ov1 ov1Var = new ov1(l);
                    int i5 = i3;
                    nr7.f(i5).k(nr7.s, new Object[0]);
                    fg7.s1(i5).k(j2, user, str3, ov1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).U(ov1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        }
        return true;
    }

    @Override
    public final void r(hd hdVar, int i) {
        int i2;
        a52 a52Var = (a52) this.b;
        wu0 wu0Var = (wu0) this.c;
        q59 q59Var = (q59) this.d;
        TextView textView = (TextView) this.e;
        shc shcVar = (shc) this.f;
        String obj = a52Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            r59 f = r59.f(this.a);
            if (q59Var == null) {
                i2 = -1;
            } else {
                i2 = q59Var.a;
            }
            q59 d = f.d(obj);
            if (d != null && d.a != i2) {
                gl.A3(a52Var);
                textView.setText(ve6.M0(2131752635, null));
                wu0Var.a(Boolean.TRUE);
                return;
            }
            shcVar.a(obj);
            hdVar.dismiss();
            return;
        }
        gl.A3(a52Var);
        wu0Var.a(Boolean.FALSE);
    }

    @Override
    public final boolean s(yk3 yk3Var) {
        return false;
    }

    public c36(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, yk3 yk3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = yk3Var;
    }
}
