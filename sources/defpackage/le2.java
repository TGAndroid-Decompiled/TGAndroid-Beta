package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class le2 implements View.OnClickListener {
    public final byte a;
    public final we2 b;

    public le2(we2 we2Var, byte b) {
        this.a = b;
        this.b = we2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        we2 we2Var = this.b;
        switch (b) {
            case 0:
                s12 s12Var = we2Var.Q1;
                g12 g12Var = s12Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
                xo xoVar = we2Var.S1;
                if (g12Var == chatAttachAlertPhotoLayout) {
                    xoVar.setText(rf6.M0(2131752061, null));
                    s12 s12Var2 = we2Var.Q1;
                    if (s12Var2.A1 == null) {
                        g12[] g12VarArr = s12Var2.I1;
                        Context context = s12Var2.getContext();
                        wue wueVar = s12Var2.a;
                        ?? g12Var2 = new g12(s12Var2, wueVar, context);
                        g12Var2.N = pm.M(80.0f);
                        g12Var2.Q = (byte) 3;
                        pv pvVar = new pv(g12Var2, context, wueVar, (byte) 7);
                        g12Var2.M = pvVar;
                        rq0 rq0Var = new rq0(g12Var2, context);
                        g12Var2.P = rq0Var;
                        pvVar.setAdapter(rq0Var);
                        pvVar.setClipToPadding(false);
                        pvVar.setItemAnimator(null);
                        pvVar.setLayoutAnimation(null);
                        pvVar.setVerticalScrollBarEnabled(false);
                        bwe.l(pvVar, 21, ave.u5, wueVar);
                        g12Var2.addView(pvVar, g2i.c(-1.0f, -1));
                        g12Var2.a(pvVar);
                        pvVar.setOnScrollListener(new x(g12Var2, (byte) 19));
                        o22 o22Var = new o22(g12Var2, g12Var2.N, (byte) 0);
                        g12Var2.O = o22Var;
                        o22Var.O = new rv(g12Var2, (byte) 3);
                        pvVar.setLayoutManager(o22Var);
                        s12Var2.A1 = g12Var2;
                        g12VarArr[13] = g12Var2;
                        g12Var2.setDelegate(new lx(s12Var2, (byte) 4));
                    }
                    s12Var2.d1(s12Var2.A1);
                    q22 q22Var = we2Var.Q1.A1;
                    boolean z = we2Var.F1;
                    rq0 rq0Var2 = q22Var.P;
                    ((ArrayList) rq0Var2.d).clear();
                    WallpapersListActivity.I0((ArrayList) rq0Var2.d, z);
                    rq0Var2.f();
                    return;
                }
                xoVar.setText(rf6.M0(2131745060, null));
                s12 s12Var3 = we2Var.Q1;
                s12Var3.d1(s12Var3.s1);
                return;
            case 1:
                if (we2Var.E0()) {
                    we2Var.J0(true);
                    we2Var.Q0(true);
                    return;
                }
                we2Var.dismiss();
                return;
            case 2:
                if (we2Var.L1 == null) {
                    we2Var.L0(!we2Var.F1);
                    return;
                }
                return;
            default:
                we2Var.z0(false);
                return;
        }
    }
}
