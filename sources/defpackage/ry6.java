package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ry6 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ry6(xv6 xv6Var, boolean z, TLRPC.PhotoSize photoSize, dc7 dc7Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = xv6Var;
        this.b = z;
        this.e = photoSize;
        this.f = dc7Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ry6.run():void");
    }

    public ry6(zz6 zz6Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = zz6Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public ry6(q87 q87Var, boolean z, i87 i87Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, boolean z2) {
        this.d = q87Var;
        this.b = z;
        this.e = i87Var;
        this.f = str;
        this.h = tL_error;
        this.n = tLObject;
        this.c = z2;
    }

    public ry6(mk7 mk7Var, yj7 yj7Var, TLRPC.TL_error tL_error, e eVar, TLMethod tLMethod, boolean z, boolean z2) {
        this.d = mk7Var;
        this.e = yj7Var;
        this.f = tL_error;
        this.h = eVar;
        this.n = tLMethod;
        this.b = z;
        this.c = z2;
    }

    public ry6(v4b v4bVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, TLRPC.TL_error tL_error, s9e s9eVar) {
        this.d = v4bVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = tL_error;
        this.n = s9eVar;
    }
}
