package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
public final class n25 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public n25(jg5 jg5Var, de deVar, TLObject tLObject, TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = jg5Var;
        this.e = deVar;
        this.d = tLObject;
        this.f = tLMethod_phone_exportGroupCallInvite;
        this.b = tL_error;
    }

    private final void a() {
        long j;
        en7 en7Var = (en7) this.c;
        kp6 kp6Var = (kp6) this.b;
        en7Var.getMessagesController().m4((ArrayList) this.d, true);
        en7Var.getMessagesController().f4((ArrayList) this.e, true);
        en7Var.getMessagesController().j4((ArrayList) this.f);
        for (int i = 0; i < kp6Var.m(); i++) {
            long j2 = kp6Var.j(i);
            an7 an7Var = (an7) kp6Var.n(i);
            if (!en7Var.getMessagesController().w2(j2) && !en7Var.u0(8, j2) && !en7Var.getMessagesController().D2(j2)) {
                j = j2;
            } else {
                pk7 messagesController = en7Var.getMessagesController();
                j = j2;
                en7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.b(new bh2(messagesStorage, j, new sh7(messagesController, j), (byte) 5));
            }
            int i2 = an7Var.a;
            en7Var.getMessagesController().t3(j, i2, i2, an7Var.b, false, 0L, an7Var.c, true, 0);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n25.run():void");
    }

    public n25(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.c = obj;
        this.b = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public n25(uya uyaVar, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = uyaVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = tL_error;
        this.f = tLMethod;
    }

    public n25(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }
}
