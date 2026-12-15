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
public final class pu implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public pu(de deVar, u11 u11Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = deVar;
        this.f = u11Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu.run():void");
    }

    public pu(de deVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = deVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public pu(zw0 zw0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, uw0 uw0Var, ww0 ww0Var) {
        this.a = (byte) 1;
        this.e = zw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = uw0Var;
        this.n = ww0Var;
    }

    public pu(xn6 xn6Var, String str, qj0 qj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = xn6Var;
        this.b = str;
        this.f = qj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public pu(v77 v77Var, int i, ArrayList arrayList, wo6 wo6Var, TLRPC.TL_error tL_error, TLObject tLObject, oj7 oj7Var) {
        this.a = (byte) 14;
        this.e = v77Var;
        this.d = i;
        this.f = arrayList;
        this.b = wo6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = oj7Var;
    }

    public pu(qv7 qv7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = qv7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public pu(opa opaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, cyb cybVar, e eVar) {
        this.a = (byte) 16;
        this.e = opaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = cybVar;
        this.n = eVar;
    }

    public pu(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public pu(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public pu(TLObject tLObject, de deVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, cyb cybVar, ti5 ti5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = deVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = cybVar;
        this.n = ti5Var;
    }

    public pu(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, ip1 ip1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = ip1Var;
    }

    public pu(c cVar, kyc kycVar, pv2 pv2Var, ArrayList arrayList, ArrayList arrayList2, int i, dyc dycVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = kycVar;
        this.c = pv2Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = dycVar;
    }

    public pu(LaunchActivity launchActivity, TLObject tLObject, int i, om3 om3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = om3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public pu(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, de deVar, d86 d86Var, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = deVar;
        this.n = d86Var;
        this.b = str;
    }

    public pu(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, d86 d86Var, int i, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = d86Var;
        this.d = i;
        this.b = str;
    }

    public pu(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
