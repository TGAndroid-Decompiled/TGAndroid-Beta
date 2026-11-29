package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class sf2 extends t99 {
    public final wqb c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public sf2(int i, long j, wqb wqbVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = wqbVar;
        this.h = i;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    public final void E(int i) {
        cub cubVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                cubVar = null;
            } else {
                cubVar = (cub) weakReference.get();
            }
            if (cubVar != null) {
                cubVar.setSelected(false);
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
    public final void t(defpackage.xa9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf2.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new xa9(new cub(this.h, this.n ? 1 : 0, this.c, context));
    }
}
