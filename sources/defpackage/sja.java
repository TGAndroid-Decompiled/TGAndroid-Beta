package defpackage;
public final class sja implements Runnable {
    public final byte a;
    public final vja b;
    public final int c;
    public final String d;

    public sja(vja vjaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = vjaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sja.run():void");
    }

    public sja(vja vjaVar, String str, int i, byte b) {
        this.a = b;
        this.b = vjaVar;
        this.d = str;
        this.c = i;
    }
}
