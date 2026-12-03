package defpackage;
public final class v9 {
    public final byte a;
    public final String b;
    public final t9 c;
    public final as2 d;

    public v9(as2 as2Var, String str, t9 t9Var, byte b) {
        this.a = b;
        this.d = as2Var;
        this.b = str;
        this.c = t9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        as2 as2Var = this.d;
        t9 t9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) as2Var.b.get(str);
                if (num != null) {
                    as2Var.d.add(str);
                    try {
                        as2Var.b(num.intValue(), t9Var, obj);
                        return;
                    } catch (Exception e) {
                        as2Var.d.remove(str);
                        throw e;
                    }
                }
                el4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", t9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            default:
                Integer num2 = (Integer) as2Var.b.get(str);
                if (num2 != null) {
                    as2Var.d.add(str);
                    try {
                        as2Var.b(num2.intValue(), t9Var, obj);
                        return;
                    } catch (Exception e2) {
                        as2Var.d.remove(str);
                        throw e2;
                    }
                }
                el4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", t9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
        }
    }
}
