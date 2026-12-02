package defpackage;
public final class rec implements Runnable {
    public final byte a;
    public final vec b;

    public rec(vec vecVar, byte b) {
        this.a = b;
        this.b = vecVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rec.run():void");
    }
}
