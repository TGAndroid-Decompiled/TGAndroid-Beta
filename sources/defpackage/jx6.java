package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class jx6 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public jx6(ou6 ou6Var, boolean z, TLRPC.PhotoSize photoSize, ab7 ab7Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = ou6Var;
        this.b = z;
        this.e = photoSize;
        this.f = ab7Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jx6.run():void");
    }

    public jx6(py6 py6Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = py6Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public jx6(j77 j77Var, boolean z, a77 a77Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, boolean z2) {
        this.d = j77Var;
        this.b = z;
        this.e = a77Var;
        this.f = str;
        this.h = tL_error;
        this.n = tLObject;
        this.c = z2;
    }

    public jx6(lj7 lj7Var, wi7 wi7Var, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, boolean z, boolean z2) {
        this.d = lj7Var;
        this.e = wi7Var;
        this.f = tL_error;
        this.h = eVar;
        this.n = tLObject;
        this.b = z;
        this.c = z2;
    }

    public jx6(s4b s4bVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, TLRPC.TL_error tL_error, TL_stars.saveStarGift savestargift) {
        this.d = s4bVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = tL_error;
        this.n = savestargift;
    }
}
