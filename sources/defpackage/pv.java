package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class pv implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public pv(df dfVar, f31 f31Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = dfVar;
        this.f = f31Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pv.run():void");
    }

    public pv(df dfVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, shd shdVar) {
        this.a = (byte) 18;
        this.e = dfVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = shdVar;
    }

    public pv(hy0 hy0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, cy0 cy0Var, ey0 ey0Var) {
        this.a = (byte) 1;
        this.e = hy0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = cy0Var;
        this.n = ey0Var;
    }

    public pv(hu6 hu6Var, String str, yk0 yk0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = hu6Var;
        this.b = str;
        this.f = yk0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public pv(qe7 qe7Var, int i, ArrayList arrayList, fv6 fv6Var, TLRPC.TL_error tL_error, TLObject tLObject, kq7 kq7Var) {
        this.a = (byte) 14;
        this.e = qe7Var;
        this.d = i;
        this.f = arrayList;
        this.b = fv6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = kq7Var;
    }

    public pv(a38 a38Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = a38Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public pv(uya uyaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, krd krdVar, e eVar) {
        this.a = (byte) 16;
        this.e = uyaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = krdVar;
        this.n = eVar;
    }

    public pv(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public pv(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public pv(TLObject tLObject, df dfVar, Context context, int i, zfd zfdVar, krd krdVar, ko5 ko5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = dfVar;
        this.f = context;
        this.d = i;
        this.b = zfdVar;
        this.h = krdVar;
        this.n = ko5Var;
    }

    public pv(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, dr1 dr1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = dr1Var;
    }

    public pv(c cVar, mue mueVar, kb5 kb5Var, ArrayList arrayList, ArrayList arrayList2, int i, eue eueVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = mueVar;
        this.c = kb5Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = eueVar;
    }

    public pv(LaunchActivity launchActivity, TLObject tLObject, int i, zp3 zp3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = zp3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public pv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, df dfVar, hc6 hc6Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = dfVar;
        this.n = hc6Var;
        this.b = str;
    }

    public pv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, hc6 hc6Var, int i, String str) {
        this.a = (byte) 9;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = hc6Var;
        this.d = i;
        this.b = str;
    }

    public pv(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
