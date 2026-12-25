package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class agd implements vwc {
    public final byte a;
    public final kgd b;

    public agd(kgd kgdVar, byte b) {
        this.a = b;
        this.b = kgdVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        kgd kgdVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                kgdVar.y0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    kgdVar.i0 = wallettransaction.fee;
                    kgdVar.L0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                kgdVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    kgdVar.finishFragment();
                    return;
                }
                kgdVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    kgdVar.h = walletuseraddress.address;
                }
                za zaVar = kgdVar.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
                kgdVar.K0();
                kgdVar.A0();
                tfd tfdVar = kgdVar.w;
                if (tfdVar != null) {
                    tfdVar.a(kgdVar.h, kgdVar.f);
                    return;
                }
                return;
            case 3:
                kgdVar.k0 = (String) obj;
                kgdVar.l0 = ((Boolean) obj2).booleanValue();
                kgdVar.T.setText(kgdVar.k0);
                TextView textView = kgdVar.T;
                if (!TextUtils.isEmpty(kgdVar.k0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                kgdVar.M0();
                return;
            default:
                kgdVar.k0 = (String) obj;
                kgdVar.l0 = ((Boolean) obj2).booleanValue();
                kgdVar.T.setText(kgdVar.k0);
                TextView textView2 = kgdVar.T;
                if (!TextUtils.isEmpty(kgdVar.k0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                kgdVar.M0();
                return;
        }
    }
}
