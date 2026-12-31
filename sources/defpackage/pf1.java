package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class pf1 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Serializable f;
    public final TLObject h;
    public final Object n;
    public final Object r;

    public pf1(qf1 qf1Var, String str, TLObject tLObject, int i, boolean z, jxb jxbVar, sad sadVar, boolean z2) {
        this.e = qf1Var;
        this.f = str;
        this.h = tLObject;
        this.d = i;
        this.b = z;
        this.n = jxbVar;
        this.r = sadVar;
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
                qf1 qf1Var = (qf1) obj3;
                jxb jxbVar = (jxb) obj2;
                sad sadVar = (sad) obj;
                yf1 yf1Var = (yf1) qf1Var.b;
                ArrayList arrayList = yf1Var.x;
                ArrayList arrayList2 = yf1Var.w;
                arrayList.remove((String) serializable);
                boolean d = loa.d(flb.boolTrue, tLObject);
                int i2 = this.d;
                boolean z = this.b;
                sad sadVar2 = null;
                if (d) {
                    yf1Var.u0(i2, z, false);
                } else {
                    boolean z2 = this.c;
                    if (jxbVar != null && "USERNAMES_ACTIVE_TOO_MUCH".equals(jxbVar.text)) {
                        sadVar.active = z;
                        yf1Var.u0(i2, z, false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yf1Var.getResourceProvider(), yf1Var.getParentActivity());
                        String M0 = rf6.M0(2131743085, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = rf6.M0(2131743086, null);
                        alertDialog$Builder.j(rf6.M0(2131747363, null), new li(qf1Var, sadVar, z2, (byte) 4));
                        alertDialog$Builder.o();
                    } else {
                        yf1Var.v0(sadVar, z2, true);
                    }
                }
                i = ((e) yf1Var).currentAccount;
                s8d b2 = gg7.w1(i).b2(Long.valueOf(yf1Var.m0()));
                yf1Var.getMessagesController().N5(sadVar.username, b2, sadVar.active);
                if (yf1Var.y != 0 && arrayList2 != null) {
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (((sad) obj4).active) {
                            return;
                        }
                    }
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj5 = arrayList2.get(i4);
                            i4++;
                            sad sadVar3 = (sad) obj5;
                            if (sadVar3.editable) {
                                sadVar2 = sadVar3;
                            }
                        }
                    }
                    if (sadVar2 != null) {
                        yf1Var.v0(sadVar2, true, false);
                        yf1Var.getMessagesController().N5(sadVar2.username, b2, sadVar2.active);
                        return;
                    }
                    return;
                }
                return;
            default:
                hba hbaVar = (hba) obj3;
                wi7 messagesStorage = hbaVar.getMessagesStorage();
                boolean z3 = this.b;
                messagesStorage.p1((ArrayList) serializable, true, false, false, 0, false, !z3 ? 1 : 0, 0L);
                pm.h3(new vp7(hbaVar, this.c, (fac) tLObject, (ArrayList) obj2, z3, (ArrayList) obj, this.d));
                return;
        }
    }

    public pf1(hba hbaVar, ArrayList arrayList, boolean z, boolean z2, fac facVar, ArrayList arrayList2, ArrayList arrayList3, int i) {
        this.e = hbaVar;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = facVar;
        this.n = arrayList2;
        this.r = arrayList3;
        this.d = i;
    }
}
