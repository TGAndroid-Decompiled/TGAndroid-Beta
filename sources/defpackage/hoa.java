package defpackage;
public final class hoa implements Runnable {
    public final byte a;
    public final koa b;
    public final int c;
    public final String d;

    public hoa(koa koaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = koaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hoa.run():void");
    }

    public hoa(koa koaVar, String str, int i, byte b) {
        this.a = b;
        this.b = koaVar;
        this.d = str;
        this.c = i;
    }
}
