package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class e3b implements xpc {
    public final byte a;
    public final o6b b;

    public e3b(o6b o6bVar, byte b) {
        this.a = b;
        this.b = o6bVar;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                this.b.x2((View) obj2, (CharSequence) obj, ((Boolean) obj3).booleanValue());
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                o6b o6bVar = this.b;
                pv0 pv0Var = new pv0(o6bVar, (Runnable) obj3, arrayList, (vpc) obj2, (byte) 23);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj4;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !o6bVar.S2.contains(starGift.slug) && (o6bVar.T2.contains(starGift.slug) || o6bVar.B2((TL_stars.TL_starGiftUnique) starGift) || (!TextUtils.isEmpty(starGift.gift_address) && c.F(o6bVar.a).D().c(starGift.gift_address)))) {
                        arrayList2.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                if (arrayList2.isEmpty()) {
                    pv0Var.a(Boolean.TRUE);
                    return;
                } else {
                    o6bVar.g2(arrayList2, 0, new dv7(new boolean[]{false}, pv0Var, new int[]{arrayList2.size()}, (byte) 10));
                    return;
                }
        }
    }
}
