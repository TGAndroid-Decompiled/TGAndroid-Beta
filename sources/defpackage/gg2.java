package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class gg2 implements View.OnClickListener {
    public final byte a;
    public final vg2 b;

    public gg2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                u22 u22Var = vg2Var.N1;
                i22 i22Var = u22Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var.p1;
                jo joVar = vg2Var.P1;
                if (i22Var == chatAttachAlertPhotoLayout) {
                    joVar.setText(wi6.M0(2131752094, null));
                    u22 u22Var2 = vg2Var.N1;
                    if (u22Var2.x1 == null) {
                        i22[] i22VarArr = u22Var2.F1;
                        Context context = u22Var2.getContext();
                        k0c k0cVar = u22Var2.a;
                        ?? i22Var2 = new i22(u22Var2, k0cVar, context);
                        i22Var2.K = bm.M(80.0f);
                        i22Var2.N = (byte) 3;
                        cv cvVar = new cv(i22Var2, context, k0cVar, (byte) 7);
                        i22Var2.J = cvVar;
                        qz0 qz0Var = new qz0(i22Var2, context);
                        i22Var2.M = qz0Var;
                        cvVar.setAdapter(qz0Var);
                        cvVar.setClipToPadding(false);
                        cvVar.setItemAnimator(null);
                        cvVar.setLayoutAnimation(null);
                        cvVar.setVerticalScrollBarEnabled(false);
                        r1c.l(cvVar, 21, p0c.u5, k0cVar);
                        i22Var2.addView(cvVar, n6f.c(-1.0f, -1));
                        i22Var2.a(cvVar);
                        cvVar.setOnScrollListener(new y(i22Var2, (byte) 18));
                        r32 r32Var = new r32(i22Var2, i22Var2.K, (byte) 0);
                        i22Var2.L = r32Var;
                        r32Var.O = new es0(i22Var2, (byte) 2);
                        cvVar.setLayoutManager(r32Var);
                        u22Var2.x1 = i22Var2;
                        i22VarArr[13] = i22Var2;
                        i22Var2.setDelegate(new dx(u22Var2, (byte) 4));
                    }
                    u22Var2.d1(u22Var2.x1);
                    t32 t32Var = vg2Var.N1.x1;
                    boolean z = vg2Var.C1;
                    qz0 qz0Var2 = t32Var.M;
                    ((ArrayList) qz0Var2.e).clear();
                    WallpapersListActivity.B0((ArrayList) qz0Var2.e, z);
                    qz0Var2.f();
                    return;
                }
                joVar.setText(wi6.M0(2131745121, null));
                u22 u22Var3 = vg2Var.N1;
                u22Var3.d1(u22Var3.p1);
                return;
            case 1:
                if (vg2Var.F0()) {
                    vg2Var.J0(true);
                    vg2Var.Q0(true);
                    return;
                }
                vg2Var.dismiss();
                return;
            case 2:
                if (vg2Var.I1 == null) {
                    vg2Var.L0(!vg2Var.C1);
                    return;
                }
                return;
            default:
                vg2Var.A0(false);
                return;
        }
    }
}
