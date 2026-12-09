package defpackage;
public final class inc implements Runnable {
    public final byte a;
    public final Object b;

    public inc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.inc.run():void");
    }
}
