package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class rc6 implements tp3, ve {
    public final int a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public rc6(k72 k72Var, bx0 bx0Var, int i, oi9 oi9Var, TextView textView, qhe qheVar) {
        this.b = k72Var;
        this.c = bx0Var;
        this.a = i;
        this.d = oi9Var;
        this.e = textView;
        this.f = qheVar;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void o(df dfVar, int i) {
        int i2;
        k72 k72Var = (k72) this.b;
        bx0 bx0Var = (bx0) this.c;
        oi9 oi9Var = (oi9) this.d;
        TextView textView = (TextView) this.e;
        qhe qheVar = (qhe) this.f;
        String obj = k72Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            pi9 f = pi9.f(this.a);
            if (oi9Var == null) {
                i2 = -1;
            } else {
                i2 = oi9Var.a;
            }
            oi9 d = f.d(obj);
            if (d != null && d.a != i2) {
                an.E3(k72Var);
                textView.setText(qo6.M0(2131752605, null));
                bx0Var.a(Boolean.TRUE);
                return;
            }
            qheVar.a(obj);
            dfVar.dismiss();
            return;
        }
        an.E3(k72Var);
        bx0Var.a(Boolean.FALSE);
    }

    @Override
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str2 = (String) this.d;
        final String str3 = (String) this.e;
        final zp3 zp3Var2 = (zp3) this.f;
        String str4 = LaunchActivity.I1;
        final long j = ((zs7) arrayList.get(0)).a;
        final TLRPC.Chat O0 = kq7.w1(launchActivity.S).O0(Long.valueOf(-j));
        final int i3 = this.a;
        if (O0 != null && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
            kq7.w1(i3).I(O0, user, new yp7() {
                @Override
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str5) {
                    String str6 = LaunchActivity.I1;
                    an.h3(new md6(LaunchActivity.this, str2, tL_chatAdminRights2, z3, str3, i3, O0, zp3Var2, user, j, str5));
                }
            });
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = qo6.M0(2131754456, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            if (O0 == null) {
                str = "";
            } else {
                str = O0.title;
            }
            dfVar.X = an.X2(qo6.a0("AddMembersAlertNamesText", null, 2131754392, zfe.r(user), str));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            alertDialog$Builder.j(qo6.M0(2131754456, null), new ve() {
                @Override
                public final void o(df dfVar2, int i4) {
                    String str5 = LaunchActivity.I1;
                    Bundle m = sw2.m("scrollToTopOnResume", true);
                    long j2 = -j;
                    m.putLong("chat_id", j2);
                    rx1 rx1Var = new rx1(m);
                    int i5 = i3;
                    e38.f(i5).k(e38.s, new Object[0]);
                    kq7.w1(i5).k(j2, user, str3, rx1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.O()).U(rx1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        }
        return true;
    }

    @Override
    public final boolean w(zp3 zp3Var) {
        return false;
    }

    public rc6(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, zp3 zp3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = zp3Var;
    }
}
