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
public final class ju implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ju(wd wdVar, p11 p11Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = wdVar;
        this.f = p11Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ju.run():void");
    }

    public ju(wd wdVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = wdVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public ju(uw0 uw0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, qw0 qw0Var, sw0 sw0Var) {
        this.a = (byte) 1;
        this.e = uw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = qw0Var;
        this.n = sw0Var;
    }

    public ju(rl6 rl6Var, String str, kj0 kj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = rl6Var;
        this.b = str;
        this.f = kj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public ju(c67 c67Var, int i, ArrayList arrayList, qm6 qm6Var, TLRPC.TL_error tL_error, TLObject tLObject, qh7 qh7Var) {
        this.a = (byte) 14;
        this.e = c67Var;
        this.d = i;
        this.f = arrayList;
        this.b = qm6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = qh7Var;
    }

    public ju(ut7 ut7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = ut7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public ju(mna mnaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, nvb nvbVar, e eVar) {
        this.a = (byte) 16;
        this.e = mnaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = nvbVar;
        this.n = eVar;
    }

    public ju(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public ju(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public ju(TLObject tLObject, wd wdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, nvb nvbVar, pg5 pg5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = wdVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = nvbVar;
        this.n = pg5Var;
    }

    public ju(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, to1 to1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = to1Var;
    }

    public ju(c cVar, tvc tvcVar, bu9 bu9Var, ArrayList arrayList, ArrayList arrayList2, int i, nvc nvcVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = tvcVar;
        this.c = bu9Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = nvcVar;
    }

    public ju(LaunchActivity launchActivity, TLObject tLObject, int i, xl3 xl3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = xl3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public ju(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, wd wdVar, uh5 uh5Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = wdVar;
        this.n = uh5Var;
        this.b = str;
    }

    public ju(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, uh5 uh5Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = uh5Var;
        this.d = i;
        this.b = str;
    }

    public ju(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
