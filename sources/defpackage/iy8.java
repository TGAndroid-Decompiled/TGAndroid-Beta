package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class iy8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public iy8(nga ngaVar, TLRPC.TL_error tL_error, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 20;
        this.b = ngaVar;
        this.e = tL_error;
        this.d = tL_stickers_createStickerSet;
        this.c = tLObject;
    }

    private final void a() {
        v4b v4bVar = (v4b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        String str = (String) this.e;
        if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
            TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
            if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !v4bVar.I && v4bVar.a3 == nftitem && TextUtils.equals(v4bVar.C2, str)) {
                oj7.s1(v4bVar.a).k4(tL_payments_uniqueStarGift.users, false);
                oj7.s1(v4bVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                nftitem.gift = tL_starGiftUnique;
                v4bVar.i2(str, tL_starGiftUnique, v4bVar.A2);
            }
        }
    }

    private final void b() {
        v4b v4bVar = (v4b) this.b;
        boolean[] zArr = (boolean[]) this.c;
        TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
        k61[] k61VarArr = (k61[]) this.e;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        TL_stars.StarGift n1 = v4bVar.n1();
        h05.c(v4bVar.a).j(n1.gift_id, new qv0(v4bVar, n1, starGiftAttribute, k61VarArr, zArr, (byte) 8));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy8.run():void");
    }

    public iy8(cla claVar, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.a = (byte) 24;
        this.b = claVar;
        this.e = tL_error;
        this.c = tLObject;
        this.d = str;
    }

    public iy8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public iy8(Object obj, Object obj2, TLRPC.TL_error tL_error, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = tL_error;
        this.d = obj3;
    }

    public iy8(TLObject tLObject, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = tLObject;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
