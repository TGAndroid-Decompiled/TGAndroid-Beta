package defpackage;
public final class d3b {
    public final float a;
    public final qfe b;
    public final qfe c;

    public d3b(float f, String str, CharSequence charSequence) {
        this.b = new qfe(str, 12.0f, null);
        this.c = new qfe(charSequence, 12.0f, nm.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
