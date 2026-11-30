package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class qw1 implements ngc {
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

    public qw1(ty1 ty1Var, Object obj, uq6 uq6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = ty1Var;
        this.b = obj;
        this.i = uq6Var;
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
                vv1 vv1Var = new vv1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (w67) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.g2(vv1Var)) {
                    vv1Var.run();
                    return;
                }
                return;
            default:
                ty1 ty1Var = (ty1) obj3;
                vv1 vv1Var2 = new vv1(ty1Var, this.b, (uq6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!ty1Var.a.g2(vv1Var2)) {
                    vv1Var2.run();
                    return;
                }
                return;
        }
    }

    public qw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, w67 w67Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = w67Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
