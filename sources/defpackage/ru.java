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
public final class ru implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ru(ie ieVar, l11 l11Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = ieVar;
        this.f = l11Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru.run():void");
    }

    public ru(ie ieVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = ieVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public ru(qw0 qw0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, mw0 mw0Var, ow0 ow0Var) {
        this.a = (byte) 1;
        this.e = qw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = mw0Var;
        this.n = ow0Var;
    }

    public ru(bj6 bj6Var, String str, gj0 gj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = bj6Var;
        this.b = str;
        this.f = gj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public ru(l37 l37Var, int i, ArrayList arrayList, zj6 zj6Var, TLRPC.TL_error tL_error, TLObject tLObject, ye7 ye7Var) {
        this.a = (byte) 14;
        this.e = l37Var;
        this.d = i;
        this.f = arrayList;
        this.b = zj6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = ye7Var;
    }

    public ru(kp7 kp7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = kp7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public ru(xia xiaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, wqb wqbVar, e eVar) {
        this.a = (byte) 16;
        this.e = xiaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = wqbVar;
        this.n = eVar;
    }

    public ru(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public ru(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public ru(TLObject tLObject, ie ieVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, wqb wqbVar, ae5 ae5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = ieVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = wqbVar;
        this.n = ae5Var;
    }

    public ru(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, oo1 oo1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = oo1Var;
    }

    public ru(c cVar, xqc xqcVar, p15 p15Var, ArrayList arrayList, ArrayList arrayList2, int i, rqc rqcVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = xqcVar;
        this.c = p15Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = rqcVar;
    }

    public ru(LaunchActivity launchActivity, TLObject tLObject, int i, bl3 bl3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = bl3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public ru(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, ie ieVar, hi5 hi5Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = ieVar;
        this.n = hi5Var;
        this.b = str;
    }

    public ru(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, hi5 hi5Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = hi5Var;
        this.d = i;
        this.b = str;
    }

    public ru(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
