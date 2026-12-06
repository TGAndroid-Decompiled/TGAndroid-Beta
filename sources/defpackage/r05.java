package defpackage;

import android.util.SparseArray;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class r05 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public r05(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        qh7 qh7Var = (qh7) this.b;
        TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        qm6 qm6Var = (qm6) this.e;
        qm6 qm6Var2 = (qm6) this.f;
        qh7Var.getMessagesStorage().o1(updates_difference.users, updates_difference.chats, true, false);
        if (!arrayList.isEmpty()) {
            SparseArray sparseArray = new SparseArray();
            for (int i = 0; i < arrayList.size(); i++) {
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList.get(i);
                long[] d2 = qh7Var.getMessagesStorage().d2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (d2 != null) {
                    sparseArray.put(tL_updateMessageID.id, d2);
                }
            }
            if (sparseArray.size() != 0) {
                ul.e3(new he7(qh7Var, sparseArray, (byte) 0));
            }
        }
        Utilities.d.b(new ie7(qh7Var, updates_difference, qm6Var, qm6Var2, (byte) 0));
    }

    private final void b() {
        long j;
        gk7 gk7Var = (gk7) this.b;
        qm6 qm6Var = (qm6) this.f;
        gk7Var.getMessagesController().k4((ArrayList) this.c, true);
        gk7Var.getMessagesController().d4((ArrayList) this.d, true);
        gk7Var.getMessagesController().h4((ArrayList) this.e);
        for (int i = 0; i < qm6Var.m(); i++) {
            long j2 = qm6Var.j(i);
            ck7 ck7Var = (ck7) qm6Var.n(i);
            if (!gk7Var.getMessagesController().v2(j2) && !gk7Var.u0(8, j2) && !gk7Var.getMessagesController().C2(j2)) {
                j = j2;
            } else {
                qh7 messagesController = gk7Var.getMessagesController();
                j = j2;
                gk7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.b(new pg2(messagesStorage, j, new ue7(messagesController, j), (byte) 5));
            }
            int i2 = ck7Var.a;
            gk7Var.getMessagesController().r3(j, i2, i2, ck7Var.b, false, 0L, ck7Var.c, true, 0);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r05.run():void");
    }

    public r05(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    public r05(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public r05(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }
}
