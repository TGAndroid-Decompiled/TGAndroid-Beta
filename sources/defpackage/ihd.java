package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class ihd implements dyc {
    public final byte a;
    public final thd b;

    public ihd(thd thdVar, byte b) {
        this.a = b;
        this.b = thdVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        thd thdVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                thdVar.y0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    thdVar.i0 = wallettransaction.fee;
                    thdVar.L0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                thdVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    thdVar.finishFragment();
                    return;
                }
                thdVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    thdVar.h = walletuseraddress.address;
                }
                za zaVar = thdVar.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
                thdVar.K0();
                thdVar.A0();
                bhd bhdVar = thdVar.w;
                if (bhdVar != null) {
                    bhdVar.a(thdVar.h, thdVar.f);
                    return;
                }
                return;
            case 3:
                thdVar.k0 = (String) obj;
                thdVar.l0 = ((Boolean) obj2).booleanValue();
                thdVar.T.setText(thdVar.k0);
                TextView textView = thdVar.T;
                if (!TextUtils.isEmpty(thdVar.k0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                thdVar.M0();
                return;
            default:
                thdVar.k0 = (String) obj;
                thdVar.l0 = ((Boolean) obj2).booleanValue();
                thdVar.T.setText(thdVar.k0);
                TextView textView2 = thdVar.T;
                if (!TextUtils.isEmpty(thdVar.k0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                thdVar.M0();
                return;
        }
    }
}
