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
                b32 b32Var = vg2Var.N1;
                p22 p22Var = b32Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                jo joVar = vg2Var.P1;
                if (p22Var == chatAttachAlertPhotoLayout) {
                    joVar.setText(ii6.M0(2131752097, null));
                    b32 b32Var2 = vg2Var.N1;
                    if (b32Var2.x1 == null) {
                        p22[] p22VarArr = b32Var2.F1;
                        Context context = b32Var2.getContext();
                        ayb aybVar = b32Var2.a;
                        ?? p22Var2 = new p22(b32Var2, aybVar, context);
                        p22Var2.K = bm.M(80.0f);
                        p22Var2.N = (byte) 3;
                        cv cvVar = new cv(p22Var2, context, aybVar, (byte) 7);
                        p22Var2.J = cvVar;
                        uz0 uz0Var = new uz0(p22Var2, context);
                        p22Var2.M = uz0Var;
                        cvVar.setAdapter(uz0Var);
                        cvVar.setClipToPadding(false);
                        cvVar.setItemAnimator(null);
                        cvVar.setLayoutAnimation(null);
                        cvVar.setVerticalScrollBarEnabled(false);
                        gzb.l(cvVar, 21, eyb.u5, aybVar);
                        p22Var2.addView(cvVar, j3f.c(-1.0f, -1));
                        p22Var2.a(cvVar);
                        cvVar.setOnScrollListener(new y(p22Var2, (byte) 18));
                        js0 js0Var = new js0(p22Var2, p22Var2.K, (byte) 1);
                        p22Var2.L = js0Var;
                        js0Var.O = new is1(p22Var2, (byte) 1);
                        cvVar.setLayoutManager(js0Var);
                        b32Var2.x1 = p22Var2;
                        p22VarArr[13] = p22Var2;
                        p22Var2.setDelegate(new dx(b32Var2, (byte) 4));
                    }
                    b32Var2.d1(b32Var2.x1);
                    z32 z32Var = vg2Var.N1.x1;
                    boolean z = vg2Var.C1;
                    uz0 uz0Var2 = z32Var.M;
                    ((ArrayList) uz0Var2.e).clear();
                    WallpapersListActivity.B0((ArrayList) uz0Var2.e, z);
                    uz0Var2.f();
                    return;
                }
                joVar.setText(ii6.M0(2131745171, null));
                b32 b32Var3 = vg2Var.N1;
                b32Var3.d1(b32Var3.p1);
                return;
            case 1:
                if (vg2Var.E0()) {
                    vg2Var.I0(true);
                    vg2Var.P0(true);
                    return;
                }
                vg2Var.dismiss();
                return;
            case 2:
                if (vg2Var.I1 == null) {
                    vg2Var.K0(!vg2Var.C1);
                    return;
                }
                return;
            default:
                vg2Var.z0(false);
                return;
        }
    }
}
