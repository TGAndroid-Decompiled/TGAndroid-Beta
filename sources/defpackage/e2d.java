package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class e2d implements qkc {
    public final byte a;
    public final p2d b;

    public e2d(p2d p2dVar, byte b) {
        this.a = b;
        this.b = p2dVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        p2d p2dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                p2dVar.r0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    p2dVar.f0 = wallettransaction.fee;
                    p2dVar.E0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                p2dVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    p2dVar.finishFragment();
                    return;
                }
                p2dVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    p2dVar.h = walletuseraddress.address;
                }
                ya yaVar = p2dVar.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                }
                p2dVar.D0();
                p2dVar.t0();
                x1d x1dVar = p2dVar.w;
                if (x1dVar != null) {
                    x1dVar.a(p2dVar.h, p2dVar.f);
                    return;
                }
                return;
            case 3:
                p2dVar.h0 = (String) obj;
                p2dVar.i0 = ((Boolean) obj2).booleanValue();
                p2dVar.Q.setText(p2dVar.h0);
                TextView textView = p2dVar.Q;
                if (!TextUtils.isEmpty(p2dVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                p2dVar.F0();
                return;
            default:
                p2dVar.h0 = (String) obj;
                p2dVar.i0 = ((Boolean) obj2).booleanValue();
                p2dVar.Q.setText(p2dVar.h0);
                TextView textView2 = p2dVar.Q;
                if (!TextUtils.isEmpty(p2dVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                p2dVar.F0();
                return;
        }
    }
}
