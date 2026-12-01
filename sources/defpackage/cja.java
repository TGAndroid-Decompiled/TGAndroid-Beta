package defpackage;
public final class cja implements Runnable {
    public final byte a;
    public final fja b;
    public final int c;
    public final String d;

    public cja(fja fjaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = fjaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cja.run():void");
    }

    public cja(fja fjaVar, String str, int i, byte b) {
        this.a = b;
        this.b = fjaVar;
        this.d = str;
        this.c = i;
    }
}
