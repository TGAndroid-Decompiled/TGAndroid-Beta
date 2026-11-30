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
public final class rt implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public rt(id idVar, m01 m01Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = idVar;
        this.f = m01Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rt.run():void");
    }

    public rt(id idVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = idVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public rt(rv0 rv0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, nv0 nv0Var, pv0 pv0Var) {
        this.a = (byte) 1;
        this.e = rv0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = nv0Var;
        this.n = pv0Var;
    }

    public rt(jj6 jj6Var, String str, gi0 gi0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = jj6Var;
        this.b = str;
        this.f = gi0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public rt(t37 t37Var, int i, ArrayList arrayList, ik6 ik6Var, TLRPC.TL_error tL_error, TLObject tLObject, ef7 ef7Var) {
        this.a = (byte) 14;
        this.e = t37Var;
        this.d = i;
        this.f = arrayList;
        this.b = ik6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = ef7Var;
    }

    public rt(hq7 hq7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = hq7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public rt(wja wjaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, trb trbVar, e eVar) {
        this.a = (byte) 16;
        this.e = wjaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = trbVar;
        this.n = eVar;
    }

    public rt(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public rt(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public rt(TLObject tLObject, id idVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, trb trbVar, ie5 ie5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = idVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = trbVar;
        this.n = ie5Var;
    }

    public rt(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, qn1 qn1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = qn1Var;
    }

    public rt(c cVar, xrc xrcVar, o15 o15Var, ArrayList arrayList, ArrayList arrayList2, int i, rrc rrcVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = xrcVar;
        this.c = o15Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = rrcVar;
    }

    public rt(LaunchActivity launchActivity, TLObject tLObject, int i, gk3 gk3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = gk3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public rt(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, id idVar, qi5 qi5Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = idVar;
        this.n = qi5Var;
        this.b = str;
    }

    public rt(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, qi5 qi5Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = qi5Var;
        this.d = i;
        this.b = str;
    }

    public rt(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
