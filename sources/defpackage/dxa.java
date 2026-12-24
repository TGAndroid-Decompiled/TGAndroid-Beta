package defpackage;
public final class dxa implements Runnable {
    public final byte a;
    public final gxa b;
    public final int c;
    public final String d;

    public dxa(gxa gxaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = gxaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dxa.run():void");
    }

    public dxa(gxa gxaVar, String str, int i, byte b) {
        this.a = b;
        this.b = gxaVar;
        this.d = str;
        this.c = i;
    }
}
