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
public final class du implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public du(pd pdVar, j11 j11Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = pdVar;
        this.f = j11Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.du.run():void");
    }

    public du(pd pdVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = pdVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public du(ow0 ow0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, kw0 kw0Var, mw0 mw0Var) {
        this.a = (byte) 1;
        this.e = ow0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = kw0Var;
        this.n = mw0Var;
    }

    public du(al6 al6Var, String str, ej0 ej0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = al6Var;
        this.b = str;
        this.f = ej0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public du(l57 l57Var, int i, ArrayList arrayList, am6 am6Var, TLRPC.TL_error tL_error, TLObject tLObject, zg7 zg7Var) {
        this.a = (byte) 14;
        this.e = l57Var;
        this.d = i;
        this.f = arrayList;
        this.b = am6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = zg7Var;
    }

    public du(as7 as7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = as7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public du(rla rlaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, stb stbVar, e eVar) {
        this.a = (byte) 16;
        this.e = rlaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = stbVar;
        this.n = eVar;
    }

    public du(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public du(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public du(TLObject tLObject, pd pdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, stb stbVar, bg5 bg5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = pdVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = stbVar;
        this.n = bg5Var;
    }

    public du(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, po1 po1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = po1Var;
    }

    public du(c cVar, xtc xtcVar, uu2 uu2Var, ArrayList arrayList, ArrayList arrayList2, int i, rtc rtcVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = xtcVar;
        this.c = uu2Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = rtcVar;
    }

    public du(LaunchActivity launchActivity, TLObject tLObject, int i, rl3 rl3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = rl3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public du(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, pd pdVar, ok5 ok5Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = pdVar;
        this.n = ok5Var;
        this.b = str;
    }

    public du(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, ok5 ok5Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = ok5Var;
        this.d = i;
        this.b = str;
    }

    public du(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
