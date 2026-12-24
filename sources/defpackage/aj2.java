package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class aj2 extends to9 {
    public final h8c c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public aj2(int i, long j, h8c h8cVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = h8cVar;
        this.h = i;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    public final void E(int i) {
        sbc sbcVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                sbcVar = null;
            } else {
                sbcVar = (sbc) weakReference.get();
            }
            if (sbcVar != null) {
                sbcVar.setSelected(false);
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
    public final void t(defpackage.vp9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj2.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new vp9(new sbc(this.h, this.n ? 1 : 0, this.c, context));
    }
}
