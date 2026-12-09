package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sea implements Runnable {
    public final byte a = 0;
    public final qfa b;
    public final TLObject c;
    public final pa7 d;
    public final String e;
    public final cfa f;
    public final boolean h;
    public final cfa n;
    public final Object r;
    public final HashMap s;
    public final boolean w;
    public final Object x;
    public final TLObject y;

    public sea(qfa qfaVar, TLObject tLObject, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject2, pa7 pa7Var, String str, cfa cfaVar, boolean z, cfa cfaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = qfaVar;
        this.c = tLObject;
        this.y = tL_messages_addPollAnswer;
        this.x = tLObject2;
        this.d = pa7Var;
        this.e = str;
        this.f = cfaVar;
        this.h = z;
        this.n = cfaVar2;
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
                qfa qfaVar = this.b;
                pa7 pa7Var = this.d;
                String str = this.e;
                cfa cfaVar = this.f;
                boolean z2 = this.h;
                cfa cfaVar2 = this.n;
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
                    qfaVar.N(tLObject2, pa7Var, str, cfaVar, z2, cfaVar2, obj2, hashMap, z3);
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
                    qfaVar.N(tLObject2, pa7Var, str, cfaVar, z2, cfaVar2, obj2, hashMap, z3);
                    return;
                } else if (cfaVar2 != null) {
                    cfaVar2.c();
                    return;
                } else {
                    return;
                }
            default:
                e eVar = (e) obj;
                Context context = eVar.getContext();
                iwb resourceProvider = eVar.getResourceProvider();
                ik j = ik.j(((TLRPC.TL_inputMediaStakeDice) tLObject).ton_amount, jk.b);
                qfa qfaVar2 = this.b;
                TLObject tLObject4 = this.c;
                pa7 pa7Var2 = this.d;
                new fqb(context, resourceProvider, j, new lda(qfaVar2, tLObject4, pa7Var2, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 0)).show();
                ArrayList arrayList = new ArrayList();
                arrayList.add(pa7Var2);
                qfaVar2.g(arrayList);
                return;
        }
    }

    public sea(qfa qfaVar, e eVar, TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice, TLObject tLObject, pa7 pa7Var, String str, cfa cfaVar, boolean z, cfa cfaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = qfaVar;
        this.x = eVar;
        this.y = tL_inputMediaStakeDice;
        this.c = tLObject;
        this.d = pa7Var;
        this.e = str;
        this.f = cfaVar;
        this.h = z;
        this.n = cfaVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }
}
