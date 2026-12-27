package defpackage;

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class dv implements Runnable {
    public final byte a = 1;
    public final TLObject b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public dv(f31 f31Var, df[] dfVarArr, TLObject tLObject, int i, Uri uri, Context context, boolean z) {
        this.e = f31Var;
        this.f = dfVarArr;
        this.b = tLObject;
        this.c = i;
        this.h = uri;
        this.n = context;
        this.d = z;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv.run():void");
    }

    public dv(o oVar, TLObject tLObject, int i, TLRPC.WebPage webPage, vh7 vh7Var, boolean z, String str) {
        this.e = oVar;
        this.b = tLObject;
        this.c = i;
        this.f = webPage;
        this.h = vh7Var;
        this.d = z;
        this.n = str;
    }
}
