package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class pma implements View.OnClickListener {
    public final byte a;
    public final wna b;

    public pma(wna wnaVar, byte b) {
        this.a = b;
        this.b = wnaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wna wnaVar = this.b;
        switch (b) {
            case 0:
                wnaVar.K0(true);
                return;
            case 1:
                yi2 yi2Var = wnaVar.V1;
                yi2Var.a(!yi2Var.a.q, true);
                wnaVar.Q0();
                return;
            case 2:
                o8 o8Var = wnaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    wnaVar.A2.d(true);
                }
                wnaVar.K0(false);
                return;
            case 3:
                o8 o8Var2 = wnaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    wnaVar.A2.d(true);
                }
                wnaVar.K0(true);
                return;
            case 4:
                String[] strArr = wnaVar.f2;
                if (wnaVar.L1.m() == 0) {
                    if (wnaVar.e2 || strArr[0] != null) {
                        wnaVar.dismiss();
                        PhotoViewer.r0().A(true, false);
                        if (strArr[0] == null && wnaVar.c2) {
                            wnaVar.d2 = true;
                            Toast.makeText(wnaVar.getContext(), ki6.M0(2131748497, null), 0).show();
                            return;
                        }
                        wnaVar.getContext();
                        wnaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = wnaVar.f2;
                if (wnaVar.L1.m() == 0) {
                    if (wnaVar.e2 || strArr2[0] != null) {
                        wnaVar.dismiss();
                        if (strArr2[0] == null && wnaVar.c2) {
                            wnaVar.d2 = true;
                            Toast.makeText(wnaVar.getContext(), ki6.M0(2131748497, null), 0).show();
                            return;
                        }
                        wnaVar.getContext();
                        wnaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = wnaVar.f2;
                if (wnaVar.L1.m() == 0) {
                    if (wnaVar.e2 || strArr3[0] != null) {
                        wnaVar.dismiss();
                        if (strArr3[0] == null && wnaVar.c2) {
                            wnaVar.d2 = true;
                            Toast.makeText(wnaVar.getContext(), ki6.M0(2131748497, null), 0).show();
                            return;
                        }
                        wnaVar.getContext();
                        wnaVar.A0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
