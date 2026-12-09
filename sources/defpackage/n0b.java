package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;
public final class n0b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public n0b(h3b h3bVar, Runnable runnable, u11 u11Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 2;
        this.b = runnable;
        this.c = u11Var;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n0b.run():void");
    }

    public n0b(h3b h3bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str) {
        this.a = (byte) 5;
        this.b = h3bVar;
        this.d = tL_starGiftUnique;
        this.c = str;
    }

    public n0b(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
