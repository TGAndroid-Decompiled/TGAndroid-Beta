package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
public final class p75 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public p75(yl5 yl5Var, ef efVar, TLObject tLObject, TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = yl5Var;
        this.e = efVar;
        this.d = tLObject;
        this.f = tLMethod_phone_exportGroupCallInvite;
        this.b = tL_error;
    }

    private final void a() {
        long j;
        et7 et7Var = (et7) this.c;
        mv6 mv6Var = (mv6) this.b;
        et7Var.getMessagesController().o4((ArrayList) this.d, true);
        et7Var.getMessagesController().h4((ArrayList) this.e, true);
        et7Var.getMessagesController().l4((ArrayList) this.f);
        for (int i = 0; i < mv6Var.m(); i++) {
            long j2 = mv6Var.j(i);
            at7 at7Var = (at7) mv6Var.n(i);
            if (!et7Var.getMessagesController().y2(j2) && !et7Var.u0(8, j2) && !et7Var.getMessagesController().F2(j2)) {
                j = j2;
            } else {
                pq7 messagesController = et7Var.getMessagesController();
                j = j2;
                et7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.b(new ij2(messagesStorage, j, new tn7(messagesController, j), (byte) 5));
            }
            int i2 = at7Var.a;
            et7Var.getMessagesController().v3(j, i2, i2, at7Var.b, false, 0L, at7Var.c, true, 0);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p75.run():void");
    }

    public p75(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.c = obj;
        this.b = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public p75(o6b o6bVar, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = o6bVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = tL_error;
        this.f = tLMethod;
    }

    public p75(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }
}
