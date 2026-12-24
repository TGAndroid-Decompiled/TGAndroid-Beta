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
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.tlgen.TLMethod_stickers_addStickerToSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class rv implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public rv(ef efVar, l31 l31Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = efVar;
        this.f = l31Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv.run():void");
    }

    public rv(ef efVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLMethod_stickers_addStickerToSet tLMethod_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = efVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tLMethod_stickers_addStickerToSet;
    }

    public rv(my0 my0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, hy0 hy0Var, jy0 jy0Var) {
        this.a = (byte) 1;
        this.e = my0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = hy0Var;
        this.n = jy0Var;
    }

    public rv(nu6 nu6Var, String str, bl0 bl0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = nu6Var;
        this.b = str;
        this.f = bl0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public rv(ye7 ye7Var, int i, ArrayList arrayList, mv6 mv6Var, TLRPC.TL_error tL_error, TLObject tLObject, pq7 pq7Var) {
        this.a = (byte) 14;
        this.e = ye7Var;
        this.d = i;
        this.f = arrayList;
        this.b = mv6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = pq7Var;
    }

    public rv(f38 f38Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = f38Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public rv(dza dzaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, h8c h8cVar, e eVar) {
        this.a = (byte) 16;
        this.e = dzaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = h8cVar;
        this.n = eVar;
    }

    public rv(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public rv(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public rv(TLObject tLObject, ef efVar, Context context, int i, TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite, h8c h8cVar, to5 to5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = efVar;
        this.f = context;
        this.d = i;
        this.b = tLMethod_phone_exportGroupCallInvite;
        this.h = h8cVar;
        this.n = to5Var;
    }

    public rv(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, jr1 jr1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = jr1Var;
    }

    public rv(c cVar, fbd fbdVar, qb5 qb5Var, ArrayList arrayList, ArrayList arrayList2, int i, yad yadVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = fbdVar;
        this.c = qb5Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = yadVar;
    }

    public rv(LaunchActivity launchActivity, TLObject tLObject, int i, gq3 gq3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = gq3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public rv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, ef efVar, pc6 pc6Var, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = efVar;
        this.n = pc6Var;
        this.b = str;
    }

    public rv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, pc6 pc6Var, int i, String str) {
        this.a = (byte) 9;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = pc6Var;
        this.d = i;
        this.b = str;
    }

    public rv(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
