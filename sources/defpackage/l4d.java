package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class l4d implements smc {
    public final byte a;
    public final v4d b;

    public l4d(v4d v4dVar, byte b) {
        this.a = b;
        this.b = v4dVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        v4d v4dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                v4dVar.r0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    v4dVar.f0 = wallettransaction.fee;
                    v4dVar.E0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                v4dVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    v4dVar.finishFragment();
                    return;
                }
                v4dVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    v4dVar.h = walletuseraddress.address;
                }
                za zaVar = v4dVar.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                }
                v4dVar.D0();
                v4dVar.t0();
                d4d d4dVar = v4dVar.w;
                if (d4dVar != null) {
                    d4dVar.a(v4dVar.h, v4dVar.f);
                    return;
                }
                return;
            case 3:
                v4dVar.h0 = (String) obj;
                v4dVar.i0 = ((Boolean) obj2).booleanValue();
                v4dVar.Q.setText(v4dVar.h0);
                TextView textView = v4dVar.Q;
                if (!TextUtils.isEmpty(v4dVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                v4dVar.F0();
                return;
            default:
                v4dVar.h0 = (String) obj;
                v4dVar.i0 = ((Boolean) obj2).booleanValue();
                v4dVar.Q.setText(v4dVar.h0);
                TextView textView2 = v4dVar.Q;
                if (!TextUtils.isEmpty(v4dVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                v4dVar.F0();
                return;
        }
    }
}
