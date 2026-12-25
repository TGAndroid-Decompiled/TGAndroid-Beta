package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class ki2 implements View.OnClickListener {
    public final byte a;
    public final aj2 b;

    public ki2(aj2 aj2Var, byte b) {
        this.a = b;
        this.b = aj2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                y42 y42Var = aj2Var.Q1;
                m42 m42Var = y42Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
                kp kpVar = aj2Var.S1;
                if (m42Var == chatAttachAlertPhotoLayout) {
                    kpVar.setText(uo6.M0(2131752061, null));
                    y42 y42Var2 = aj2Var.Q1;
                    if (y42Var2.A1 == null) {
                        m42[] m42VarArr = y42Var2.I1;
                        Context context = y42Var2.getContext();
                        z6c z6cVar = y42Var2.a;
                        ?? m42Var2 = new m42(y42Var2, z6cVar, context);
                        m42Var2.N = cn.M(80.0f);
                        m42Var2.Q = (byte) 3;
                        ew ewVar = new ew(m42Var2, context, z6cVar, (byte) 7);
                        m42Var2.M = ewVar;
                        h11 h11Var = new h11(m42Var2, context);
                        m42Var2.P = h11Var;
                        ewVar.setAdapter(h11Var);
                        ewVar.setClipToPadding(false);
                        ewVar.setItemAnimator(null);
                        ewVar.setLayoutAnimation(null);
                        ewVar.setVerticalScrollBarEnabled(false);
                        f8c.l(ewVar, 21, d7c.u5, z6cVar);
                        m42Var2.addView(ewVar, eff.c(-1.0f, -1));
                        m42Var2.a(ewVar);
                        ewVar.setOnScrollListener(new x(m42Var2, (byte) 19));
                        u52 u52Var = new u52(m42Var2, m42Var2.N, (byte) 0);
                        m42Var2.O = u52Var;
                        u52Var.O = new vt0(m42Var2, (byte) 2);
                        ewVar.setLayoutManager(u52Var);
                        y42Var2.A1 = m42Var2;
                        m42VarArr[13] = m42Var2;
                        m42Var2.setDelegate(new gy(y42Var2, (byte) 4));
                    }
                    y42Var2.d1(y42Var2.A1);
                    w52 w52Var = aj2Var.Q1.A1;
                    boolean z = aj2Var.F1;
                    h11 h11Var2 = w52Var.P;
                    ((ArrayList) h11Var2.e).clear();
                    WallpapersListActivity.I0((ArrayList) h11Var2.e, z);
                    h11Var2.f();
                    return;
                }
                kpVar.setText(uo6.M0(2131745093, null));
                y42 y42Var3 = aj2Var.Q1;
                y42Var3.d1(y42Var3.s1);
                return;
            case 1:
                if (aj2Var.F0()) {
                    aj2Var.J0(true);
                    aj2Var.Q0(true);
                    return;
                }
                aj2Var.dismiss();
                return;
            case 2:
                if (aj2Var.L1 == null) {
                    aj2Var.L0(!aj2Var.F1);
                    return;
                }
                return;
            default:
                aj2Var.A0(false);
                return;
        }
    }
}
