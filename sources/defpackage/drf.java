package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class drf implements w7f {
    public final byte a;
    public final nrf b;

    public drf(nrf nrfVar, byte b) {
        this.a = b;
        this.b = nrfVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        nrf nrfVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                nrfVar.y0((d2d) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    nrfVar.i0 = wallettransaction.fee;
                    nrfVar.L0();
                    return;
                }
                return;
            case 2:
                d2d d2dVar = (d2d) obj;
                nrfVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    nrfVar.finishFragment();
                    return;
                }
                nrfVar.e = d2dVar;
                if (d2dVar != null) {
                    nrfVar.h = d2dVar.address;
                }
                xa xaVar = nrfVar.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                }
                nrfVar.K0();
                nrfVar.A0();
                wqf wqfVar = nrfVar.w;
                if (wqfVar != null) {
                    wqfVar.a(nrfVar.f, nrfVar.h);
                    return;
                }
                return;
            case 3:
                nrfVar.k0 = (String) obj;
                nrfVar.l0 = ((Boolean) obj2).booleanValue();
                nrfVar.T.setText(nrfVar.k0);
                TextView textView = nrfVar.T;
                if (!TextUtils.isEmpty(nrfVar.k0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                nrfVar.M0();
                return;
            default:
                nrfVar.k0 = (String) obj;
                nrfVar.l0 = ((Boolean) obj2).booleanValue();
                nrfVar.T.setText(nrfVar.k0);
                TextView textView2 = nrfVar.T;
                if (!TextUtils.isEmpty(nrfVar.k0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                nrfVar.M0();
                return;
        }
    }
}
