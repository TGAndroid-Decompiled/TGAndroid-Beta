package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class u1d implements fkc {
    public final byte a;
    public final e2d b;

    public u1d(e2d e2dVar, byte b) {
        this.a = b;
        this.b = e2dVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        e2d e2dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                e2dVar.q0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    e2dVar.f0 = wallettransaction.fee;
                    e2dVar.D0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                e2dVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    e2dVar.finishFragment();
                    return;
                }
                e2dVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    e2dVar.h = walletuseraddress.address;
                }
                ya yaVar = e2dVar.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                }
                e2dVar.C0();
                e2dVar.s0();
                n1d n1dVar = e2dVar.w;
                if (n1dVar != null) {
                    n1dVar.a(e2dVar.h, e2dVar.f);
                    return;
                }
                return;
            case 3:
                e2dVar.h0 = (String) obj;
                e2dVar.i0 = ((Boolean) obj2).booleanValue();
                e2dVar.Q.setText(e2dVar.h0);
                TextView textView = e2dVar.Q;
                if (!TextUtils.isEmpty(e2dVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                e2dVar.E0();
                return;
            default:
                e2dVar.h0 = (String) obj;
                e2dVar.i0 = ((Boolean) obj2).booleanValue();
                e2dVar.Q.setText(e2dVar.h0);
                TextView textView2 = e2dVar.Q;
                if (!TextUtils.isEmpty(e2dVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                e2dVar.E0();
                return;
        }
    }
}
