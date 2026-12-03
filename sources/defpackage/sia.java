package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class sia implements View.OnClickListener {
    public final byte a;
    public final zja b;

    public sia(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zja zjaVar = this.b;
        switch (b) {
            case 0:
                zjaVar.K0(true);
                return;
            case 1:
                ei2 ei2Var = zjaVar.V1;
                ei2Var.a(!ei2Var.a.q, true);
                zjaVar.Q0();
                return;
            case 2:
                m8 m8Var = zjaVar.A2;
                if (m8Var != null && m8Var.isShowing()) {
                    zjaVar.A2.d(true);
                }
                zjaVar.K0(false);
                return;
            case 3:
                m8 m8Var2 = zjaVar.A2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    zjaVar.A2.d(true);
                }
                zjaVar.K0(true);
                return;
            case 4:
                String[] strArr = zjaVar.f2;
                if (zjaVar.L1.m() == 0) {
                    if (zjaVar.e2 || strArr[0] != null) {
                        zjaVar.dismiss();
                        PhotoViewer.r0().z(true, false);
                        if (strArr[0] == null && zjaVar.c2) {
                            zjaVar.d2 = true;
                            Toast.makeText(zjaVar.getContext(), qf6.M0(2131748522, null), 0).show();
                            return;
                        }
                        zjaVar.getContext();
                        zjaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = zjaVar.f2;
                if (zjaVar.L1.m() == 0) {
                    if (zjaVar.e2 || strArr2[0] != null) {
                        zjaVar.dismiss();
                        if (strArr2[0] == null && zjaVar.c2) {
                            zjaVar.d2 = true;
                            Toast.makeText(zjaVar.getContext(), qf6.M0(2131748522, null), 0).show();
                            return;
                        }
                        zjaVar.getContext();
                        zjaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = zjaVar.f2;
                if (zjaVar.L1.m() == 0) {
                    if (zjaVar.e2 || strArr3[0] != null) {
                        zjaVar.dismiss();
                        if (strArr3[0] == null && zjaVar.c2) {
                            zjaVar.d2 = true;
                            Toast.makeText(zjaVar.getContext(), qf6.M0(2131748522, null), 0).show();
                            return;
                        }
                        zjaVar.getContext();
                        zjaVar.A0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
