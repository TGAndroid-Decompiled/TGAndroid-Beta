package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class uka implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public uka(v4b v4bVar, e21 e21Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 15;
        this.b = v4bVar;
        this.d = e21Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uka.run():void");
    }

    public uka(v4b v4bVar, Runnable runnable, e21 e21Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 17;
        this.b = runnable;
        this.c = e21Var;
        this.d = twoStepVerificationActivity;
    }

    public uka(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
