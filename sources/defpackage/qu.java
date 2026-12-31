package defpackage;

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.l;
public final class qu implements Runnable {
    public final byte a = 0;
    public final TLObject b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public qu(t11 t11Var, bf[] bfVarArr, TLObject tLObject, int i, Uri uri, Context context, boolean z) {
        this.e = t11Var;
        this.f = bfVarArr;
        this.b = tLObject;
        this.c = i;
        this.h = uri;
        this.n = context;
        this.d = z;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu.run():void");
    }

    public qu(l lVar, TLObject tLObject, int i, tcd tcdVar, z77 z77Var, boolean z, String str) {
        this.e = lVar;
        this.b = tLObject;
        this.c = i;
        this.f = tcdVar;
        this.h = z77Var;
        this.d = z;
        this.n = str;
    }
}
