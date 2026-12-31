package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class f9a implements Runnable {
    public final byte a = 2;
    public final int b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public f9a(yj0 yj0Var, Bitmap bitmap, int i, int i2, String str, boolean z) {
        this.e = yj0Var;
        this.f = bitmap;
        this.b = i;
        this.c = i2;
        this.h = str;
        this.d = z;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f9a.run():void");
    }

    public f9a(e17 e17Var, boolean z, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.e = e17Var;
        this.d = z;
        this.h = arrayList;
        this.f = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public f9a(hba hbaVar, boolean z, fac facVar, int i, ArrayList arrayList, int i2) {
        this.e = hbaVar;
        this.d = z;
        this.f = facVar;
        this.b = i;
        this.h = arrayList;
        this.c = i2;
    }

    public f9a(TLObject tLObject, int i, boolean z, int i2, String str, hp2 hp2Var) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
        this.h = hp2Var;
    }
}
