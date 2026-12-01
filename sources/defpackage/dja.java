package defpackage;
public final class dja implements Runnable {
    public final byte a;
    public final gja b;
    public final int c;
    public final String d;

    public dja(gja gjaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = gjaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dja.run():void");
    }

    public dja(gja gjaVar, String str, int i, byte b) {
        this.a = b;
        this.b = gjaVar;
        this.d = str;
        this.c = i;
    }
}
