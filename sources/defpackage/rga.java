package defpackage;
public final class rga implements Runnable {
    public final byte a;
    public final uga b;
    public final int c;
    public final String d;

    public rga(uga ugaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = ugaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rga.run():void");
    }

    public rga(uga ugaVar, String str, int i, byte b) {
        this.a = b;
        this.b = ugaVar;
        this.d = str;
        this.c = i;
    }
}
