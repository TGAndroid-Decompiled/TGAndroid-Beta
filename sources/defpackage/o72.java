package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class o72 implements Runnable {
    public final byte a;
    public final b82 b;
    public final hm0 c;

    public o72(b82 b82Var, hm0 hm0Var, byte b) {
        this.a = b;
        this.b = b82Var;
        this.c = hm0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hm0 hm0Var = this.c;
        b82 b82Var = this.b;
        switch (b) {
            case 0:
                om9 om9Var = b82Var.N;
                View L1 = om9Var.L1(hm0Var);
                if (L1 instanceof fn9) {
                    ((fn9) L1).h(hm0Var, om9Var.getMapDelegate());
                    return;
                } else {
                    om9Var.j3.O(false);
                    return;
                }
            case 1:
                b82Var.N.i5(hm0Var, 0);
                return;
            case 2:
                b82Var.N.i5(hm0Var, 1);
                return;
            case 3:
                b82Var.N.i5(hm0Var, 2);
                return;
            case 4:
                b82Var.N.i5(hm0Var, 3);
                return;
            case 5:
                b82Var.N.h5(hm0Var, new TLObject());
                return;
            case 6:
                om9 om9Var2 = b82Var.N;
                ArrayList arrayList = om9.D4;
                ?? tLObject = new TLObject();
                tLObject.caption_text = new urc();
                om9Var2.g5(this.c, tLObject, 0, 0, false, false);
                return;
            case 7:
                om9 om9Var3 = b82Var.N;
                ArrayList arrayList2 = om9.D4;
                ?? tLObject2 = new TLObject();
                tLObject2.caption_text = new urc();
                om9Var3.g5(this.c, tLObject2, 0, 0, false, false);
                return;
            case 8:
                b82Var.N.h5(hm0Var, new llc());
                return;
            default:
                b82Var.N.h5(hm0Var, new TLObject());
                return;
        }
    }
}
