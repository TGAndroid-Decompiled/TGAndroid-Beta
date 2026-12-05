package defpackage;

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class rt implements Runnable {
    public final byte a = 1;
    public final TLObject b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public rt(k11 k11Var, qd[] qdVarArr, TLObject tLObject, int i, Uri uri, Context context, boolean z) {
        this.e = k11Var;
        this.f = qdVarArr;
        this.b = tLObject;
        this.c = i;
        this.h = uri;
        this.n = context;
        this.d = z;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rt.run():void");
    }

    public rt(o oVar, TLObject tLObject, int i, TLRPC.WebPage webPage, e97 e97Var, boolean z, String str) {
        this.e = oVar;
        this.b = tLObject;
        this.c = i;
        this.f = webPage;
        this.h = e97Var;
        this.d = z;
        this.n = str;
    }
}
