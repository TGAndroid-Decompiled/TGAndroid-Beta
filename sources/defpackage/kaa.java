package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class kaa implements Runnable {
    public final byte a = 0;
    public final hba b;
    public final boolean c;
    public final jxb d;
    public final fac e;
    public final TLObject f;
    public final z77 h;
    public final HashMap n;
    public final String r;
    public final TLMethod s;

    public kaa(hba hbaVar, jxb jxbVar, fac facVar, TLObject tLObject, z77 z77Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = hbaVar;
        this.d = jxbVar;
        this.e = facVar;
        this.f = tLObject;
        this.h = z77Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLMethod;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kaa.run():void");
    }

    public kaa(hba hbaVar, boolean z, jxb jxbVar, fac facVar, TLObject tLObject, z77 z77Var, HashMap hashMap, String str, TLMethod tLMethod) {
        this.b = hbaVar;
        this.c = z;
        this.d = jxbVar;
        this.e = facVar;
        this.f = tLObject;
        this.h = z77Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLMethod;
    }
}
