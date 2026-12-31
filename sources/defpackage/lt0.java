package defpackage;

import android.content.Context;
import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class lt0 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public lt0(bf bfVar, Context context, int i, long j, aod aodVar, File[] fileArr, wue wueVar, hv0 hv0Var, p pVar) {
        this.d = bfVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = aodVar;
        this.h = fileArr;
        this.n = wueVar;
        this.r = hv0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt0.run():void");
    }

    public lt0(bf bfVar, TLObject tLObject, l5 l5Var, nz5 nz5Var, long j, Context context, e eVar, int i, bnc bncVar) {
        this.d = bfVar;
        this.f = tLObject;
        this.h = l5Var;
        this.n = nz5Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = bncVar;
    }

    public lt0(aa5 aa5Var, fvd fvdVar, t1d t1dVar, v75 v75Var, String str, byte[] bArr, ye2 ye2Var, long j, int i) {
        this.d = aa5Var;
        this.e = fvdVar;
        this.f = t1dVar;
        this.h = v75Var;
        this.n = str;
        this.r = bArr;
        this.s = ye2Var;
        this.b = j;
        this.c = i;
    }

    public lt0(yjf yjfVar, TLObject tLObject, int i, Context context, wue wueVar, j41 j41Var, Boolean bool, long j, cz7 cz7Var) {
        this.d = yjfVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = wueVar;
        this.h = j41Var;
        this.r = bool;
        this.b = j;
        this.s = cz7Var;
    }
}
