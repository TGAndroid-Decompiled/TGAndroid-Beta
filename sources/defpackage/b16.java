package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class b16 implements xj3, ed {
    public final int a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public b16(k42 k42Var, ku0 ku0Var, int i, i39 i39Var, TextView textView, gfc gfcVar) {
        this.b = k42Var;
        this.c = ku0Var;
        this.a = i;
        this.d = i39Var;
        this.e = textView;
        this.f = gfcVar;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str2 = (String) this.d;
        final String str3 = (String) this.e;
        final dk3 dk3Var2 = (dk3) this.f;
        String str4 = LaunchActivity.C1;
        final long j = ((qg7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = ce7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
            ce7.s1(i3).I(M0, user, new qd7() {
                @Override
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str5) {
                    String str6 = LaunchActivity.C1;
                    gl.d3(new x16(LaunchActivity.this, str2, tL_chatAdminRights2, z3, str3, i3, M0, dk3Var2, user, j, str5));
                }
            });
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = sc6.M0(2131754456, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M02;
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            hdVar.U = gl.T2(sc6.a0("AddMembersAlertNamesText", null, 2131754392, cec.r(user), str));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            alertDialog$Builder.j(sc6.M0(2131754456, null), new ed() {
                @Override
                public final void w(hd hdVar2, int i4) {
                    String str5 = LaunchActivity.C1;
                    Bundle l = ks2.l("scrollToTopOnResume", true);
                    long j2 = -j;
                    l.putLong("chat_id", j2);
                    cv1 cv1Var = new cv1(l);
                    int i5 = i3;
                    ep7.f(i5).k(ep7.s, new Object[0]);
                    ce7.s1(i5).k(j2, user, str3, cv1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).U(cv1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        }
        return true;
    }

    @Override
    public final boolean s(dk3 dk3Var) {
        return false;
    }

    @Override
    public final void w(hd hdVar, int i) {
        int i2;
        k42 k42Var = (k42) this.b;
        ku0 ku0Var = (ku0) this.c;
        i39 i39Var = (i39) this.d;
        TextView textView = (TextView) this.e;
        gfc gfcVar = (gfc) this.f;
        String obj = k42Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            j39 f = j39.f(this.a);
            if (i39Var == null) {
                i2 = -1;
            } else {
                i2 = i39Var.a;
            }
            i39 d = f.d(obj);
            if (d != null && d.a != i2) {
                gl.A3(k42Var);
                textView.setText(sc6.M0(2131752635, null));
                ku0Var.a(Boolean.TRUE);
                return;
            }
            gfcVar.a(obj);
            hdVar.dismiss();
            return;
        }
        gl.A3(k42Var);
        ku0Var.a(Boolean.FALSE);
    }

    public b16(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, dk3 dk3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = dk3Var;
    }
}
