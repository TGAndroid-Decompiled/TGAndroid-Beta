package defpackage;
public final class f4d implements Runnable {
    public final byte a;
    public final j4d b;

    public f4d(j4d j4dVar, byte b) {
        this.a = b;
        this.b = j4dVar;
    }

    private final void a() {
        j4d j4dVar = this.b;
        j4dVar.g();
        synchronized (j4dVar.a) {
            if (j4dVar.u) {
                return;
            }
            gl.e3(new f4d(j4dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f4d.run():void");
    }
}
