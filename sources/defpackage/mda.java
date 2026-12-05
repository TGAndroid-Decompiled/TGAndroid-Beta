package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mda implements Runnable {
    public final byte a = 0;
    public final kea b;
    public final TLObject c;
    public final e97 d;
    public final String e;
    public final wda f;
    public final boolean h;
    public final wda n;
    public final Object r;
    public final HashMap s;
    public final boolean w;
    public final Object x;
    public final TLObject y;

    public mda(kea keaVar, TLObject tLObject, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject2, e97 e97Var, String str, wda wdaVar, boolean z, wda wdaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = keaVar;
        this.c = tLObject;
        this.y = tL_messages_addPollAnswer;
        this.x = tLObject2;
        this.d = e97Var;
        this.e = str;
        this.f = wdaVar;
        this.h = z;
        this.n = wdaVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.y;
        Object obj = this.x;
        switch (b) {
            case 0:
                TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer = (TLRPC.TL_messages_addPollAnswer) tLObject;
                TLObject tLObject2 = (TLObject) obj;
                TLObject tLObject3 = this.c;
                boolean z = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                kea keaVar = this.b;
                e97 e97Var = this.d;
                String str = this.e;
                wda wdaVar = this.f;
                boolean z2 = this.h;
                wda wdaVar2 = this.n;
                Object obj2 = this.r;
                HashMap hashMap = this.s;
                boolean z3 = this.w;
                if (z) {
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                    tL_inputMediaDocument.id = tL_inputDocument;
                    tL_messages_addPollAnswer.answer.input_media = tL_inputMediaDocument;
                    keaVar.N(tLObject2, e97Var, str, wdaVar, z2, wdaVar2, obj2, hashMap, z3);
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_messageMediaPhoto) {
                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject3).photo;
                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                    tL_inputPhoto.id = photo.id;
                    tL_inputPhoto.access_hash = photo.access_hash;
                    tL_inputPhoto.file_reference = photo.file_reference;
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                    tL_inputMediaPhoto.id = tL_inputPhoto;
                    tL_messages_addPollAnswer.answer.input_media = tL_inputMediaPhoto;
                    keaVar.N(tLObject2, e97Var, str, wdaVar, z2, wdaVar2, obj2, hashMap, z3);
                    return;
                } else if (wdaVar2 != null) {
                    wdaVar2.c();
                    return;
                } else {
                    return;
                }
            default:
                e eVar = (e) obj;
                Context context = eVar.getContext();
                hvb resourceProvider = eVar.getResourceProvider();
                wj j = wj.j(((TLRPC.TL_inputMediaStakeDice) tLObject).ton_amount, xj.b);
                kea keaVar2 = this.b;
                TLObject tLObject4 = this.c;
                e97 e97Var2 = this.d;
                new bpb(context, resourceProvider, j, new gca(keaVar2, tLObject4, e97Var2, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 0)).show();
                ArrayList arrayList = new ArrayList();
                arrayList.add(e97Var2);
                keaVar2.g(arrayList);
                return;
        }
    }

    public mda(kea keaVar, e eVar, TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice, TLObject tLObject, e97 e97Var, String str, wda wdaVar, boolean z, wda wdaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = keaVar;
        this.x = eVar;
        this.y = tL_inputMediaStakeDice;
        this.c = tLObject;
        this.d = e97Var;
        this.e = str;
        this.f = wdaVar;
        this.h = z;
        this.n = wdaVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }
}
