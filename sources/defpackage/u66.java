package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class u66 implements tm3, re {
    public final int a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public u66(b61 b61Var, bw0 bw0Var, int i, p99 p99Var, TextView textView, d8f d8fVar) {
        this.b = b61Var;
        this.c = bw0Var;
        this.a = i;
        this.d = p99Var;
        this.e = textView;
        this.f = d8fVar;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final qzc qzcVar = (qzc) this.c;
        final String str2 = (String) this.d;
        final String str3 = (String) this.e;
        final zm3 zm3Var2 = (zm3) this.f;
        String str4 = LaunchActivity.I1;
        final long j = ((wl7) arrayList.get(0)).a;
        final tub O0 = gj7.w1(launchActivity.S).O0(Long.valueOf(-j));
        final int i3 = this.a;
        if (O0 != null && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
            gj7.w1(i3).I(O0, qzcVar, new vi7() {
                @Override
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str5) {
                    String str6 = LaunchActivity.I1;
                    nm.h3(new s76(LaunchActivity.this, str2, tL_chatAdminRights2, z3, str3, i3, O0, zm3Var2, qzcVar, j, str5));
                }
            });
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = ki6.M0(2131754456, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (O0 == null) {
                str = "";
            } else {
                str = O0.title;
            }
            zeVar.X = nm.X2(ki6.a0("AddMembersAlertNamesText", null, 2131754392, n6f.r(qzcVar), str));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            alertDialog$Builder.j(ki6.M0(2131754456, null), new re() {
                @Override
                public final void u(ze zeVar2, int i4) {
                    String str5 = LaunchActivity.I1;
                    Bundle m = du2.m("scrollToTopOnResume", true);
                    long j2 = -j;
                    m.putLong("chat_id", j2);
                    yv1 yv1Var = new yv1(m);
                    int i5 = i3;
                    yv7.f(i5).k(yv7.s, new Object[0]);
                    gj7.w1(i5).k(j2, qzcVar, str3, yv1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.O()).U(yv1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        }
        return true;
    }

    @Override
    public final void u(ze zeVar, int i) {
        int i2;
        b61 b61Var = (b61) this.b;
        bw0 bw0Var = (bw0) this.c;
        p99 p99Var = (p99) this.d;
        TextView textView = (TextView) this.e;
        d8f d8fVar = (d8f) this.f;
        String obj = b61Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            q99 f = q99.f(this.a);
            if (p99Var == null) {
                i2 = -1;
            } else {
                i2 = p99Var.a;
            }
            p99 d = f.d(obj);
            if (d != null && d.a != i2) {
                nm.E3(b61Var);
                textView.setText(ki6.M0(2131752605, null));
                bw0Var.a(Boolean.TRUE);
                return;
            }
            d8fVar.a(obj);
            zeVar.dismiss();
            return;
        }
        nm.E3(b61Var);
        bw0Var.a(Boolean.FALSE);
    }

    @Override
    public final boolean w(zm3 zm3Var) {
        return false;
    }

    public u66(LaunchActivity launchActivity, int i, qzc qzcVar, String str, String str2, zm3 zm3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = qzcVar;
        this.d = str;
        this.e = str2;
        this.f = zm3Var;
    }
}
