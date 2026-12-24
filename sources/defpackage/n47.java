package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
import org.telegram.ui.ActionBar.e;
public final class n47 implements Runnable {
    public final byte a = 4;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public n47(w17 w17Var, boolean z, TLRPC.PhotoSize photoSize, fi7 fi7Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = w17Var;
        this.b = z;
        this.e = photoSize;
        this.f = fi7Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n47.run():void");
    }

    public n47(x57 x57Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = x57Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public n47(qe7 qe7Var, boolean z, he7 he7Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, boolean z2) {
        this.d = qe7Var;
        this.b = z;
        this.e = he7Var;
        this.f = str;
        this.h = tL_error;
        this.n = tLObject;
        this.c = z2;
    }

    public n47(pq7 pq7Var, bq7 bq7Var, TLRPC.TL_error tL_error, e eVar, TLMethod tLMethod, boolean z, boolean z2) {
        this.d = pq7Var;
        this.e = bq7Var;
        this.f = tL_error;
        this.h = eVar;
        this.n = tLMethod;
        this.b = z;
        this.c = z2;
    }

    public n47(meb mebVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, TLRPC.TL_error tL_error, TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift) {
        this.d = mebVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = tL_error;
        this.n = tLMethod_payments_saveStarGift;
    }
}
