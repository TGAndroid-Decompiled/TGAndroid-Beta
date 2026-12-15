package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class kx6 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public kx6(pu6 pu6Var, boolean z, TLRPC.PhotoSize photoSize, bb7 bb7Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = pu6Var;
        this.b = z;
        this.e = photoSize;
        this.f = bb7Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kx6.run():void");
    }

    public kx6(qy6 qy6Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = qy6Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public kx6(k77 k77Var, boolean z, b77 b77Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, boolean z2) {
        this.d = k77Var;
        this.b = z;
        this.e = b77Var;
        this.f = str;
        this.h = tL_error;
        this.n = tLObject;
        this.c = z2;
    }

    public kx6(mj7 mj7Var, xi7 xi7Var, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, boolean z, boolean z2) {
        this.d = mj7Var;
        this.e = xi7Var;
        this.f = tL_error;
        this.h = eVar;
        this.n = tLObject;
        this.b = z;
        this.c = z2;
    }

    public kx6(t4b t4bVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, TLRPC.TL_error tL_error, TL_stars.saveStarGift savestargift) {
        this.d = t4bVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = tL_error;
        this.n = savestargift;
    }
}
