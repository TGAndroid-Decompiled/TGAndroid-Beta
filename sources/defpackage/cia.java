package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class cia implements View.OnClickListener {
    public final byte a;
    public final jja b;

    public cia(jja jjaVar, byte b) {
        this.a = b;
        this.b = jjaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jja jjaVar = this.b;
        switch (b) {
            case 0:
                jjaVar.K0(true);
                return;
            case 1:
                qh2 qh2Var = jjaVar.V1;
                qh2Var.a(!qh2Var.a.q, true);
                jjaVar.Q0();
                return;
            case 2:
                m8 m8Var = jjaVar.A2;
                if (m8Var != null && m8Var.isShowing()) {
                    jjaVar.A2.d(true);
                }
                jjaVar.K0(false);
                return;
            case 3:
                m8 m8Var2 = jjaVar.A2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    jjaVar.A2.d(true);
                }
                jjaVar.K0(true);
                return;
            case 4:
                String[] strArr = jjaVar.f2;
                if (jjaVar.L1.m() == 0) {
                    if (jjaVar.e2 || strArr[0] != null) {
                        jjaVar.dismiss();
                        PhotoViewer.r0().A(true, false);
                        if (strArr[0] == null && jjaVar.c2) {
                            jjaVar.d2 = true;
                            Toast.makeText(jjaVar.getContext(), ue6.M0(2131748525, null), 0).show();
                            return;
                        }
                        jjaVar.getContext();
                        jjaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = jjaVar.f2;
                if (jjaVar.L1.m() == 0) {
                    if (jjaVar.e2 || strArr2[0] != null) {
                        jjaVar.dismiss();
                        if (strArr2[0] == null && jjaVar.c2) {
                            jjaVar.d2 = true;
                            Toast.makeText(jjaVar.getContext(), ue6.M0(2131748525, null), 0).show();
                            return;
                        }
                        jjaVar.getContext();
                        jjaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = jjaVar.f2;
                if (jjaVar.L1.m() == 0) {
                    if (jjaVar.e2 || strArr3[0] != null) {
                        jjaVar.dismiss();
                        if (strArr3[0] == null && jjaVar.c2) {
                            jjaVar.d2 = true;
                            Toast.makeText(jjaVar.getContext(), ue6.M0(2131748525, null), 0).show();
                            return;
                        }
                        jjaVar.getContext();
                        jjaVar.A0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
