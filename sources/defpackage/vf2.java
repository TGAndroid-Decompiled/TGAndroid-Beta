package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class vf2 implements View.OnClickListener {
    public final byte a;
    public final ig2 b;

    public vf2(ig2 ig2Var, byte b) {
        this.a = b;
        this.b = ig2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ig2 ig2Var = this.b;
        switch (b) {
            case 0:
                w22 w22Var = ig2Var.Q1;
                k22 k22Var = w22Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
                vo voVar = ig2Var.S1;
                if (k22Var == chatAttachAlertPhotoLayout) {
                    voVar.setText(fj6.M0(2131752061, null));
                    w22 w22Var2 = ig2Var.Q1;
                    if (w22Var2.A1 == null) {
                        k22[] k22VarArr = w22Var2.I1;
                        Context context = w22Var2.getContext();
                        ule uleVar = w22Var2.a;
                        ?? k22Var2 = new k22(w22Var2, uleVar, context);
                        k22Var2.N = nm.M(80.0f);
                        k22Var2.Q = (byte) 3;
                        ov ovVar = new ov(k22Var2, context, uleVar, (byte) 7);
                        k22Var2.M = ovVar;
                        zq0 zq0Var = new zq0(k22Var2, context);
                        k22Var2.P = zq0Var;
                        ovVar.setAdapter(zq0Var);
                        ovVar.setClipToPadding(false);
                        ovVar.setItemAnimator(null);
                        ovVar.setLayoutAnimation(null);
                        ovVar.setVerticalScrollBarEnabled(false);
                        ane.l(ovVar, 21, yle.u5, uleVar);
                        k22Var2.addView(ovVar, euh.c(-1.0f, -1));
                        k22Var2.a(ovVar);
                        ovVar.setOnScrollListener(new x(k22Var2, (byte) 19));
                        s32 s32Var = new s32(k22Var2, k22Var2.N, (byte) 0);
                        k22Var2.O = s32Var;
                        s32Var.O = new ts0(k22Var2, (byte) 2);
                        ovVar.setLayoutManager(s32Var);
                        w22Var2.A1 = k22Var2;
                        k22VarArr[13] = k22Var2;
                        k22Var2.setDelegate(new px(w22Var2, (byte) 4));
                    }
                    w22Var2.d1(w22Var2.A1);
                    u32 u32Var = ig2Var.Q1.A1;
                    boolean z = ig2Var.F1;
                    zq0 zq0Var2 = u32Var.P;
                    ((ArrayList) zq0Var2.d).clear();
                    WallpapersListActivity.I0((ArrayList) zq0Var2.d, z);
                    zq0Var2.f();
                    return;
                }
                voVar.setText(fj6.M0(2131745060, null));
                w22 w22Var3 = ig2Var.Q1;
                w22Var3.d1(w22Var3.s1);
                return;
            case 1:
                if (ig2Var.F0()) {
                    ig2Var.J0(true);
                    ig2Var.Q0(true);
                    return;
                }
                ig2Var.dismiss();
                return;
            case 2:
                if (ig2Var.L1 == null) {
                    ig2Var.L0(!ig2Var.F1);
                    return;
                }
                return;
            default:
                ig2Var.A0(false);
                return;
        }
    }
}
