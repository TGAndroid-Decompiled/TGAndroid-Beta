package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class di2 implements View.OnClickListener {
    public final byte a;
    public final ti2 b;

    public di2(ti2 ti2Var, byte b) {
        this.a = b;
        this.b = ti2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ti2 ti2Var = this.b;
        switch (b) {
            case 0:
                t42 t42Var = ti2Var.Q1;
                h42 h42Var = t42Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
                ip ipVar = ti2Var.S1;
                if (h42Var == chatAttachAlertPhotoLayout) {
                    ipVar.setText(qo6.M0(2131752061, null));
                    t42 t42Var2 = ti2Var.Q1;
                    if (t42Var2.A1 == null) {
                        h42[] h42VarArr = t42Var2.I1;
                        Context context = t42Var2.getContext();
                        krd krdVar = t42Var2.a;
                        ?? h42Var2 = new h42(t42Var2, krdVar, context);
                        h42Var2.N = an.M(80.0f);
                        h42Var2.Q = (byte) 3;
                        cw cwVar = new cw(h42Var2, context, krdVar, (byte) 7);
                        h42Var2.M = cwVar;
                        c11 c11Var = new c11(h42Var2, context);
                        h42Var2.P = c11Var;
                        cwVar.setAdapter(c11Var);
                        cwVar.setClipToPadding(false);
                        cwVar.setItemAnimator(null);
                        cwVar.setLayoutAnimation(null);
                        cwVar.setVerticalScrollBarEnabled(false);
                        qsd.l(cwVar, 21, ord.u5, krdVar);
                        h42Var2.addView(cwVar, tzg.c(-1.0f, -1));
                        h42Var2.a(cwVar);
                        cwVar.setOnScrollListener(new x(h42Var2, (byte) 19));
                        p52 p52Var = new p52(h42Var2, h42Var2.N, (byte) 0);
                        h42Var2.O = p52Var;
                        p52Var.O = new rt0(h42Var2, (byte) 2);
                        cwVar.setLayoutManager(p52Var);
                        t42Var2.A1 = h42Var2;
                        h42VarArr[13] = h42Var2;
                        h42Var2.setDelegate(new ey(t42Var2, (byte) 4));
                    }
                    t42Var2.d1(t42Var2.A1);
                    r52 r52Var = ti2Var.Q1.A1;
                    boolean z = ti2Var.F1;
                    c11 c11Var2 = r52Var.P;
                    ((ArrayList) c11Var2.e).clear();
                    WallpapersListActivity.I0((ArrayList) c11Var2.e, z);
                    c11Var2.f();
                    return;
                }
                ipVar.setText(qo6.M0(2131745093, null));
                t42 t42Var3 = ti2Var.Q1;
                t42Var3.d1(t42Var3.s1);
                return;
            case 1:
                if (ti2Var.F0()) {
                    ti2Var.J0(true);
                    ti2Var.Q0(true);
                    return;
                }
                ti2Var.dismiss();
                return;
            case 2:
                if (ti2Var.L1 == null) {
                    ti2Var.L0(!ti2Var.F1);
                    return;
                }
                return;
            default:
                ti2Var.A0(false);
                return;
        }
    }
}
