package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class kta implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public kta(geb gebVar, Runnable runnable, f31 f31Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 16;
        this.c = runnable;
        this.b = f31Var;
        this.d = twoStepVerificationActivity;
    }

    private final void a() {
        hob hobVar = (hob) this.c;
        cmc cmcVar = (cmc) this.d;
        String str = ((tad) this.b).q;
        iob iobVar = hobVar.a;
        String str2 = iobVar.V;
        bae baeVar = iobVar.e;
        if (str.equals(str2)) {
            hobVar.a();
            baeVar.b.h.getProgressDrawable().e = false;
            iobVar.R = 0;
            baeVar.b(true);
            iobVar.I.addAll(cmcVar.sets);
            iobVar.f();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kta.run():void");
    }

    public kta(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = str;
    }

    public kta(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
