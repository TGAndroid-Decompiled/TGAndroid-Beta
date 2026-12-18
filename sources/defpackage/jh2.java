package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class jh2 implements View.OnClickListener {
    public final byte a;
    public final yh2 b;

    public jh2(yh2 yh2Var, byte b) {
        this.a = b;
        this.b = yh2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        yh2 yh2Var = this.b;
        switch (b) {
            case 0:
                d42 d42Var = yh2Var.Q1;
                r32 r32Var = d42Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var.s1;
                ko koVar = yh2Var.S1;
                if (r32Var == chatAttachAlertPhotoLayout) {
                    koVar.setText(on6.M0(2131752097, null));
                    d42 d42Var2 = yh2Var.Q1;
                    if (d42Var2.A1 == null) {
                        r32[] r32VarArr = d42Var2.I1;
                        Context context = d42Var2.getContext();
                        f6c f6cVar = d42Var2.a;
                        ?? r32Var2 = new r32(d42Var2, f6cVar, context);
                        r32Var2.N = cm.M(80.0f);
                        r32Var2.Q = (byte) 3;
                        ev evVar = new ev(r32Var2, context, f6cVar, (byte) 7);
                        r32Var2.M = evVar;
                        i01 i01Var = new i01(r32Var2, context);
                        r32Var2.P = i01Var;
                        evVar.setAdapter(i01Var);
                        evVar.setClipToPadding(false);
                        evVar.setItemAnimator(null);
                        evVar.setLayoutAnimation(null);
                        evVar.setVerticalScrollBarEnabled(false);
                        m7c.l(evVar, 21, j6c.u5, f6cVar);
                        r32Var2.addView(evVar, zdf.c(-1.0f, -1));
                        r32Var2.a(evVar);
                        evVar.setOnScrollListener(new x(r32Var2, (byte) 18));
                        z42 z42Var = new z42(r32Var2, r32Var2.N, (byte) 0);
                        r32Var2.O = z42Var;
                        z42Var.O = new ws0(r32Var2, (byte) 2);
                        evVar.setLayoutManager(z42Var);
                        d42Var2.A1 = r32Var2;
                        r32VarArr[13] = r32Var2;
                        r32Var2.setDelegate(new fx(d42Var2, (byte) 4));
                    }
                    d42Var2.d1(d42Var2.A1);
                    b52 b52Var = yh2Var.Q1.A1;
                    boolean z = yh2Var.F1;
                    i01 i01Var2 = b52Var.P;
                    ((ArrayList) i01Var2.e).clear();
                    WallpapersListActivity.I0((ArrayList) i01Var2.e, z);
                    i01Var2.f();
                    return;
                }
                koVar.setText(on6.M0(2131745135, null));
                d42 d42Var3 = yh2Var.Q1;
                d42Var3.d1(d42Var3.s1);
                return;
            case 1:
                if (yh2Var.E0()) {
                    yh2Var.I0(true);
                    yh2Var.P0(true);
                    return;
                }
                yh2Var.dismiss();
                return;
            case 2:
                if (yh2Var.L1 == null) {
                    yh2Var.K0(!yh2Var.F1);
                    return;
                }
                return;
            default:
                yh2Var.y0(false);
                return;
        }
    }
}
