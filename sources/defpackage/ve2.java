package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class ve2 extends k99 {
    public final kqb c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public ve2(int i, long j, kqb kqbVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = kqbVar;
        this.h = i;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return false;
    }

    public final void E(int i) {
        ptb ptbVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                ptbVar = null;
            } else {
                ptbVar = (ptb) weakReference.get();
            }
            if (ptbVar != null) {
                ptbVar.setSelected(false);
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
    public final void t(defpackage.na9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve2.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new na9(new ptb(this.h, this.n ? 1 : 0, this.c, context));
    }
}
