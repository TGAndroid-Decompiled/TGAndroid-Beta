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
public final class qt implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public qt(hd hdVar, x01 x01Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = hdVar;
        this.f = x01Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qt.run():void");
    }

    public qt(hd hdVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = hdVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public qt(cw0 cw0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, yv0 yv0Var, aw0 aw0Var) {
        this.a = (byte) 1;
        this.e = cw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = yv0Var;
        this.n = aw0Var;
    }

    public qt(fk6 fk6Var, String str, ri0 ri0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = fk6Var;
        this.b = str;
        this.f = ri0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public qt(r47 r47Var, int i, ArrayList arrayList, fl6 fl6Var, TLRPC.TL_error tL_error, TLObject tLObject, fg7 fg7Var) {
        this.a = (byte) 14;
        this.e = r47Var;
        this.d = i;
        this.f = arrayList;
        this.b = fl6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = fg7Var;
    }

    public qt(gr7 gr7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = gr7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public qt(yka ykaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, vsb vsbVar, e eVar) {
        this.a = (byte) 16;
        this.e = ykaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = vsbVar;
        this.n = eVar;
    }

    public qt(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public qt(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public qt(TLObject tLObject, hd hdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, vsb vsbVar, gf5 gf5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = hdVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = vsbVar;
        this.n = gf5Var;
    }

    public qt(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, co1 co1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = co1Var;
    }

    public qt(c cVar, xsc xscVar, l25 l25Var, ArrayList arrayList, ArrayList arrayList2, int i, rsc rscVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = xscVar;
        this.c = l25Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = rscVar;
    }

    public qt(LaunchActivity launchActivity, TLObject tLObject, int i, yk3 yk3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = yk3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public qt(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, hd hdVar, tj5 tj5Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = hdVar;
        this.n = tj5Var;
        this.b = str;
    }

    public qt(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, tj5 tj5Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = tj5Var;
        this.d = i;
        this.b = str;
    }

    public qt(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
