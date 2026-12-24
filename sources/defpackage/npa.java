package defpackage;
public final class npa implements Runnable {
    public final byte a;
    public final qpa b;
    public final int c;
    public final String d;

    public npa(qpa qpaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = qpaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.npa.run():void");
    }

    public npa(qpa qpaVar, String str, int i, byte b) {
        this.a = b;
        this.b = qpaVar;
        this.d = str;
        this.c = i;
    }
}
