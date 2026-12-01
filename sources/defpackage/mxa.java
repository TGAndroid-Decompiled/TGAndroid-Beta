package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class mxa implements Runnable {
    public final byte a;
    public final p b;
    public final k51[] c;
    public final TL_stars.UniqueStarGiftValueInfo d;
    public final String e;

    public mxa(p pVar, k51[] k51VarArr, TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo, String str, byte b) {
        this.a = b;
        this.b = pVar;
        this.c = k51VarArr;
        this.d = uniqueStarGiftValueInfo;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = this.d;
        k51[] k51VarArr = this.c;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.a(k51VarArr[0], ue6.a0(null, null, 2131749342, ni0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), str));
                return;
            default:
                pVar.a(k51VarArr[0], ue6.a0(null, null, 2131749350, ni0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), str));
                return;
        }
    }
}
