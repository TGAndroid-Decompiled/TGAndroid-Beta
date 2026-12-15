package defpackage;

import org.telegram.messenger.a;
public abstract class e3f {
    public static void a(String str, u56 u56Var, t56 t56Var) {
        b(str, u56Var, t56Var, false);
    }

    public static void b(String str, u56 u56Var, t56 t56Var, boolean z) {
        if (z) {
            try {
                cn7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, u56Var, t56Var, true);
                    return;
                }
                t56Var.k(e);
                cg4.g(e, false);
                return;
            } catch (Exception e2) {
                t56Var.k(e2);
                cg4.g(e2, true);
                return;
            } catch (Throwable th) {
                t56Var.k(null);
                cg4.g(th, false);
                return;
            }
        }
        f3f.a().c(str).addOnSuccessListener(new c65(u56Var, (byte) 20)).addOnFailureListener(new c65(t56Var, (byte) 21));
    }
}
