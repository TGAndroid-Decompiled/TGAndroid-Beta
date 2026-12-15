package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class n4d implements vmc {
    public final byte a;
    public final x4d b;

    public n4d(x4d x4dVar, byte b) {
        this.a = b;
        this.b = x4dVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        x4d x4dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                x4dVar.r0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    x4dVar.f0 = wallettransaction.fee;
                    x4dVar.E0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                x4dVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    x4dVar.finishFragment();
                    return;
                }
                x4dVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    x4dVar.h = walletuseraddress.address;
                }
                za zaVar = x4dVar.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                }
                x4dVar.D0();
                x4dVar.t0();
                f4d f4dVar = x4dVar.w;
                if (f4dVar != null) {
                    f4dVar.a(x4dVar.h, x4dVar.f);
                    return;
                }
                return;
            case 3:
                x4dVar.h0 = (String) obj;
                x4dVar.i0 = ((Boolean) obj2).booleanValue();
                x4dVar.Q.setText(x4dVar.h0);
                TextView textView = x4dVar.Q;
                if (!TextUtils.isEmpty(x4dVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                x4dVar.F0();
                return;
            default:
                x4dVar.h0 = (String) obj;
                x4dVar.i0 = ((Boolean) obj2).booleanValue();
                x4dVar.Q.setText(x4dVar.h0);
                TextView textView2 = x4dVar.Q;
                if (!TextUtils.isEmpty(x4dVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                x4dVar.F0();
                return;
        }
    }
}
