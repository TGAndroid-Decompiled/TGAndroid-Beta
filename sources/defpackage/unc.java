package defpackage;
public final class unc implements Runnable {
    public final byte a;
    public final Object b;

    public unc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.unc.run():void");
    }
}
