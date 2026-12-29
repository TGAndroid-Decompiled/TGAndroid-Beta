package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class hna implements View.OnClickListener {
    public final byte a;
    public final noa b;

    public hna(noa noaVar, byte b) {
        this.a = b;
        this.b = noaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        noa noaVar = this.b;
        switch (b) {
            case 0:
                noaVar.L0(true);
                return;
            case 1:
                ki2 ki2Var = noaVar.Y1;
                ki2Var.a(!ki2Var.a.q, true);
                noaVar.R0();
                return;
            case 2:
                m8 m8Var = noaVar.D2;
                if (m8Var != null && m8Var.isShowing()) {
                    noaVar.D2.d(true);
                }
                noaVar.L0(false);
                return;
            case 3:
                m8 m8Var2 = noaVar.D2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    noaVar.D2.d(true);
                }
                noaVar.L0(true);
                return;
            case 4:
                String[] strArr = noaVar.i2;
                if (noaVar.O1.m() == 0) {
                    if (noaVar.h2 || strArr[0] != null) {
                        noaVar.dismiss();
                        PhotoViewer.s0().A(true, false);
                        if (strArr[0] == null && noaVar.f2) {
                            noaVar.g2 = true;
                            Toast.makeText(noaVar.getContext(), fj6.M0(2131748415, null), 0).show();
                            return;
                        }
                        noaVar.getContext();
                        noaVar.B0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = noaVar.i2;
                if (noaVar.O1.m() == 0) {
                    if (noaVar.h2 || strArr2[0] != null) {
                        noaVar.dismiss();
                        if (strArr2[0] == null && noaVar.f2) {
                            noaVar.g2 = true;
                            Toast.makeText(noaVar.getContext(), fj6.M0(2131748415, null), 0).show();
                            return;
                        }
                        noaVar.getContext();
                        noaVar.B0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = noaVar.i2;
                if (noaVar.O1.m() == 0) {
                    if (noaVar.h2 || strArr3[0] != null) {
                        noaVar.dismiss();
                        if (strArr3[0] == null && noaVar.f2) {
                            noaVar.g2 = true;
                            Toast.makeText(noaVar.getContext(), fj6.M0(2131748415, null), 0).show();
                            return;
                        }
                        noaVar.getContext();
                        noaVar.B0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
