package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class iva implements Runnable {
    public final byte a;
    public final p b;
    public final y51[] c;
    public final TL_stars.UniqueStarGiftValueInfo d;
    public final String e;

    public iva(p pVar, y51[] y51VarArr, TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo, String str, byte b) {
        this.a = b;
        this.b = pVar;
        this.c = y51VarArr;
        this.d = uniqueStarGiftValueInfo;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = this.d;
        y51[] y51VarArr = this.c;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.a(y51VarArr[0], nd6.a0(null, null, 2131749318, dj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), str));
                return;
            default:
                pVar.a(y51VarArr[0], nd6.a0(null, null, 2131749326, dj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), str));
                return;
        }
    }
}
