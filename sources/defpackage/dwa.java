package defpackage;
public final class dwa implements Runnable {
    public final byte a;
    public final gwa b;
    public final int c;
    public final String d;

    public dwa(gwa gwaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = gwaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dwa.run():void");
    }

    public dwa(gwa gwaVar, String str, int i, byte b) {
        this.a = b;
        this.b = gwaVar;
        this.d = str;
        this.c = i;
    }
}
