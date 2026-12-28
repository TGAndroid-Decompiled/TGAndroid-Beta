package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lx6 implements Runnable {
    public final byte a = 4;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public lx6(ru6 ru6Var, boolean z, TLRPC.PhotoSize photoSize, xa7 xa7Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = ru6Var;
        this.b = z;
        this.e = photoSize;
        this.f = xa7Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx6.run():void");
    }

    public lx6(sy6 sy6Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = sy6Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public lx6(k77 k77Var, boolean z, b77 b77Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, boolean z2) {
        this.d = k77Var;
        this.b = z;
        this.e = b77Var;
        this.f = str;
        this.h = tL_error;
        this.n = tLObject;
        this.c = z2;
    }

    public lx6(gj7 gj7Var, ti7 ti7Var, TLRPC.TL_error tL_error, e eVar, TLMethod tLMethod, boolean z, boolean z2) {
        this.d = gj7Var;
        this.e = ti7Var;
        this.f = tL_error;
        this.h = eVar;
        this.n = tLMethod;
        this.b = z;
        this.c = z2;
    }

    public lx6(c3b c3bVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, TLRPC.TL_error tL_error, v6e v6eVar) {
        this.d = c3bVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = tL_error;
        this.n = v6eVar;
    }
}
