package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class ri2 extends no9 {
    public final krd c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public ri2(int i, long j, krd krdVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = krdVar;
        this.h = i;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    public final void E(int i) {
        wud wudVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                wudVar = null;
            } else {
                wudVar = (wud) weakReference.get();
            }
            if (wudVar != null) {
                wudVar.setSelected(false);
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
    public final void t(defpackage.pp9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ri2.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new pp9(new wud(this.h, this.n ? 1 : 0, this.c, context));
    }
}
