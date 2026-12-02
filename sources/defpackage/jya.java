package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class jya implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public jya(q0b q0bVar, Runnable runnable, j11 j11Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 0;
        this.b = runnable;
        this.c = j11Var;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jya.run():void");
    }

    public jya(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public jya(Object obj, Object obj2, Runnable runnable, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = runnable;
    }
}
