package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class qxa implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public qxa(xza xzaVar, Runnable runnable, x01 x01Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 0;
        this.b = runnable;
        this.c = x01Var;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qxa.run():void");
    }

    public qxa(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public qxa(Object obj, Object obj2, Runnable runnable, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = runnable;
    }
}
