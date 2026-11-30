package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class f9a implements Runnable {
    public final byte a = 0;
    public final eaa b;
    public final TLObject c;
    public final y57 d;
    public final String e;
    public final p9a f;
    public final boolean h;
    public final p9a n;
    public final Object r;
    public final HashMap s;
    public final boolean w;
    public final Object x;
    public final TLObject y;

    public f9a(eaa eaaVar, TLObject tLObject, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject2, y57 y57Var, String str, p9a p9aVar, boolean z, p9a p9aVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = eaaVar;
        this.c = tLObject;
        this.y = tL_messages_addPollAnswer;
        this.x = tLObject2;
        this.d = y57Var;
        this.e = str;
        this.f = p9aVar;
        this.h = z;
        this.n = p9aVar2;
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
                eaa eaaVar = this.b;
                y57 y57Var = this.d;
                String str = this.e;
                p9a p9aVar = this.f;
                boolean z2 = this.h;
                p9a p9aVar2 = this.n;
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
                    eaaVar.N(tLObject2, y57Var, str, p9aVar, z2, p9aVar2, obj2, hashMap, z3);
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
                    eaaVar.N(tLObject2, y57Var, str, p9aVar, z2, p9aVar2, obj2, hashMap, z3);
                    return;
                } else if (p9aVar2 != null) {
                    p9aVar2.c();
                    return;
                } else {
                    return;
                }
            default:
                e eVar = (e) obj;
                Context context = eVar.getContext();
                kqb resourceProvider = eVar.getResourceProvider();
                nj j = nj.j(((TLRPC.TL_inputMediaStakeDice) tLObject).ton_amount, oj.b);
                eaa eaaVar2 = this.b;
                TLObject tLObject4 = this.c;
                y57 y57Var2 = this.d;
                new hkb(context, resourceProvider, j, new y7a(eaaVar2, tLObject4, y57Var2, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 0)).show();
                ArrayList arrayList = new ArrayList();
                arrayList.add(y57Var2);
                eaaVar2.g(arrayList);
                return;
        }
    }

    public f9a(eaa eaaVar, e eVar, TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice, TLObject tLObject, y57 y57Var, String str, p9a p9aVar, boolean z, p9a p9aVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = eaaVar;
        this.x = eVar;
        this.y = tL_inputMediaStakeDice;
        this.c = tLObject;
        this.d = y57Var;
        this.e = str;
        this.f = p9aVar;
        this.h = z;
        this.n = p9aVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }
}
