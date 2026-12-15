package defpackage;
public final class be implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public be(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be.run():void");
    }

    public be(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
