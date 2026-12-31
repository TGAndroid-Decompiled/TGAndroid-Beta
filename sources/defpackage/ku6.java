package defpackage;

import java.util.ArrayList;
public final class ku6 implements Runnable {
    public final byte a;
    public final cw6 b;
    public final pnd c;
    public final boolean d;
    public final long e;
    public final ArrayList f;
    public final int h;
    public final int n;
    public final boolean r;
    public final int s;
    public final int w;

    public ku6(cw6 cw6Var, pnd pndVar, int i, long j, ArrayList arrayList, int i2, int i3, boolean z, int i4, int i5, byte b) {
        this.a = b;
        this.b = cw6Var;
        this.c = pndVar;
        this.d = i;
        this.e = j;
        this.f = arrayList;
        this.h = i2;
        this.n = i3;
        this.r = z;
        this.s = i4;
        this.w = i5;
    }

    @Override
    public final void run() {
        boolean z;
        switch (this.a) {
            case 0:
                pm.h3(new ku6(this.b, this.c, this.d ? 1 : 0, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                return;
            default:
                pnd pndVar = this.c;
                int i = pndVar.count;
                cw6 cw6Var = this.b;
                gg7 messagesController = cw6Var.getMessagesController();
                ArrayList<s8d> arrayList = pndVar.users;
                boolean z2 = this.d;
                messagesController.o4(arrayList, z2);
                cw6Var.getMessagesController().h4(pndVar.chats, z2);
                ws7 notificationCenter = cw6Var.getNotificationCenter();
                Long valueOf = Long.valueOf(this.e);
                Integer valueOf2 = Integer.valueOf(i);
                Integer valueOf3 = Integer.valueOf(this.h);
                Integer valueOf4 = Integer.valueOf(this.n);
                Boolean valueOf5 = Boolean.valueOf(this.r);
                if (this.s != 0) {
                    z = true;
                } else {
                    z = false;
                }
                notificationCenter.k(35, valueOf, valueOf2, this.f, valueOf3, valueOf4, valueOf5, Boolean.valueOf(z), Integer.valueOf(this.w));
                return;
        }
    }
}
