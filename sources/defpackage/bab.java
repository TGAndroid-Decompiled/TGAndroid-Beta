package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class bab implements Runnable {
    public final byte a;
    public final o b;
    public final b71[] c;
    public final TL_stars.UniqueStarGiftValueInfo d;
    public final String e;

    public bab(o oVar, b71[] b71VarArr, TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo, String str, byte b) {
        this.a = b;
        this.b = oVar;
        this.c = b71VarArr;
        this.d = uniqueStarGiftValueInfo;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = this.d;
        b71[] b71VarArr = this.c;
        o oVar = this.b;
        switch (b) {
            case 0:
                oVar.a(b71VarArr[0], on6.a0(null, null, 2131749282, yj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), str));
                return;
            default:
                oVar.a(b71VarArr[0], on6.a0(null, null, 2131749290, yj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), str));
                return;
        }
    }
}
