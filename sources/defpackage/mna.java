package defpackage;
public final class mna implements Runnable {
    public final byte a;
    public final qna b;
    public final int c;
    public final String d;

    public mna(qna qnaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = qnaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mna.run():void");
    }

    public mna(qna qnaVar, String str, int i, byte b) {
        this.a = b;
        this.b = qnaVar;
        this.d = str;
        this.c = i;
    }
}
