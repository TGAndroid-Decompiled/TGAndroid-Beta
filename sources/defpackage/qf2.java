package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class qf2 implements View.OnClickListener {
    public final byte a;
    public final fg2 b;

    public qf2(fg2 fg2Var, byte b) {
        this.a = b;
        this.b = fg2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        fg2 fg2Var = this.b;
        switch (b) {
            case 0:
                x22 x22Var = fg2Var.N1;
                l22 l22Var = x22Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var.p1;
                vn vnVar = fg2Var.P1;
                if (l22Var == chatAttachAlertPhotoLayout) {
                    vnVar.setText(qf6.M0(2131752095, null));
                    x22 x22Var2 = fg2Var.N1;
                    if (x22Var2.x1 == null) {
                        l22[] l22VarArr = x22Var2.F1;
                        Context context = x22Var2.getContext();
                        stb stbVar = x22Var2.a;
                        ?? l22Var2 = new l22(x22Var2, stbVar, context);
                        l22Var2.K = pl.M(80.0f);
                        l22Var2.N = (byte) 3;
                        su suVar = new su(l22Var2, context, stbVar, (byte) 7);
                        l22Var2.J = suVar;
                        kz0 kz0Var = new kz0(l22Var2, context);
                        l22Var2.M = kz0Var;
                        suVar.setAdapter(kz0Var);
                        suVar.setClipToPadding(false);
                        suVar.setItemAnimator(null);
                        suVar.setLayoutAnimation(null);
                        suVar.setVerticalScrollBarEnabled(false);
                        uub.l(suVar, 21, wtb.A5, stbVar);
                        l22Var2.addView(suVar, sye.c(-1.0f, -1));
                        l22Var2.a(suVar);
                        suVar.setOnScrollListener(new y(l22Var2, (byte) 18));
                        yr0 yr0Var = new yr0(l22Var2, l22Var2.K, (byte) 1);
                        l22Var2.L = yr0Var;
                        yr0Var.O = new bs1(l22Var2, (byte) 1);
                        suVar.setLayoutManager(yr0Var);
                        x22Var2.x1 = l22Var2;
                        l22VarArr[13] = l22Var2;
                        l22Var2.setDelegate(new tw(x22Var2, (byte) 4));
                    }
                    x22Var2.d1(x22Var2.x1);
                    v32 v32Var = fg2Var.N1.x1;
                    boolean z = fg2Var.C1;
                    kz0 kz0Var2 = v32Var.M;
                    ((ArrayList) kz0Var2.e).clear();
                    WallpapersListActivity.A0((ArrayList) kz0Var2.e, z);
                    kz0Var2.f();
                    return;
                }
                vnVar.setText(qf6.M0(2131745250, null));
                x22 x22Var3 = fg2Var.N1;
                x22Var3.d1(x22Var3.p1);
                return;
            case 1:
                if (fg2Var.E0()) {
                    fg2Var.I0(true);
                    fg2Var.P0(true);
                    return;
                }
                fg2Var.dismiss();
                return;
            case 2:
                if (fg2Var.I1 == null) {
                    fg2Var.K0(!fg2Var.C1);
                    return;
                }
                return;
            default:
                fg2Var.z0(false);
                return;
        }
    }
}
