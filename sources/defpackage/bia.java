package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class bia implements View.OnClickListener {
    public final byte a;
    public final ija b;

    public bia(ija ijaVar, byte b) {
        this.a = b;
        this.b = ijaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ija ijaVar = this.b;
        switch (b) {
            case 0:
                ijaVar.K0(true);
                return;
            case 1:
                qh2 qh2Var = ijaVar.V1;
                qh2Var.a(!qh2Var.a.q, true);
                ijaVar.Q0();
                return;
            case 2:
                m8 m8Var = ijaVar.A2;
                if (m8Var != null && m8Var.isShowing()) {
                    ijaVar.A2.d(true);
                }
                ijaVar.K0(false);
                return;
            case 3:
                m8 m8Var2 = ijaVar.A2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    ijaVar.A2.d(true);
                }
                ijaVar.K0(true);
                return;
            case 4:
                String[] strArr = ijaVar.f2;
                if (ijaVar.L1.m() == 0) {
                    if (ijaVar.e2 || strArr[0] != null) {
                        ijaVar.dismiss();
                        PhotoViewer.r0().A(true, false);
                        if (strArr[0] == null && ijaVar.c2) {
                            ijaVar.d2 = true;
                            Toast.makeText(ijaVar.getContext(), ve6.M0(2131748525, null), 0).show();
                            return;
                        }
                        ijaVar.getContext();
                        ijaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = ijaVar.f2;
                if (ijaVar.L1.m() == 0) {
                    if (ijaVar.e2 || strArr2[0] != null) {
                        ijaVar.dismiss();
                        if (strArr2[0] == null && ijaVar.c2) {
                            ijaVar.d2 = true;
                            Toast.makeText(ijaVar.getContext(), ve6.M0(2131748525, null), 0).show();
                            return;
                        }
                        ijaVar.getContext();
                        ijaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = ijaVar.f2;
                if (ijaVar.L1.m() == 0) {
                    if (ijaVar.e2 || strArr3[0] != null) {
                        ijaVar.dismiss();
                        if (strArr3[0] == null && ijaVar.c2) {
                            ijaVar.d2 = true;
                            Toast.makeText(ijaVar.getContext(), ve6.M0(2131748525, null), 0).show();
                            return;
                        }
                        ijaVar.getContext();
                        ijaVar.A0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
