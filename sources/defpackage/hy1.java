package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class hy1 implements qhe {
    public final byte a = 1;
    public final Object b;
    public final boolean c;
    public final int d;
    public final int e;
    public final boolean f;
    public final String g;
    public final Object h;
    public final Object i;
    public final Object j;

    public hy1(n12 n12Var, Object obj, t17 t17Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = n12Var;
        this.b = obj;
        this.i = t17Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.g = str;
        this.j = obj2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                float f = ChatActivityEnterView.s9;
                sy1 sy1Var = new sy1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (rh7) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.m2(sy1Var)) {
                    sy1Var.run();
                    return;
                }
                return;
            default:
                n12 n12Var = (n12) obj3;
                sy1 sy1Var2 = new sy1(n12Var, this.b, (t17) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!n12Var.a.m2(sy1Var2)) {
                    sy1Var2.run();
                    return;
                }
                return;
        }
    }

    public hy1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, rh7 rh7Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = rh7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
