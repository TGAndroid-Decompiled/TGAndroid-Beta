package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class t7d implements vpc {
    public final byte a;
    public final e8d b;

    public t7d(e8d e8dVar, byte b) {
        this.a = b;
        this.b = e8dVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        e8d e8dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                e8dVar.r0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    e8dVar.f0 = wallettransaction.fee;
                    e8dVar.E0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                e8dVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    e8dVar.finishFragment();
                    return;
                }
                e8dVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    e8dVar.h = walletuseraddress.address;
                }
                za zaVar = e8dVar.a;
                if (zaVar != null) {
                    zaVar.g3.O(true);
                }
                e8dVar.D0();
                e8dVar.t0();
                l7d l7dVar = e8dVar.w;
                if (l7dVar != null) {
                    l7dVar.a(e8dVar.h, e8dVar.f);
                    return;
                }
                return;
            case 3:
                e8dVar.h0 = (String) obj;
                e8dVar.i0 = ((Boolean) obj2).booleanValue();
                e8dVar.Q.setText(e8dVar.h0);
                TextView textView = e8dVar.Q;
                if (!TextUtils.isEmpty(e8dVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                e8dVar.F0();
                return;
            default:
                e8dVar.h0 = (String) obj;
                e8dVar.i0 = ((Boolean) obj2).booleanValue();
                e8dVar.Q.setText(e8dVar.h0);
                TextView textView2 = e8dVar.Q;
                if (!TextUtils.isEmpty(e8dVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                e8dVar.F0();
                return;
        }
    }
}
