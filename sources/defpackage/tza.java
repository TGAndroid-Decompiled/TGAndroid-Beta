package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class tza implements y7f {
    public final byte a;
    public final c3b b;

    public tza(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                this.b.x2((View) obj2, (CharSequence) obj, ((Boolean) obj3).booleanValue());
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                c3b c3bVar = this.b;
                bw0 bw0Var = new bw0(c3bVar, (Runnable) obj3, arrayList, (w7f) obj2, (byte) 23);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj4;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !c3bVar.V2.contains(starGift.slug) && (c3bVar.W2.contains(starGift.slug) || c3bVar.B2((TL_stars.TL_starGiftUnique) starGift) || (!TextUtils.isEmpty(starGift.gift_address) && c.F(c3bVar.a).D().c(starGift.gift_address)))) {
                        arrayList2.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                if (arrayList2.isEmpty()) {
                    bw0Var.a(Boolean.TRUE);
                    return;
                } else {
                    c3bVar.g2(arrayList2, 0, new bg7(new boolean[]{false}, bw0Var, new int[]{arrayList2.size()}, (byte) 11));
                    return;
                }
        }
    }
}
