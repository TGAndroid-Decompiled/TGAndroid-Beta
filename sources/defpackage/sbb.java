package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class sbb implements Runnable {
    public final byte a;
    public final o b;
    public final v71[] c;
    public final TL_stars.UniqueStarGiftValueInfo d;
    public final String e;

    public sbb(o oVar, v71[] v71VarArr, TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo, String str, byte b) {
        this.a = b;
        this.b = oVar;
        this.c = v71VarArr;
        this.d = uniqueStarGiftValueInfo;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = this.d;
        v71[] v71VarArr = this.c;
        o oVar = this.b;
        switch (b) {
            case 0:
                oVar.a(v71VarArr[0], qo6.a0(null, null, 2131749239, vk0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), str));
                return;
            default:
                oVar.a(v71VarArr[0], qo6.a0(null, null, 2131749247, vk0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), str));
                return;
        }
    }
}
