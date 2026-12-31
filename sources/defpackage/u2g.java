package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class u2g implements rjf {
    public final byte a;
    public final e3g b;

    public u2g(e3g e3gVar, byte b) {
        this.a = b;
        this.b = e3gVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        e3g e3gVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                e3gVar.x0((mcd) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    e3gVar.i0 = wallettransaction.fee;
                    e3gVar.L0();
                    return;
                }
                return;
            case 2:
                mcd mcdVar = (mcd) obj;
                e3gVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    e3gVar.finishFragment();
                    return;
                }
                e3gVar.e = mcdVar;
                if (mcdVar != null) {
                    e3gVar.h = mcdVar.address;
                }
                za zaVar = e3gVar.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
                e3gVar.K0();
                e3gVar.z0();
                n2g n2gVar = e3gVar.w;
                if (n2gVar != null) {
                    n2gVar.a(e3gVar.f, e3gVar.h);
                    return;
                }
                return;
            case 3:
                e3gVar.k0 = (String) obj;
                e3gVar.l0 = ((Boolean) obj2).booleanValue();
                e3gVar.T.setText(e3gVar.k0);
                TextView textView = e3gVar.T;
                if (!TextUtils.isEmpty(e3gVar.k0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                e3gVar.M0();
                return;
            default:
                e3gVar.k0 = (String) obj;
                e3gVar.l0 = ((Boolean) obj2).booleanValue();
                e3gVar.T.setText(e3gVar.k0);
                TextView textView2 = e3gVar.T;
                if (!TextUtils.isEmpty(e3gVar.k0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                e3gVar.M0();
                return;
        }
    }
}
