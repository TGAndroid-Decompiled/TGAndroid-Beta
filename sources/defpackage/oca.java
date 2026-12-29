package defpackage;

import j$.util.Objects;
public final class oca implements Runnable {
    public final byte a;
    public final Object b;

    public oca(m8g m8gVar) {
        this.a = (byte) 28;
        Objects.requireNonNull(m8gVar);
        this.b = m8gVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oca.run():void");
    }

    public oca(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public oca(j9g j9gVar, ne neVar) {
        this.a = (byte) 29;
        this.b = neVar;
    }
}
