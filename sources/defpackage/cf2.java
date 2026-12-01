package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class cf2 implements View.OnClickListener {
    public final byte a;
    public final rf2 b;

    public cf2(rf2 rf2Var, byte b) {
        this.a = b;
        this.b = rf2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rf2 rf2Var = this.b;
        switch (b) {
            case 0:
                j22 j22Var = rf2Var.N1;
                x12 x12Var = j22Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
                hn hnVar = rf2Var.P1;
                if (x12Var == chatAttachAlertPhotoLayout) {
                    hnVar.setText(ue6.M0(2131752095, null));
                    j22 j22Var2 = rf2Var.N1;
                    if (j22Var2.x1 == null) {
                        x12[] x12VarArr = j22Var2.F1;
                        Context context = j22Var2.getContext();
                        vsb vsbVar = j22Var2.a;
                        ?? x12Var2 = new x12(j22Var2, vsbVar, context);
                        x12Var2.K = gl.M(80.0f);
                        x12Var2.N = (byte) 3;
                        eu euVar = new eu(x12Var2, context, vsbVar, (byte) 7);
                        x12Var2.J = euVar;
                        xy0 xy0Var = new xy0(x12Var2, context);
                        x12Var2.M = xy0Var;
                        euVar.setAdapter(xy0Var);
                        euVar.setClipToPadding(false);
                        euVar.setItemAnimator(null);
                        euVar.setLayoutAnimation(null);
                        euVar.setVerticalScrollBarEnabled(false);
                        xtb.l(euVar, 21, zsb.A5, vsbVar);
                        x12Var2.addView(euVar, rxe.c(-1.0f, -1));
                        x12Var2.a(euVar);
                        euVar.setOnScrollListener(new y(x12Var2, (byte) 18));
                        lr0 lr0Var = new lr0(x12Var2, x12Var2.K, (byte) 1);
                        x12Var2.L = lr0Var;
                        lr0Var.O = new nr1(x12Var2, (byte) 1);
                        euVar.setLayoutManager(lr0Var);
                        j22Var2.x1 = x12Var2;
                        x12VarArr[13] = x12Var2;
                        x12Var2.setDelegate(new fw(j22Var2, (byte) 4));
                    }
                    j22Var2.d1(j22Var2.x1);
                    h32 h32Var = rf2Var.N1.x1;
                    boolean z = rf2Var.C1;
                    xy0 xy0Var2 = h32Var.M;
                    ((ArrayList) xy0Var2.e).clear();
                    WallpapersListActivity.z0((ArrayList) xy0Var2.e, z);
                    xy0Var2.f();
                    return;
                }
                hnVar.setText(ue6.M0(2131745257, null));
                j22 j22Var3 = rf2Var.N1;
                j22Var3.d1(j22Var3.p1);
                return;
            case 1:
                if (rf2Var.E0()) {
                    rf2Var.I0(true);
                    rf2Var.P0(true);
                    return;
                }
                rf2Var.dismiss();
                return;
            case 2:
                if (rf2Var.I1 == null) {
                    rf2Var.K0(!rf2Var.C1);
                    return;
                }
                return;
            default:
                rf2Var.z0(false);
                return;
        }
    }
}
