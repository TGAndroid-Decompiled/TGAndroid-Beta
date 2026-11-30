package defpackage;

import android.location.Location;
import java.io.Serializable;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
public final class of6 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Serializable d;
    public final Object e;
    public final Object f;

    public of6(uh7 uh7Var, String str, int i, Object[] objArr, CountDownLatch countDownLatch) {
        this.a = (byte) 2;
        this.c = uh7Var;
        this.d = str;
        this.b = i;
        this.e = objArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of6.run():void");
    }

    public of6(rf0 rf0Var, Serializable serializable, Object obj, int i, Serializable serializable2, byte b) {
        this.a = b;
        this.c = rf0Var;
        this.d = serializable;
        this.e = obj;
        this.b = i;
        this.f = serializable2;
    }

    public of6(Locale locale, Location location, int i, Locale locale2, ef6 ef6Var) {
        this.a = (byte) 0;
        this.c = locale;
        this.e = location;
        this.b = i;
        this.d = locale2;
        this.f = ef6Var;
    }
}
