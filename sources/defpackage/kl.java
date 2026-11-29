package defpackage;

import android.view.View;
public final class kl implements yt3 {
    public final byte a = 0;
    public final float b;
    public final Object c;
    public final Object d;

    public kl(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void a(qsa qsaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.d;
        float f3 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                Runnable runnable = (Runnable) obj2;
                View view = (View) obj;
                if (runnable != null) {
                    runnable.run();
                }
                view.setTranslationX(f3);
                view.setTag(2131296665, null);
                view.setTag(2131296666, null);
                return;
            default:
                kv4 kv4Var = (kv4) obj2;
                hv4 hv4Var = (hv4) obj;
                jv4 jv4Var = kv4Var.l1;
                if (!z) {
                    jv4Var.setTranslationY(f3);
                    jv4Var.L = false;
                    kv4Var.n1 = null;
                    kv4Var.o1 = null;
                    if (hv4Var != null) {
                        hv4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public kl(kv4 kv4Var, float f, hv4 hv4Var) {
        this.c = kv4Var;
        this.b = f;
        this.d = hv4Var;
    }
}
