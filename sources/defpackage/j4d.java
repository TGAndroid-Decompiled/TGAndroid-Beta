package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class j4d implements qmc {
    public final byte a;
    public final t4d b;

    public j4d(t4d t4dVar, byte b) {
        this.a = b;
        this.b = t4dVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        t4d t4dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                t4dVar.r0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    t4dVar.f0 = wallettransaction.fee;
                    t4dVar.E0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                t4dVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    t4dVar.finishFragment();
                    return;
                }
                t4dVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    t4dVar.h = walletuseraddress.address;
                }
                za zaVar = t4dVar.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                }
                t4dVar.D0();
                t4dVar.t0();
                b4d b4dVar = t4dVar.w;
                if (b4dVar != null) {
                    b4dVar.a(t4dVar.h, t4dVar.f);
                    return;
                }
                return;
            case 3:
                t4dVar.h0 = (String) obj;
                t4dVar.i0 = ((Boolean) obj2).booleanValue();
                t4dVar.Q.setText(t4dVar.h0);
                TextView textView = t4dVar.Q;
                if (!TextUtils.isEmpty(t4dVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                t4dVar.F0();
                return;
            default:
                t4dVar.h0 = (String) obj;
                t4dVar.i0 = ((Boolean) obj2).booleanValue();
                t4dVar.Q.setText(t4dVar.h0);
                TextView textView2 = t4dVar.Q;
                if (!TextUtils.isEmpty(t4dVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                t4dVar.F0();
                return;
        }
    }
}
