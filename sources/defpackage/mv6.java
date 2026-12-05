package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class mv6 implements Runnable {
    public final byte a = 4;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public mv6(ss6 ss6Var, boolean z, TLRPC.PhotoSize photoSize, e97 e97Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = ss6Var;
        this.b = z;
        this.e = photoSize;
        this.f = e97Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv6.run():void");
    }

    public mv6(sw6 sw6Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = sw6Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public mv6(n57 n57Var, boolean z, e57 e57Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, boolean z2) {
        this.d = n57Var;
        this.b = z;
        this.e = e57Var;
        this.f = str;
        this.h = tL_error;
        this.n = tLObject;
        this.c = z2;
    }

    public mv6(kh7 kh7Var, wg7 wg7Var, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, boolean z, boolean z2) {
        this.d = kh7Var;
        this.e = wg7Var;
        this.f = tL_error;
        this.h = eVar;
        this.n = tLObject;
        this.b = z;
        this.c = z2;
    }

    public mv6(d2b d2bVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, TLRPC.TL_error tL_error, TL_stars.saveStarGift savestargift) {
        this.d = d2bVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = tL_error;
        this.n = savestargift;
    }
}
