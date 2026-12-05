package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class n1d implements yjc {
    public final byte a;
    public final x1d b;

    public n1d(x1d x1dVar, byte b) {
        this.a = b;
        this.b = x1dVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        x1d x1dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                x1dVar.q0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    x1dVar.f0 = wallettransaction.fee;
                    x1dVar.D0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                x1dVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    x1dVar.finishFragment();
                    return;
                }
                x1dVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    x1dVar.h = walletuseraddress.address;
                }
                wa waVar = x1dVar.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                }
                x1dVar.C0();
                x1dVar.s0();
                g1d g1dVar = x1dVar.w;
                if (g1dVar != null) {
                    g1dVar.a(x1dVar.h, x1dVar.f);
                    return;
                }
                return;
            case 3:
                x1dVar.h0 = (String) obj;
                x1dVar.i0 = ((Boolean) obj2).booleanValue();
                x1dVar.Q.setText(x1dVar.h0);
                TextView textView = x1dVar.Q;
                if (!TextUtils.isEmpty(x1dVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                x1dVar.E0();
                return;
            default:
                x1dVar.h0 = (String) obj;
                x1dVar.i0 = ((Boolean) obj2).booleanValue();
                x1dVar.Q.setText(x1dVar.h0);
                TextView textView2 = x1dVar.Q;
                if (!TextUtils.isEmpty(x1dVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                x1dVar.E0();
                return;
        }
    }
}
