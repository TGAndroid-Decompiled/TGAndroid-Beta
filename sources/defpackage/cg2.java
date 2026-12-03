package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class cg2 extends kc9 {
    public final rtb c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public cg2(int i, long j, rtb rtbVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = rtbVar;
        this.h = i;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return false;
    }

    public final void E(int i) {
        wwb wwbVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                wwbVar = null;
            } else {
                wwbVar = (wwb) weakReference.get();
            }
            if (wwbVar != null) {
                wwbVar.setSelected(false);
            }
        }
        this.f = i;
        g(i);
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override
    public final void t(defpackage.od9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg2.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new od9(new wwb(this.h, this.n ? 1 : 0, this.c, context));
    }
}
