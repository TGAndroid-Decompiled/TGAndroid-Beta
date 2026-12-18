package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class nx1 implements yvc {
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

    public nx1(w02 w02Var, Object obj, p07 p07Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = w02Var;
        this.b = obj;
        this.i = p07Var;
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
                float f = ChatActivityEnterView.j9;
                yx1 yx1Var = new yx1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (qg7) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.i2(yx1Var)) {
                    yx1Var.run();
                    return;
                }
                return;
            default:
                w02 w02Var = (w02) obj3;
                yx1 yx1Var2 = new yx1(w02Var, this.b, (p07) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!w02Var.a.i2(yx1Var2)) {
                    yx1Var2.run();
                    return;
                }
                return;
        }
    }

    public nx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, qg7 qg7Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = qg7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
