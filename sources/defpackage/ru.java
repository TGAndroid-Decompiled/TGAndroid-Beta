package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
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

    public ru(ee eeVar, k21 k21Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = eeVar;
        this.f = k21Var;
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

    public ru(ee eeVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = eeVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public ru(nx0 nx0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, ix0 ix0Var, kx0 kx0Var) {
        this.a = (byte) 1;
        this.e = nx0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = ix0Var;
        this.n = kx0Var;
    }

    public ru(dt6 dt6Var, String str, bk0 bk0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = dt6Var;
        this.b = str;
        this.f = bk0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public ru(ld7 ld7Var, int i, ArrayList arrayList, cu6 cu6Var, TLRPC.TL_error tL_error, TLObject tLObject, ep7 ep7Var) {
        this.a = (byte) 14;
        this.e = ld7Var;
        this.d = i;
        this.f = arrayList;
        this.b = cu6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = ep7Var;
    }

    public ru(r18 r18Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = r18Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public ru(mxa mxaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, f6c f6cVar, e eVar) {
        this.a = (byte) 16;
        this.e = mxaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = f6cVar;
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

    public ru(TLObject tLObject, int i, Context context, jz0 jz0Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, f6c f6cVar) {
        this.a = (byte) 20;
        this.c = tLObject;
        this.d = i;
        this.e = context;
        this.f = jz0Var;
        this.b = str;
        this.h = tL_collectibleInfo;
        this.n = f6cVar;
    }

    public ru(TLObject tLObject, ee eeVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, f6c f6cVar, mn5 mn5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = eeVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = f6cVar;
        this.n = mn5Var;
    }

    public ru(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, hq1 hq1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = hq1Var;
    }

    public ru(c cVar, t8d t8dVar, ha5 ha5Var, ArrayList arrayList, ArrayList arrayList2, int i, m8d m8dVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = t8dVar;
        this.c = ha5Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = m8dVar;
    }

    public ru(LaunchActivity launchActivity, TLObject tLObject, int i, bp3 bp3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = bp3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public ru(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, ee eeVar, xb6 xb6Var, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = eeVar;
        this.n = xb6Var;
        this.b = str;
    }

    public ru(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, xb6 xb6Var, int i, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = xb6Var;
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
