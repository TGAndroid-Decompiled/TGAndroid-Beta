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
public final class pu implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public pu(de deVar, r11 r11Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = deVar;
        this.f = r11Var;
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

    public pu(de deVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLMethod_stickers_addStickerToSet tLMethod_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = deVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tLMethod_stickers_addStickerToSet;
    }

    public pu(vw0 vw0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, qw0 qw0Var, sw0 sw0Var) {
        this.a = (byte) 1;
        this.e = vw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = qw0Var;
        this.n = sw0Var;
    }

    public pu(ko6 ko6Var, String str, pj0 pj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = ko6Var;
        this.b = str;
        this.f = pj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public pu(x87 x87Var, int i, ArrayList arrayList, kp6 kp6Var, TLRPC.TL_error tL_error, TLObject tLObject, pk7 pk7Var) {
        this.a = (byte) 14;
        this.e = x87Var;
        this.d = i;
        this.f = arrayList;
        this.b = kp6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = pk7Var;
    }

    public pu(tw7 tw7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = tw7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public pu(mra mraVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, k0c k0cVar, e eVar) {
        this.a = (byte) 16;
        this.e = mraVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = k0cVar;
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

    public pu(TLObject tLObject, de deVar, Context context, int i, TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite, k0c k0cVar, ej5 ej5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = deVar;
        this.f = context;
        this.d = i;
        this.b = tLMethod_phone_exportGroupCallInvite;
        this.h = k0cVar;
        this.n = ej5Var;
    }

    public pu(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, op1 op1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = op1Var;
    }

    public pu(c cVar, r1d r1dVar, d65 d65Var, ArrayList arrayList, ArrayList arrayList2, int i, k1d k1dVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = r1dVar;
        this.c = d65Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = k1dVar;
    }

    public pu(LaunchActivity launchActivity, TLObject tLObject, int i, om3 om3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = om3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public pu(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, de deVar, n86 n86Var, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = deVar;
        this.n = n86Var;
        this.b = str;
    }

    public pu(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, n86 n86Var, int i, String str) {
        this.a = (byte) 9;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = n86Var;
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
