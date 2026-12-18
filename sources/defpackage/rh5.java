package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import java.io.File;
public final class rh5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public rh5(int i, int[] iArr, xb6 xb6Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = xb6Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh5.a():void");
    }

    private final void b() {
        ks8 ks8Var = (ks8) this.c;
        Uri uri = (Uri) this.d;
        int i = this.b;
        ks8Var.getClass();
        try {
            File file = new File(uri.getPath());
            int i2 = ztc.w0;
            Point point = cm.q;
            gn gnVar = new gn(file, true, 0L, 0, null, null, null, 0L, i2, false, point.x, point.y, null, 0, true);
            Bitmap q = gnVar.q(0L, false);
            gnVar.u();
            cm.f3(new rh5(ks8Var, i, q, (byte) 28));
        } catch (Throwable th) {
            pj4.g(th, true);
            cm.f3(new pr8(ks8Var, (byte) 4));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh5.run():void");
    }

    public rh5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public rh5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
