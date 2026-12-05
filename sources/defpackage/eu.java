package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class eu implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public eu(qd qdVar, k11 k11Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = qdVar;
        this.f = k11Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu.run():void");
    }

    public eu(qd qdVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = qdVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public eu(pw0 pw0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, lw0 lw0Var, nw0 nw0Var) {
        this.a = (byte) 1;
        this.e = pw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = lw0Var;
        this.n = nw0Var;
    }

    public eu(ml6 ml6Var, String str, fj0 fj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = ml6Var;
        this.b = str;
        this.f = fj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public eu(w57 w57Var, int i, ArrayList arrayList, lm6 lm6Var, TLRPC.TL_error tL_error, TLObject tLObject, kh7 kh7Var) {
        this.a = (byte) 14;
        this.e = w57Var;
        this.d = i;
        this.f = arrayList;
        this.b = lm6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = kh7Var;
    }

    public eu(nt7 nt7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = nt7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public eu(ana anaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, hvb hvbVar, e eVar) {
        this.a = (byte) 16;
        this.e = anaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = hvbVar;
        this.n = eVar;
    }

    public eu(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public eu(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public eu(TLObject tLObject, qd qdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, hvb hvbVar, jg5 jg5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = qdVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = hvbVar;
        this.n = jg5Var;
    }

    public eu(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, no1 no1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = no1Var;
    }

    public eu(c cVar, mvc mvcVar, p35 p35Var, ArrayList arrayList, ArrayList arrayList2, int i, gvc gvcVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = mvcVar;
        this.c = p35Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = gvcVar;
    }

    public eu(LaunchActivity launchActivity, TLObject tLObject, int i, rl3 rl3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = rl3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public eu(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, qd qdVar, oh5 oh5Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = qdVar;
        this.n = oh5Var;
        this.b = str;
    }

    public eu(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, oh5 oh5Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = oh5Var;
        this.d = i;
        this.b = str;
    }

    public eu(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
