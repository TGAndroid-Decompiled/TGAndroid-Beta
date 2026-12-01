package defpackage;
public final class u9 {
    public final byte a;
    public final String b;
    public final s9 c;
    public final mr2 d;

    public u9(mr2 mr2Var, String str, s9 s9Var, byte b) {
        this.a = b;
        this.d = mr2Var;
        this.b = str;
        this.c = s9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        mr2 mr2Var = this.d;
        s9 s9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) mr2Var.b.get(str);
                if (num != null) {
                    mr2Var.d.add(str);
                    try {
                        mr2Var.b(num.intValue(), s9Var, obj);
                        return;
                    } catch (Exception e) {
                        mr2Var.d.remove(str);
                        throw e;
                    }
                }
                kk4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", s9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            default:
                Integer num2 = (Integer) mr2Var.b.get(str);
                if (num2 != null) {
                    mr2Var.d.add(str);
                    try {
                        mr2Var.b(num2.intValue(), s9Var, obj);
                        return;
                    } catch (Exception e2) {
                        mr2Var.d.remove(str);
                        throw e2;
                    }
                }
                kk4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", s9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
        }
    }
}
