package defpackage;

import android.text.style.CharacterStyle;
import android.view.KeyEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class roa implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public roa(j94 j94Var, rx4 rx4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = j94Var;
        this.e = rx4Var;
        this.d = tLObject;
        this.f = stickerSet;
        this.h = document;
        this.b = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.roa.a():void");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.roa.run():void");
    }

    public roa(rx1 rx1Var, df dfVar, boolean[] zArr, boolean z, vh7 vh7Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = rx1Var;
        this.c = dfVar;
        this.d = zArr;
        this.b = z;
        this.e = vh7Var;
        this.h = tL_webPage;
    }

    public roa(rx1 rx1Var, wf2 wf2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = rx1Var;
        this.c = wf2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public roa(od2 od2Var, wzc wzcVar, TLObject tLObject, cgc cgcVar, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = od2Var;
        this.e = wzcVar;
        this.d = tLObject;
        this.f = cgcVar;
        this.b = z;
        this.h = tL_error;
    }

    public roa(b03 b03Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = b03Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public roa(b63 b63Var, TLObject tLObject, z71 z71Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = b63Var;
        this.d = tLObject;
        this.e = z71Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public roa(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public roa(m18 m18Var, pj6 pj6Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = m18Var;
        this.d = pj6Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public roa(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public roa(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public roa(String str, String str2, boolean z, HashSet hashSet, c8 c8Var, krd krdVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = c8Var;
        this.f = krdVar;
    }
}
