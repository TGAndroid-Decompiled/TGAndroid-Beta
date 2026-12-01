package defpackage;
public final class lm3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public lm3(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lm3.run():void");
    }

    public lm3(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
