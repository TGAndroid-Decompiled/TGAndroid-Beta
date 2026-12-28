package defpackage;
public final class lma implements Runnable {
    public final byte a;
    public final oma b;
    public final int c;
    public final String d;

    public lma(oma omaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = omaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lma.run():void");
    }

    public lma(oma omaVar, String str, int i, byte b) {
        this.a = b;
        this.b = omaVar;
        this.d = str;
        this.c = i;
    }
}
