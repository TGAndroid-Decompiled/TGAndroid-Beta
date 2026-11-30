package defpackage;
public final class u9 {
    public final byte a;
    public final String b;
    public final s9 c;
    public final sq2 d;

    public u9(sq2 sq2Var, String str, s9 s9Var, byte b) {
        this.a = b;
        this.d = sq2Var;
        this.b = str;
        this.c = s9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        sq2 sq2Var = this.d;
        s9 s9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) sq2Var.b.get(str);
                if (num != null) {
                    sq2Var.d.add(str);
                    try {
                        sq2Var.b(num.intValue(), s9Var, obj);
                        return;
                    } catch (Exception e) {
                        sq2Var.d.remove(str);
                        throw e;
                    }
                }
                uj4.n("Attempting to launch an unregistered ActivityResultLauncher with contract ", s9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            default:
                Integer num2 = (Integer) sq2Var.b.get(str);
                if (num2 != null) {
                    sq2Var.d.add(str);
                    try {
                        sq2Var.b(num2.intValue(), s9Var, obj);
                        return;
                    } catch (Exception e2) {
                        sq2Var.d.remove(str);
                        throw e2;
                    }
                }
                uj4.n("Attempting to launch an unregistered ActivityResultLauncher with contract ", s9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
        }
    }
}
