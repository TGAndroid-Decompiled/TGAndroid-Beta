package defpackage;
public final class tja implements Runnable {
    public final byte a;
    public final wja b;
    public final int c;
    public final String d;

    public tja(wja wjaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = wjaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tja.run():void");
    }

    public tja(wja wjaVar, String str, int i, byte b) {
        this.a = b;
        this.b = wjaVar;
        this.d = str;
        this.c = i;
    }
}
