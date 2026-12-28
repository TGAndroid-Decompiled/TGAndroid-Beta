package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bi2 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public bi2(hx2 hx2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = hx2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        switch (this.a) {
            case 0:
                hi2 hi2Var = (hi2) this.d;
                hi2Var.getClass();
                nm.h3(new gea(hi2Var, tL_error, tLObject, (int[]) this.e, (ArrayList) this.b, this.c, (qzc) this.f));
                return;
            case 1:
                hx2 hx2Var = (hx2) this.d;
                ArrayList arrayList = (ArrayList) this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    hx2Var.getMessagesController().f4((ezc) tLObject, false);
                    xl7 messagesStorage = hx2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList.isEmpty()) {
                        messagesStorage.a.b(new h61(messagesStorage, arrayList, (byte) 21));
                    }
                    Utilities.h.b(new ww2(hx2Var, arrayList2, (byte) 1));
                    for (int i = 0; i < arrayList2.size(); i++) {
                        qzc qzcVar = (qzc) arrayList2.get(i);
                        if (!TextUtils.isEmpty(qzcVar.phone)) {
                            hx2Var.getMessagesStorage().e(qzcVar.phone, "");
                            ex2 ex2Var = (ex2) hx2Var.d0.get(qzcVar.phone);
                            if (ex2Var != null && (indexOf = ex2Var.g.indexOf(qzcVar.phone)) != -1) {
                                ex2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    nm.h3(new di(hx2Var, arrayList2, z, str, (byte) 14));
                    return;
                }
                return;
            case 2:
                k77 k77Var = (k77) this.d;
                ewb ewbVar = (ewb) this.e;
                boolean z2 = this.c;
                qzc qzcVar2 = (qzc) this.f;
                t0e t0eVar = (t0e) this.b;
                if (tL_error == null) {
                    gj7.w1(k77Var.k).f4((jzc) tLObject, false);
                }
                nm.h3(new gea(k77Var, tL_error, tLObject, ewbVar, z2, qzcVar2, t0eVar));
                return;
            case 3:
                nm.h3(new qea((vfa) this.d, tLObject, (h2e) this.e, (yv1) this.b, (String) this.f, this.c, (byte) 0));
                return;
            case 4:
                vfa vfaVar = (vfa) this.d;
                boolean z3 = this.c;
                xa7 xa7Var = (xa7) this.e;
                cxd cxdVar = (cxd) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z3 && xa7Var != null) {
                        xa7Var.B2 = true;
                    }
                    vfaVar.getMessagesController().f4((ezc) tLObject, false);
                    nm.h3(new cu1(vfaVar, xa7Var));
                    return;
                }
                if (qh4.r(tL_error.text)) {
                    String str2 = tL_error.text;
                    gh7 gh7Var = new gh7(vfaVar, cxdVar, xa7Var, eVar, z3);
                    if (xa7Var != null) {
                        d7c d7cVar = cxdVar.rich_message;
                        if (d7cVar instanceof e7c) {
                            e7c e7cVar = (e7c) d7cVar;
                            ArrayList arrayList3 = new ArrayList(e7cVar.documents.size() + e7cVar.photos.size());
                            arrayList3.addAll(e7cVar.photos);
                            arrayList3.addAll(e7cVar.documents);
                            if (!arrayList3.isEmpty()) {
                                int c = qh4.c(str2);
                                vfaVar.getFileRefController().u(new Object[]{arrayList3.get((c < 0 || c >= arrayList3.size()) ? 0 : 0), gh7Var}, xa7Var);
                                return;
                            }
                        }
                    }
                }
                nm.h3(new mda(vfaVar, xa7Var, (byte) 1));
                if (eVar != null) {
                    nm.h3(new dfa(vfaVar, tL_error, eVar, cxdVar, (byte) 0));
                    return;
                }
                return;
            case 5:
                Utilities.d.b(new gea((eta) this.d, tLObject, (s7c) this.e, (mo9) this.b, tL_error, this.c, (String) this.f));
                return;
            default:
                nm.h3(new gea((q2f) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (q3d) this.f));
                return;
        }
    }

    public bi2(k77 k77Var, ewb ewbVar, boolean z, qzc qzcVar, t0e t0eVar) {
        this.a = (byte) 2;
        this.d = k77Var;
        this.e = ewbVar;
        this.c = z;
        this.f = qzcVar;
        this.b = t0eVar;
    }

    public bi2(vfa vfaVar, h2e h2eVar, yv1 yv1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = vfaVar;
        this.e = h2eVar;
        this.b = yv1Var;
        this.f = str;
        this.c = z;
    }

    public bi2(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = obj3;
        this.c = z;
        this.f = obj4;
    }

    public bi2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
