package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class cx1 implements phc {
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

    public cx1(fz1 fz1Var, Object obj, rr6 rr6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = fz1Var;
        this.b = obj;
        this.i = rr6Var;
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
                int i = ChatActivityEnterView.X7;
                hw1 hw1Var = new hw1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (v77) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.g2(hw1Var)) {
                    hw1Var.run();
                    return;
                }
                return;
            default:
                fz1 fz1Var = (fz1) obj3;
                hw1 hw1Var2 = new hw1(fz1Var, this.b, (rr6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!fz1Var.a.g2(hw1Var2)) {
                    hw1Var2.run();
                    return;
                }
                return;
        }
    }

    public cx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, v77 v77Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = v77Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
