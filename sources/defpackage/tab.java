package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class tab implements lhe {
    public final byte a;
    public final geb b;

    public tab(geb gebVar, byte b) {
        this.a = b;
        this.b = gebVar;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                this.b.x2((View) obj2, (CharSequence) obj, ((Boolean) obj3).booleanValue());
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                geb gebVar = this.b;
                bx0 bx0Var = new bx0(gebVar, (Runnable) obj3, arrayList, (jhe) obj2, (byte) 23);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj4;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !gebVar.V2.contains(starGift.slug) && (gebVar.W2.contains(starGift.slug) || gebVar.B2((TL_stars.TL_starGiftUnique) starGift) || (!TextUtils.isEmpty(starGift.gift_address) && c.F(gebVar.a).D().c(starGift.gift_address)))) {
                        arrayList2.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                if (arrayList2.isEmpty()) {
                    bx0Var.a(Boolean.TRUE);
                    return;
                } else {
                    gebVar.g2(arrayList2, 0, new mn7(new boolean[]{false}, bx0Var, new int[]{arrayList2.size()}, (byte) 11));
                    return;
                }
        }
    }
}
