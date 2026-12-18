package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class pb6 implements vo3, wd {
    public final int a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pb6(u62 u62Var, hw0 hw0Var, int i, ah9 ah9Var, TextView textView, yvc yvcVar) {
        this.b = u62Var;
        this.c = hw0Var;
        this.a = i;
        this.d = ah9Var;
        this.e = textView;
        this.f = yvcVar;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void p(ee eeVar, int i) {
        int i2;
        u62 u62Var = (u62) this.b;
        hw0 hw0Var = (hw0) this.c;
        ah9 ah9Var = (ah9) this.d;
        TextView textView = (TextView) this.e;
        yvc yvcVar = (yvc) this.f;
        String obj = u62Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            bh9 f = bh9.f(this.a);
            if (ah9Var == null) {
                i2 = -1;
            } else {
                i2 = ah9Var.a;
            }
            ah9 d = f.d(obj);
            if (d != null && d.a != i2) {
                cm.C3(u62Var);
                textView.setText(on6.M0(2131752637, null));
                hw0Var.a(Boolean.TRUE);
                return;
            }
            yvcVar.a(obj);
            eeVar.dismiss();
            return;
        }
        cm.C3(u62Var);
        hw0Var.a(Boolean.FALSE);
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str2 = (String) this.d;
        final String str3 = (String) this.e;
        final bp3 bp3Var2 = (bp3) this.f;
        String str4 = LaunchActivity.G1;
        final long j = ((rr7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = ep7.s1(launchActivity.S).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
            ep7.s1(i3).I(M0, user, new so7() {
                @Override
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str5) {
                    String str6 = LaunchActivity.G1;
                    cm.f3(new jc6(LaunchActivity.this, str2, tL_chatAdminRights2, z3, str3, i3, M0, bp3Var2, user, j, str5));
                }
            });
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = on6.M0(2131754456, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M02;
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            eeVar.X = cm.V2(on6.a0("AddMembersAlertNamesText", null, 2131754392, muc.r(user), str));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            alertDialog$Builder.j(on6.M0(2131754456, null), new wd() {
                @Override
                public final void p(ee eeVar2, int i4) {
                    String str5 = LaunchActivity.G1;
                    Bundle m = xv2.m("scrollToTopOnResume", true);
                    long j2 = -j;
                    m.putLong("chat_id", j2);
                    zw1 zw1Var = new zw1(m);
                    int i5 = i3;
                    v18.f(i5).k(v18.s, new Object[0]);
                    ep7.s1(i5).k(j2, user, str3, zw1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).T(zw1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        }
        return true;
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        return false;
    }

    public pb6(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, bp3 bp3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = bp3Var;
    }
}
