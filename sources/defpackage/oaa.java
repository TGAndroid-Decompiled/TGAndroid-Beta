package defpackage;

import android.text.style.CharacterStyle;
import android.view.KeyEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oaa implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public oaa(w34 w34Var, fr4 fr4Var, TLObject tLObject, rzc rzcVar, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = w34Var;
        this.e = fr4Var;
        this.d = tLObject;
        this.f = rzcVar;
        this.h = document;
        this.b = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oaa.a():void");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oaa.run():void");
    }

    public oaa(qf1 qf1Var, w3e w3eVar, TLObject tLObject, sad sadVar, boolean z, jxb jxbVar) {
        this.a = (byte) 5;
        this.c = qf1Var;
        this.e = w3eVar;
        this.d = tLObject;
        this.f = sadVar;
        this.b = z;
        this.h = jxbVar;
    }

    public oaa(wu1 wu1Var, bf bfVar, boolean[] zArr, boolean z, z77 z77Var, edd eddVar) {
        this.a = (byte) 4;
        this.f = wu1Var;
        this.c = bfVar;
        this.d = zArr;
        this.b = z;
        this.e = z77Var;
        this.h = eddVar;
    }

    public oaa(wu1 wu1Var, hc2 hc2Var, boolean z, String str, s8d[] s8dVarArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = wu1Var;
        this.c = hc2Var;
        this.b = z;
        this.h = str;
        this.d = s8dVarArr;
        this.e = characterStyle;
    }

    public oaa(uv2 uv2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = uv2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public oaa(r13 r13Var, TLObject tLObject, k61 k61Var, boolean z, HashSet hashSet, jxb jxbVar) {
        this.a = (byte) 7;
        this.c = r13Var;
        this.d = tLObject;
        this.e = k61Var;
        this.b = z;
        this.f = hashSet;
        this.h = jxbVar;
    }

    public oaa(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public oaa(sca scaVar, aa6 aa6Var, boolean z, String str, s8d[] s8dVarArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = scaVar;
        this.d = aa6Var;
        this.b = z;
        this.h = str;
        this.e = s8dVarArr;
        this.f = characterStyle;
    }

    public oaa(KeyEvent.Callback callback, jxb jxbVar, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = jxbVar;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public oaa(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public oaa(String str, String str2, boolean z, HashSet hashSet, c8 c8Var, wue wueVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = c8Var;
        this.f = wueVar;
    }
}
