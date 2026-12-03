package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class qx1 implements qic {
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

    public qx1(tz1 tz1Var, Object obj, ms6 ms6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = tz1Var;
        this.b = obj;
        this.i = ms6Var;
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
                int i = ChatActivityEnterView.Y7;
                vw1 vw1Var = new vw1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (q87) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.f2(vw1Var)) {
                    vw1Var.run();
                    return;
                }
                return;
            default:
                tz1 tz1Var = (tz1) obj3;
                vw1 vw1Var2 = new vw1(tz1Var, this.b, (ms6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!tz1Var.a.f2(vw1Var2)) {
                    vw1Var2.run();
                    return;
                }
                return;
        }
    }

    public qx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, q87 q87Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = q87Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
