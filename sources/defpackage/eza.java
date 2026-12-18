package defpackage;

import java.util.ArrayList;
import org.telegram.ui.TwoStepVerificationActivity;
public final class eza implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public eza(pcb pcbVar, Runnable runnable, k21 k21Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 8;
        this.c = runnable;
        this.b = k21Var;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eza.run():void");
    }

    public eza(iza izaVar, String str, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = izaVar;
        this.d = str;
        this.b = arrayList;
    }

    public eza(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
