package defpackage;
public final class nr3 implements Runnable {
    public final byte a;
    public final lea b;
    public final int c;
    public final String d;
    public final String e;

    public nr3(lea leaVar, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = leaVar;
        this.c = i;
        this.d = str;
        this.e = str2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr3.run():void");
    }

    public nr3(lea leaVar, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = leaVar;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
