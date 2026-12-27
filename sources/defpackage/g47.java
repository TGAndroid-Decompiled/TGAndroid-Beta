package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g47 implements Runnable {
    public final byte a = 4;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public g47(p17 p17Var, boolean z, TLRPC.PhotoSize photoSize, vh7 vh7Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = p17Var;
        this.b = z;
        this.e = photoSize;
        this.f = vh7Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g47.run():void");
    }

    public g47(q57 q57Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = q57Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public g47(ie7 ie7Var, boolean z, zd7 zd7Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, boolean z2) {
        this.d = ie7Var;
        this.b = z;
        this.e = zd7Var;
        this.f = str;
        this.h = tL_error;
        this.n = tLObject;
        this.c = z2;
    }

    public g47(kq7 kq7Var, wp7 wp7Var, TLRPC.TL_error tL_error, e eVar, TLMethod tLMethod, boolean z, boolean z2) {
        this.d = kq7Var;
        this.e = wp7Var;
        this.f = tL_error;
        this.h = eVar;
        this.n = tLMethod;
        this.b = z;
        this.c = z2;
    }

    public g47(geb gebVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, TLRPC.TL_error tL_error, xed xedVar) {
        this.d = gebVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = tL_error;
        this.n = xedVar;
    }
}
