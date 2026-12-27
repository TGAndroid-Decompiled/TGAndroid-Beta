package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class tq3 extends wde {
    public final int T;
    public final int U;
    public final ArrayList V;
    public final ArrayList W;
    public final ArrayList X;
    public final ArrayList Y;
    public boolean Z;
    public boolean a0;
    public final ArrayList b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public int f0;
    public int g0;
    public String h0;
    public final bg3 i0;

    public tq3(oo9 oo9Var, Activity activity, int i, int i2) {
        super(oo9Var, activity, i, 0, false, null, null);
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.b0 = new ArrayList();
        ffa ffaVar = (ffa) this;
        this.i0 = new bg3(ffaVar, (byte) 16);
        this.w = new hc2(ffaVar, (byte) 20);
        this.T = i;
        this.U = i2;
        O(false);
    }

    public final void W(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq3.W(boolean):void");
    }

    public final void X() {
        ArrayList arrayList = new ArrayList();
        int i = this.T;
        ArrayList arrayList2 = kq7.w1(i).y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-((TLRPC.Dialog) obj).id));
            if (O0 != null && yg2.V(O0) && yg2.t0(O0) && !yg2.r0(O0)) {
                arrayList.add(O0);
                if (arrayList.size() >= 100) {
                    break;
                }
            }
        }
        ArrayList arrayList3 = this.b0;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
    }
}
