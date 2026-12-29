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

    public bv(ze zeVar, e21 e21Var, TLObject tLObject, int i, Activity activity, b7c b7cVar, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = zeVar;
        this.f = e21Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = b7cVar;
        this.n = tL_error;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bv.run():void");
    }

    public bv(ze zeVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, nce nceVar) {
        this.a = (byte) 18;
        this.e = zeVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = nceVar;
    }

    public bv(hx0 hx0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, dx0 dx0Var, fx0 fx0Var) {
        this.a = (byte) 1;
        this.e = hx0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = dx0Var;
        this.n = fx0Var;
    }

    public bv(uo6 uo6Var, String str, fk0 fk0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = uo6Var;
        this.b = str;
        this.f = fk0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public bv(z87 z87Var, int i, ArrayList arrayList, sp6 sp6Var, TLRPC.TL_error tL_error, TLObject tLObject, mk7 mk7Var) {
        this.a = (byte) 14;
        this.e = z87Var;
        this.d = i;
        this.f = arrayList;
        this.b = sp6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = mk7Var;
    }

    public bv(ax7 ax7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = ax7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public bv(eqa eqaVar, int i, String str, atc atcVar, Context context, ule uleVar, e eVar) {
        this.a = (byte) 16;
        this.e = eqaVar;
        this.d = i;
        this.b = str;
        this.f = atcVar;
        this.c = context;
        this.h = uleVar;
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

    public bv(TLObject tLObject, ze zeVar, Context context, int i, uae uaeVar, ule uleVar, bj5 bj5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = zeVar;
        this.f = context;
        this.d = i;
        this.b = uaeVar;
        this.h = uleVar;
        this.n = bj5Var;
    }

    public bv(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, ip1 ip1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = ip1Var;
    }

    public bv(c cVar, tof tofVar, sw9 sw9Var, ArrayList arrayList, ArrayList arrayList2, int i, lof lofVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = tofVar;
        this.c = sw9Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = lofVar;
    }

    public bv(LaunchActivity launchActivity, TLObject tLObject, int i, an3 an3Var, e eVar, k2d k2dVar, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = an3Var;
        this.h = eVar;
        this.n = k2dVar;
        this.b = str;
    }

    public bv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, ze zeVar, m66 m66Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = zeVar;
        this.n = m66Var;
        this.b = str;
    }

    public bv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, i7c i7cVar, m66 m66Var, int i, String str) {
        this.a = (byte) 9;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = i7cVar;
        this.n = m66Var;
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
