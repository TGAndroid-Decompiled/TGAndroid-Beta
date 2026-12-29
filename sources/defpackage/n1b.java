package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class n1b implements pbf {
    public final byte a;
    public final v4b b;

    public n1b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                this.b.x2((View) obj2, (CharSequence) obj, ((Boolean) obj3).booleanValue());
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                v4b v4bVar = this.b;
                bw0 bw0Var = new bw0(v4bVar, (Runnable) obj3, arrayList, (nbf) obj2, (byte) 23);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj4;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !v4bVar.V2.contains(starGift.slug) && (v4bVar.W2.contains(starGift.slug) || v4bVar.B2((TL_stars.TL_starGiftUnique) starGift) || (!TextUtils.isEmpty(starGift.gift_address) && c.F(v4bVar.a).D().c(starGift.gift_address)))) {
                        arrayList2.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                if (arrayList2.isEmpty()) {
                    bw0Var.a(Boolean.TRUE);
                    return;
                } else {
                    v4bVar.g2(arrayList2, 0, new wy6(new boolean[]{false}, bw0Var, new int[]{arrayList2.size()}, (byte) 13));
                    return;
                }
        }
    }
}
