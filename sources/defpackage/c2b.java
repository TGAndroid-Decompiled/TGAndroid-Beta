package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class c2b implements Runnable {
    public final byte a;
    public final p b;
    public final k61[] c;
    public final TL_stars.UniqueStarGiftValueInfo d;
    public final String e;

    public c2b(p pVar, k61[] k61VarArr, TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo, String str, byte b) {
        this.a = b;
        this.b = pVar;
        this.c = k61VarArr;
        this.d = uniqueStarGiftValueInfo;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = this.d;
        k61[] k61VarArr = this.c;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.a(k61VarArr[0], ii6.a0(null, null, 2131749317, mj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), str));
                return;
            default:
                pVar.a(k61VarArr[0], ii6.a0(null, null, 2131749325, mj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), str));
                return;
        }
    }
}
