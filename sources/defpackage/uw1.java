package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class uw1 implements zmc {
    public final byte a = 0;
    public final Object b;
    public final boolean c;
    public final int d;
    public final int e;
    public final boolean f;
    public final String g;
    public final Object h;
    public final Object i;
    public final Object j;

    public uw1(xz1 xz1Var, Object obj, uu6 uu6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = xz1Var;
        this.b = obj;
        this.i = uu6Var;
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
                int i = ChatActivityEnterView.U7;
                fx1 fx1Var = new fx1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (xa7) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.f2(fx1Var)) {
                    fx1Var.run();
                    return;
                }
                return;
            default:
                xz1 xz1Var = (xz1) obj3;
                fx1 fx1Var2 = new fx1(xz1Var, this.b, (uu6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!xz1Var.a.f2(fx1Var2)) {
                    fx1Var2.run();
                    return;
                }
                return;
        }
    }

    public uw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, xa7 xa7Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = xa7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
