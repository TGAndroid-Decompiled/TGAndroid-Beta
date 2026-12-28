package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class lla implements View.OnClickListener {
    public final byte a;
    public final rma b;

    public lla(rma rmaVar, byte b) {
        this.a = b;
        this.b = rmaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rma rmaVar = this.b;
        switch (b) {
            case 0:
                rmaVar.L0(true);
                return;
            case 1:
                ji2 ji2Var = rmaVar.Y1;
                ji2Var.a(!ji2Var.a.q, true);
                rmaVar.R0();
                return;
            case 2:
                m8 m8Var = rmaVar.D2;
                if (m8Var != null && m8Var.isShowing()) {
                    rmaVar.D2.d(true);
                }
                rmaVar.L0(false);
                return;
            case 3:
                m8 m8Var2 = rmaVar.D2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    rmaVar.D2.d(true);
                }
                rmaVar.L0(true);
                return;
            case 4:
                String[] strArr = rmaVar.i2;
                if (rmaVar.O1.m() == 0) {
                    if (rmaVar.h2 || strArr[0] != null) {
                        rmaVar.dismiss();
                        PhotoViewer.s0().A(true, false);
                        if (strArr[0] == null && rmaVar.f2) {
                            rmaVar.g2 = true;
                            Toast.makeText(rmaVar.getContext(), ki6.M0(2131748418, null), 0).show();
                            return;
                        }
                        rmaVar.getContext();
                        rmaVar.B0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = rmaVar.i2;
                if (rmaVar.O1.m() == 0) {
                    if (rmaVar.h2 || strArr2[0] != null) {
                        rmaVar.dismiss();
                        if (strArr2[0] == null && rmaVar.f2) {
                            rmaVar.g2 = true;
                            Toast.makeText(rmaVar.getContext(), ki6.M0(2131748418, null), 0).show();
                            return;
                        }
                        rmaVar.getContext();
                        rmaVar.B0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = rmaVar.i2;
                if (rmaVar.O1.m() == 0) {
                    if (rmaVar.h2 || strArr3[0] != null) {
                        rmaVar.dismiss();
                        if (strArr3[0] == null && rmaVar.f2) {
                            rmaVar.g2 = true;
                            Toast.makeText(rmaVar.getContext(), ki6.M0(2131748418, null), 0).show();
                            return;
                        }
                        rmaVar.getContext();
                        rmaVar.B0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
