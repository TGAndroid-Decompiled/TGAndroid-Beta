package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class czc implements lhc {
    public final byte a;
    public final nzc b;

    public czc(nzc nzcVar, byte b) {
        this.a = b;
        this.b = nzcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        nzc nzcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                nzcVar.p0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    nzcVar.f0 = wallettransaction.fee;
                    nzcVar.C0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                nzcVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    nzcVar.finishFragment();
                    return;
                }
                nzcVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    nzcVar.h = walletuseraddress.address;
                }
                va vaVar = nzcVar.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
                }
                nzcVar.B0();
                nzcVar.r0();
                vyc vycVar = nzcVar.w;
                if (vycVar != null) {
                    vycVar.a(nzcVar.h, nzcVar.f);
                    return;
                }
                return;
            case 3:
                nzcVar.h0 = (String) obj;
                nzcVar.i0 = ((Boolean) obj2).booleanValue();
                nzcVar.Q.setText(nzcVar.h0);
                TextView textView = nzcVar.Q;
                if (!TextUtils.isEmpty(nzcVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                nzcVar.D0();
                return;
            default:
                nzcVar.h0 = (String) obj;
                nzcVar.i0 = ((Boolean) obj2).booleanValue();
                nzcVar.Q.setText(nzcVar.h0);
                TextView textView2 = nzcVar.Q;
                if (!TextUtils.isEmpty(nzcVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                nzcVar.D0();
                return;
        }
    }
}
