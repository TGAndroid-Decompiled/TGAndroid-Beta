package defpackage;
public final class v9 {
    public final byte a;
    public final String b;
    public final t9 c;
    public final pr2 d;

    public v9(pr2 pr2Var, String str, t9 t9Var, byte b) {
        this.a = b;
        this.d = pr2Var;
        this.b = str;
        this.c = t9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        pr2 pr2Var = this.d;
        t9 t9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) pr2Var.b.get(str);
                if (num != null) {
                    pr2Var.d.add(str);
                    try {
                        pr2Var.b(num.intValue(), t9Var, obj);
                        return;
                    } catch (Exception e) {
                        pr2Var.d.remove(str);
                        throw e;
                    }
                }
                qj4.m("Attempting to launch an unregistered ActivityResultLauncher with contract ", t9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            default:
                Integer num2 = (Integer) pr2Var.b.get(str);
                if (num2 != null) {
                    pr2Var.d.add(str);
                    try {
                        pr2Var.b(num2.intValue(), t9Var, obj);
                        return;
                    } catch (Exception e2) {
                        pr2Var.d.remove(str);
                        throw e2;
                    }
                }
                qj4.m("Attempting to launch an unregistered ActivityResultLauncher with contract ", t9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
        }
    }
}
