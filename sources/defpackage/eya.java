package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class eya implements Runnable {
    public final byte a;
    public final p b;
    public final w51[] c;
    public final TL_stars.UniqueStarGiftValueInfo d;
    public final String e;

    public eya(p pVar, w51[] w51VarArr, TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo, String str, byte b) {
        this.a = b;
        this.b = pVar;
        this.c = w51VarArr;
        this.d = uniqueStarGiftValueInfo;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = this.d;
        w51[] w51VarArr = this.c;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.a(w51VarArr[0], of6.a0(null, null, 2131749342, aj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), str));
                return;
            default:
                pVar.a(w51VarArr[0], of6.a0(null, null, 2131749350, aj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), str));
                return;
        }
    }
}
