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
                vn vnVar = eg2Var.P1;
                if (k22Var == chatAttachAlertPhotoLayout) {
                    vnVar.setText(ag6.M0(2131752095, null));
                    w22 w22Var2 = eg2Var.N1;
                    if (w22Var2.x1 == null) {
                        k22[] k22VarArr = w22Var2.F1;
                        Context context = w22Var2.getContext();
                        hvb hvbVar = w22Var2.a;
                        ?? k22Var2 = new k22(w22Var2, hvbVar, context);
                        k22Var2.K = pl.M(80.0f);
                        k22Var2.N = (byte) 3;
                        su suVar = new su(k22Var2, context, hvbVar, (byte) 7);
                        k22Var2.J = suVar;
                        kz0 kz0Var = new kz0(k22Var2, context);
                        k22Var2.M = kz0Var;
                        suVar.setAdapter(kz0Var);
                        suVar.setClipToPadding(false);
                        suVar.setItemAnimator(null);
                        suVar.setLayoutAnimation(null);
                        suVar.setVerticalScrollBarEnabled(false);
                        jwb.l(suVar, 21, lvb.A5, hvbVar);
                        k22Var2.addView(suVar, j0f.c(-1.0f, -1));
                        k22Var2.a(suVar);
                        suVar.setOnScrollListener(new y(k22Var2, (byte) 18));
                        yr0 yr0Var = new yr0(k22Var2, k22Var2.K, (byte) 1);
                        k22Var2.L = yr0Var;
                        yr0Var.O = new as1(k22Var2, (byte) 1);
                        suVar.setLayoutManager(yr0Var);
                        w22Var2.x1 = k22Var2;
                        k22VarArr[13] = k22Var2;
                        k22Var2.setDelegate(new tw(w22Var2, (byte) 4));
                    }
                    w22Var2.d1(w22Var2.x1);
                    u32 u32Var = eg2Var.N1.x1;
                    boolean z = eg2Var.C1;
                    kz0 kz0Var2 = u32Var.M;
                    ((ArrayList) kz0Var2.e).clear();
                    WallpapersListActivity.A0((ArrayList) kz0Var2.e, z);
                    kz0Var2.f();
                    return;
                }
                vnVar.setText(ag6.M0(2131745209, null));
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
