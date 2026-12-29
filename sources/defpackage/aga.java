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
public final class aga implements RequestDelegate {
    public final byte a = 2;
    public final oha b;
    public final Object c;
    public final dc7 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public aga(oha ohaVar, jyd jydVar, TLMethod tLMethod, dc7 dc7Var, String str, aha ahaVar, boolean z, aha ahaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = ohaVar;
        this.l = jydVar;
        this.c = tLMethod;
        this.d = dc7Var;
        this.e = str;
        this.f = ahaVar;
        this.g = z;
        this.h = ahaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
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
                final jyd jydVar = (jyd) obj5;
                final TLMethod tLMethod = (TLMethod) obj4;
                final aha ahaVar = (aha) obj3;
                final aha ahaVar2 = (aha) obj2;
                final HashMap hashMap = (HashMap) obj;
                final oha ohaVar = this.b;
                final dc7 dc7Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                final boolean z4 = this.k;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b3 = r13;
                        TLObject tLObject2 = jydVar;
                        Object obj7 = tLObject;
                        switch (b3) {
                            case 0:
                                TLObject tLObject3 = (TLObject) obj7;
                                jyd jydVar2 = (jyd) tLObject2;
                                boolean z5 = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                                oha ohaVar2 = ohaVar;
                                TLMethod tLMethod2 = tLMethod;
                                dc7 dc7Var2 = dc7Var;
                                String str2 = str;
                                aha ahaVar3 = ahaVar;
                                boolean z6 = z3;
                                aha ahaVar4 = ahaVar2;
                                Object obj8 = obj6;
                                HashMap hashMap2 = hashMap;
                                boolean z7 = z4;
                                if (z5) {
                                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                                    z5c z5cVar = new z5c((byte) 0);
                                    z5cVar.id = document.id;
                                    z5cVar.access_hash = document.access_hash;
                                    z5cVar.file_reference = document.file_reference;
                                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                                    tL_inputMediaDocument.id = z5cVar;
                                    jydVar2.answer.input_media = tL_inputMediaDocument;
                                    ohaVar2.N(tLMethod2, dc7Var2, str2, ahaVar3, z6, ahaVar4, obj8, hashMap2, z7);
                                    return;
                                } else if (tLObject3 instanceof TLRPC.TL_messageMediaPhoto) {
                                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject3).photo;
                                    w8c w8cVar = new w8c((byte) 0);
                                    w8cVar.id = photo.id;
                                    w8cVar.access_hash = photo.access_hash;
                                    w8cVar.file_reference = photo.file_reference;
                                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                                    tL_inputMediaPhoto.id = w8cVar;
                                    jydVar2.answer.input_media = tL_inputMediaPhoto;
                                    ohaVar2.N(tLMethod2, dc7Var2, str2, ahaVar3, z6, ahaVar4, obj8, hashMap2, z7);
                                    return;
                                } else if (ahaVar4 != null) {
                                    ahaVar4.c();
                                    return;
                                } else {
                                    return;
                                }
                            default:
                                e eVar = (e) obj7;
                                Context context = eVar.getContext();
                                ule resourceProvider = eVar.getResourceProvider();
                                uk j = uk.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, vk.b);
                                oha ohaVar3 = ohaVar;
                                TLMethod tLMethod3 = tLMethod;
                                dc7 dc7Var3 = dc7Var;
                                new vfe(context, resourceProvider, j, new ffa(ohaVar3, tLMethod3, dc7Var3, str, ahaVar, z3, ahaVar2, obj6, hashMap, z4, (byte) 0)).show();
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(dc7Var3);
                                ohaVar3.g(arrayList);
                                return;
                        }
                    }
                });
                return;
            case 1:
                final TLMethod tLMethod2 = (TLMethod) obj4;
                final aha ahaVar3 = (aha) obj3;
                final aha ahaVar4 = (aha) obj2;
                final HashMap hashMap2 = (HashMap) obj;
                TLRPC.Message message = (TLRPC.Message) obj5;
                final oha ohaVar2 = this.b;
                final dc7 dc7Var2 = this.d;
                final String str2 = this.e;
                final boolean z5 = this.g;
                final Object obj7 = this.i;
                boolean z6 = this.k;
                if (tL_error != null && ((((z2 = tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) || (tLMethod2 instanceof wwd) || (tLMethod2 instanceof xzd) || (tLMethod2 instanceof jyd)) && rh4.r(tL_error.text))) {
                    String str3 = tL_error.text;
                    if (str3 != null && rh4.r(str3)) {
                        b = 0;
                        if (str3.endsWith("COVER_EXPIRED")) {
                            if (z2) {
                                TLRPC.InputMedia inputMedia = ((TLRPC.TL_messages_sendMedia) tLMethod2).media;
                                if (inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) inputMedia;
                                    tL_inputMediaUploadedDocument.video_cover = null;
                                    tL_inputMediaUploadedDocument.flags &= -65;
                                } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = (TLRPC.TL_inputMediaDocument) inputMedia;
                                    tL_inputMediaDocument.video_cover = null;
                                    tL_inputMediaDocument.flags &= -9;
                                } else {
                                    if (inputMedia instanceof TLRPC.TL_inputMediaDocumentExternal) {
                                        TLRPC.TL_inputMediaDocumentExternal tL_inputMediaDocumentExternal = (TLRPC.TL_inputMediaDocumentExternal) inputMedia;
                                        tL_inputMediaDocumentExternal.video_cover = null;
                                        tL_inputMediaDocumentExternal.flags &= -5;
                                    }
                                    z = z6;
                                }
                                ohaVar2.N(tLMethod2, dc7Var2, str2, ahaVar3, z5, ahaVar4, obj7, hashMap2, z6);
                                return;
                            } else if (tLMethod2 instanceof wwd) {
                                TLRPC.InputMedia inputMedia2 = ((wwd) tLMethod2).media;
                                if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument2 = (TLRPC.TL_inputMediaUploadedDocument) inputMedia2;
                                    tL_inputMediaUploadedDocument2.video_cover = null;
                                    tL_inputMediaUploadedDocument2.flags &= -65;
                                } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = (TLRPC.TL_inputMediaDocument) inputMedia2;
                                    tL_inputMediaDocument2.video_cover = null;
                                    tL_inputMediaDocument2.flags &= -9;
                                } else {
                                    if (inputMedia2 instanceof TLRPC.TL_inputMediaDocumentExternal) {
                                        TLRPC.TL_inputMediaDocumentExternal tL_inputMediaDocumentExternal2 = (TLRPC.TL_inputMediaDocumentExternal) inputMedia2;
                                        tL_inputMediaDocumentExternal2.video_cover = null;
                                        tL_inputMediaDocumentExternal2.flags &= -5;
                                    }
                                    z = z6;
                                }
                                ohaVar2.N(tLMethod2, dc7Var2, str2, ahaVar3, z5, ahaVar4, obj7, hashMap2, z6);
                                return;
                            } else if (tLMethod2 instanceof xzd) {
                                TLRPC.InputMedia inputMedia3 = ((xzd) tLMethod2).media;
                                if (inputMedia3 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument3 = (TLRPC.TL_inputMediaUploadedDocument) inputMedia3;
                                    tL_inputMediaUploadedDocument3.video_cover = null;
                                    tL_inputMediaUploadedDocument3.flags &= -65;
                                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument3 = (TLRPC.TL_inputMediaDocument) inputMedia3;
                                    tL_inputMediaDocument3.video_cover = null;
                                    tL_inputMediaDocument3.flags &= -9;
                                } else {
                                    if (inputMedia3 instanceof TLRPC.TL_inputMediaDocumentExternal) {
                                        TLRPC.TL_inputMediaDocumentExternal tL_inputMediaDocumentExternal3 = (TLRPC.TL_inputMediaDocumentExternal) inputMedia3;
                                        tL_inputMediaDocumentExternal3.video_cover = null;
                                        tL_inputMediaDocumentExternal3.flags &= -5;
                                    }
                                    z = z6;
                                }
                                ohaVar2.N(tLMethod2, dc7Var2, str2, ahaVar3, z5, ahaVar4, obj7, hashMap2, z6);
                                return;
                            } else {
                                if (tLMethod2 instanceof jyd) {
                                    TLRPC.InputMedia inputMedia4 = ((jyd) tLMethod2).answer.input_media;
                                    if (inputMedia4 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                        TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument4 = (TLRPC.TL_inputMediaUploadedDocument) inputMedia4;
                                        tL_inputMediaUploadedDocument4.video_cover = null;
                                        tL_inputMediaUploadedDocument4.flags &= -65;
                                    } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument4 = (TLRPC.TL_inputMediaDocument) inputMedia4;
                                        tL_inputMediaDocument4.video_cover = null;
                                        tL_inputMediaDocument4.flags &= -9;
                                    } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocumentExternal) {
                                        TLRPC.TL_inputMediaDocumentExternal tL_inputMediaDocumentExternal4 = (TLRPC.TL_inputMediaDocumentExternal) inputMedia4;
                                        tL_inputMediaDocumentExternal4.video_cover = null;
                                        tL_inputMediaDocumentExternal4.flags &= -5;
                                    }
                                    ohaVar2.N(tLMethod2, dc7Var2, str2, ahaVar3, z5, ahaVar4, obj7, hashMap2, z6);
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
                        rh4 fileRefController = ohaVar2.getFileRefController();
                        Boolean valueOf = Boolean.valueOf(z5);
                        Boolean valueOf2 = Boolean.valueOf(z);
                        Object[] objArr = new Object[7];
                        objArr[b] = tLMethod2;
                        objArr[1] = dc7Var2;
                        objArr[2] = str2;
                        objArr[3] = ahaVar3;
                        objArr[4] = valueOf;
                        objArr[5] = ahaVar4;
                        objArr[6] = valueOf2;
                        fileRefController.u(objArr, obj7);
                        return;
                    } else if (ahaVar4 != null) {
                        nm.h3(new li7(ohaVar2, message, z, tLMethod2, ahaVar4, (byte) 19));
                        return;
                    }
                } else {
                    z = z6;
                    b = 0;
                }
                if (tL_error != null && (tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                    if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                        if ("GAME_HASH_INVALID".equalsIgnoreCase(tL_error.text)) {
                            ohaVar2.getConnectionsManager().sendRequestTyped(new r0e((byte) 2), new lc(b), new nbf() {
                                @Override
                                public final void a(Object obj8, Object obj9) {
                                    ded dedVar = (ded) obj8;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj9;
                                    if (dedVar instanceof eed) {
                                        String str4 = ((eed) dedVar).game_hash;
                                        TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                        TLRPC.InputMedia inputMedia5 = tL_messages_sendMedia2.media;
                                        if (inputMedia5 instanceof TLRPC.TL_inputMediaStakeDice) {
                                            ((TLRPC.TL_inputMediaStakeDice) inputMedia5).game_hash = str4;
                                        }
                                        oha.this.N(tL_messages_sendMedia2, dc7Var2, str2, ahaVar3, z5, ahaVar4, obj7, hashMap2, z);
                                    }
                                }
                            });
                            return;
                        } else if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                            final TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice = (TLRPC.TL_inputMediaStakeDice) tL_messages_sendMedia.media;
                            final e T = LaunchActivity.T();
                            if (T != null) {
                                final boolean z7 = z;
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b3 = r13;
                                        TLObject tLObject2 = tL_inputMediaStakeDice;
                                        Object obj72 = T;
                                        switch (b3) {
                                            case 0:
                                                TLObject tLObject3 = (TLObject) obj72;
                                                jyd jydVar2 = (jyd) tLObject2;
                                                boolean z52 = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                                                oha ohaVar22 = ohaVar2;
                                                TLMethod tLMethod22 = tLMethod2;
                                                dc7 dc7Var22 = dc7Var2;
                                                String str22 = str2;
                                                aha ahaVar32 = ahaVar3;
                                                boolean z62 = z5;
                                                aha ahaVar42 = ahaVar4;
                                                Object obj8 = obj7;
                                                HashMap hashMap22 = hashMap2;
                                                boolean z72 = z7;
                                                if (z52) {
                                                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                                                    z5c z5cVar = new z5c((byte) 0);
                                                    z5cVar.id = document.id;
                                                    z5cVar.access_hash = document.access_hash;
                                                    z5cVar.file_reference = document.file_reference;
                                                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument5 = new TLRPC.TL_inputMediaDocument();
                                                    tL_inputMediaDocument5.id = z5cVar;
                                                    jydVar2.answer.input_media = tL_inputMediaDocument5;
                                                    ohaVar22.N(tLMethod22, dc7Var22, str22, ahaVar32, z62, ahaVar42, obj8, hashMap22, z72);
                                                    return;
                                                } else if (tLObject3 instanceof TLRPC.TL_messageMediaPhoto) {
                                                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject3).photo;
                                                    w8c w8cVar = new w8c((byte) 0);
                                                    w8cVar.id = photo.id;
                                                    w8cVar.access_hash = photo.access_hash;
                                                    w8cVar.file_reference = photo.file_reference;
                                                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                                                    tL_inputMediaPhoto.id = w8cVar;
                                                    jydVar2.answer.input_media = tL_inputMediaPhoto;
                                                    ohaVar22.N(tLMethod22, dc7Var22, str22, ahaVar32, z62, ahaVar42, obj8, hashMap22, z72);
                                                    return;
                                                } else if (ahaVar42 != null) {
                                                    ahaVar42.c();
                                                    return;
                                                } else {
                                                    return;
                                                }
                                            default:
                                                e eVar = (e) obj72;
                                                Context context = eVar.getContext();
                                                ule resourceProvider = eVar.getResourceProvider();
                                                uk j = uk.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, vk.b);
                                                oha ohaVar3 = ohaVar2;
                                                TLMethod tLMethod3 = tLMethod2;
                                                dc7 dc7Var3 = dc7Var2;
                                                new vfe(context, resourceProvider, j, new ffa(ohaVar3, tLMethod3, dc7Var3, str2, ahaVar3, z5, ahaVar4, obj7, hashMap2, z7, (byte) 0)).show();
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(dc7Var3);
                                                ohaVar3.g(arrayList);
                                                return;
                                        }
                                    }
                                });
                                return;
                            }
                            tLMethod2 = tLMethod2;
                        }
                    }
                }
                if (tLMethod2 instanceof jyd) {
                    nm.h3(new zfa(ohaVar2, tL_error, message, tLObject, dc7Var2, str2, hashMap2, z, tLMethod2));
                    return;
                } else if (tLMethod2 instanceof xzd) {
                    nm.h3(new qga(ohaVar2, tL_error, message, tLObject, dc7Var2, str2, hashMap2, z, tLMethod2));
                    return;
                } else {
                    nm.h3(new qga(ohaVar2, z, tL_error, message, tLObject, dc7Var2, hashMap2, str2, tLMethod2));
                    return;
                }
            default:
                final List list = (List) obj5;
                final TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) obj4;
                final yv1 yv1Var = (yv1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final p5c p5cVar = (p5c) obj;
                final oha ohaVar3 = this.b;
                final String str4 = this.e;
                final boolean z8 = this.g;
                final dc7 dc7Var3 = this.d;
                final boolean z9 = this.k;
                nm.h3(new Runnable() {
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
                        j3c j3cVar;
                        boolean z11;
                        b12 b12Var;
                        final oha ohaVar4 = oha.this;
                        String str6 = str4;
                        List list2 = list;
                        boolean z12 = z8;
                        TLObject tLObject2 = tLObject;
                        final dc7 dc7Var4 = dc7Var3;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final yv1 yv1Var2 = yv1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        TLRPC.TL_error tL_error2 = tL_error;
                        p5c p5cVar2 = p5cVar;
                        final boolean z13 = z9;
                        ohaVar4.r.remove(str6);
                        list2.remove(str6);
                        if (z12 && tLObject2 == null) {
                            ohaVar4.m0(false, dc7Var4, keyboardButtonProto2, null, null, yv1Var2);
                        } else if (tLObject2 != null) {
                            if (twoStepVerificationActivity2 != null) {
                                twoStepVerificationActivity2.B0();
                                twoStepVerificationActivity2.finishFragment();
                            }
                            long d1 = dc7Var4.d1();
                            long j = dc7Var4.k.via_bot_id;
                            if (j != 0) {
                                d1 = j;
                            }
                            if (d1 > 0) {
                                k2d b22 = ohaVar4.getMessagesController().b2(Long.valueOf(d1));
                                if (b22 != null) {
                                    str5 = jx2.m(0, b22.first_name, b22.last_name);
                                }
                                str5 = null;
                            } else {
                                bxb O0 = ohaVar4.getMessagesController().O0(Long.valueOf(-d1));
                                if (O0 != null) {
                                    str5 = O0.title;
                                }
                                str5 = null;
                            }
                            if (str5 == null) {
                                str5 = "bot";
                            }
                            TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) hmd.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                            if (tL_inlineButtonTypeUrlAuth != null) {
                                if (tLObject2 instanceof j2d) {
                                    n08.b(false, ohaVar4.currentAccount, (e5e) tLObjectArr2[0], (j2d) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                } else if (tLObject2 instanceof h2d) {
                                    n08.b(false, ohaVar4.currentAccount, (e5e) tLObjectArr2[0], (h2d) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                } else if (tLObject2 instanceof i2d) {
                                    qk.n0(yv1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                }
                            } else if (hmd.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                if (tLObject2 instanceof vhd) {
                                    h7b.v(ohaVar4.currentAccount, false).X(dc7Var4, ((n8e) tLObjectArr2[0]).invoice, (vhd) tLObject2, new tfa(ohaVar4, str6, list2, (byte) 0), new ao0((byte) 27));
                                } else if (tLObject2 instanceof shd) {
                                    shd shdVar = (shd) tLObject2;
                                    ohaVar4.getMessagesController().o4(shdVar.users, false);
                                    yv1Var2.presentFragment(new m(shdVar, dc7Var4, null, yv1Var2));
                                } else if (tLObject2 instanceof yhd) {
                                    Context context = LaunchActivity.N1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    l9b.v1(context, ohaVar4.currentAccount, (yhd) tLObject2, null);
                                } else if (tLObject2 instanceof whd) {
                                    yv1Var2.presentFragment(new m((whd) tLObject2));
                                }
                            } else {
                                ddd dddVar = (ddd) tLObject2;
                                TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) hmd.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                                if (!z12 && dddVar.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                                    ohaVar4.getMessagesStorage().B1(str6, dddVar);
                                }
                                String str7 = dddVar.message;
                                if (str7 != null) {
                                    if (dddVar.alert) {
                                        if (yv1Var2.getParentActivity() != null) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yv1Var2.getParentActivity());
                                            alertDialog$Builder.a.V = str5;
                                            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                            String str8 = dddVar.message;
                                            ze zeVar = alertDialog$Builder.a;
                                            zeVar.X = str8;
                                            yv1Var2.showDialog(zeVar);
                                            return;
                                        }
                                        return;
                                    }
                                    if (yv1Var2.g3 == null && yv1Var2.f1 != null && yv1Var2.getParentActivity() != null) {
                                        FrameLayout frameLayout = new FrameLayout(yv1Var2.getParentActivity());
                                        yv1Var2.g3 = frameLayout;
                                        yv1Var2.f1.addView(frameLayout, euh.o(-1, 48));
                                        yv1Var2.f1.i(11, yv1Var2.g3);
                                        yv1Var2.f1.h(yv1Var2.g3);
                                        TextView textView = new TextView(yv1Var2.getParentActivity());
                                        yv1Var2.i3 = textView;
                                        textView.setTextSize(1, 14.0f);
                                        ane.X(yv1Var2.i3, yle.Qe, yv1Var2.getResourceProvider());
                                        yv1Var2.i3.setTypeface(nm.o());
                                        yv1Var2.i3.setSingleLine(true);
                                        TextView textView2 = yv1Var2.i3;
                                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                        textView2.setEllipsize(truncateAt);
                                        yv1Var2.i3.setMaxLines(1);
                                        yv1Var2.g3.addView(yv1Var2.i3, euh.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                                        TextView textView3 = new TextView(yv1Var2.getParentActivity());
                                        yv1Var2.j3 = textView3;
                                        textView3.setTextSize(1, 14.0f);
                                        ane.X(yv1Var2.j3, yle.Re, yv1Var2.getResourceProvider());
                                        yv1Var2.j3.setSingleLine(true);
                                        yv1Var2.j3.setEllipsize(truncateAt);
                                        yv1Var2.j3.setMaxLines(1);
                                        yv1Var2.g3.addView(yv1Var2.j3, euh.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                                    }
                                    FrameLayout frameLayout2 = yv1Var2.g3;
                                    if (frameLayout2 != null && (b12Var = yv1Var2.f1) != null) {
                                        b12Var.j(frameLayout2, true, true);
                                        yv1Var2.i3.setText(str5);
                                        yv1Var2.j3.setText(oz3.m(str7.replace('\n', ' '), yv1Var2.j3.getPaint().getFontMetricsInt(), false, null, 0));
                                        qq1 qq1Var = yv1Var2.h3;
                                        if (qq1Var != null) {
                                            nm.r(qq1Var);
                                        }
                                        qq1 qq1Var2 = new qq1(yv1Var2, (byte) 0);
                                        yv1Var2.h3 = qq1Var2;
                                        nm.i3(qq1Var2, 3000L);
                                    }
                                } else if (dddVar.url != null && yv1Var2.getParentActivity() != null) {
                                    k2d b23 = ohaVar4.getMessagesController().b2(Long.valueOf(d1));
                                    if (b23 != null && b23.verified) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (hmd.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                        TLRPC.MessageMedia messageMedia = dc7Var4.k.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
                                            j3cVar = messageMedia.game;
                                        } else {
                                            j3cVar = null;
                                        }
                                        if (j3cVar != null) {
                                            String str9 = dddVar.url;
                                            if (!z10 && zt6.y("askgame_", d1, mk7.w1(ohaVar4.currentAccount).c4, true)) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            yv1Var2.Fc(j3cVar, dc7Var4, str9, z11, d1);
                                            return;
                                        }
                                        return;
                                    }
                                    qk.n0(yv1Var2, dddVar.url, false, false);
                                }
                            }
                        } else if (tL_error2 != null && yv1Var2.getParentActivity() != null) {
                            if ("PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                if (p5cVar2 == null) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yv1Var2.getParentActivity());
                                    alertDialog$Builder2.a.V = fj6.M0(2131752965, null);
                                    alertDialog$Builder2.a.X = nm.X2(fj6.a0("BotOwnershipTransferReadyAlertText", null, 2131752962, new Object[0]));
                                    alertDialog$Builder2.j(fj6.M0(2131752963, null), new kh(ohaVar4, z13, dc7Var4, keyboardButtonProto2, yv1Var2));
                                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                    yv1Var2.showDialog(alertDialog$Builder2.a);
                                }
                            } else if (!"PASSWORD_MISSING".equals(tL_error2.text) && !tL_error2.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                    ConnectionsManager.getInstance(ohaVar4.currentAccount).sendRequest(new TLMethod<>(), new RequestDelegate() {
                                        @Override
                                        public final void run(TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                            nm.h3(new ay6(ohaVar4, tL_error3, tLObject3, twoStepVerificationActivity2, z13, dc7Var4, keyboardButtonProto2, yv1Var2));
                                        }
                                    }, 8);
                                } else if (twoStepVerificationActivity2 != null) {
                                    twoStepVerificationActivity2.B0();
                                    twoStepVerificationActivity2.finishFragment();
                                }
                            } else {
                                if (twoStepVerificationActivity2 != null) {
                                    twoStepVerificationActivity2.B0();
                                }
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(yv1Var2.getParentActivity());
                                alertDialog$Builder3.a.V = fj6.M0(2131751220, null);
                                LinearLayout linearLayout = new LinearLayout(yv1Var2.getParentActivity());
                                linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
                                linearLayout.setOrientation(1);
                                alertDialog$Builder3.n(linearLayout);
                                TextView textView4 = new TextView(yv1Var2.getParentActivity());
                                int i7 = yle.d5;
                                ane.X(textView4, i7, null);
                                textView4.setTextSize(1, 16.0f);
                                if (fj6.a0) {
                                    i = 5;
                                } else {
                                    i = 3;
                                }
                                textView4.setGravity(i | 48);
                                y69.q("BotOwnershipTransferAlertText", null, 2131752964, new Object[0], textView4);
                                linearLayout.addView(textView4, euh.o(-1, -2));
                                LinearLayout linearLayout2 = new LinearLayout(yv1Var2.getParentActivity());
                                linearLayout2.setOrientation(0);
                                linearLayout.addView(linearLayout2, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                ImageView imageView = new ImageView(yv1Var2.getParentActivity());
                                imageView.setImageResource(2131231633);
                                if (fj6.a0) {
                                    i2 = nm.M(11.0f);
                                } else {
                                    i2 = 0;
                                }
                                int M3 = nm.M(9.0f);
                                if (fj6.a0) {
                                    M = 0;
                                } else {
                                    M = nm.M(11.0f);
                                }
                                imageView.setPadding(i2, M3, M, 0);
                                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                ane.s(imageView, i7, null, mode);
                                TextView textView5 = new TextView(yv1Var2.getParentActivity());
                                ane.X(textView5, i7, null);
                                textView5.setTextSize(1, 16.0f);
                                if (fj6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                textView5.setGravity(i3 | 48);
                                textView5.setText(nm.X2(fj6.M0(2131751223, null)));
                                if (fj6.a0) {
                                    linearLayout2.addView(textView5, euh.o(-1, -2));
                                    linearLayout2.addView(imageView, euh.r(-2, -2, 5));
                                } else {
                                    linearLayout2.addView(imageView, euh.o(-2, -2));
                                    linearLayout2.addView(textView5, euh.o(-1, -2));
                                }
                                LinearLayout linearLayout3 = new LinearLayout(yv1Var2.getParentActivity());
                                linearLayout3.setOrientation(0);
                                linearLayout.addView(linearLayout3, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                ImageView imageView2 = new ImageView(yv1Var2.getParentActivity());
                                imageView2.setImageResource(2131231633);
                                if (fj6.a0) {
                                    i4 = nm.M(11.0f);
                                } else {
                                    i4 = 0;
                                }
                                int M4 = nm.M(9.0f);
                                if (fj6.a0) {
                                    M2 = 0;
                                } else {
                                    M2 = nm.M(11.0f);
                                }
                                imageView2.setPadding(i4, M4, M2, 0);
                                ane.s(imageView2, i7, null, mode);
                                TextView textView6 = new TextView(yv1Var2.getParentActivity());
                                ane.X(textView6, i7, null);
                                textView6.setTextSize(1, 16.0f);
                                if (fj6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                textView6.setGravity(i5 | 48);
                                textView6.setText(nm.X2(fj6.M0(2131751222, null)));
                                if (fj6.a0) {
                                    linearLayout3.addView(textView6, euh.o(-1, -2));
                                    linearLayout3.addView(imageView2, euh.r(-2, -2, 5));
                                } else {
                                    linearLayout3.addView(imageView2, euh.o(-2, -2));
                                    linearLayout3.addView(textView6, euh.o(-1, -2));
                                }
                                if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                    alertDialog$Builder3.j(fj6.M0(2131751214, null), new iq1(yv1Var2, (byte) 6));
                                    alertDialog$Builder3.g(fj6.M0(2131752532, null), null);
                                } else {
                                    TextView textView7 = new TextView(yv1Var2.getParentActivity());
                                    ane.X(textView7, i7, null);
                                    textView7.setTextSize(1, 16.0f);
                                    if (fj6.a0) {
                                        i6 = 5;
                                    } else {
                                        i6 = 3;
                                    }
                                    y69.p(textView7, i6 | 48, null, 2131751221);
                                    linearLayout.addView(textView7, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    alertDialog$Builder3.g(fj6.M0(2131747363, null), null);
                                }
                                yv1Var2.showDialog(alertDialog$Builder3.a);
                            }
                        }
                    }
                });
                return;
        }
    }

    public aga(oha ohaVar, String str, List list, boolean z, dc7 dc7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, yv1 yv1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, p5c p5cVar, boolean z2) {
        this.b = ohaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = dc7Var;
        this.c = keyboardButtonProto;
        this.f = yv1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = p5cVar;
        this.k = z2;
    }

    public aga(oha ohaVar, TLMethod tLMethod, dc7 dc7Var, String str, aha ahaVar, boolean z, aha ahaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = ohaVar;
        this.c = tLMethod;
        this.d = dc7Var;
        this.e = str;
        this.f = ahaVar;
        this.g = z;
        this.h = ahaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }
}
