package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class gla implements View.OnClickListener {
    public final byte a;
    public final nma b;

    public gla(nma nmaVar, byte b) {
        this.a = b;
        this.b = nmaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nma nmaVar = this.b;
        switch (b) {
            case 0:
                nmaVar.K0(true);
                return;
            case 1:
                mi2 mi2Var = nmaVar.V1;
                mi2Var.a(!mi2Var.a.q, true);
                nmaVar.Q0();
                return;
            case 2:
                o8 o8Var = nmaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    nmaVar.A2.d(true);
                }
                nmaVar.K0(false);
                return;
            case 3:
                o8 o8Var2 = nmaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    nmaVar.A2.d(true);
                }
                nmaVar.K0(true);
                return;
            case 4:
                String[] strArr = nmaVar.f2;
                if (nmaVar.L1.m() == 0) {
                    if (nmaVar.e2 || strArr[0] != null) {
                        nmaVar.dismiss();
                        PhotoViewer.r0().B(true, false);
                        if (strArr[0] == null && nmaVar.c2) {
                            nmaVar.d2 = true;
                            Toast.makeText(nmaVar.getContext(), kh6.M0(2131748514, null), 0).show();
                            return;
                        }
                        nmaVar.getContext();
                        nmaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = nmaVar.f2;
                if (nmaVar.L1.m() == 0) {
                    if (nmaVar.e2 || strArr2[0] != null) {
                        nmaVar.dismiss();
                        if (strArr2[0] == null && nmaVar.c2) {
                            nmaVar.d2 = true;
                            Toast.makeText(nmaVar.getContext(), kh6.M0(2131748514, null), 0).show();
                            return;
                        }
                        nmaVar.getContext();
                        nmaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = nmaVar.f2;
                if (nmaVar.L1.m() == 0) {
                    if (nmaVar.e2 || strArr3[0] != null) {
                        nmaVar.dismiss();
                        if (strArr3[0] == null && nmaVar.c2) {
                            nmaVar.d2 = true;
                            Toast.makeText(nmaVar.getContext(), kh6.M0(2131748514, null), 0).show();
                            return;
                        }
                        nmaVar.getContext();
                        nmaVar.A0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
