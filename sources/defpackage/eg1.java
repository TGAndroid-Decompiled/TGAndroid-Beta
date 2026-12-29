package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class eg1 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Serializable f;
    public final TLObject h;
    public final Object n;
    public final Object r;

    public eg1(fg1 fg1Var, String str, TLObject tLObject, int i, boolean z, TLRPC.TL_error tL_error, a4d a4dVar, boolean z2) {
        this.e = fg1Var;
        this.f = str;
        this.h = tLObject;
        this.d = i;
        this.b = z;
        this.n = tL_error;
        this.r = a4dVar;
        this.c = z2;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        TLObject tLObject = this.h;
        Serializable serializable = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                fg1 fg1Var = (fg1) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                a4d a4dVar = (a4d) obj;
                ng1 ng1Var = fg1Var.a;
                ArrayList arrayList = ng1Var.x;
                ArrayList arrayList2 = ng1Var.w;
                arrayList.remove((String) serializable);
                boolean d = mob.d(psb.boolTrue, tLObject);
                int i2 = this.d;
                boolean z = this.b;
                a4d a4dVar2 = null;
                if (d) {
                    ng1Var.v0(i2, z, false);
                } else {
                    boolean z2 = this.c;
                    if (tL_error != null && "USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error.text)) {
                        a4dVar.active = z;
                        ng1Var.v0(i2, z, false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ng1Var.getResourceProvider(), ng1Var.getParentActivity());
                        String M0 = fj6.M0(2131743087, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = fj6.M0(2131743088, null);
                        alertDialog$Builder.j(fj6.M0(2131747363, null), new ii(fg1Var, a4dVar, z2, (byte) 4));
                        alertDialog$Builder.o();
                    } else {
                        ng1Var.w0(a4dVar, z2, true);
                    }
                }
                i = ((e) ng1Var).currentAccount;
                k2d b2 = mk7.w1(i).b2(Long.valueOf(ng1Var.n0()));
                ng1Var.getMessagesController().N5(a4dVar.username, b2, a4dVar.active);
                if (ng1Var.y != 0 && arrayList2 != null) {
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (((a4d) obj4).active) {
                            return;
                        }
                    }
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj5 = arrayList2.get(i4);
                            i4++;
                            a4d a4dVar3 = (a4d) obj5;
                            if (a4dVar3.editable) {
                                a4dVar2 = a4dVar3;
                            }
                        }
                    }
                    if (a4dVar2 != null) {
                        ng1Var.w0(a4dVar2, true, false);
                        ng1Var.getMessagesController().N5(a4dVar2.username, b2, a4dVar2.active);
                        return;
                    }
                    return;
                }
                return;
            default:
                oha ohaVar = (oha) obj3;
                cn7 messagesStorage = ohaVar.getMessagesStorage();
                boolean z3 = this.b;
                messagesStorage.p1((ArrayList) serializable, true, false, false, 0, false, !z3 ? 1 : 0, 0L);
                nm.h3(new zt7(ohaVar, this.c, (TLRPC.Message) tLObject, (ArrayList) obj2, z3, (ArrayList) obj, this.d));
                return;
        }
    }

    public eg1(oha ohaVar, ArrayList arrayList, boolean z, boolean z2, TLRPC.Message message, ArrayList arrayList2, ArrayList arrayList3, int i) {
        this.e = ohaVar;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = message;
        this.n = arrayList2;
        this.r = arrayList3;
        this.d = i;
    }
}
