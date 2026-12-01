package defpackage;
public final class mxa implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public mxa(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mxa.run():void");
    }

    public mxa(Object obj, Object obj2, Runnable runnable, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = runnable;
    }
}
