package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class ff2 implements View.OnClickListener {
    public final byte a;
    public final uf2 b;

    public ff2(uf2 uf2Var, byte b) {
        this.a = b;
        this.b = uf2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        uf2 uf2Var = this.b;
        switch (b) {
            case 0:
                o22 o22Var = uf2Var.R1;
                g22 g22Var = o22Var.v2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
                jo joVar = uf2Var.T1;
                if (g22Var == chatAttachAlertPhotoLayout) {
                    joVar.setText(nd6.M0(2131752071, null));
                    o22 o22Var2 = uf2Var.R1;
                    if (o22Var2.l2 == null) {
                        Context context = o22Var2.getContext();
                        wqb wqbVar = o22Var2.J0;
                        ?? g22Var2 = new g22(o22Var2, wqbVar, context);
                        g22Var2.r = hm.L(80.0f);
                        g22Var2.x = (byte) 3;
                        fv fvVar = new fv(g22Var2, context, wqbVar, (byte) 7);
                        g22Var2.n = fvVar;
                        lz0 lz0Var = new lz0(g22Var2, context);
                        g22Var2.w = lz0Var;
                        fvVar.setAdapter(lz0Var);
                        fvVar.setClipToPadding(false);
                        fvVar.setItemAnimator(null);
                        fvVar.setLayoutAnimation(null);
                        fvVar.setVerticalScrollBarEnabled(false);
                        asb.l(fvVar, 21, brb.A5, wqbVar);
                        g22Var2.addView(fvVar, dve.c(-1.0f, -1));
                        fvVar.setOnScrollListener(new y(g22Var2, (byte) 18));
                        as0 as0Var = new as0(g22Var2, g22Var2.r, (byte) 1);
                        g22Var2.s = as0Var;
                        as0Var.O = new as1(g22Var2, (byte) 1);
                        fvVar.setLayoutManager(as0Var);
                        o22Var2.l2 = g22Var2;
                        g22Var2.setDelegate(new gx(o22Var2, (byte) 4));
                    }
                    o22Var2.B1(o22Var2.l2);
                    n32 n32Var = uf2Var.R1.l2;
                    boolean z = uf2Var.G1;
                    lz0 lz0Var2 = n32Var.w;
                    ((ArrayList) lz0Var2.e).clear();
                    WallpapersListActivity.A0((ArrayList) lz0Var2.e, z);
                    lz0Var2.f();
                    return;
                }
                joVar.setText(nd6.M0(2131745233, null));
                o22 o22Var3 = uf2Var.R1;
                o22Var3.B1(o22Var3.d2);
                return;
            case 1:
                if (uf2Var.K0()) {
                    uf2Var.O0(true);
                    uf2Var.V0(true);
                    return;
                }
                uf2Var.dismiss();
                return;
            case 2:
                if (uf2Var.M1 == null) {
                    uf2Var.Q0(!uf2Var.G1);
                    return;
                }
                return;
            default:
                uf2Var.F0(false);
                return;
        }
    }
}
