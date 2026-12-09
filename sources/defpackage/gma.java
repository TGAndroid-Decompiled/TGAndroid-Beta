package defpackage;
public final class gma implements Runnable {
    public final byte a;
    public final kma b;
    public final int c;
    public final String d;

    public gma(kma kmaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = kmaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gma.run():void");
    }

    public gma(kma kmaVar, String str, int i, byte b) {
        this.a = b;
        this.b = kmaVar;
        this.d = str;
        this.c = i;
    }
}
