package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
public final class m75 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public m75(ul5 ul5Var, ef efVar, TLObject tLObject, TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = ul5Var;
        this.e = efVar;
        this.d = tLObject;
        this.f = tLMethod_phone_exportGroupCallInvite;
        this.b = tL_error;
    }

    private final void a() {
        long j;
        qs7 qs7Var = (qs7) this.c;
        jv6 jv6Var = (jv6) this.b;
        qs7Var.getMessagesController().p4((ArrayList) this.d, true);
        qs7Var.getMessagesController().i4((ArrayList) this.e, true);
        qs7Var.getMessagesController().m4((ArrayList) this.f);
        for (int i = 0; i < jv6Var.m(); i++) {
            long j2 = jv6Var.j(i);
            ms7 ms7Var = (ms7) jv6Var.n(i);
            if (!qs7Var.getMessagesController().z2(j2) && !qs7Var.u0(8, j2) && !qs7Var.getMessagesController().G2(j2)) {
                j = j2;
            } else {
                cq7 messagesController = qs7Var.getMessagesController();
                j = j2;
                qs7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.b(new gj2(messagesStorage, j, new en7(messagesController, j), (byte) 5));
            }
            int i2 = ms7Var.a;
            qs7Var.getMessagesController().w3(j, i2, i2, ms7Var.b, false, 0L, ms7Var.c, true, 0);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m75.run():void");
    }

    public m75(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.c = obj;
        this.b = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public m75(p5b p5bVar, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = p5bVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = tL_error;
        this.f = tLMethod;
    }

    public m75(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }
}
