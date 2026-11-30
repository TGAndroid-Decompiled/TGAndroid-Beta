package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class rfa implements View.OnClickListener {
    public final byte a;
    public final xga b;

    public rfa(xga xgaVar, byte b) {
        this.a = b;
        this.b = xgaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xga xgaVar = this.b;
        switch (b) {
            case 0:
                xgaVar.Q0(true);
                return;
            case 1:
                xg2 xg2Var = xgaVar.Z1;
                xg2Var.a(!xg2Var.a.q, true);
                xgaVar.W0();
                return;
            case 2:
                m8 m8Var = xgaVar.E2;
                if (m8Var != null && m8Var.isShowing()) {
                    xgaVar.E2.d(true);
                }
                xgaVar.Q0(false);
                return;
            case 3:
                m8 m8Var2 = xgaVar.E2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    xgaVar.E2.d(true);
                }
                xgaVar.Q0(true);
                return;
            case 4:
                String[] strArr = xgaVar.j2;
                if (xgaVar.P1.m() == 0) {
                    if (xgaVar.i2 || strArr[0] != null) {
                        xgaVar.dismiss();
                        PhotoViewer.q0().A(true, false);
                        if (strArr[0] == null && xgaVar.g2) {
                            xgaVar.h2 = true;
                            Toast.makeText(xgaVar.getContext(), sc6.M0(2131748525, null), 0).show();
                            return;
                        }
                        xgaVar.getContext();
                        xgaVar.G0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = xgaVar.j2;
                if (xgaVar.P1.m() == 0) {
                    if (xgaVar.i2 || strArr2[0] != null) {
                        xgaVar.dismiss();
                        if (strArr2[0] == null && xgaVar.g2) {
                            xgaVar.h2 = true;
                            Toast.makeText(xgaVar.getContext(), sc6.M0(2131748525, null), 0).show();
                            return;
                        }
                        xgaVar.getContext();
                        xgaVar.G0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = xgaVar.j2;
                if (xgaVar.P1.m() == 0) {
                    if (xgaVar.i2 || strArr3[0] != null) {
                        xgaVar.dismiss();
                        if (strArr3[0] == null && xgaVar.g2) {
                            xgaVar.h2 = true;
                            Toast.makeText(xgaVar.getContext(), sc6.M0(2131748525, null), 0).show();
                            return;
                        }
                        xgaVar.getContext();
                        xgaVar.G0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
