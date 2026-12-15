package defpackage;
public final class pna implements Runnable {
    public final byte a;
    public final tna b;
    public final int c;
    public final String d;

    public pna(tna tnaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = tnaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pna.run():void");
    }

    public pna(tna tnaVar, String str, int i, byte b) {
        this.a = b;
        this.b = tnaVar;
        this.d = str;
        this.c = i;
    }
}
