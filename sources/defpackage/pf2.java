package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class pf2 implements View.OnClickListener {
    public final byte a;
    public final eg2 b;

    public pf2(eg2 eg2Var, byte b) {
        this.a = b;
        this.b = eg2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        eg2 eg2Var = this.b;
        switch (b) {
            case 0:
                w22 w22Var = eg2Var.N1;
                k22 k22Var = w22Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
                un unVar = eg2Var.P1;
                if (k22Var == chatAttachAlertPhotoLayout) {
                    unVar.setText(pf6.M0(2131752095, null));
                    w22 w22Var2 = eg2Var.N1;
                    if (w22Var2.x1 == null) {
                        k22[] k22VarArr = w22Var2.F1;
                        Context context = w22Var2.getContext();
                        stb stbVar = w22Var2.a;
                        ?? k22Var2 = new k22(w22Var2, stbVar, context);
                        k22Var2.K = ol.M(80.0f);
                        k22Var2.N = (byte) 3;
                        ru ruVar = new ru(k22Var2, context, stbVar, (byte) 7);
                        k22Var2.J = ruVar;
                        jz0 jz0Var = new jz0(k22Var2, context);
                        k22Var2.M = jz0Var;
                        ruVar.setAdapter(jz0Var);
                        ruVar.setClipToPadding(false);
                        ruVar.setItemAnimator(null);
                        ruVar.setLayoutAnimation(null);
                        ruVar.setVerticalScrollBarEnabled(false);
                        vub.l(ruVar, 21, xtb.A5, stbVar);
                        k22Var2.addView(ruVar, tye.c(-1.0f, -1));
                        k22Var2.a(ruVar);
                        ruVar.setOnScrollListener(new y(k22Var2, (byte) 18));
                        xr0 xr0Var = new xr0(k22Var2, k22Var2.K, (byte) 1);
                        k22Var2.L = xr0Var;
                        xr0Var.O = new as1(k22Var2, (byte) 1);
                        ruVar.setLayoutManager(xr0Var);
                        w22Var2.x1 = k22Var2;
                        k22VarArr[13] = k22Var2;
                        k22Var2.setDelegate(new sw(w22Var2, (byte) 4));
                    }
                    w22Var2.d1(w22Var2.x1);
                    u32 u32Var = eg2Var.N1.x1;
                    boolean z = eg2Var.C1;
                    jz0 jz0Var2 = u32Var.M;
                    ((ArrayList) jz0Var2.e).clear();
                    WallpapersListActivity.A0((ArrayList) jz0Var2.e, z);
                    jz0Var2.f();
                    return;
                }
                unVar.setText(pf6.M0(2131745252, null));
                w22 w22Var3 = eg2Var.N1;
                w22Var3.d1(w22Var3.p1);
                return;
            case 1:
                if (eg2Var.E0()) {
                    eg2Var.I0(true);
                    eg2Var.P0(true);
                    return;
                }
                eg2Var.dismiss();
                return;
            case 2:
                if (eg2Var.I1 == null) {
                    eg2Var.K0(!eg2Var.C1);
                    return;
                }
                return;
            default:
                eg2Var.z0(false);
                return;
        }
    }
}
