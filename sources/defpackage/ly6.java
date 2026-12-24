package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
import org.telegram.ui.ActionBar.e;
public final class ly6 implements Runnable {
    public final byte a = 4;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ly6(sv6 sv6Var, boolean z, TLRPC.PhotoSize photoSize, fc7 fc7Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = sv6Var;
        this.b = z;
        this.e = photoSize;
        this.f = fc7Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly6.run():void");
    }

    public ly6(uz6 uz6Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = uz6Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public ly6(p87 p87Var, boolean z, g87 g87Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, boolean z2) {
        this.d = p87Var;
        this.b = z;
        this.e = g87Var;
        this.f = str;
        this.h = tL_error;
        this.n = tLObject;
        this.c = z2;
    }

    public ly6(pk7 pk7Var, bk7 bk7Var, TLRPC.TL_error tL_error, e eVar, TLMethod tLMethod, boolean z, boolean z2) {
        this.d = pk7Var;
        this.e = bk7Var;
        this.f = tL_error;
        this.h = eVar;
        this.n = tLMethod;
        this.b = z;
        this.c = z2;
    }

    public ly6(o6b o6bVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, TLRPC.TL_error tL_error, TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift) {
        this.d = o6bVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = tL_error;
        this.n = tLMethod_payments_saveStarGift;
    }
}
