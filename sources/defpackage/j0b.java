package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;
public final class j0b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public j0b(d3b d3bVar, Runnable runnable, u11 u11Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 3;
        this.b = runnable;
        this.c = u11Var;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j0b.run():void");
    }

    public j0b(d3b d3bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str) {
        this.a = (byte) 6;
        this.b = d3bVar;
        this.d = tL_starGiftUnique;
        this.c = str;
    }

    public j0b(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
