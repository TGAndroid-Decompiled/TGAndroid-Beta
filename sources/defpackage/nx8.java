package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class nx8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public nx8(String str, hlc hlcVar, e eVar, glc glcVar) {
        this.a = (byte) 7;
        this.d = str;
        this.b = hlcVar;
        this.c = eVar;
        this.e = glcVar;
    }

    private final void a() {
        h3b h3bVar = (h3b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
        String str = (String) this.d;
        if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
            TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
            if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !h3bVar.I && h3bVar.X2 == nftitem && TextUtils.equals(h3bVar.z2, str)) {
                xi7.s1(h3bVar.a).k4(tL_payments_uniqueStarGift.users, false);
                xi7.s1(h3bVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                nftitem.gift = tL_starGiftUnique;
                h3bVar.h2(str, tL_starGiftUnique, h3bVar.x2);
            }
        }
    }

    private final void b() {
        h3b h3bVar = (h3b) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
        h3bVar.g3 = true;
        h3bVar.g2((pa7) this.c, null);
        h3bVar.v2(0, true, null);
        bn4 bn4Var = h3bVar.R1;
        if (bn4Var != null) {
            bn4Var.c(true);
        }
        s5b.v(h3bVar.a, false).L();
        j5b D = s5b.v(h3bVar.a, false).D(njc.h(h3bVar.a).e(), false);
        if (D != null) {
            D.m(arrayList, starGift);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nx8.run():void");
    }

    public nx8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public nx8(zu7 zu7Var, TLObject tLObject, Object obj, String str, byte b) {
        this.a = b;
        this.b = zu7Var;
        this.c = tLObject;
        this.e = obj;
        this.d = str;
    }
}
