package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class d4b implements Runnable {
    public final byte a;
    public final p b;
    public final h61[] c;
    public final TL_stars.UniqueStarGiftValueInfo d;
    public final String e;

    public d4b(p pVar, h61[] h61VarArr, TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo, String str, byte b) {
        this.a = b;
        this.b = pVar;
        this.c = h61VarArr;
        this.d = uniqueStarGiftValueInfo;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = this.d;
        h61[] h61VarArr = this.c;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.a(h61VarArr[0], wi6.a0(null, null, 2131749269, mj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), str));
                return;
            default:
                pVar.a(h61VarArr[0], wi6.a0(null, null, 2131749277, mj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), str));
                return;
        }
    }
}
