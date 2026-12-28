package defpackage;
public final class jwg {
    public final blg a;
    public final kwg b;

    public jwg(blg blgVar, String str, Object[] objArr) {
        this.a = blgVar;
        this.b = new kwg(blgVar.getClass(), str, objArr);
    }
}
