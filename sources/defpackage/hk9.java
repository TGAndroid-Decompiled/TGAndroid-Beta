package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class hk9 implements Runnable {
    public final byte a;
    public final zk9 b;
    public final hm0 c;

    public hk9(zk9 zk9Var, hm0 hm0Var, byte b) {
        this.a = b;
        this.b = zk9Var;
        this.c = hm0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hm0 hm0Var = this.c;
        zk9 zk9Var = this.b;
        switch (b) {
            case 0:
                View L1 = zk9Var.T.L1(hm0Var);
                boolean z = L1 instanceof fn9;
                om9 om9Var = zk9Var.T;
                if (z) {
                    ((fn9) L1).h(hm0Var, om9Var.getMapDelegate());
                    return;
                } else {
                    om9Var.j3.O(false);
                    return;
                }
            case 1:
                om9 om9Var2 = zk9Var.T;
                ArrayList arrayList = om9.D4;
                ?? tLObject = new TLObject();
                tLObject.caption_text = new urc();
                om9Var2.g5(this.c, tLObject, 0, 0, false, false);
                return;
            case 2:
                zk9Var.T.h5(hm0Var, new llc());
                return;
            case 3:
                zk9Var.T.h5(hm0Var, new TLObject());
                return;
            case 4:
                zk9Var.T.h5(hm0Var, new TLObject());
                return;
            case 5:
                om9 om9Var3 = zk9Var.T;
                ArrayList arrayList2 = om9.D4;
                ?? tLObject2 = new TLObject();
                tLObject2.caption_text = new urc();
                om9Var3.g5(this.c, tLObject2, 0, 0, false, false);
                return;
            case 6:
                zk9Var.T.i5(hm0Var, 0);
                return;
            case 7:
                zk9Var.T.i5(hm0Var, 1);
                return;
            case 8:
                zk9Var.T.i5(hm0Var, 2);
                return;
            default:
                zk9Var.T.i5(hm0Var, 3);
                return;
        }
    }
}
