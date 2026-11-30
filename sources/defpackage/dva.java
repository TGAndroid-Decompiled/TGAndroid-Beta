package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class dva implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public dva(kxa kxaVar, Runnable runnable, m01 m01Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 0;
        this.b = runnable;
        this.c = m01Var;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dva.run():void");
    }

    public dva(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public dva(Object obj, Object obj2, Runnable runnable, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = runnable;
    }
}
