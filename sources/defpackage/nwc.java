package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class nwc implements zec {
    public final byte a;
    public final zwc b;

    public nwc(zwc zwcVar, byte b) {
        this.a = b;
        this.b = zwcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        zwc zwcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                zwcVar.o0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    zwcVar.f0 = wallettransaction.fee;
                    zwcVar.C0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                zwcVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    zwcVar.finishFragment();
                    return;
                }
                zwcVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    zwcVar.h = walletuseraddress.address;
                }
                va vaVar = zwcVar.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
                }
                zwcVar.B0();
                zwcVar.q0();
                gwc gwcVar = zwcVar.w;
                if (gwcVar != null) {
                    gwcVar.a(zwcVar.h, zwcVar.f);
                    return;
                }
                return;
            case 3:
                zwcVar.h0 = (String) obj;
                zwcVar.i0 = ((Boolean) obj2).booleanValue();
                zwcVar.Q.setText(zwcVar.h0);
                TextView textView = zwcVar.Q;
                if (!TextUtils.isEmpty(zwcVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                zwcVar.D0();
                return;
            default:
                zwcVar.h0 = (String) obj;
                zwcVar.i0 = ((Boolean) obj2).booleanValue();
                zwcVar.Q.setText(zwcVar.h0);
                TextView textView2 = zwcVar.Q;
                if (!TextUtils.isEmpty(zwcVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                zwcVar.D0();
                return;
        }
    }
}
