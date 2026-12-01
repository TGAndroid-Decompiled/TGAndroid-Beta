package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class ezc implements ohc {
    public final byte a;
    public final pzc b;

    public ezc(pzc pzcVar, byte b) {
        this.a = b;
        this.b = pzcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        pzc pzcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                pzcVar.q0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    pzcVar.f0 = wallettransaction.fee;
                    pzcVar.D0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                pzcVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    pzcVar.finishFragment();
                    return;
                }
                pzcVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    pzcVar.h = walletuseraddress.address;
                }
                va vaVar = pzcVar.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
                }
                pzcVar.C0();
                pzcVar.s0();
                xyc xycVar = pzcVar.w;
                if (xycVar != null) {
                    xycVar.a(pzcVar.h, pzcVar.f);
                    return;
                }
                return;
            case 3:
                pzcVar.h0 = (String) obj;
                pzcVar.i0 = ((Boolean) obj2).booleanValue();
                pzcVar.Q.setText(pzcVar.h0);
                TextView textView = pzcVar.Q;
                if (!TextUtils.isEmpty(pzcVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                pzcVar.E0();
                return;
            default:
                pzcVar.h0 = (String) obj;
                pzcVar.i0 = ((Boolean) obj2).booleanValue();
                pzcVar.Q.setText(pzcVar.h0);
                TextView textView2 = pzcVar.Q;
                if (!TextUtils.isEmpty(pzcVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                pzcVar.E0();
                return;
        }
    }
}
