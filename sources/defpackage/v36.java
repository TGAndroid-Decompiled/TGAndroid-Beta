package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class v36 implements ll3, md {
    public final int a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public v36(n52 n52Var, iv0 iv0Var, int i, j69 j69Var, TextView textView, pic picVar) {
        this.b = n52Var;
        this.c = iv0Var;
        this.a = i;
        this.d = j69Var;
        this.e = textView;
        this.f = picVar;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void n(pd pdVar, int i) {
        int i2;
        n52 n52Var = (n52) this.b;
        iv0 iv0Var = (iv0) this.c;
        j69 j69Var = (j69) this.d;
        TextView textView = (TextView) this.e;
        pic picVar = (pic) this.f;
        String obj = n52Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            k69 f = k69.f(this.a);
            if (j69Var == null) {
                i2 = -1;
            } else {
                i2 = j69Var.a;
            }
            j69 d = f.d(obj);
            if (d != null && d.a != i2) {
                ol.A3(n52Var);
                textView.setText(of6.M0(2131752635, null));
                iv0Var.a(Boolean.TRUE);
                return;
            }
            picVar.a(obj);
            pdVar.dismiss();
            return;
        }
        ol.A3(n52Var);
        iv0Var.a(Boolean.FALSE);
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, q5c q5cVar) {
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str2 = (String) this.d;
        final String str3 = (String) this.e;
        final rl3 rl3Var2 = (rl3) this.f;
        String str4 = LaunchActivity.C1;
        final long j = ((nj7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = yg7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
            yg7.s1(i3).I(M0, user, new mg7() {
                @Override
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str5) {
                    String str6 = LaunchActivity.C1;
                    ol.d3(new r46(LaunchActivity.this, str2, tL_chatAdminRights2, z3, str3, i3, M0, rl3Var2, user, j, str5));
                }
            });
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = of6.M0(2131754456, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M02;
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            pdVar.U = ol.T2(of6.a0("AddMembersAlertNamesText", null, 2131754392, lhc.r(user), str));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            alertDialog$Builder.j(of6.M0(2131754456, null), new md() {
                @Override
                public final void n(pd pdVar2, int i4) {
                    String str5 = LaunchActivity.C1;
                    Bundle l = wt2.l("scrollToTopOnResume", true);
                    long j2 = -j;
                    l.putLong("chat_id", j2);
                    bw1 bw1Var = new bw1(l);
                    int i5 = i3;
                    ds7.f(i5).k(ds7.s, new Object[0]);
                    yg7.s1(i5).k(j2, user, str3, bw1Var, false, null, null);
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

    public v36(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, rl3 rl3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = rl3Var;
    }
}
