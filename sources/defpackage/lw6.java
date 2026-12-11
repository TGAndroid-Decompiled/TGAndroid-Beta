package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class lw6 implements Runnable {
    public final byte a = 4;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public lw6(rt6 rt6Var, boolean z, TLRPC.PhotoSize photoSize, ca7 ca7Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = rt6Var;
        this.b = z;
        this.e = photoSize;
        this.f = ca7Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw6.run():void");
    }

    public lw6(rx6 rx6Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = rx6Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public lw6(l67 l67Var, boolean z, c67 c67Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, boolean z2) {
        this.d = l67Var;
        this.b = z;
        this.e = c67Var;
        this.f = str;
        this.h = tL_error;
        this.n = tLObject;
        this.c = z2;
    }

    public lw6(li7 li7Var, wh7 wh7Var, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, boolean z, boolean z2) {
        this.d = li7Var;
        this.e = wh7Var;
        this.f = tL_error;
        this.h = eVar;
        this.n = tLObject;
        this.b = z;
        this.c = z2;
    }

    public lw6(d3b d3bVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, TLRPC.TL_error tL_error, TL_stars.saveStarGift savestargift) {
        this.d = d3bVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = tL_error;
        this.n = savestargift;
    }
}
