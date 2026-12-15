package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class mza implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public mza(v4b v4bVar, Runnable runnable, u11 u11Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 5;
        this.b = runnable;
        this.c = u11Var;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mza.run():void");
    }

    public mza(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
