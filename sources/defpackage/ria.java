package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class ria implements View.OnClickListener {
    public final byte a;
    public final yja b;

    public ria(yja yjaVar, byte b) {
        this.a = b;
        this.b = yjaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        yja yjaVar = this.b;
        switch (b) {
            case 0:
                yjaVar.K0(true);
                return;
            case 1:
                di2 di2Var = yjaVar.V1;
                di2Var.a(!di2Var.a.q, true);
                yjaVar.Q0();
                return;
            case 2:
                m8 m8Var = yjaVar.A2;
                if (m8Var != null && m8Var.isShowing()) {
                    yjaVar.A2.d(true);
                }
                yjaVar.K0(false);
                return;
            case 3:
                m8 m8Var2 = yjaVar.A2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    yjaVar.A2.d(true);
                }
                yjaVar.K0(true);
                return;
            case 4:
                String[] strArr = yjaVar.f2;
                if (yjaVar.L1.m() == 0) {
                    if (yjaVar.e2 || strArr[0] != null) {
                        yjaVar.dismiss();
                        PhotoViewer.r0().z(true, false);
                        if (strArr[0] == null && yjaVar.c2) {
                            yjaVar.d2 = true;
                            Toast.makeText(yjaVar.getContext(), of6.M0(2131748522, null), 0).show();
                            return;
                        }
                        yjaVar.getContext();
                        yjaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = yjaVar.f2;
                if (yjaVar.L1.m() == 0) {
                    if (yjaVar.e2 || strArr2[0] != null) {
                        yjaVar.dismiss();
                        if (strArr2[0] == null && yjaVar.c2) {
                            yjaVar.d2 = true;
                            Toast.makeText(yjaVar.getContext(), of6.M0(2131748522, null), 0).show();
                            return;
                        }
                        yjaVar.getContext();
                        yjaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = yjaVar.f2;
                if (yjaVar.L1.m() == 0) {
                    if (yjaVar.e2 || strArr3[0] != null) {
                        yjaVar.dismiss();
                        if (strArr3[0] == null && yjaVar.c2) {
                            yjaVar.d2 = true;
                            Toast.makeText(yjaVar.getContext(), of6.M0(2131748522, null), 0).show();
                            return;
                        }
                        yjaVar.getContext();
                        yjaVar.A0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
