package defpackage;
public final class v9 {
    public final byte a;
    public final String b;
    public final t9 c;
    public final zr2 d;

    public v9(zr2 zr2Var, String str, t9 t9Var, byte b) {
        this.a = b;
        this.d = zr2Var;
        this.b = str;
        this.c = t9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        zr2 zr2Var = this.d;
        t9 t9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) zr2Var.b.get(str);
                if (num != null) {
                    zr2Var.d.add(str);
                    try {
                        zr2Var.b(num.intValue(), t9Var, obj);
                        return;
                    } catch (Exception e) {
                        zr2Var.d.remove(str);
                        throw e;
                    }
                }
                el4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", t9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            default:
                Integer num2 = (Integer) zr2Var.b.get(str);
                if (num2 != null) {
                    zr2Var.d.add(str);
                    try {
                        zr2Var.b(num2.intValue(), t9Var, obj);
                        return;
                    } catch (Exception e2) {
                        zr2Var.d.remove(str);
                        throw e2;
                    }
                }
                el4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", t9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
        }
    }
}
