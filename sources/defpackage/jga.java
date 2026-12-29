package defpackage;

import android.text.style.CharacterStyle;
import android.view.KeyEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jga implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public jga(u54 u54Var, tt4 tt4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = u54Var;
        this.e = tt4Var;
        this.d = tLObject;
        this.f = stickerSet;
        this.h = document;
        this.b = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jga.a():void");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jga.run():void");
    }

    public jga(yv1 yv1Var, ze zeVar, boolean[] zArr, boolean z, dc7 dc7Var, e5d e5dVar) {
        this.a = (byte) 4;
        this.f = yv1Var;
        this.c = zeVar;
        this.d = zArr;
        this.b = z;
        this.e = dc7Var;
        this.h = e5dVar;
    }

    public jga(yv1 yv1Var, pd2 pd2Var, boolean z, String str, k2d[] k2dVarArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = yv1Var;
        this.c = pd2Var;
        this.b = z;
        this.h = str;
        this.d = k2dVarArr;
        this.e = characterStyle;
    }

    public jga(mb2 mb2Var, uud uudVar, TLObject tLObject, a4d a4dVar, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = mb2Var;
        this.e = uudVar;
        this.d = tLObject;
        this.f = a4dVar;
        this.b = z;
        this.h = tL_error;
    }

    public jga(jx2 jx2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = jx2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public jga(f33 f33Var, TLObject tLObject, w61 w61Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = f33Var;
        this.d = tLObject;
        this.e = w61Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public jga(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public jga(ov7 ov7Var, od6 od6Var, boolean z, String str, k2d[] k2dVarArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = ov7Var;
        this.d = od6Var;
        this.b = z;
        this.h = str;
        this.e = k2dVarArr;
        this.f = characterStyle;
    }

    public jga(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public jga(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public jga(String str, String str2, boolean z, HashSet hashSet, a8 a8Var, ule uleVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = a8Var;
        this.f = uleVar;
    }
}
