package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class dg1 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Serializable f;
    public final TLObject h;
    public final Object n;
    public final Object r;

    public dg1(eg1 eg1Var, String str, TLObject tLObject, int i, boolean z, TLRPC.TL_error tL_error, g1d g1dVar, boolean z2) {
        this.e = eg1Var;
        this.f = str;
        this.h = tLObject;
        this.d = i;
        this.b = z;
        this.n = tL_error;
        this.r = g1dVar;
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
                eg1 eg1Var = (eg1) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                g1d g1dVar = (g1d) obj;
                mg1 mg1Var = eg1Var.a;
                ArrayList arrayList = mg1Var.x;
                ArrayList arrayList2 = mg1Var.w;
                arrayList.remove((String) serializable);
                boolean d = emb.d(hqb.boolTrue, tLObject);
                int i2 = this.d;
                boolean z = this.b;
                g1d g1dVar2 = null;
                if (d) {
                    mg1Var.v0(i2, z, false);
                } else {
                    boolean z2 = this.c;
                    if (tL_error != null && "USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error.text)) {
                        g1dVar.active = z;
                        mg1Var.v0(i2, z, false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mg1Var.getResourceProvider(), mg1Var.getParentActivity());
                        String M0 = ki6.M0(2131743121, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = ki6.M0(2131743122, null);
                        alertDialog$Builder.j(ki6.M0(2131747396, null), new ii(eg1Var, g1dVar, z2, (byte) 4));
                        alertDialog$Builder.o();
                    } else {
                        mg1Var.w0(g1dVar, z2, true);
                    }
                }
                i = ((e) mg1Var).currentAccount;
                qzc b2 = gj7.w1(i).b2(Long.valueOf(mg1Var.n0()));
                mg1Var.getMessagesController().P5(g1dVar.username, b2, g1dVar.active);
                if (mg1Var.y != 0 && arrayList2 != null) {
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (((g1d) obj4).active) {
                            return;
                        }
                    }
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj5 = arrayList2.get(i4);
                            i4++;
                            g1d g1dVar3 = (g1d) obj5;
                            if (g1dVar3.editable) {
                                g1dVar2 = g1dVar3;
                            }
                        }
                    }
                    if (g1dVar2 != null) {
                        mg1Var.w0(g1dVar2, true, false);
                        mg1Var.getMessagesController().P5(g1dVar2.username, b2, g1dVar2.active);
                        return;
                    }
                    return;
                }
                return;
            default:
                vfa vfaVar = (vfa) obj3;
                xl7 messagesStorage = vfaVar.getMessagesStorage();
                boolean z3 = this.b;
                messagesStorage.o1((ArrayList) serializable, true, false, false, 0, false, !z3 ? 1 : 0, 0L);
                nm.h3(new us7(vfaVar, this.c, (TLRPC.Message) tLObject, (ArrayList) obj2, z3, (ArrayList) obj, this.d));
                return;
        }
    }

    public dg1(vfa vfaVar, ArrayList arrayList, boolean z, boolean z2, TLRPC.Message message, ArrayList arrayList2, ArrayList arrayList3, int i) {
        this.e = vfaVar;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = message;
        this.n = arrayList2;
        this.r = arrayList3;
        this.d = i;
    }
}
