package defpackage;

import android.view.View;
public final class jb3 implements z96, k99 {
    public final byte a;
    public final Object b;

    public jb3(uk ukVar, int i, ni8 ni8Var, ni8 ni8Var2) {
        this.b = ukVar;
        this.a = i;
    }

    @Override
    public final boolean d(int i, View view) {
        w69 w69Var;
        x69 x69Var = (x69) this.b;
        if (this.a == 5 || (w69Var = x69Var.h0) == null || !(view instanceof v69)) {
            return false;
        }
        w69Var.a(x69Var, ((v69) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        vk vkVar = (vk) obj;
        vkVar.getClass();
        vkVar.w((uk) this.b, this.a);
    }

    public jb3(x69 x69Var, int i) {
        this.b = x69Var;
        this.a = i;
    }
}
