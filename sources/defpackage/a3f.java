package defpackage;

import org.telegram.messenger.a;
public abstract class a3f {
    public static void a(String str, r56 r56Var, q56 q56Var) {
        b(str, r56Var, q56Var, false);
    }

    public static void b(String str, r56 r56Var, q56 q56Var, boolean z) {
        if (z) {
            try {
                zm7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, r56Var, q56Var, true);
                    return;
                }
                q56Var.k(e);
                bg4.g(e, false);
                return;
            } catch (Exception e2) {
                q56Var.k(e2);
                bg4.g(e2, true);
                return;
            } catch (Throwable th) {
                q56Var.k(null);
                bg4.g(th, false);
                return;
            }
        }
        b3f.a().c(str).addOnSuccessListener(new z55(r56Var, (byte) 20)).addOnFailureListener(new z55(q56Var, (byte) 21));
    }
}
