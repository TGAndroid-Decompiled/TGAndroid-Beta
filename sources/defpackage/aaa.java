package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class aaa implements RequestDelegate {
    public final byte a = 2;
    public final hba b;
    public final Object c;
    public final z77 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public aaa(hba hbaVar, k7e k7eVar, TLMethod tLMethod, z77 z77Var, String str, waa waaVar, boolean z, waa waaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = hbaVar;
        this.l = k7eVar;
        this.c = tLMethod;
        this.d = z77Var;
        this.e = str;
        this.f = waaVar;
        this.g = z;
        this.h = waaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        final boolean z;
        byte b;
        boolean z2;
        byte b2 = this.a;
        Object obj = this.j;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.l;
        switch (b2) {
            case 0:
                final k7e k7eVar = (k7e) obj5;
                final TLMethod tLMethod = (TLMethod) obj4;
                final waa waaVar = (waa) obj3;
                final waa waaVar2 = (waa) obj2;
                final HashMap hashMap = (HashMap) obj;
                final hba hbaVar = this.b;
                final z77 z77Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                final boolean z4 = this.k;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b3 = r13;
                        TLObject tLObject2 = k7eVar;
                        Object obj7 = tLObject;
                        switch (b3) {
                            case 0:
                                e eVar = (e) obj7;
                                Context context = eVar.getContext();
                                wue resourceProvider = eVar.getResourceProvider();
                                wk j = wk.j(((k3c) tLObject2).ton_amount, xk.b);
                                hba hbaVar2 = hbaVar;
                                TLMethod tLMethod2 = tLMethod;
                                z77 z77Var2 = z77Var;
                                new yoe(context, resourceProvider, j, new baa(hbaVar2, tLMethod2, z77Var2, str, waaVar, z3, waaVar2, obj6, hashMap, z4, (byte) 2)).show();
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(z77Var2);
                                hbaVar2.g(arrayList);
                                return;
                            default:
                                TLObject tLObject3 = (TLObject) obj7;
                                k7e k7eVar2 = (k7e) tLObject2;
                                boolean z5 = tLObject3 instanceof rfc;
                                hba hbaVar3 = hbaVar;
                                TLMethod tLMethod3 = tLMethod;
                                z77 z77Var3 = z77Var;
                                String str2 = str;
                                waa waaVar3 = waaVar;
                                boolean z6 = z3;
                                waa waaVar4 = waaVar2;
                                Object obj8 = obj6;
                                HashMap hashMap2 = hashMap;
                                boolean z7 = z4;
                                if (z5) {
                                    TLRPC.Document document = ((rfc) tLObject3).document;
                                    d1c d1cVar = new d1c((byte) 0);
                                    d1cVar.id = document.id;
                                    d1cVar.access_hash = document.access_hash;
                                    d1cVar.file_reference = document.file_reference;
                                    ?? v2cVar = new v2c();
                                    v2cVar.id = d1cVar;
                                    k7eVar2.answer.input_media = v2cVar;
                                    hbaVar3.N(tLMethod3, z77Var3, str2, waaVar3, z6, waaVar4, obj8, hashMap2, z7);
                                    return;
                                } else if (tLObject3 instanceof fgc) {
                                    TLRPC.Photo photo = ((fgc) tLObject3).photo;
                                    x4c x4cVar = new x4c((byte) 0);
                                    x4cVar.id = photo.id;
                                    x4cVar.access_hash = photo.access_hash;
                                    x4cVar.file_reference = photo.file_reference;
                                    ?? v2cVar2 = new v2c();
                                    v2cVar2.id = x4cVar;
                                    k7eVar2.answer.input_media = v2cVar2;
                                    hbaVar3.N(tLMethod3, z77Var3, str2, waaVar3, z6, waaVar4, obj8, hashMap2, z7);
                                    return;
                                } else if (waaVar4 != null) {
                                    waaVar4.c();
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                final TLMethod tLMethod2 = (TLMethod) obj4;
                final waa waaVar3 = (waa) obj3;
                final waa waaVar4 = (waa) obj2;
                final HashMap hashMap2 = (HashMap) obj;
                fac facVar = (fac) obj5;
                final hba hbaVar2 = this.b;
                final z77 z77Var2 = this.d;
                final String str2 = this.e;
                final boolean z5 = this.g;
                final Object obj7 = this.i;
                boolean z6 = this.k;
                if (jxbVar != null && ((((z2 = tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) || (tLMethod2 instanceof y5e) || (tLMethod2 instanceof y8e) || (tLMethod2 instanceof k7e)) && nf4.r(jxbVar.text))) {
                    String str3 = jxbVar.text;
                    if (str3 != null && nf4.r(str3)) {
                        b = 0;
                        if (str3.endsWith("COVER_EXPIRED")) {
                            if (z2) {
                                v2c v2cVar = ((TLRPC.TL_messages_sendMedia) tLMethod2).media;
                                if (v2cVar instanceof n3c) {
                                    n3c n3cVar = (n3c) v2cVar;
                                    n3cVar.video_cover = null;
                                    n3cVar.flags &= -65;
                                } else if (v2cVar instanceof y2c) {
                                    y2c y2cVar = (y2c) v2cVar;
                                    y2cVar.video_cover = null;
                                    y2cVar.flags &= -9;
                                } else {
                                    if (v2cVar instanceof z2c) {
                                        z2c z2cVar = (z2c) v2cVar;
                                        z2cVar.video_cover = null;
                                        z2cVar.flags &= -5;
                                    }
                                    z = z6;
                                }
                                hbaVar2.N(tLMethod2, z77Var2, str2, waaVar3, z5, waaVar4, obj7, hashMap2, z6);
                                return;
                            } else if (tLMethod2 instanceof y5e) {
                                v2c v2cVar2 = ((y5e) tLMethod2).media;
                                if (v2cVar2 instanceof n3c) {
                                    n3c n3cVar2 = (n3c) v2cVar2;
                                    n3cVar2.video_cover = null;
                                    n3cVar2.flags &= -65;
                                } else if (v2cVar2 instanceof y2c) {
                                    y2c y2cVar2 = (y2c) v2cVar2;
                                    y2cVar2.video_cover = null;
                                    y2cVar2.flags &= -9;
                                } else {
                                    if (v2cVar2 instanceof z2c) {
                                        z2c z2cVar2 = (z2c) v2cVar2;
                                        z2cVar2.video_cover = null;
                                        z2cVar2.flags &= -5;
                                    }
                                    z = z6;
                                }
                                hbaVar2.N(tLMethod2, z77Var2, str2, waaVar3, z5, waaVar4, obj7, hashMap2, z6);
                                return;
                            } else if (tLMethod2 instanceof y8e) {
                                v2c v2cVar3 = ((y8e) tLMethod2).media;
                                if (v2cVar3 instanceof n3c) {
                                    n3c n3cVar3 = (n3c) v2cVar3;
                                    n3cVar3.video_cover = null;
                                    n3cVar3.flags &= -65;
                                } else if (v2cVar3 instanceof y2c) {
                                    y2c y2cVar3 = (y2c) v2cVar3;
                                    y2cVar3.video_cover = null;
                                    y2cVar3.flags &= -9;
                                } else {
                                    if (v2cVar3 instanceof z2c) {
                                        z2c z2cVar3 = (z2c) v2cVar3;
                                        z2cVar3.video_cover = null;
                                        z2cVar3.flags &= -5;
                                    }
                                    z = z6;
                                }
                                hbaVar2.N(tLMethod2, z77Var2, str2, waaVar3, z5, waaVar4, obj7, hashMap2, z6);
                                return;
                            } else {
                                if (tLMethod2 instanceof k7e) {
                                    v2c v2cVar4 = ((k7e) tLMethod2).answer.input_media;
                                    if (v2cVar4 instanceof n3c) {
                                        n3c n3cVar4 = (n3c) v2cVar4;
                                        n3cVar4.video_cover = null;
                                        n3cVar4.flags &= -65;
                                    } else if (v2cVar4 instanceof y2c) {
                                        y2c y2cVar4 = (y2c) v2cVar4;
                                        y2cVar4.video_cover = null;
                                        y2cVar4.flags &= -9;
                                    } else if (v2cVar4 instanceof z2c) {
                                        z2c z2cVar4 = (z2c) v2cVar4;
                                        z2cVar4.video_cover = null;
                                        z2cVar4.flags &= -5;
                                    }
                                    hbaVar2.N(tLMethod2, z77Var2, str2, waaVar3, z5, waaVar4, obj7, hashMap2, z6);
                                    return;
                                }
                                z = z6;
                            }
                        } else {
                            z = z6;
                        }
                    } else {
                        z = z6;
                        b = 0;
                    }
                    if (obj7 != null) {
                        nf4 fileRefController = hbaVar2.getFileRefController();
                        Boolean valueOf = Boolean.valueOf(z5);
                        Boolean valueOf2 = Boolean.valueOf(z);
                        Object[] objArr = new Object[7];
                        objArr[b] = tLMethod2;
                        objArr[1] = z77Var2;
                        objArr[2] = str2;
                        objArr[3] = waaVar3;
                        objArr[4] = valueOf;
                        objArr[5] = waaVar4;
                        objArr[6] = valueOf2;
                        fileRefController.u(objArr, obj7);
                        return;
                    } else if (waaVar4 != null) {
                        pm.h3(new sd7(hbaVar2, facVar, z, tLMethod2, waaVar4, (byte) 19));
                        return;
                    }
                } else {
                    z = z6;
                    b = 0;
                }
                if (jxbVar != null && (tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                    if (tL_messages_sendMedia.media instanceof k3c) {
                        if ("GAME_HASH_INVALID".equalsIgnoreCase(jxbVar.text)) {
                            hbaVar2.getConnectionsManager().sendRequestTyped(new e9e((byte) 3), new mc(b), new rjf() {
                                @Override
                                public final void a(Object obj8, Object obj9) {
                                    kmd kmdVar = (kmd) obj8;
                                    jxb jxbVar2 = (jxb) obj9;
                                    if (kmdVar instanceof lmd) {
                                        String str4 = ((lmd) kmdVar).game_hash;
                                        TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                        v2c v2cVar5 = tL_messages_sendMedia2.media;
                                        if (v2cVar5 instanceof k3c) {
                                            ((k3c) v2cVar5).game_hash = str4;
                                        }
                                        hba.this.N(tL_messages_sendMedia2, z77Var2, str2, waaVar3, z5, waaVar4, obj7, hashMap2, z);
                                    }
                                }
                            });
                            return;
                        } else if ("BALANCE_TOO_LOW".equalsIgnoreCase(jxbVar.text)) {
                            final k3c k3cVar = (k3c) tL_messages_sendMedia.media;
                            final e T = LaunchActivity.T();
                            if (T != null) {
                                final boolean z7 = z;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b3 = r13;
                                        TLObject tLObject2 = k3cVar;
                                        Object obj72 = T;
                                        switch (b3) {
                                            case 0:
                                                e eVar = (e) obj72;
                                                Context context = eVar.getContext();
                                                wue resourceProvider = eVar.getResourceProvider();
                                                wk j = wk.j(((k3c) tLObject2).ton_amount, xk.b);
                                                hba hbaVar22 = hbaVar2;
                                                TLMethod tLMethod22 = tLMethod2;
                                                z77 z77Var22 = z77Var2;
                                                new yoe(context, resourceProvider, j, new baa(hbaVar22, tLMethod22, z77Var22, str2, waaVar3, z5, waaVar4, obj7, hashMap2, z7, (byte) 2)).show();
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(z77Var22);
                                                hbaVar22.g(arrayList);
                                                return;
                                            default:
                                                TLObject tLObject3 = (TLObject) obj72;
                                                k7e k7eVar2 = (k7e) tLObject2;
                                                boolean z52 = tLObject3 instanceof rfc;
                                                hba hbaVar3 = hbaVar2;
                                                TLMethod tLMethod3 = tLMethod2;
                                                z77 z77Var3 = z77Var2;
                                                String str22 = str2;
                                                waa waaVar32 = waaVar3;
                                                boolean z62 = z5;
                                                waa waaVar42 = waaVar4;
                                                Object obj8 = obj7;
                                                HashMap hashMap22 = hashMap2;
                                                boolean z72 = z7;
                                                if (z52) {
                                                    TLRPC.Document document = ((rfc) tLObject3).document;
                                                    d1c d1cVar = new d1c((byte) 0);
                                                    d1cVar.id = document.id;
                                                    d1cVar.access_hash = document.access_hash;
                                                    d1cVar.file_reference = document.file_reference;
                                                    ?? v2cVar5 = new v2c();
                                                    v2cVar5.id = d1cVar;
                                                    k7eVar2.answer.input_media = v2cVar5;
                                                    hbaVar3.N(tLMethod3, z77Var3, str22, waaVar32, z62, waaVar42, obj8, hashMap22, z72);
                                                    return;
                                                } else if (tLObject3 instanceof fgc) {
                                                    TLRPC.Photo photo = ((fgc) tLObject3).photo;
                                                    x4c x4cVar = new x4c((byte) 0);
                                                    x4cVar.id = photo.id;
                                                    x4cVar.access_hash = photo.access_hash;
                                                    x4cVar.file_reference = photo.file_reference;
                                                    ?? v2cVar22 = new v2c();
                                                    v2cVar22.id = x4cVar;
                                                    k7eVar2.answer.input_media = v2cVar22;
                                                    hbaVar3.N(tLMethod3, z77Var3, str22, waaVar32, z62, waaVar42, obj8, hashMap22, z72);
                                                    return;
                                                } else if (waaVar42 != null) {
                                                    waaVar42.c();
                                                    return;
                                                } else {
                                                    return;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                            tLMethod2 = tLMethod2;
                        }
                    }
                }
                if (tLMethod2 instanceof k7e) {
                    pm.h3(new eaa(hbaVar2, jxbVar, facVar, tLObject, z77Var2, str2, hashMap2, z, tLMethod2));
                    return;
                } else if (tLMethod2 instanceof y8e) {
                    pm.h3(new kaa(hbaVar2, jxbVar, facVar, tLObject, z77Var2, str2, hashMap2, z, tLMethod2));
                    return;
                } else {
                    pm.h3(new kaa(hbaVar2, z, jxbVar, facVar, tLObject, z77Var2, hashMap2, str2, tLMethod2));
                    return;
                }
            default:
                final List list = (List) obj5;
                final TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) obj4;
                final wu1 wu1Var = (wu1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final t0c t0cVar = (t0c) obj;
                final hba hbaVar3 = this.b;
                final String str4 = this.e;
                final boolean z8 = this.g;
                final z77 z77Var3 = this.d;
                final boolean z9 = this.k;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        int M;
                        int i3;
                        int i4;
                        int M2;
                        int i5;
                        int i6;
                        String str5;
                        boolean z10;
                        kyb kybVar;
                        boolean z11;
                        xz1 xz1Var;
                        final hba hbaVar4 = hba.this;
                        String str6 = str4;
                        List list2 = list;
                        boolean z12 = z8;
                        TLObject tLObject2 = tLObject;
                        final z77 z77Var4 = z77Var3;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final wu1 wu1Var2 = wu1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        jxb jxbVar2 = jxbVar;
                        t0c t0cVar2 = t0cVar;
                        final boolean z13 = z9;
                        hbaVar4.r.remove(str6);
                        list2.remove(str6);
                        if (z12 && tLObject2 == null) {
                            hbaVar4.m0(false, z77Var4, keyboardButtonProto2, null, null, wu1Var2);
                        } else if (tLObject2 != null) {
                            if (twoStepVerificationActivity2 != null) {
                                twoStepVerificationActivity2.A0();
                                twoStepVerificationActivity2.finishFragment();
                            }
                            long d1 = z77Var4.d1();
                            long j = z77Var4.k.via_bot_id;
                            if (j != 0) {
                                d1 = j;
                            }
                            if (d1 > 0) {
                                s8d b22 = hbaVar4.getMessagesController().b2(Long.valueOf(d1));
                                if (b22 != null) {
                                    str5 = uv2.m(0, b22.first_name, b22.last_name);
                                }
                                str5 = null;
                            } else {
                                iqb O0 = hbaVar4.getMessagesController().O0(Long.valueOf(-d1));
                                if (O0 != null) {
                                    str5 = O0.title;
                                }
                                str5 = null;
                            }
                            if (str5 == null) {
                                str5 = "bot";
                            }
                            TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) jvd.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                            if (tL_inlineButtonTypeUrlAuth != null) {
                                if (tLObject2 instanceof r8d) {
                                    gw7.b(false, hbaVar4.currentAccount, (fee) tLObjectArr2[0], (r8d) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                } else if (tLObject2 instanceof p8d) {
                                    gw7.b(false, hbaVar4.currentAccount, (fee) tLObjectArr2[0], (p8d) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                } else if (tLObject2 instanceof q8d) {
                                    sk.n0(wu1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                }
                            } else if (jvd.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                if (tLObject2 instanceof kqd) {
                                    l0b.v(hbaVar4.currentAccount, false).X(z77Var4, ((ohe) tLObjectArr2[0]).invoice, (kqd) tLObject2, new m9a(hbaVar4, str6, list2, (byte) 0), new un0((byte) 27));
                                } else if (tLObject2 instanceof hqd) {
                                    hqd hqdVar = (hqd) tLObject2;
                                    hbaVar4.getMessagesController().o4(hqdVar.users, false);
                                    wu1Var2.presentFragment(new m(hqdVar, z77Var4, null, wu1Var2));
                                } else if (tLObject2 instanceof nqd) {
                                    Context context = LaunchActivity.N1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    n2b.v1(context, hbaVar4.currentAccount, (nqd) tLObject2, null);
                                } else if (tLObject2 instanceof lqd) {
                                    wu1Var2.presentFragment(new m((lqd) tLObject2));
                                }
                            } else {
                                jld jldVar = (jld) tLObject2;
                                TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) jvd.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                                if (!z12 && jldVar.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                                    hbaVar4.getMessagesStorage().B1(str6, jldVar);
                                }
                                String str7 = jldVar.message;
                                if (str7 != null) {
                                    if (jldVar.alert) {
                                        if (wu1Var2.getParentActivity() != null) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wu1Var2.getParentActivity());
                                            alertDialog$Builder.a.V = str5;
                                            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                            String str8 = jldVar.message;
                                            bf bfVar = alertDialog$Builder.a;
                                            bfVar.X = str8;
                                            wu1Var2.showDialog(bfVar);
                                            return;
                                        }
                                        return;
                                    }
                                    if (wu1Var2.g3 == null && wu1Var2.f1 != null && wu1Var2.getParentActivity() != null) {
                                        FrameLayout frameLayout = new FrameLayout(wu1Var2.getParentActivity());
                                        wu1Var2.g3 = frameLayout;
                                        wu1Var2.f1.addView(frameLayout, g2i.o(-1, 48));
                                        wu1Var2.f1.i(11, wu1Var2.g3);
                                        wu1Var2.f1.h(wu1Var2.g3);
                                        TextView textView = new TextView(wu1Var2.getParentActivity());
                                        wu1Var2.i3 = textView;
                                        textView.setTextSize(1, 14.0f);
                                        bwe.X(wu1Var2.i3, ave.Qe, wu1Var2.getResourceProvider());
                                        wu1Var2.i3.setTypeface(pm.o());
                                        wu1Var2.i3.setSingleLine(true);
                                        TextView textView2 = wu1Var2.i3;
                                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                        textView2.setEllipsize(truncateAt);
                                        wu1Var2.i3.setMaxLines(1);
                                        wu1Var2.g3.addView(wu1Var2.i3, g2i.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                                        TextView textView3 = new TextView(wu1Var2.getParentActivity());
                                        wu1Var2.j3 = textView3;
                                        textView3.setTextSize(1, 14.0f);
                                        bwe.X(wu1Var2.j3, ave.Re, wu1Var2.getResourceProvider());
                                        wu1Var2.j3.setSingleLine(true);
                                        wu1Var2.j3.setEllipsize(truncateAt);
                                        wu1Var2.j3.setMaxLines(1);
                                        wu1Var2.g3.addView(wu1Var2.j3, g2i.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                                    }
                                    FrameLayout frameLayout2 = wu1Var2.g3;
                                    if (frameLayout2 != null && (xz1Var = wu1Var2.f1) != null) {
                                        xz1Var.j(frameLayout2, true, true);
                                        wu1Var2.i3.setText(str5);
                                        wu1Var2.j3.setText(wx3.m(str7.replace('\n', ' '), wu1Var2.j3.getPaint().getFontMetricsInt(), false, null, 0));
                                        xp1 xp1Var = wu1Var2.h3;
                                        if (xp1Var != null) {
                                            pm.r(xp1Var);
                                        }
                                        xp1 xp1Var2 = new xp1(wu1Var2, (byte) 0);
                                        wu1Var2.h3 = xp1Var2;
                                        pm.i3(xp1Var2, 3000L);
                                    }
                                } else if (jldVar.url != null && wu1Var2.getParentActivity() != null) {
                                    s8d b23 = hbaVar4.getMessagesController().b2(Long.valueOf(d1));
                                    if (b23 != null && b23.verified) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (jvd.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                        mfc mfcVar = z77Var4.k.media;
                                        if (mfcVar instanceof wfc) {
                                            kybVar = mfcVar.game;
                                        } else {
                                            kybVar = null;
                                        }
                                        if (kybVar != null) {
                                            String str9 = jldVar.url;
                                            if (!z10 && zo6.y("askgame_", d1, gg7.w1(hbaVar4.currentAccount).c4, true)) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            wu1Var2.Fc(kybVar, z77Var4, str9, z11, d1);
                                            return;
                                        }
                                        return;
                                    }
                                    sk.n0(wu1Var2, jldVar.url, false, false);
                                }
                            }
                        } else if (jxbVar2 != null && wu1Var2.getParentActivity() != null) {
                            if ("PASSWORD_HASH_INVALID".equals(jxbVar2.text)) {
                                if (t0cVar2 == null) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wu1Var2.getParentActivity());
                                    alertDialog$Builder2.a.V = rf6.M0(2131752965, null);
                                    alertDialog$Builder2.a.X = pm.X2(rf6.a0("BotOwnershipTransferReadyAlertText", null, 2131752962, new Object[0]));
                                    alertDialog$Builder2.j(rf6.M0(2131752963, null), new lh(hbaVar4, z13, z77Var4, keyboardButtonProto2, wu1Var2));
                                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                    wu1Var2.showDialog(alertDialog$Builder2.a);
                                }
                            } else if (!"PASSWORD_MISSING".equals(jxbVar2.text) && !jxbVar2.text.startsWith("PASSWORD_TOO_FRESH_") && !jxbVar2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(jxbVar2.text)) {
                                    ConnectionsManager.getInstance(hbaVar4.currentAccount).sendRequest(new TLMethod<>(), new RequestDelegate() {
                                        @Override
                                        public final void run(TLObject tLObject3, jxb jxbVar3) {
                                            pm.h3(new eu6(hbaVar4, jxbVar3, tLObject3, twoStepVerificationActivity2, z13, z77Var4, keyboardButtonProto2, wu1Var2));
                                        }
                                    }, 8);
                                } else if (twoStepVerificationActivity2 != null) {
                                    twoStepVerificationActivity2.A0();
                                    twoStepVerificationActivity2.finishFragment();
                                }
                            } else {
                                if (twoStepVerificationActivity2 != null) {
                                    twoStepVerificationActivity2.A0();
                                }
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(wu1Var2.getParentActivity());
                                alertDialog$Builder3.a.V = rf6.M0(2131751220, null);
                                LinearLayout linearLayout = new LinearLayout(wu1Var2.getParentActivity());
                                linearLayout.setPadding(pm.M(24.0f), pm.M(2.0f), pm.M(24.0f), 0);
                                linearLayout.setOrientation(1);
                                alertDialog$Builder3.n(linearLayout);
                                TextView textView4 = new TextView(wu1Var2.getParentActivity());
                                int i7 = ave.d5;
                                bwe.X(textView4, i7, null);
                                textView4.setTextSize(1, 16.0f);
                                if (rf6.a0) {
                                    i = 5;
                                } else {
                                    i = 3;
                                }
                                textView4.setGravity(i | 48);
                                dd8.p("BotOwnershipTransferAlertText", null, 2131752964, new Object[0], textView4);
                                linearLayout.addView(textView4, g2i.o(-1, -2));
                                LinearLayout linearLayout2 = new LinearLayout(wu1Var2.getParentActivity());
                                linearLayout2.setOrientation(0);
                                linearLayout.addView(linearLayout2, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                ImageView imageView = new ImageView(wu1Var2.getParentActivity());
                                imageView.setImageResource(2131231633);
                                if (rf6.a0) {
                                    i2 = pm.M(11.0f);
                                } else {
                                    i2 = 0;
                                }
                                int M3 = pm.M(9.0f);
                                if (rf6.a0) {
                                    M = 0;
                                } else {
                                    M = pm.M(11.0f);
                                }
                                imageView.setPadding(i2, M3, M, 0);
                                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                bwe.s(imageView, i7, null, mode);
                                TextView textView5 = new TextView(wu1Var2.getParentActivity());
                                bwe.X(textView5, i7, null);
                                textView5.setTextSize(1, 16.0f);
                                if (rf6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                textView5.setGravity(i3 | 48);
                                textView5.setText(pm.X2(rf6.M0(2131751223, null)));
                                if (rf6.a0) {
                                    linearLayout2.addView(textView5, g2i.o(-1, -2));
                                    linearLayout2.addView(imageView, g2i.r(-2, -2, 5));
                                } else {
                                    linearLayout2.addView(imageView, g2i.o(-2, -2));
                                    linearLayout2.addView(textView5, g2i.o(-1, -2));
                                }
                                LinearLayout linearLayout3 = new LinearLayout(wu1Var2.getParentActivity());
                                linearLayout3.setOrientation(0);
                                linearLayout.addView(linearLayout3, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                ImageView imageView2 = new ImageView(wu1Var2.getParentActivity());
                                imageView2.setImageResource(2131231633);
                                if (rf6.a0) {
                                    i4 = pm.M(11.0f);
                                } else {
                                    i4 = 0;
                                }
                                int M4 = pm.M(9.0f);
                                if (rf6.a0) {
                                    M2 = 0;
                                } else {
                                    M2 = pm.M(11.0f);
                                }
                                imageView2.setPadding(i4, M4, M2, 0);
                                bwe.s(imageView2, i7, null, mode);
                                TextView textView6 = new TextView(wu1Var2.getParentActivity());
                                bwe.X(textView6, i7, null);
                                textView6.setTextSize(1, 16.0f);
                                if (rf6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                textView6.setGravity(i5 | 48);
                                textView6.setText(pm.X2(rf6.M0(2131751222, null)));
                                if (rf6.a0) {
                                    linearLayout3.addView(textView6, g2i.o(-1, -2));
                                    linearLayout3.addView(imageView2, g2i.r(-2, -2, 5));
                                } else {
                                    linearLayout3.addView(imageView2, g2i.o(-2, -2));
                                    linearLayout3.addView(textView6, g2i.o(-1, -2));
                                }
                                if ("PASSWORD_MISSING".equals(jxbVar2.text)) {
                                    alertDialog$Builder3.j(rf6.M0(2131751214, null), new pp1(wu1Var2, (byte) 6));
                                    alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
                                } else {
                                    TextView textView7 = new TextView(wu1Var2.getParentActivity());
                                    bwe.X(textView7, i7, null);
                                    textView7.setTextSize(1, 16.0f);
                                    if (rf6.a0) {
                                        i6 = 5;
                                    } else {
                                        i6 = 3;
                                    }
                                    dd8.o(textView7, i6 | 48, null, 2131751221);
                                    linearLayout.addView(textView7, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    alertDialog$Builder3.g(rf6.M0(2131747363, null), null);
                                }
                                wu1Var2.showDialog(alertDialog$Builder3.a);
                            }
                        }
                    }
                });
                return;
        }
    }

    public aaa(hba hbaVar, String str, List list, boolean z, z77 z77Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, wu1 wu1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, t0c t0cVar, boolean z2) {
        this.b = hbaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = z77Var;
        this.c = keyboardButtonProto;
        this.f = wu1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = t0cVar;
        this.k = z2;
    }

    public aaa(hba hbaVar, TLMethod tLMethod, z77 z77Var, String str, waa waaVar, boolean z, waa waaVar2, Object obj, HashMap hashMap, boolean z2, fac facVar) {
        this.b = hbaVar;
        this.c = tLMethod;
        this.d = z77Var;
        this.e = str;
        this.f = waaVar;
        this.g = z;
        this.h = waaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = facVar;
    }
}
