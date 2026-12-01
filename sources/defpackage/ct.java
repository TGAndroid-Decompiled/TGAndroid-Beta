package defpackage;

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class ct implements Runnable {
    public final byte a = 0;
    public final Object b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ct(x01 x01Var, hd[] hdVarArr, TLObject tLObject, int i, Uri uri, Context context, boolean z) {
        this.e = x01Var;
        this.f = hdVarArr;
        this.b = tLObject;
        this.c = i;
        this.h = uri;
        this.n = context;
        this.d = z;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct.run():void");
    }

    public ct(wn3 wn3Var, int[] iArr, String str, String str2, boolean z, int i, Runnable runnable) {
        this.e = wn3Var;
        this.b = iArr;
        this.n = str;
        this.f = str2;
        this.d = z;
        this.c = i;
        this.h = runnable;
    }

    public ct(o oVar, TLObject tLObject, int i, TLRPC.WebPage webPage, a87 a87Var, boolean z, String str) {
        this.e = oVar;
        this.b = tLObject;
        this.c = i;
        this.f = webPage;
        this.h = a87Var;
        this.d = z;
        this.n = str;
    }
}
