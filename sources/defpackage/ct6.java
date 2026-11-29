package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class ct6 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ct6(hq6 hq6Var, boolean z, TLRPC.PhotoSize photoSize, s67 s67Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = hq6Var;
        this.b = z;
        this.e = photoSize;
        this.f = s67Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct6.run():void");
    }

    public ct6(iu6 iu6Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = iu6Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public ct6(c37 c37Var, boolean z, t27 t27Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, boolean z2) {
        this.d = c37Var;
        this.b = z;
        this.e = t27Var;
        this.f = str;
        this.h = tL_error;
        this.n = tLObject;
        this.c = z2;
    }

    public ct6(ye7 ye7Var, ke7 ke7Var, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, boolean z, boolean z2) {
        this.d = ye7Var;
        this.e = ke7Var;
        this.f = tL_error;
        this.h = eVar;
        this.n = tLObject;
        this.b = z;
        this.c = z2;
    }

    public ct6(sxa sxaVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, TLRPC.TL_error tL_error, TL_stars.saveStarGift savestargift) {
        this.d = sxaVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = tL_error;
        this.n = savestargift;
    }
}
