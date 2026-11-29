package defpackage;
public final class m64 {
    public final j64[] a;
    public final long[] b;
    public final String c;
    public final String d;

    public m64(String str, String str2, long[] jArr, j64[] j64VarArr) {
        this.c = str;
        this.d = str2;
        this.b = jArr;
        this.a = j64VarArr;
    }

    public final String a() {
        return this.c + "/" + this.d;
    }
}
