package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class ved implements rvc {
    public final byte a;
    public final ffd b;

    public ved(ffd ffdVar, byte b) {
        this.a = b;
        this.b = ffdVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        ffd ffdVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                ffdVar.x0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    ffdVar.i0 = wallettransaction.fee;
                    ffdVar.L0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                ffdVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    ffdVar.finishFragment();
                    return;
                }
                ffdVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    ffdVar.h = walletuseraddress.address;
                }
                za zaVar = ffdVar.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
                }
                ffdVar.K0();
                ffdVar.A0();
                ned nedVar = ffdVar.w;
                if (nedVar != null) {
                    nedVar.a(ffdVar.h, ffdVar.f);
                    return;
                }
                return;
            case 3:
                ffdVar.k0 = (String) obj;
                ffdVar.l0 = ((Boolean) obj2).booleanValue();
                ffdVar.T.setText(ffdVar.k0);
                TextView textView = ffdVar.T;
                if (!TextUtils.isEmpty(ffdVar.k0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                ffdVar.M0();
                return;
            default:
                ffdVar.k0 = (String) obj;
                ffdVar.l0 = ((Boolean) obj2).booleanValue();
                ffdVar.T.setText(ffdVar.k0);
                TextView textView2 = ffdVar.T;
                if (!TextUtils.isEmpty(ffdVar.k0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                ffdVar.M0();
                return;
        }
    }
}
