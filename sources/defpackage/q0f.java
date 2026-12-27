package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class q0f implements jhe {
    public final byte a;
    public final c1f b;

    public q0f(c1f c1fVar, byte b) {
        this.a = b;
        this.b = c1fVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        c1f c1fVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                c1fVar.y0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    c1fVar.i0 = wallettransaction.fee;
                    c1fVar.L0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                c1fVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    c1fVar.finishFragment();
                    return;
                }
                c1fVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    c1fVar.h = walletuseraddress.address;
                }
                za zaVar = c1fVar.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
                c1fVar.K0();
                c1fVar.A0();
                j0f j0fVar = c1fVar.w;
                if (j0fVar != null) {
                    j0fVar.a(c1fVar.h, c1fVar.f);
                    return;
                }
                return;
            case 3:
                c1fVar.k0 = (String) obj;
                c1fVar.l0 = ((Boolean) obj2).booleanValue();
                c1fVar.T.setText(c1fVar.k0);
                TextView textView = c1fVar.T;
                if (!TextUtils.isEmpty(c1fVar.k0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                c1fVar.M0();
                return;
            default:
                c1fVar.k0 = (String) obj;
                c1fVar.l0 = ((Boolean) obj2).booleanValue();
                c1fVar.T.setText(c1fVar.k0);
                TextView textView2 = c1fVar.T;
                if (!TextUtils.isEmpty(c1fVar.k0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                c1fVar.M0();
                return;
        }
    }
}
