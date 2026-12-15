package defpackage;

import org.telegram.messenger.a;
public abstract class c3f {
    public static void a(String str, s56 s56Var, r56 r56Var) {
        b(str, s56Var, r56Var, false);
    }

    public static void b(String str, s56 s56Var, r56 r56Var, boolean z) {
        if (z) {
            try {
                an7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, s56Var, r56Var, true);
                    return;
                }
                r56Var.k(e);
                cg4.g(e, false);
                return;
            } catch (Exception e2) {
                r56Var.k(e2);
                cg4.g(e2, true);
                return;
            } catch (Throwable th) {
                r56Var.k(null);
                cg4.g(th, false);
                return;
            }
        }
        d3f.a().c(str).addOnSuccessListener(new a65(s56Var, (byte) 20)).addOnFailureListener(new a65(r56Var, (byte) 21));
    }
}
