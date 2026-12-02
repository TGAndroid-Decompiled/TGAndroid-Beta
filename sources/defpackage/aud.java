package defpackage;
public final class aud extends qid {
    public static final aud n = new aud(null, new Object[0], 0);
    public final transient Object e;
    public final transient Object[] f;
    public final transient int h;

    public aud(Object obj, Object[] objArr, int i) {
        super((byte) 3);
        this.e = obj;
        this.f = objArr;
        this.h = i;
    }

    public static defpackage.aud c(int r19, java.lang.Object[] r20, defpackage.wp r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aud.c(int, java.lang.Object[], wp):aud");
    }

    @Override
    public final java.lang.Object get(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aud.get(java.lang.Object):java.lang.Object");
    }

    @Override
    public final int size() {
        return this.h;
    }
}
