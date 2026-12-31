package defpackage;

import android.app.Activity;
import android.net.Uri;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Wallet.c;
public final class j75 implements Runnable {
    public final byte a;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public j75(pe8 pe8Var, String str, int i, TLObject tLObject, boolean z, s8d s8dVar) {
        this.a = (byte) 1;
        this.d = pe8Var;
        this.e = str;
        this.b = i;
        this.f = tLObject;
        this.c = z;
        this.h = s8dVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j75.run():void");
    }

    public j75(om9 om9Var, Uri uri, boolean z, String str, int i, hm0 hm0Var) {
        this.a = (byte) 2;
        this.d = om9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = hm0Var;
    }

    public j75(Activity activity, int i, c2c c2cVar, boolean z, tyb tybVar, HashSet hashSet) {
        this.a = (byte) 5;
        this.d = activity;
        this.b = i;
        this.e = c2cVar;
        this.c = z;
        this.f = tybVar;
        this.h = hashSet;
    }

    public j75(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public j75(c cVar, boolean z, v75 v75Var, yud yudVar, int i, rjf rjfVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = v75Var;
        this.f = yudVar;
        this.b = i;
        this.h = rjfVar;
    }
}
