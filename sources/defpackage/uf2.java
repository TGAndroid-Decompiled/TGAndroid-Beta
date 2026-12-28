package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class uf2 implements View.OnClickListener {
    public final byte a;
    public final hg2 b;

    public uf2(hg2 hg2Var, byte b) {
        this.a = b;
        this.b = hg2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hg2 hg2Var = this.b;
        switch (b) {
            case 0:
                v22 v22Var = hg2Var.Q1;
                j22 j22Var = v22Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var.s1;
                vo voVar = hg2Var.S1;
                if (j22Var == chatAttachAlertPhotoLayout) {
                    voVar.setText(ki6.M0(2131752061, null));
                    v22 v22Var2 = hg2Var.Q1;
                    if (v22Var2.A1 == null) {
                        j22[] j22VarArr = v22Var2.I1;
                        Context context = v22Var2.getContext();
                        wie wieVar = v22Var2.a;
                        ?? j22Var2 = new j22(v22Var2, wieVar, context);
                        j22Var2.N = nm.M(80.0f);
                        j22Var2.Q = (byte) 3;
                        ov ovVar = new ov(j22Var2, context, wieVar, (byte) 7);
                        j22Var2.M = ovVar;
                        zq0 zq0Var = new zq0(j22Var2, context);
                        j22Var2.P = zq0Var;
                        ovVar.setAdapter(zq0Var);
                        ovVar.setClipToPadding(false);
                        ovVar.setItemAnimator(null);
                        ovVar.setLayoutAnimation(null);
                        ovVar.setVerticalScrollBarEnabled(false);
                        cke.l(ovVar, 21, aje.u5, wieVar);
                        j22Var2.addView(ovVar, nqh.c(-1.0f, -1));
                        j22Var2.a(ovVar);
                        ovVar.setOnScrollListener(new x(j22Var2, (byte) 19));
                        r32 r32Var = new r32(j22Var2, j22Var2.N, (byte) 0);
                        j22Var2.O = r32Var;
                        r32Var.O = new ts0(j22Var2, (byte) 2);
                        ovVar.setLayoutManager(r32Var);
                        v22Var2.A1 = j22Var2;
                        j22VarArr[13] = j22Var2;
                        j22Var2.setDelegate(new px(v22Var2, (byte) 4));
                    }
                    v22Var2.d1(v22Var2.A1);
                    t32 t32Var = hg2Var.Q1.A1;
                    boolean z = hg2Var.F1;
                    zq0 zq0Var2 = t32Var.P;
                    ((ArrayList) zq0Var2.d).clear();
                    WallpapersListActivity.I0((ArrayList) zq0Var2.d, z);
                    zq0Var2.f();
                    return;
                }
                voVar.setText(ki6.M0(2131745093, null));
                v22 v22Var3 = hg2Var.Q1;
                v22Var3.d1(v22Var3.s1);
                return;
            case 1:
                if (hg2Var.F0()) {
                    hg2Var.J0(true);
                    hg2Var.Q0(true);
                    return;
                }
                hg2Var.dismiss();
                return;
            case 2:
                if (hg2Var.L1 == null) {
                    hg2Var.L0(!hg2Var.F1);
                    return;
                }
                return;
            default:
                hg2Var.A0(false);
                return;
        }
    }
}
