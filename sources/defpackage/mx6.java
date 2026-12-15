package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class mx6 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public mx6(ru6 ru6Var, boolean z, TLRPC.PhotoSize photoSize, db7 db7Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = ru6Var;
        this.b = z;
        this.e = photoSize;
        this.f = db7Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mx6.run():void");
    }

    public mx6(sy6 sy6Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = sy6Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public mx6(m77 m77Var, boolean z, d77 d77Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, boolean z2) {
        this.d = m77Var;
        this.b = z;
        this.e = d77Var;
        this.f = str;
        this.h = tL_error;
        this.n = tLObject;
        this.c = z2;
    }

    public mx6(oj7 oj7Var, zi7 zi7Var, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, boolean z, boolean z2) {
        this.d = oj7Var;
        this.e = zi7Var;
        this.f = tL_error;
        this.h = eVar;
        this.n = tLObject;
        this.b = z;
        this.c = z2;
    }

    public mx6(v4b v4bVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, TLRPC.TL_error tL_error, TL_stars.saveStarGift savestargift) {
        this.d = v4bVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = tL_error;
        this.n = savestargift;
    }
}
