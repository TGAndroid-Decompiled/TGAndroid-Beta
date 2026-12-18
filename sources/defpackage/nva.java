package defpackage;
public final class nva implements Runnable {
    public final byte a;
    public final qva b;
    public final int c;
    public final String d;

    public nva(qva qvaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = qvaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nva.run():void");
    }

    public nva(qva qvaVar, String str, int i, byte b) {
        this.a = b;
        this.b = qvaVar;
        this.d = str;
        this.c = i;
    }
}
