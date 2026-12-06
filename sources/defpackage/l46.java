package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class l46 implements rl3, td {
    public final int a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public l46(s52 s52Var, ov0 ov0Var, int i, c89 c89Var, TextView textView, mkc mkcVar) {
        this.b = s52Var;
        this.c = ov0Var;
        this.a = i;
        this.d = c89Var;
        this.e = textView;
        this.f = mkcVar;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void r(wd wdVar, int i) {
        int i2;
        s52 s52Var = (s52) this.b;
        ov0 ov0Var = (ov0) this.c;
        c89 c89Var = (c89) this.d;
        TextView textView = (TextView) this.e;
        mkc mkcVar = (mkc) this.f;
        String obj = s52Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            d89 f = d89.f(this.a);
            if (c89Var == null) {
                i2 = -1;
            } else {
                i2 = c89Var.a;
            }
            c89 d = f.d(obj);
            if (d != null && d.a != i2) {
                ul.B3(s52Var);
                textView.setText(fg6.M0(2131752636, null));
                ov0Var.a(Boolean.TRUE);
                return;
            }
            mkcVar.a(obj);
            wdVar.dismiss();
            return;
        }
        ul.B3(s52Var);
        ov0Var.a(Boolean.FALSE);
    }

    @Override
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str2 = (String) this.d;
        final String str3 = (String) this.e;
        final xl3 xl3Var2 = (xl3) this.f;
        String str4 = LaunchActivity.C1;
        final long j = ((fk7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = qh7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
            qh7.s1(i3).I(M0, user, new eh7() {
                @Override
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str5) {
                    String str6 = LaunchActivity.C1;
                    ul.e3(new h56(LaunchActivity.this, str2, tL_chatAdminRights2, z3, str3, i3, M0, xl3Var2, user, j, str5));
                }
            });
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = fg6.M0(2131754456, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M02;
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            wdVar.U = ul.U2(fg6.a0("AddMembersAlertNamesText", null, 2131754392, ijc.r(user), str));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            alertDialog$Builder.j(fg6.M0(2131754456, null), new td() {
                @Override
                public final void r(wd wdVar2, int i4) {
                    String str5 = LaunchActivity.C1;
                    Bundle k = gu2.k("scrollToTopOnResume", true);
                    long j2 = -j;
                    k.putLong("chat_id", j2);
                    gw1 gw1Var = new gw1(k);
                    int i5 = i3;
                    yt7.f(i5).k(yt7.s, new Object[0]);
                    qh7.s1(i5).k(j2, user, str3, gw1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).U(gw1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        }
        return true;
    }

    @Override
    public final boolean u(xl3 xl3Var) {
        return false;
    }

    public l46(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, xl3 xl3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = xl3Var;
    }
}
