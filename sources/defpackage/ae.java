package defpackage;
public final class ae implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public ae(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae.run():void");
    }

    public ae(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
