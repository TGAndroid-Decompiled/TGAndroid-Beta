package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class nw1 implements rfc {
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

    public nw1(qz1 qz1Var, Object obj, lq6 lq6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = qz1Var;
        this.b = obj;
        this.i = lq6Var;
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
                int i = ChatActivityEnterView.f8;
                ww1 ww1Var = new ww1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (o67) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.i2(ww1Var)) {
                    ww1Var.run();
                    return;
                }
                return;
            default:
                qz1 qz1Var = (qz1) obj3;
                ww1 ww1Var2 = new ww1(qz1Var, this.b, (lq6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!qz1Var.a.i2(ww1Var2)) {
                    ww1Var2.run();
                    return;
                }
                return;
        }
    }

    public nw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, o67 o67Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = o67Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
