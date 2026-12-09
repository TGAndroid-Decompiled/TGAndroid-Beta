package defpackage;

import android.util.SparseArray;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class v15 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public v15(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        xi7 xi7Var = (xi7) this.b;
        TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        wn6 wn6Var = (wn6) this.e;
        wn6 wn6Var2 = (wn6) this.f;
        xi7Var.getMessagesStorage().o1(updates_difference.users, updates_difference.chats, true, false);
        if (!arrayList.isEmpty()) {
            SparseArray sparseArray = new SparseArray();
            for (int i = 0; i < arrayList.size(); i++) {
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList.get(i);
                long[] d2 = xi7Var.getMessagesStorage().d2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (d2 != null) {
                    sparseArray.put(tL_updateMessageID.id, d2);
                }
            }
            if (sparseArray.size() != 0) {
                bm.f3(new mf7(xi7Var, sparseArray, (byte) 0));
            }
        }
        Utilities.d.b(new nf7(xi7Var, updates_difference, wn6Var, wn6Var2, (byte) 0));
    }

    private final void b() {
        long j;
        ml7 ml7Var = (ml7) this.b;
        wn6 wn6Var = (wn6) this.f;
        ml7Var.getMessagesController().k4((ArrayList) this.c, true);
        ml7Var.getMessagesController().d4((ArrayList) this.d, true);
        ml7Var.getMessagesController().h4((ArrayList) this.e);
        for (int i = 0; i < wn6Var.m(); i++) {
            long j2 = wn6Var.j(i);
            il7 il7Var = (il7) wn6Var.n(i);
            if (!ml7Var.getMessagesController().v2(j2) && !ml7Var.u0(8, j2) && !ml7Var.getMessagesController().C2(j2)) {
                j = j2;
            } else {
                xi7 messagesController = ml7Var.getMessagesController();
                j = j2;
                ml7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.b(new tg2(messagesStorage, j, new zf7(messagesController, j), (byte) 5));
            }
            int i2 = il7Var.a;
            ml7Var.getMessagesController().r3(j, i2, i2, il7Var.b, false, 0L, il7Var.c, true, 0);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v15.run():void");
    }

    public v15(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    public v15(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public v15(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }
}
