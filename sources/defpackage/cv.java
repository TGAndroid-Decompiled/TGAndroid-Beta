package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class cv implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public cv(bf bfVar, t11 t11Var, TLObject tLObject, int i, Activity activity, f2c f2cVar, jxb jxbVar) {
        this.a = (byte) 8;
        this.e = bfVar;
        this.f = t11Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = f2cVar;
        this.n = jxbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv.run():void");
    }

    public cv(bf bfVar, TLObject tLObject, int i, TLRPC.Document document, jxb jxbVar, Object obj, ole oleVar) {
        this.a = (byte) 18;
        this.e = bfVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = jxbVar;
        this.h = obj;
        this.n = oleVar;
    }

    public cv(ww0 ww0Var, String str, TLObject tLObject, jxb jxbVar, int i, sw0 sw0Var, uw0 uw0Var) {
        this.a = (byte) 1;
        this.e = ww0Var;
        this.b = str;
        this.c = tLObject;
        this.f = jxbVar;
        this.d = i;
        this.h = sw0Var;
        this.n = uw0Var;
    }

    public cv(dl6 dl6Var, String str, zj0 zj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = dl6Var;
        this.b = str;
        this.f = zj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public cv(z47 z47Var, int i, ArrayList arrayList, bm6 bm6Var, jxb jxbVar, TLObject tLObject, gg7 gg7Var) {
        this.a = (byte) 14;
        this.e = z47Var;
        this.d = i;
        this.f = arrayList;
        this.b = bm6Var;
        this.h = jxbVar;
        this.c = tLObject;
        this.n = gg7Var;
    }

    public cv(ss7 ss7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = ss7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public cv(sja sjaVar, int i, String str, kxc kxcVar, Context context, wue wueVar, e eVar) {
        this.a = (byte) 16;
        this.e = sjaVar;
        this.d = i;
        this.b = str;
        this.f = kxcVar;
        this.c = context;
        this.h = wueVar;
        this.n = eVar;
    }

    public cv(jxb jxbVar, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, qo1 qo1Var) {
        this.a = (byte) 5;
        this.e = jxbVar;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = qo1Var;
    }

    public cv(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public cv(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public cv(TLObject tLObject, bf bfVar, Context context, int i, vje vjeVar, wue wueVar, cg5 cg5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = bfVar;
        this.f = context;
        this.d = i;
        this.b = vjeVar;
        this.h = wueVar;
        this.n = cg5Var;
    }

    public cv(c cVar, wwf wwfVar, dig digVar, ArrayList arrayList, ArrayList arrayList2, int i, owf owfVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = wwfVar;
        this.c = digVar;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = owfVar;
    }

    public cv(LaunchActivity launchActivity, jxb jxbVar, TLObject tLObject, int i, bf bfVar, b36 b36Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = jxbVar;
        this.c = tLObject;
        this.d = i;
        this.h = bfVar;
        this.n = b36Var;
        this.b = str;
    }

    public cv(LaunchActivity launchActivity, jxb jxbVar, TLObject tLObject, m2c m2cVar, b36 b36Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = jxbVar;
        this.c = tLObject;
        this.h = m2cVar;
        this.n = b36Var;
        this.d = i;
        this.b = str;
    }

    public cv(LaunchActivity launchActivity, TLObject tLObject, int i, jl3 jl3Var, e eVar, s8d s8dVar, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = jl3Var;
        this.h = eVar;
        this.n = s8dVar;
        this.b = str;
    }

    public cv(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
        this.a = (byte) 15;
        this.e = profileActivity;
        this.f = view;
        this.b = str;
        this.d = i;
        this.c = zArr;
        this.h = strArr;
        this.n = str2;
    }
}
