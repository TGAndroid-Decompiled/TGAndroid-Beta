package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class mi2 implements View.OnClickListener {
    public final byte a;
    public final cj2 b;

    public mi2(cj2 cj2Var, byte b) {
        this.a = b;
        this.b = cj2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cj2 cj2Var = this.b;
        switch (b) {
            case 0:
                a52 a52Var = cj2Var.Q1;
                o42 o42Var = a52Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var.s1;
                kp kpVar = cj2Var.S1;
                if (o42Var == chatAttachAlertPhotoLayout) {
                    kpVar.setText(xo6.M0(2131752061, null));
                    a52 a52Var2 = cj2Var.Q1;
                    if (a52Var2.A1 == null) {
                        o42[] o42VarArr = a52Var2.I1;
                        Context context = a52Var2.getContext();
                        h8c h8cVar = a52Var2.a;
                        ?? o42Var2 = new o42(a52Var2, h8cVar, context);
                        o42Var2.N = cn.M(80.0f);
                        o42Var2.Q = (byte) 3;
                        ew ewVar = new ew(o42Var2, context, h8cVar, (byte) 7);
                        o42Var2.M = ewVar;
                        i11 i11Var = new i11(o42Var2, context);
                        o42Var2.P = i11Var;
                        ewVar.setAdapter(i11Var);
                        ewVar.setClipToPadding(false);
                        ewVar.setItemAnimator(null);
                        ewVar.setLayoutAnimation(null);
                        ewVar.setVerticalScrollBarEnabled(false);
                        n9c.l(ewVar, 21, l8c.u5, h8cVar);
                        o42Var2.addView(ewVar, mgf.c(-1.0f, -1));
                        o42Var2.a(ewVar);
                        ewVar.setOnScrollListener(new x(o42Var2, (byte) 19));
                        w52 w52Var = new w52(o42Var2, o42Var2.N, (byte) 0);
                        o42Var2.O = w52Var;
                        w52Var.O = new wt0(o42Var2, (byte) 2);
                        ewVar.setLayoutManager(w52Var);
                        a52Var2.A1 = o42Var2;
                        o42VarArr[13] = o42Var2;
                        o42Var2.setDelegate(new gy(a52Var2, (byte) 4));
                    }
                    a52Var2.d1(a52Var2.A1);
                    y52 y52Var = cj2Var.Q1.A1;
                    boolean z = cj2Var.F1;
                    i11 i11Var2 = y52Var.P;
                    ((ArrayList) i11Var2.e).clear();
                    WallpapersListActivity.I0((ArrayList) i11Var2.e, z);
                    i11Var2.f();
                    return;
                }
                kpVar.setText(xo6.M0(2131745090, null));
                a52 a52Var3 = cj2Var.Q1;
                a52Var3.d1(a52Var3.s1);
                return;
            case 1:
                if (cj2Var.F0()) {
                    cj2Var.J0(true);
                    cj2Var.Q0(true);
                    return;
                }
                cj2Var.dismiss();
                return;
            case 2:
                if (cj2Var.L1 == null) {
                    cj2Var.L0(!cj2Var.F1);
                    return;
                }
                return;
            default:
                cj2Var.A0(false);
                return;
        }
    }
}
