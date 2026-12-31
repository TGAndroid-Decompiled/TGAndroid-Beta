package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class o36 implements dl3, te {
    public final int a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public o36(q51 q51Var, qv0 qv0Var, int i, b69 b69Var, TextView textView, yjf yjfVar) {
        this.b = q51Var;
        this.c = qv0Var;
        this.a = i;
        this.d = b69Var;
        this.e = textView;
        this.f = yjfVar;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void q(bf bfVar, int i) {
        int i2;
        q51 q51Var = (q51) this.b;
        qv0 qv0Var = (qv0) this.c;
        b69 b69Var = (b69) this.d;
        TextView textView = (TextView) this.e;
        yjf yjfVar = (yjf) this.f;
        String obj = q51Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            c69 f = c69.f(this.a);
            if (b69Var == null) {
                i2 = -1;
            } else {
                i2 = b69Var.a;
            }
            b69 d = f.d(obj);
            if (d != null && d.a != i2) {
                pm.E3(q51Var);
                textView.setText(rf6.M0(2131752605, null));
                qv0Var.a(Boolean.TRUE);
                return;
            }
            yjfVar.a(obj);
            bfVar.dismiss();
            return;
        }
        pm.E3(q51Var);
        qv0Var.a(Boolean.FALSE);
    }

    @Override
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        String str;
        jqb jqbVar;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final s8d s8dVar = (s8d) this.c;
        final String str2 = (String) this.d;
        final String str3 = (String) this.e;
        final jl3 jl3Var2 = (jl3) this.f;
        String str4 = LaunchActivity.I1;
        final long j = ((vi7) arrayList.get(0)).a;
        final iqb O0 = gg7.w1(launchActivity.S).O0(Long.valueOf(-j));
        final int i3 = this.a;
        if (O0 != null && (O0.creator || ((jqbVar = O0.admin_rights) != null && jqbVar.add_admins))) {
            gg7.w1(i3).I(O0, s8dVar, new uf7() {
                @Override
                public final void a(boolean z3, jqb jqbVar2, String str5) {
                    String str6 = LaunchActivity.I1;
                    pm.h3(new j46(LaunchActivity.this, str2, jqbVar2, z3, str3, i3, O0, jl3Var2, s8dVar, j, str5));
                }
            });
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = rf6.M0(2131754456, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            if (O0 == null) {
                str = "";
            } else {
                str = O0.title;
            }
            bfVar.X = pm.X2(rf6.a0("AddMembersAlertNamesText", null, 2131754392, iif.r(s8dVar), str));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder.j(rf6.M0(2131754456, null), new te() {
                @Override
                public final void q(bf bfVar2, int i4) {
                    String str5 = LaunchActivity.I1;
                    Bundle m = os2.m("scrollToTopOnResume", true);
                    long j2 = -j;
                    m.putLong("chat_id", j2);
                    wu1 wu1Var = new wu1(m);
                    int i5 = i3;
                    ws7.f(i5).k(ws7.s, new Object[0]);
                    gg7.w1(i5).k(j2, s8dVar, str3, wu1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.O()).U(wu1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        }
        return true;
    }

    @Override
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    public o36(LaunchActivity launchActivity, int i, s8d s8dVar, String str, String str2, jl3 jl3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = s8dVar;
        this.d = str;
        this.e = str2;
        this.f = jl3Var;
    }
}
