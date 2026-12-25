package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class aab implements xwc {
    public final byte a;
    public final ndb b;

    public aab(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                this.b.x2((View) obj2, (CharSequence) obj, ((Boolean) obj3).booleanValue());
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                ndb ndbVar = this.b;
                fx0 fx0Var = new fx0(ndbVar, (Runnable) obj3, arrayList, (vwc) obj2, (byte) 23);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj4;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !ndbVar.V2.contains(starGift.slug) && (ndbVar.W2.contains(starGift.slug) || ndbVar.B2((TL_stars.TL_starGiftUnique) starGift) || (!TextUtils.isEmpty(starGift.gift_address) && c.F(ndbVar.a).D().c(starGift.gift_address)))) {
                        arrayList2.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                if (arrayList2.isEmpty()) {
                    fx0Var.a(Boolean.TRUE);
                    return;
                } else {
                    ndbVar.g2(arrayList2, 0, new z08(new boolean[]{false}, fx0Var, new int[]{arrayList2.size()}, (byte) 10));
                    return;
                }
        }
    }
}
