package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class nua implements View.OnClickListener {
    public final byte a;
    public final tva b;

    public nua(tva tvaVar, byte b) {
        this.a = b;
        this.b = tvaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tva tvaVar = this.b;
        switch (b) {
            case 0:
                tvaVar.K0(true);
                return;
            case 1:
                ck2 ck2Var = tvaVar.Y1;
                ck2Var.a(!ck2Var.a.q, true);
                tvaVar.Q0();
                return;
            case 2:
                o8 o8Var = tvaVar.D2;
                if (o8Var != null && o8Var.isShowing()) {
                    tvaVar.D2.d(true);
                }
                tvaVar.K0(false);
                return;
            case 3:
                o8 o8Var2 = tvaVar.D2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    tvaVar.D2.d(true);
                }
                tvaVar.K0(true);
                return;
            case 4:
                String[] strArr = tvaVar.i2;
                if (tvaVar.O1.m() == 0) {
                    if (tvaVar.h2 || strArr[0] != null) {
                        tvaVar.dismiss();
                        PhotoViewer.q0().A(true, false);
                        if (strArr[0] == null && tvaVar.f2) {
                            tvaVar.g2 = true;
                            Toast.makeText(tvaVar.getContext(), on6.M0(2131748461, null), 0).show();
                            return;
                        }
                        tvaVar.getContext();
                        tvaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = tvaVar.i2;
                if (tvaVar.O1.m() == 0) {
                    if (tvaVar.h2 || strArr2[0] != null) {
                        tvaVar.dismiss();
                        if (strArr2[0] == null && tvaVar.f2) {
                            tvaVar.g2 = true;
                            Toast.makeText(tvaVar.getContext(), on6.M0(2131748461, null), 0).show();
                            return;
                        }
                        tvaVar.getContext();
                        tvaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = tvaVar.i2;
                if (tvaVar.O1.m() == 0) {
                    if (tvaVar.h2 || strArr3[0] != null) {
                        tvaVar.dismiss();
                        if (strArr3[0] == null && tvaVar.f2) {
                            tvaVar.g2 = true;
                            Toast.makeText(tvaVar.getContext(), on6.M0(2131748461, null), 0).show();
                            return;
                        }
                        tvaVar.getContext();
                        tvaVar.A0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
