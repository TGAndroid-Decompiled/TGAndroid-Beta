package defpackage;

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.l;
public final class ru implements Runnable {
    public final byte a = 1;
    public final TLObject b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ru(e21 e21Var, ze[] zeVarArr, TLObject tLObject, int i, Uri uri, Context context, boolean z) {
        this.e = e21Var;
        this.f = zeVarArr;
        this.b = tLObject;
        this.c = i;
        this.h = uri;
        this.n = context;
        this.d = z;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru.run():void");
    }

    public ru(l lVar, TLObject tLObject, int i, d5d d5dVar, dc7 dc7Var, boolean z, String str) {
        this.e = lVar;
        this.b = tLObject;
        this.c = i;
        this.f = d5dVar;
        this.h = dc7Var;
        this.d = z;
        this.n = str;
    }
}
