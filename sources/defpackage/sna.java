package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sna implements Runnable {
    public final byte a = 2;
    public final int b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public sna(xk0 xk0Var, Bitmap bitmap, int i, int i2, String str, boolean z) {
        this.e = xk0Var;
        this.f = bitmap;
        this.b = i;
        this.c = i2;
        this.h = str;
        this.d = z;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sna.run():void");
    }

    public sna(gv1 gv1Var, boolean z, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.e = gv1Var;
        this.d = z;
        this.h = arrayList;
        this.f = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public sna(wpa wpaVar, boolean z, TLRPC.Message message, int i, ArrayList arrayList, int i2) {
        this.e = wpaVar;
        this.d = z;
        this.f = message;
        this.b = i;
        this.h = arrayList;
        this.c = i2;
    }

    public sna(TLObject tLObject, int i, boolean z, int i2, String str, kt2 kt2Var) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
        this.h = kt2Var;
    }
}
