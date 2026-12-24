package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class oy1 implements kyc {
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

    public oy1(u12 u12Var, Object obj, a27 a27Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = u12Var;
        this.b = obj;
        this.i = a27Var;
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
                zy1 zy1Var = new zy1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (bi7) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.m2(zy1Var)) {
                    zy1Var.run();
                    return;
                }
                return;
            default:
                u12 u12Var = (u12) obj3;
                zy1 zy1Var2 = new zy1(u12Var, this.b, (a27) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!u12Var.a.m2(zy1Var2)) {
                    zy1Var2.run();
                    return;
                }
                return;
        }
    }

    public oy1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, bi7 bi7Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = bi7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
