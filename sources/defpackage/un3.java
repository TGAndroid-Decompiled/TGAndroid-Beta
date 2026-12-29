package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public abstract class un3 extends f8f {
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
    public final fd3 i0;

    public un3(ch9 ch9Var, Activity activity, int i, int i2) {
        super(ch9Var, activity, i, 0, false, null, null);
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.b0 = new ArrayList();
        g7a g7aVar = (g7a) this;
        this.i0 = new fd3(g7aVar, (byte) 16);
        this.w = new ga2(g7aVar, (byte) 20);
        this.T = i;
        this.U = i2;
        O(false);
    }

    public final void W(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un3.W(boolean):void");
    }

    public final void X() {
        ArrayList arrayList = new ArrayList();
        int i = this.T;
        ArrayList arrayList2 = mk7.w1(i).y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-((g0c) obj).id));
            if (O0 != null && qe2.V(O0) && qe2.t0(O0) && !qe2.r0(O0)) {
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
