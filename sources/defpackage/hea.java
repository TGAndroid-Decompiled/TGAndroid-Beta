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
public final class hea implements RequestDelegate {
    public final byte a = 2;
    public final vfa b;
    public final Object c;
    public final xa7 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public hea(vfa vfaVar, ovd ovdVar, TLMethod tLMethod, xa7 xa7Var, String str, hfa hfaVar, boolean z, hfa hfaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = vfaVar;
        this.l = ovdVar;
        this.c = tLMethod;
        this.d = xa7Var;
        this.e = str;
        this.f = hfaVar;
        this.g = z;
        this.h = hfaVar2;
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
                final ovd ovdVar = (ovd) obj5;
                final TLMethod tLMethod = (TLMethod) obj4;
                final hfa hfaVar = (hfa) obj3;
                final hfa hfaVar2 = (hfa) obj2;
                final HashMap hashMap = (HashMap) obj;
                final vfa vfaVar = this.b;
                final xa7 xa7Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                final boolean z4 = this.k;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b3 = r13;
                        TLObject tLObject2 = ovdVar;
                        Object obj7 = tLObject;
                        switch (b3) {
                            case 0:
                                TLObject tLObject3 = (TLObject) obj7;
                                ovd ovdVar2 = (ovd) tLObject2;
                                boolean z5 = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                                vfa vfaVar2 = vfaVar;
                                TLMethod tLMethod2 = tLMethod;
                                xa7 xa7Var2 = xa7Var;
                                String str2 = str;
                                hfa hfaVar3 = hfaVar;
                                boolean z6 = z3;
                                hfa hfaVar4 = hfaVar2;
                                Object obj8 = obj6;
                                HashMap hashMap2 = hashMap;
                                boolean z7 = z4;
                                if (z5) {
                                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                                    i3c i3cVar = new i3c((byte) 0);
                                    i3cVar.id = document.id;
                                    i3cVar.access_hash = document.access_hash;
                                    i3cVar.file_reference = document.file_reference;
                                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                                    tL_inputMediaDocument.id = i3cVar;
                                    ovdVar2.answer.input_media = tL_inputMediaDocument;
                                    vfaVar2.N(tLMethod2, xa7Var2, str2, hfaVar3, z6, hfaVar4, obj8, hashMap2, z7);
                                    return;
                                } else if (tLObject3 instanceof TLRPC.TL_messageMediaPhoto) {
                                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject3).photo;
                                    f6c f6cVar = new f6c((byte) 0);
                                    f6cVar.id = photo.id;
                                    f6cVar.access_hash = photo.access_hash;
                                    f6cVar.file_reference = photo.file_reference;
                                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                                    tL_inputMediaPhoto.id = f6cVar;
                                    ovdVar2.answer.input_media = tL_inputMediaPhoto;
                                    vfaVar2.N(tLMethod2, xa7Var2, str2, hfaVar3, z6, hfaVar4, obj8, hashMap2, z7);
                                    return;
                                } else if (hfaVar4 != null) {
                                    hfaVar4.c();
                                    return;
                                } else {
                                    return;
                                }
                            default:
                                e eVar = (e) obj7;
                                Context context = eVar.getContext();
                                wie resourceProvider = eVar.getResourceProvider();
                                uk j = uk.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, vk.b);
                                vfa vfaVar3 = vfaVar;
                                TLMethod tLMethod3 = tLMethod;
                                xa7 xa7Var3 = xa7Var;
                                new zce(context, resourceProvider, j, new lda(vfaVar3, tLMethod3, xa7Var3, str, hfaVar, z3, hfaVar2, obj6, hashMap, z4, (byte) 0)).show();
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(xa7Var3);
                                vfaVar3.g(arrayList);
                                return;
                        }
                    }
                });
                return;
            case 1:
                final TLMethod tLMethod2 = (TLMethod) obj4;
                final hfa hfaVar3 = (hfa) obj3;
                final hfa hfaVar4 = (hfa) obj2;
                final HashMap hashMap2 = (HashMap) obj;
                TLRPC.Message message = (TLRPC.Message) obj5;
                final vfa vfaVar2 = this.b;
                final xa7 xa7Var2 = this.d;
                final String str2 = this.e;
                final boolean z5 = this.g;
                final Object obj7 = this.i;
                boolean z6 = this.k;
                if (tL_error != null && ((((z2 = tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) || (tLMethod2 instanceof bud) || (tLMethod2 instanceof cxd) || (tLMethod2 instanceof ovd)) && qh4.r(tL_error.text))) {
                    String str3 = tL_error.text;
                    if (str3 != null && qh4.r(str3)) {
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
                                vfaVar2.N(tLMethod2, xa7Var2, str2, hfaVar3, z5, hfaVar4, obj7, hashMap2, z6);
                                return;
                            } else if (tLMethod2 instanceof bud) {
                                TLRPC.InputMedia inputMedia2 = ((bud) tLMethod2).media;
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
                                vfaVar2.N(tLMethod2, xa7Var2, str2, hfaVar3, z5, hfaVar4, obj7, hashMap2, z6);
                                return;
                            } else if (tLMethod2 instanceof cxd) {
                                TLRPC.InputMedia inputMedia3 = ((cxd) tLMethod2).media;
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
                                vfaVar2.N(tLMethod2, xa7Var2, str2, hfaVar3, z5, hfaVar4, obj7, hashMap2, z6);
                                return;
                            } else {
                                if (tLMethod2 instanceof ovd) {
                                    TLRPC.InputMedia inputMedia4 = ((ovd) tLMethod2).answer.input_media;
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
                                    vfaVar2.N(tLMethod2, xa7Var2, str2, hfaVar3, z5, hfaVar4, obj7, hashMap2, z6);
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
                        qh4 fileRefController = vfaVar2.getFileRefController();
                        Boolean valueOf = Boolean.valueOf(z5);
                        Boolean valueOf2 = Boolean.valueOf(z);
                        Object[] objArr = new Object[7];
                        objArr[b] = tLMethod2;
                        objArr[1] = xa7Var2;
                        objArr[2] = str2;
                        objArr[3] = hfaVar3;
                        objArr[4] = valueOf;
                        objArr[5] = hfaVar4;
                        objArr[6] = valueOf2;
                        fileRefController.u(objArr, obj7);
                        return;
                    } else if (hfaVar4 != null) {
                        nm.h3(new gh7(vfaVar2, message, z, tLMethod2, hfaVar4, (byte) 19));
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
                            vfaVar2.getConnectionsManager().sendRequestTyped(new wxd((byte) 2), new lc(b), new w7f() {
                                @Override
                                public final void a(Object obj8, Object obj9) {
                                    jbd jbdVar = (jbd) obj8;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj9;
                                    if (jbdVar instanceof kbd) {
                                        String str4 = ((kbd) jbdVar).game_hash;
                                        TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                        TLRPC.InputMedia inputMedia5 = tL_messages_sendMedia2.media;
                                        if (inputMedia5 instanceof TLRPC.TL_inputMediaStakeDice) {
                                            ((TLRPC.TL_inputMediaStakeDice) inputMedia5).game_hash = str4;
                                        }
                                        vfa.this.N(tL_messages_sendMedia2, xa7Var2, str2, hfaVar3, z5, hfaVar4, obj7, hashMap2, z);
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
                                                ovd ovdVar2 = (ovd) tLObject2;
                                                boolean z52 = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                                                vfa vfaVar22 = vfaVar2;
                                                TLMethod tLMethod22 = tLMethod2;
                                                xa7 xa7Var22 = xa7Var2;
                                                String str22 = str2;
                                                hfa hfaVar32 = hfaVar3;
                                                boolean z62 = z5;
                                                hfa hfaVar42 = hfaVar4;
                                                Object obj8 = obj7;
                                                HashMap hashMap22 = hashMap2;
                                                boolean z72 = z7;
                                                if (z52) {
                                                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                                                    i3c i3cVar = new i3c((byte) 0);
                                                    i3cVar.id = document.id;
                                                    i3cVar.access_hash = document.access_hash;
                                                    i3cVar.file_reference = document.file_reference;
                                                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument5 = new TLRPC.TL_inputMediaDocument();
                                                    tL_inputMediaDocument5.id = i3cVar;
                                                    ovdVar2.answer.input_media = tL_inputMediaDocument5;
                                                    vfaVar22.N(tLMethod22, xa7Var22, str22, hfaVar32, z62, hfaVar42, obj8, hashMap22, z72);
                                                    return;
                                                } else if (tLObject3 instanceof TLRPC.TL_messageMediaPhoto) {
                                                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject3).photo;
                                                    f6c f6cVar = new f6c((byte) 0);
                                                    f6cVar.id = photo.id;
                                                    f6cVar.access_hash = photo.access_hash;
                                                    f6cVar.file_reference = photo.file_reference;
                                                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                                                    tL_inputMediaPhoto.id = f6cVar;
                                                    ovdVar2.answer.input_media = tL_inputMediaPhoto;
                                                    vfaVar22.N(tLMethod22, xa7Var22, str22, hfaVar32, z62, hfaVar42, obj8, hashMap22, z72);
                                                    return;
                                                } else if (hfaVar42 != null) {
                                                    hfaVar42.c();
                                                    return;
                                                } else {
                                                    return;
                                                }
                                            default:
                                                e eVar = (e) obj72;
                                                Context context = eVar.getContext();
                                                wie resourceProvider = eVar.getResourceProvider();
                                                uk j = uk.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, vk.b);
                                                vfa vfaVar3 = vfaVar2;
                                                TLMethod tLMethod3 = tLMethod2;
                                                xa7 xa7Var3 = xa7Var2;
                                                new zce(context, resourceProvider, j, new lda(vfaVar3, tLMethod3, xa7Var3, str2, hfaVar3, z5, hfaVar4, obj7, hashMap2, z7, (byte) 0)).show();
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(xa7Var3);
                                                vfaVar3.g(arrayList);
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
                if (tLMethod2 instanceof ovd) {
                    nm.h3(new gea(vfaVar2, tL_error, message, tLObject, xa7Var2, str2, hashMap2, z, tLMethod2));
                    return;
                } else if (tLMethod2 instanceof cxd) {
                    nm.h3(new xea(vfaVar2, tL_error, message, tLObject, xa7Var2, str2, hashMap2, z, tLMethod2));
                    return;
                } else {
                    nm.h3(new xea(vfaVar2, z, tL_error, message, tLObject, xa7Var2, hashMap2, str2, tLMethod2));
                    return;
                }
            default:
                final List list = (List) obj5;
                final TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) obj4;
                final yv1 yv1Var = (yv1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final y2c y2cVar = (y2c) obj;
                final vfa vfaVar3 = this.b;
                final String str4 = this.e;
                final boolean z8 = this.g;
                final xa7 xa7Var3 = this.d;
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
                        s0c s0cVar;
                        boolean z11;
                        a12 a12Var;
                        final vfa vfaVar4 = vfa.this;
                        String str6 = str4;
                        List list2 = list;
                        boolean z12 = z8;
                        TLObject tLObject2 = tLObject;
                        final xa7 xa7Var4 = xa7Var3;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final yv1 yv1Var2 = yv1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        TLRPC.TL_error tL_error2 = tL_error;
                        y2c y2cVar2 = y2cVar;
                        final boolean z13 = z9;
                        vfaVar4.r.remove(str6);
                        list2.remove(str6);
                        if (z12 && tLObject2 == null) {
                            vfaVar4.m0(false, xa7Var4, keyboardButtonProto2, null, null, yv1Var2);
                        } else if (tLObject2 != null) {
                            if (twoStepVerificationActivity2 != null) {
                                twoStepVerificationActivity2.B0();
                                twoStepVerificationActivity2.finishFragment();
                            }
                            long d1 = xa7Var4.d1();
                            long j = xa7Var4.k.via_bot_id;
                            if (j != 0) {
                                d1 = j;
                            }
                            if (d1 > 0) {
                                qzc b22 = vfaVar4.getMessagesController().b2(Long.valueOf(d1));
                                if (b22 != null) {
                                    str5 = hx2.m(0, b22.first_name, b22.last_name);
                                }
                                str5 = null;
                            } else {
                                tub O0 = vfaVar4.getMessagesController().O0(Long.valueOf(-d1));
                                if (O0 != null) {
                                    str5 = O0.title;
                                }
                                str5 = null;
                            }
                            if (str5 == null) {
                                str5 = "bot";
                            }
                            TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) njd.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                            if (tL_inlineButtonTypeUrlAuth != null) {
                                if (tLObject2 instanceof pzc) {
                                    hz7.b(false, vfaVar4.currentAccount, (h2e) tLObjectArr2[0], (pzc) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                } else if (tLObject2 instanceof nzc) {
                                    hz7.b(false, vfaVar4.currentAccount, (h2e) tLObjectArr2[0], (nzc) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                } else if (tLObject2 instanceof ozc) {
                                    qk.n0(yv1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                }
                            } else if (njd.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                if (tLObject2 instanceof bfd) {
                                    o5b.v(vfaVar4.currentAccount, false).X(xa7Var4, ((q5e) tLObjectArr2[0]).invoice, (bfd) tLObject2, new aea(vfaVar4, str6, list2, (byte) 0), new ao0((byte) 26));
                                } else if (tLObject2 instanceof yed) {
                                    yed yedVar = (yed) tLObject2;
                                    vfaVar4.getMessagesController().q4(yedVar.users, false);
                                    yv1Var2.presentFragment(new m(yedVar, xa7Var4, null, yv1Var2));
                                } else if (tLObject2 instanceof efd) {
                                    Context context = LaunchActivity.N1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    s7b.v1(context, vfaVar4.currentAccount, (efd) tLObject2, null);
                                } else if (tLObject2 instanceof cfd) {
                                    yv1Var2.presentFragment(new m((cfd) tLObject2));
                                }
                            } else {
                                jad jadVar = (jad) tLObject2;
                                TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) njd.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                                if (!z12 && jadVar.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                                    vfaVar4.getMessagesStorage().A1(str6, jadVar);
                                }
                                String str7 = jadVar.message;
                                if (str7 != null) {
                                    if (jadVar.alert) {
                                        if (yv1Var2.getParentActivity() != null) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yv1Var2.getParentActivity());
                                            alertDialog$Builder.a.V = str5;
                                            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                                            String str8 = jadVar.message;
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
                                        yv1Var2.f1.addView(frameLayout, nqh.o(-1, 48));
                                        yv1Var2.f1.i(11, yv1Var2.g3);
                                        yv1Var2.f1.h(yv1Var2.g3);
                                        TextView textView = new TextView(yv1Var2.getParentActivity());
                                        yv1Var2.i3 = textView;
                                        textView.setTextSize(1, 14.0f);
                                        cke.X(yv1Var2.i3, aje.Qe, yv1Var2.getResourceProvider());
                                        yv1Var2.i3.setTypeface(nm.o());
                                        yv1Var2.i3.setSingleLine(true);
                                        TextView textView2 = yv1Var2.i3;
                                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                        textView2.setEllipsize(truncateAt);
                                        yv1Var2.i3.setMaxLines(1);
                                        yv1Var2.g3.addView(yv1Var2.i3, nqh.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                                        TextView textView3 = new TextView(yv1Var2.getParentActivity());
                                        yv1Var2.j3 = textView3;
                                        textView3.setTextSize(1, 14.0f);
                                        cke.X(yv1Var2.j3, aje.Re, yv1Var2.getResourceProvider());
                                        yv1Var2.j3.setSingleLine(true);
                                        yv1Var2.j3.setEllipsize(truncateAt);
                                        yv1Var2.j3.setMaxLines(1);
                                        yv1Var2.g3.addView(yv1Var2.j3, nqh.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                                    }
                                    FrameLayout frameLayout2 = yv1Var2.g3;
                                    if (frameLayout2 != null && (a12Var = yv1Var2.f1) != null) {
                                        a12Var.j(frameLayout2, true, true);
                                        yv1Var2.i3.setText(str5);
                                        yv1Var2.j3.setText(nz3.m(str7.replace('\n', ' '), yv1Var2.j3.getPaint().getFontMetricsInt(), false, null, 0));
                                        oq1 oq1Var = yv1Var2.h3;
                                        if (oq1Var != null) {
                                            nm.r(oq1Var);
                                        }
                                        oq1 oq1Var2 = new oq1(yv1Var2, (byte) 0);
                                        yv1Var2.h3 = oq1Var2;
                                        nm.i3(oq1Var2, 3000L);
                                    }
                                } else if (jadVar.url != null && yv1Var2.getParentActivity() != null) {
                                    qzc b23 = vfaVar4.getMessagesController().b2(Long.valueOf(d1));
                                    if (b23 != null && b23.verified) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (njd.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                        TLRPC.MessageMedia messageMedia = xa7Var4.k.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
                                            s0cVar = messageMedia.game;
                                        } else {
                                            s0cVar = null;
                                        }
                                        if (s0cVar != null) {
                                            String str9 = jadVar.url;
                                            if (!z10 && ss6.y("askgame_", d1, gj7.w1(vfaVar4.currentAccount).c4, true)) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            yv1Var2.Dc(s0cVar, xa7Var4, str9, z11, d1);
                                            return;
                                        }
                                        return;
                                    }
                                    qk.n0(yv1Var2, jadVar.url, false, false);
                                }
                            }
                        } else if (tL_error2 != null && yv1Var2.getParentActivity() != null) {
                            if ("PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                if (y2cVar2 == null) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yv1Var2.getParentActivity());
                                    alertDialog$Builder2.a.V = ki6.M0(2131752965, null);
                                    alertDialog$Builder2.a.X = nm.X2(ki6.a0("BotOwnershipTransferReadyAlertText", null, 2131752962, new Object[0]));
                                    alertDialog$Builder2.j(ki6.M0(2131752963, null), new kh(vfaVar4, z13, xa7Var4, keyboardButtonProto2, yv1Var2));
                                    alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                    yv1Var2.showDialog(alertDialog$Builder2.a);
                                }
                            } else if (!"PASSWORD_MISSING".equals(tL_error2.text) && !tL_error2.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                    ConnectionsManager.getInstance(vfaVar4.currentAccount).sendRequest(new TLMethod<>(), new RequestDelegate() {
                                        @Override
                                        public final void run(TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                            nm.h3(new uw6(vfaVar4, tL_error3, tLObject3, twoStepVerificationActivity2, z13, xa7Var4, keyboardButtonProto2, yv1Var2));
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
                                alertDialog$Builder3.a.V = ki6.M0(2131751220, null);
                                LinearLayout linearLayout = new LinearLayout(yv1Var2.getParentActivity());
                                linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
                                linearLayout.setOrientation(1);
                                alertDialog$Builder3.n(linearLayout);
                                TextView textView4 = new TextView(yv1Var2.getParentActivity());
                                int i7 = aje.d5;
                                cke.X(textView4, i7, null);
                                textView4.setTextSize(1, 16.0f);
                                if (ki6.a0) {
                                    i = 5;
                                } else {
                                    i = 3;
                                }
                                textView4.setGravity(i | 48);
                                g59.q("BotOwnershipTransferAlertText", null, 2131752964, new Object[0], textView4);
                                linearLayout.addView(textView4, nqh.o(-1, -2));
                                LinearLayout linearLayout2 = new LinearLayout(yv1Var2.getParentActivity());
                                linearLayout2.setOrientation(0);
                                linearLayout.addView(linearLayout2, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                ImageView imageView = new ImageView(yv1Var2.getParentActivity());
                                imageView.setImageResource(2131231633);
                                if (ki6.a0) {
                                    i2 = nm.M(11.0f);
                                } else {
                                    i2 = 0;
                                }
                                int M3 = nm.M(9.0f);
                                if (ki6.a0) {
                                    M = 0;
                                } else {
                                    M = nm.M(11.0f);
                                }
                                imageView.setPadding(i2, M3, M, 0);
                                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                cke.s(imageView, i7, null, mode);
                                TextView textView5 = new TextView(yv1Var2.getParentActivity());
                                cke.X(textView5, i7, null);
                                textView5.setTextSize(1, 16.0f);
                                if (ki6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                textView5.setGravity(i3 | 48);
                                textView5.setText(nm.X2(ki6.M0(2131751223, null)));
                                if (ki6.a0) {
                                    linearLayout2.addView(textView5, nqh.o(-1, -2));
                                    linearLayout2.addView(imageView, nqh.r(-2, -2, 5));
                                } else {
                                    linearLayout2.addView(imageView, nqh.o(-2, -2));
                                    linearLayout2.addView(textView5, nqh.o(-1, -2));
                                }
                                LinearLayout linearLayout3 = new LinearLayout(yv1Var2.getParentActivity());
                                linearLayout3.setOrientation(0);
                                linearLayout.addView(linearLayout3, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                ImageView imageView2 = new ImageView(yv1Var2.getParentActivity());
                                imageView2.setImageResource(2131231633);
                                if (ki6.a0) {
                                    i4 = nm.M(11.0f);
                                } else {
                                    i4 = 0;
                                }
                                int M4 = nm.M(9.0f);
                                if (ki6.a0) {
                                    M2 = 0;
                                } else {
                                    M2 = nm.M(11.0f);
                                }
                                imageView2.setPadding(i4, M4, M2, 0);
                                cke.s(imageView2, i7, null, mode);
                                TextView textView6 = new TextView(yv1Var2.getParentActivity());
                                cke.X(textView6, i7, null);
                                textView6.setTextSize(1, 16.0f);
                                if (ki6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                textView6.setGravity(i5 | 48);
                                textView6.setText(nm.X2(ki6.M0(2131751222, null)));
                                if (ki6.a0) {
                                    linearLayout3.addView(textView6, nqh.o(-1, -2));
                                    linearLayout3.addView(imageView2, nqh.r(-2, -2, 5));
                                } else {
                                    linearLayout3.addView(imageView2, nqh.o(-2, -2));
                                    linearLayout3.addView(textView6, nqh.o(-1, -2));
                                }
                                if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                    alertDialog$Builder3.j(ki6.M0(2131751214, null), new gq1(yv1Var2, (byte) 6));
                                    alertDialog$Builder3.g(ki6.M0(2131752532, null), null);
                                } else {
                                    TextView textView7 = new TextView(yv1Var2.getParentActivity());
                                    cke.X(textView7, i7, null);
                                    textView7.setTextSize(1, 16.0f);
                                    if (ki6.a0) {
                                        i6 = 5;
                                    } else {
                                        i6 = 3;
                                    }
                                    g59.p(textView7, i6 | 48, null, 2131751221);
                                    linearLayout.addView(textView7, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    alertDialog$Builder3.g(ki6.M0(2131747396, null), null);
                                }
                                yv1Var2.showDialog(alertDialog$Builder3.a);
                            }
                        }
                    }
                });
                return;
        }
    }

    public hea(vfa vfaVar, String str, List list, boolean z, xa7 xa7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, yv1 yv1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, y2c y2cVar, boolean z2) {
        this.b = vfaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = xa7Var;
        this.c = keyboardButtonProto;
        this.f = yv1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = y2cVar;
        this.k = z2;
    }

    public hea(vfa vfaVar, TLMethod tLMethod, xa7 xa7Var, String str, hfa hfaVar, boolean z, hfa hfaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = vfaVar;
        this.c = tLMethod;
        this.d = xa7Var;
        this.e = str;
        this.f = hfaVar;
        this.g = z;
        this.h = hfaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }
}
