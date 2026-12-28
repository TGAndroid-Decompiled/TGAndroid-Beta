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
public final class bv implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public bv(ze zeVar, d21 d21Var, TLObject tLObject, int i, Activity activity, k4c k4cVar, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = zeVar;
        this.f = d21Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = k4cVar;
        this.n = tL_error;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bv.run():void");
    }

    public bv(ze zeVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, q9e q9eVar) {
        this.a = (byte) 18;
        this.e = zeVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = q9eVar;
    }

    public bv(hx0 hx0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, cx0 cx0Var, ex0 ex0Var) {
        this.a = (byte) 1;
        this.e = hx0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = cx0Var;
        this.n = ex0Var;
    }

    public bv(zn6 zn6Var, String str, fk0 fk0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = zn6Var;
        this.b = str;
        this.f = fk0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public bv(t77 t77Var, int i, ArrayList arrayList, xo6 xo6Var, TLRPC.TL_error tL_error, TLObject tLObject, gj7 gj7Var) {
        this.a = (byte) 14;
        this.e = t77Var;
        this.d = i;
        this.f = arrayList;
        this.b = xo6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = gj7Var;
    }

    public bv(uv7 uv7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = uv7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public bv(loa loaVar, int i, String str, iqc iqcVar, Context context, wie wieVar, e eVar) {
        this.a = (byte) 16;
        this.e = loaVar;
        this.d = i;
        this.b = str;
        this.f = iqcVar;
        this.c = context;
        this.h = wieVar;
        this.n = eVar;
    }

    public bv(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public bv(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public bv(TLObject tLObject, ze zeVar, Context context, int i, x7e x7eVar, wie wieVar, zi5 zi5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = zeVar;
        this.f = context;
        this.d = i;
        this.b = x7eVar;
        this.h = wieVar;
        this.n = zi5Var;
    }

    public bv(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, up1 up1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = up1Var;
    }

    public bv(c cVar, zkf zkfVar, yu9 yu9Var, ArrayList arrayList, ArrayList arrayList2, int i, rkf rkfVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = zkfVar;
        this.c = yu9Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = rkfVar;
    }

    public bv(LaunchActivity launchActivity, TLObject tLObject, int i, zm3 zm3Var, e eVar, qzc qzcVar, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = zm3Var;
        this.h = eVar;
        this.n = qzcVar;
        this.b = str;
    }

    public bv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, ze zeVar, j66 j66Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = zeVar;
        this.n = j66Var;
        this.b = str;
    }

    public bv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, r4c r4cVar, j66 j66Var, int i, String str) {
        this.a = (byte) 9;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = r4cVar;
        this.n = j66Var;
        this.d = i;
        this.b = str;
    }

    public bv(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
