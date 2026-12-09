package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class o2d implements zkc {
    public final byte a;
    public final a3d b;

    public o2d(a3d a3dVar, byte b) {
        this.a = b;
        this.b = a3dVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        a3d a3dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                a3dVar.q0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    a3dVar.f0 = wallettransaction.fee;
                    a3dVar.D0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                a3dVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    a3dVar.finishFragment();
                    return;
                }
                a3dVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    a3dVar.h = walletuseraddress.address;
                }
                za zaVar = a3dVar.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                }
                a3dVar.C0();
                a3dVar.s0();
                h2d h2dVar = a3dVar.w;
                if (h2dVar != null) {
                    h2dVar.a(a3dVar.h, a3dVar.f);
                    return;
                }
                return;
            case 3:
                a3dVar.h0 = (String) obj;
                a3dVar.i0 = ((Boolean) obj2).booleanValue();
                a3dVar.Q.setText(a3dVar.h0);
                TextView textView = a3dVar.Q;
                if (!TextUtils.isEmpty(a3dVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                a3dVar.E0();
                return;
            default:
                a3dVar.h0 = (String) obj;
                a3dVar.i0 = ((Boolean) obj2).booleanValue();
                a3dVar.Q.setText(a3dVar.h0);
                TextView textView2 = a3dVar.Q;
                if (!TextUtils.isEmpty(a3dVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                a3dVar.E0();
                return;
        }
    }
}
