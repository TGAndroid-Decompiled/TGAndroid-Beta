package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class my1 implements cxc {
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

    public my1(s12 s12Var, Object obj, l17 l17Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = s12Var;
        this.b = obj;
        this.i = l17Var;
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
                xy1 xy1Var = new xy1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (mh7) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.m2(xy1Var)) {
                    xy1Var.run();
                    return;
                }
                return;
            default:
                s12 s12Var = (s12) obj3;
                xy1 xy1Var2 = new xy1(s12Var, this.b, (l17) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!s12Var.a.m2(xy1Var2)) {
                    xy1Var2.run();
                    return;
                }
                return;
        }
    }

    public my1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, mh7 mh7Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = mh7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
