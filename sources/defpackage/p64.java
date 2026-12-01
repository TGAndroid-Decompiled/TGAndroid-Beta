package defpackage;
public final class p64 {
    public final m64[] a;
    public final long[] b;
    public final String c;
    public final String d;

    public p64(String str, String str2, long[] jArr, m64[] m64VarArr) {
        this.c = str;
        this.d = str2;
        this.b = jArr;
        this.a = m64VarArr;
    }

    public final String a() {
        return this.c + "/" + this.d;
    }
}
