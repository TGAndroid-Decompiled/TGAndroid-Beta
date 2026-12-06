package defpackage;
public final class kla implements Runnable {
    public final byte a;
    public final nla b;
    public final int c;
    public final String d;

    public kla(nla nlaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = nlaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kla.run():void");
    }

    public kla(nla nlaVar, String str, int i, byte b) {
        this.a = b;
        this.b = nlaVar;
        this.d = str;
        this.c = i;
    }
}
