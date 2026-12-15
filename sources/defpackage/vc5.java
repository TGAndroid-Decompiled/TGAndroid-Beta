package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import java.io.File;
public final class vc5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public vc5(int i, int[] iArr, rj5 rj5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = rj5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc5.a():void");
    }

    private final void b() {
        sl8 sl8Var = (sl8) this.c;
        Uri uri = (Uri) this.d;
        int i = this.b;
        sl8Var.getClass();
        try {
            File file = new File(uri.getPath());
            int i2 = dlc.t0;
            Point point = bm.q;
            fn fnVar = new fn(file, true, 0L, 0, null, null, null, 0L, i2, false, point.x, point.y, null, 0, true);
            Bitmap q = fnVar.q(0L, false);
            fnVar.u();
            bm.f3(new vc5(sl8Var, i, q, (byte) 28));
        } catch (Throwable th) {
            bg4.g(th, true);
            bm.f3(new gl8(sl8Var, (byte) 2));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc5.run():void");
    }

    public vc5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public vc5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
