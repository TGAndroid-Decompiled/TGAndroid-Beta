package defpackage;

import android.text.style.CharacterStyle;
import android.view.KeyEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qea implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public qea(t54 t54Var, st4 st4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = t54Var;
        this.e = st4Var;
        this.d = tLObject;
        this.f = stickerSet;
        this.h = document;
        this.b = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qea.a():void");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qea.run():void");
    }

    public qea(yv1 yv1Var, ze zeVar, boolean[] zArr, boolean z, xa7 xa7Var, k2d k2dVar) {
        this.a = (byte) 4;
        this.f = yv1Var;
        this.c = zeVar;
        this.d = zArr;
        this.b = z;
        this.e = xa7Var;
        this.h = k2dVar;
    }

    public qea(yv1 yv1Var, od2 od2Var, boolean z, String str, qzc[] qzcVarArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = yv1Var;
        this.c = od2Var;
        this.b = z;
        this.h = str;
        this.d = qzcVarArr;
        this.e = characterStyle;
    }

    public qea(lb2 lb2Var, zrd zrdVar, TLObject tLObject, g1d g1dVar, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = lb2Var;
        this.e = zrdVar;
        this.d = tLObject;
        this.f = g1dVar;
        this.b = z;
        this.h = tL_error;
    }

    public qea(hx2 hx2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = hx2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public qea(e33 e33Var, TLObject tLObject, v61 v61Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = e33Var;
        this.d = tLObject;
        this.e = v61Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public qea(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public qea(gu7 gu7Var, kd6 kd6Var, boolean z, String str, qzc[] qzcVarArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = gu7Var;
        this.d = kd6Var;
        this.b = z;
        this.h = str;
        this.e = qzcVarArr;
        this.f = characterStyle;
    }

    public qea(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public qea(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public qea(String str, String str2, boolean z, HashSet hashSet, a8 a8Var, wie wieVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = a8Var;
        this.f = wieVar;
    }
}
