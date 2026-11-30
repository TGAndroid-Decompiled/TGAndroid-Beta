package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class je2 implements View.OnClickListener {
    public final byte a;
    public final ye2 b;

    public je2(ye2 ye2Var, byte b) {
        this.a = b;
        this.b = ye2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ye2 ye2Var = this.b;
        switch (b) {
            case 0:
                s12 s12Var = ye2Var.R1;
                k12 k12Var = s12Var.v2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                in inVar = ye2Var.T1;
                if (k12Var == chatAttachAlertPhotoLayout) {
                    inVar.setText(xd6.M0(2131752095, null));
                    s12 s12Var2 = ye2Var.R1;
                    if (s12Var2.l2 == null) {
                        Context context = s12Var2.getContext();
                        trb trbVar = s12Var2.J0;
                        ?? k12Var2 = new k12(s12Var2, trbVar, context);
                        k12Var2.r = hl.M(80.0f);
                        k12Var2.x = (byte) 3;
                        fu fuVar = new fu(k12Var2, context, trbVar, (byte) 7);
                        k12Var2.n = fuVar;
                        my0 my0Var = new my0(k12Var2, context);
                        k12Var2.w = my0Var;
                        fuVar.setAdapter(my0Var);
                        fuVar.setClipToPadding(false);
                        fuVar.setItemAnimator(null);
                        fuVar.setLayoutAnimation(null);
                        fuVar.setVerticalScrollBarEnabled(false);
                        vsb.l(fuVar, 21, xrb.A5, trbVar);
                        k12Var2.addView(fuVar, rwe.c(-1.0f, -1));
                        fuVar.setOnScrollListener(new y(k12Var2, (byte) 17));
                        ar0 ar0Var = new ar0(k12Var2, k12Var2.r, (byte) 1);
                        k12Var2.s = ar0Var;
                        ar0Var.O = new cr1(k12Var2, (byte) 1);
                        fuVar.setLayoutManager(ar0Var);
                        s12Var2.l2 = k12Var2;
                        k12Var2.setDelegate(new gw(s12Var2, (byte) 4));
                    }
                    s12Var2.B1(s12Var2.l2);
                    r22 r22Var = ye2Var.R1.l2;
                    boolean z = ye2Var.G1;
                    my0 my0Var2 = r22Var.w;
                    ((ArrayList) my0Var2.e).clear();
                    WallpapersListActivity.z0((ArrayList) my0Var2.e, z);
                    my0Var2.f();
                    return;
                }
                inVar.setText(xd6.M0(2131745257, null));
                s12 s12Var3 = ye2Var.R1;
                s12Var3.B1(s12Var3.d2);
                return;
            case 1:
                if (ye2Var.K0()) {
                    ye2Var.O0(true);
                    ye2Var.V0(true);
                    return;
                }
                ye2Var.dismiss();
                return;
            case 2:
                if (ye2Var.M1 == null) {
                    ye2Var.Q0(!ye2Var.G1);
                    return;
                }
                return;
            default:
                ye2Var.F0(false);
                return;
        }
    }
}
