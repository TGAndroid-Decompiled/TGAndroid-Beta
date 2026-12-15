package defpackage;
public abstract class ttf {
    public static ref a;

    public static synchronized btf a(esf esfVar) {
        btf btfVar;
        synchronized (ttf.class) {
            ref refVar = a;
            if (refVar == null) {
                refVar = new ref((byte) 3);
                a = refVar;
            }
            btfVar = (btf) refVar.c(esfVar);
        }
        return btfVar;
    }
}
