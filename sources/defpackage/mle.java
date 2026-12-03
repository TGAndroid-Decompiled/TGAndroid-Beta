package defpackage;
public abstract class mle {
    public static mpa a;

    public static final void a() {
        try {
            mpa mpaVar = a;
            if (mpaVar == null) {
                mpaVar = (mpa) ((s73) ((cm4) bl4.c().b(cm4.class))).o.mo11get();
                mpaVar.getClass();
                a = mpaVar;
            }
            if (mpaVar != null) {
                if (mpaVar.i) {
                    if (mpaVar != null) {
                        mpaVar.a();
                        return;
                    } else {
                        ov5.e("sharedSessionRepository");
                        throw null;
                    }
                }
                return;
            }
            ov5.e("sharedSessionRepository");
            throw null;
        } catch (Exception unused) {
        }
    }
}
