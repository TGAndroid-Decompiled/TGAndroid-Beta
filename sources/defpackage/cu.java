package defpackage;

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class cu implements Runnable {
    public final byte a = 0;
    public final TLObject b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public cu(u11 u11Var, ce[] ceVarArr, TLObject tLObject, int i, Uri uri, Context context, boolean z) {
        this.e = u11Var;
        this.f = ceVarArr;
        this.b = tLObject;
        this.c = i;
        this.h = uri;
        this.n = context;
        this.d = z;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu.run():void");
    }

    public cu(o oVar, TLObject tLObject, int i, TLRPC.WebPage webPage, ca7 ca7Var, boolean z, String str) {
        this.e = oVar;
        this.b = tLObject;
        this.c = i;
        this.f = webPage;
        this.h = ca7Var;
        this.d = z;
        this.n = str;
    }
}
