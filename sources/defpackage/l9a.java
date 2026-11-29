package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class l9a implements Runnable {
    public final byte a = 0;
    public final jaa b;
    public final TLObject c;
    public final s67 d;
    public final String e;
    public final v9a f;
    public final boolean h;
    public final v9a n;
    public final Object r;
    public final HashMap s;
    public final boolean w;
    public final Object x;
    public final TLObject y;

    public l9a(jaa jaaVar, TLObject tLObject, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject2, s67 s67Var, String str, v9a v9aVar, boolean z, v9a v9aVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = jaaVar;
        this.c = tLObject;
        this.y = tL_messages_addPollAnswer;
        this.x = tLObject2;
        this.d = s67Var;
        this.e = str;
        this.f = v9aVar;
        this.h = z;
        this.n = v9aVar2;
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
                jaa jaaVar = this.b;
                s67 s67Var = this.d;
                String str = this.e;
                v9a v9aVar = this.f;
                boolean z2 = this.h;
                v9a v9aVar2 = this.n;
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
                    jaaVar.N(tLObject2, s67Var, str, v9aVar, z2, v9aVar2, obj2, hashMap, z3);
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
                    jaaVar.N(tLObject2, s67Var, str, v9aVar, z2, v9aVar2, obj2, hashMap, z3);
                    return;
                } else if (v9aVar2 != null) {
                    v9aVar2.c();
                    return;
                } else {
                    return;
                }
            default:
                e eVar = (e) obj;
                Context context = eVar.getContext();
                wqb resourceProvider = eVar.getResourceProvider();
                ok j = ok.j(((TLRPC.TL_inputMediaStakeDice) tLObject).ton_amount, pk.b);
                jaa jaaVar2 = this.b;
                TLObject tLObject4 = this.c;
                s67 s67Var2 = this.d;
                new skb(context, resourceProvider, j, new f8a(jaaVar2, tLObject4, s67Var2, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 0)).show();
                ArrayList arrayList = new ArrayList();
                arrayList.add(s67Var2);
                jaaVar2.g(arrayList);
                return;
        }
    }

    public l9a(jaa jaaVar, e eVar, TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice, TLObject tLObject, s67 s67Var, String str, v9a v9aVar, boolean z, v9a v9aVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = jaaVar;
        this.x = eVar;
        this.y = tL_inputMediaStakeDice;
        this.c = tLObject;
        this.d = s67Var;
        this.e = str;
        this.f = v9aVar;
        this.h = z;
        this.n = v9aVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }
}
