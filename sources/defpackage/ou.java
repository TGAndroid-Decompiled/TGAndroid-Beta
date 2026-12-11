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
public final class ou implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ou(ce ceVar, u11 u11Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = ceVar;
        this.f = u11Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ou.run():void");
    }

    public ou(ce ceVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = ceVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public ou(zw0 zw0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, uw0 uw0Var, ww0 ww0Var) {
        this.a = (byte) 1;
        this.e = zw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = uw0Var;
        this.n = ww0Var;
    }

    public ou(wm6 wm6Var, String str, qj0 qj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = wm6Var;
        this.b = str;
        this.f = qj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public ou(u67 u67Var, int i, ArrayList arrayList, vn6 vn6Var, TLRPC.TL_error tL_error, TLObject tLObject, li7 li7Var) {
        this.a = (byte) 14;
        this.e = u67Var;
        this.d = i;
        this.f = arrayList;
        this.b = vn6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = li7Var;
    }

    public ou(nu7 nu7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = nu7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public ou(aoa aoaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, ewb ewbVar, e eVar) {
        this.a = (byte) 16;
        this.e = aoaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = ewbVar;
        this.n = eVar;
    }

    public ou(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public ou(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public ou(TLObject tLObject, ce ceVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, ewb ewbVar, th5 th5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = ceVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = ewbVar;
        this.n = th5Var;
    }

    public ou(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, wo1 wo1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = wo1Var;
    }

    public ou(c cVar, ewc ewcVar, a55 a55Var, ArrayList arrayList, ArrayList arrayList2, int i, yvc yvcVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = ewcVar;
        this.c = a55Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = yvcVar;
    }

    public ou(LaunchActivity launchActivity, TLObject tLObject, int i, am3 am3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = am3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public ou(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, ce ceVar, b76 b76Var, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = ceVar;
        this.n = b76Var;
        this.b = str;
    }

    public ou(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, b76 b76Var, int i, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = b76Var;
        this.d = i;
        this.b = str;
    }

    public ou(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
