package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class sg1 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Serializable f;
    public final TLObject h;
    public final Object n;
    public final Object r;

    public sg1(tg1 tg1Var, String str, TLObject tLObject, int i, boolean z, TLRPC.TL_error tL_error, TLRPC.TL_username tL_username, boolean z2) {
        this.e = tg1Var;
        this.f = str;
        this.h = tLObject;
        this.d = i;
        this.b = z;
        this.n = tL_error;
        this.r = tL_username;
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
                tg1 tg1Var = (tg1) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) obj;
                ch1 ch1Var = tg1Var.a;
                ArrayList arrayList = ch1Var.x;
                ArrayList arrayList2 = ch1Var.w;
                arrayList.remove((String) serializable);
                boolean z = tLObject instanceof TLRPC.TL_boolTrue;
                int i2 = this.d;
                boolean z2 = this.b;
                TLRPC.TL_username tL_username2 = null;
                if (z) {
                    ch1Var.u0(i2, z2, false);
                } else {
                    boolean z3 = this.c;
                    if (tL_error != null && "USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error.text)) {
                        tL_username.active = z2;
                        ch1Var.u0(i2, z2, false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ch1Var.getResourceProvider(), ch1Var.getParentActivity());
                        String M0 = on6.M0(2131743194, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        eeVar.X = on6.M0(2131743195, null);
                        alertDialog$Builder.j(on6.M0(2131747437, null), new wh(tg1Var, tL_username, z3, (byte) 4));
                        alertDialog$Builder.o();
                    } else {
                        ch1Var.v0(tL_username, z3, true);
                    }
                }
                i = ((e) ch1Var).currentAccount;
                TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(ch1Var.m0()));
                ch1Var.getMessagesController().J5(tL_username.username, X1, tL_username.active);
                if (ch1Var.y != 0 && arrayList2 != null) {
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (((TLRPC.TL_username) obj4).active) {
                            return;
                        }
                    }
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj5 = arrayList2.get(i4);
                            i4++;
                            TLRPC.TL_username tL_username3 = (TLRPC.TL_username) obj5;
                            if (tL_username3.editable) {
                                tL_username2 = tL_username3;
                            }
                        }
                    }
                    if (tL_username2 != null) {
                        ch1Var.v0(tL_username2, true, false);
                        ch1Var.getMessagesController().J5(tL_username2.username, X1, tL_username2.active);
                        return;
                    }
                    return;
                }
                return;
            default:
                noa noaVar = (noa) obj3;
                sr7 messagesStorage = noaVar.getMessagesStorage();
                boolean z4 = this.b;
                messagesStorage.n1((ArrayList) serializable, true, false, false, 0, false, !z4 ? 1 : 0, 0L);
                cm.f3(new d5a(noaVar, this.c, (TLRPC.Message) tLObject, (ArrayList) obj2, z4, (ArrayList) obj, this.d));
                return;
        }
    }

    public sg1(noa noaVar, ArrayList arrayList, boolean z, boolean z2, TLRPC.Message message, ArrayList arrayList2, ArrayList arrayList3, int i) {
        this.e = noaVar;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = message;
        this.n = arrayList2;
        this.r = arrayList3;
        this.d = i;
    }
}
