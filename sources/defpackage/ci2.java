package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ci2 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ci2(jx2 jx2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = jx2Var;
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
                ii2 ii2Var = (ii2) this.d;
                ii2Var.getClass();
                nm.h3(new zfa(ii2Var, tL_error, tLObject, (int[]) this.e, (ArrayList) this.b, this.c, (k2d) this.f));
                return;
            case 1:
                jx2 jx2Var = (jx2) this.d;
                ArrayList arrayList = (ArrayList) this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    jx2Var.getMessagesController().d4((y1d) tLObject, false);
                    cn7 messagesStorage = jx2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList.isEmpty()) {
                        messagesStorage.a.b(new i61(messagesStorage, arrayList, (byte) 21));
                    }
                    Utilities.h.b(new xw2(jx2Var, arrayList2, (byte) 1));
                    for (int i = 0; i < arrayList2.size(); i++) {
                        k2d k2dVar = (k2d) arrayList2.get(i);
                        if (!TextUtils.isEmpty(k2dVar.phone)) {
                            jx2Var.getMessagesStorage().e(k2dVar.phone, "");
                            gx2 gx2Var = (gx2) jx2Var.d0.get(k2dVar.phone);
                            if (gx2Var != null && (indexOf = gx2Var.g.indexOf(k2dVar.phone)) != -1) {
                                gx2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    nm.h3(new di(jx2Var, arrayList2, z, str, (byte) 14));
                    return;
                }
                return;
            case 2:
                q87 q87Var = (q87) this.d;
                myb mybVar = (myb) this.e;
                boolean z2 = this.c;
                k2d k2dVar2 = (k2d) this.f;
                q3e q3eVar = (q3e) this.b;
                if (tL_error == null) {
                    mk7.w1(q87Var.k).d4((d2d) tLObject, false);
                }
                nm.h3(new zfa(q87Var, tL_error, tLObject, mybVar, z2, k2dVar2, q3eVar));
                return;
            case 3:
                nm.h3(new jga((oha) this.d, tLObject, (e5e) this.e, (yv1) this.b, (String) this.f, this.c, (byte) 0));
                return;
            case 4:
                oha ohaVar = (oha) this.d;
                boolean z3 = this.c;
                dc7 dc7Var = (dc7) this.e;
                xzd xzdVar = (xzd) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z3 && dc7Var != null) {
                        dc7Var.B2 = true;
                    }
                    ohaVar.getMessagesController().d4((y1d) tLObject, false);
                    nm.h3(new du1(ohaVar, dc7Var));
                    return;
                }
                if (rh4.r(tL_error.text)) {
                    String str2 = tL_error.text;
                    li7 li7Var = new li7(ohaVar, xzdVar, dc7Var, eVar, z3);
                    if (dc7Var != null) {
                        u9c u9cVar = xzdVar.rich_message;
                        if (u9cVar instanceof v9c) {
                            v9c v9cVar = (v9c) u9cVar;
                            ArrayList arrayList3 = new ArrayList(v9cVar.documents.size() + v9cVar.photos.size());
                            arrayList3.addAll(v9cVar.photos);
                            arrayList3.addAll(v9cVar.documents);
                            if (!arrayList3.isEmpty()) {
                                int c = rh4.c(str2);
                                ohaVar.getFileRefController().u(new Object[]{arrayList3.get((c < 0 || c >= arrayList3.size()) ? 0 : 0), li7Var}, dc7Var);
                                return;
                            }
                        }
                    }
                }
                nm.h3(new t8a(ohaVar, dc7Var, (byte) 6));
                if (eVar != null) {
                    nm.h3(new wga(ohaVar, tL_error, eVar, xzdVar, (byte) 0));
                    return;
                }
                return;
            case 5:
                Utilities.d.b(new zfa((yua) this.d, tLObject, (jac) this.e, (fq9) this.b, tL_error, this.c, (String) this.f));
                return;
            default:
                nm.h3(new zfa((i6f) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (k6d) this.f));
                return;
        }
    }

    public ci2(q87 q87Var, myb mybVar, boolean z, k2d k2dVar, q3e q3eVar) {
        this.a = (byte) 2;
        this.d = q87Var;
        this.e = mybVar;
        this.c = z;
        this.f = k2dVar;
        this.b = q3eVar;
    }

    public ci2(oha ohaVar, e5e e5eVar, yv1 yv1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = ohaVar;
        this.e = e5eVar;
        this.b = yv1Var;
        this.f = str;
        this.c = z;
    }

    public ci2(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = obj3;
        this.c = z;
        this.f = obj4;
    }

    public ci2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
