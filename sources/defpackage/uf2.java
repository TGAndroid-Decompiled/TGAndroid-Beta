package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class uf2 implements View.OnClickListener {
    public final byte a;
    public final jg2 b;

    public uf2(jg2 jg2Var, byte b) {
        this.a = b;
        this.b = jg2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jg2 jg2Var = this.b;
        switch (b) {
            case 0:
                b32 b32Var = jg2Var.N1;
                p22 p22Var = b32Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                ao aoVar = jg2Var.P1;
                if (p22Var == chatAttachAlertPhotoLayout) {
                    aoVar.setText(fg6.M0(2131752096, null));
                    b32 b32Var2 = jg2Var.N1;
                    if (b32Var2.x1 == null) {
                        p22[] p22VarArr = b32Var2.F1;
                        Context context = b32Var2.getContext();
                        nvb nvbVar = b32Var2.a;
                        ?? p22Var2 = new p22(b32Var2, nvbVar, context);
                        p22Var2.K = ul.M(80.0f);
                        p22Var2.N = (byte) 3;
                        xu xuVar = new xu(p22Var2, context, nvbVar, (byte) 7);
                        p22Var2.J = xuVar;
                        pz0 pz0Var = new pz0(p22Var2, context);
                        p22Var2.M = pz0Var;
                        xuVar.setAdapter(pz0Var);
                        xuVar.setClipToPadding(false);
                        xuVar.setItemAnimator(null);
                        xuVar.setLayoutAnimation(null);
                        xuVar.setVerticalScrollBarEnabled(false);
                        qwb.l(xuVar, 21, svb.A5, nvbVar);
                        p22Var2.addView(xuVar, n0f.c(-1.0f, -1));
                        p22Var2.a(xuVar);
                        xuVar.setOnScrollListener(new y(p22Var2, (byte) 18));
                        ds0 ds0Var = new ds0(p22Var2, p22Var2.K, (byte) 1);
                        p22Var2.L = ds0Var;
                        ds0Var.O = new gs1(p22Var2, (byte) 1);
                        xuVar.setLayoutManager(ds0Var);
                        b32Var2.x1 = p22Var2;
                        p22VarArr[13] = p22Var2;
                        p22Var2.setDelegate(new yw(b32Var2, (byte) 4));
                    }
                    b32Var2.d1(b32Var2.x1);
                    z32 z32Var = jg2Var.N1.x1;
                    boolean z = jg2Var.C1;
                    pz0 pz0Var2 = z32Var.M;
                    ((ArrayList) pz0Var2.e).clear();
                    WallpapersListActivity.A0((ArrayList) pz0Var2.e, z);
                    pz0Var2.f();
                    return;
                }
                aoVar.setText(fg6.M0(2131745210, null));
                b32 b32Var3 = jg2Var.N1;
                b32Var3.d1(b32Var3.p1);
                return;
            case 1:
                if (jg2Var.E0()) {
                    jg2Var.I0(true);
                    jg2Var.P0(true);
                    return;
                }
                jg2Var.dismiss();
                return;
            case 2:
                if (jg2Var.I1 == null) {
                    jg2Var.K0(!jg2Var.C1);
                    return;
                }
                return;
            default:
                jg2Var.z0(false);
                return;
        }
    }
}
