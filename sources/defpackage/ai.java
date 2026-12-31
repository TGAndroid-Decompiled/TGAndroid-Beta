package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class ai implements RequestDelegate {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public ai(int i, k61 k61Var, sy0 sy0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = k61Var;
        this.e = sy0Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        e0d e0dVar;
        byte b = this.a;
        int i = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                pm.h3(new yi(tLObject, this.b, (k61) obj2, (sy0) obj, this.c, jxbVar));
                return;
            case 1:
                pm.h3(new t00((qu0) obj2, (pu0) obj, this.b, tLObject, this.c, (byte) 2));
                return;
            case 2:
                sq sqVar = (sq) obj2;
                z77 z77Var = (z77) obj;
                if (tLObject != null) {
                    itd itdVar = (itd) tLObject;
                    if (itdVar.stories.size() > 0) {
                        e0dVar = itdVar.stories.get(0);
                    } else {
                        e0dVar = null;
                    }
                    if (e0dVar == null) {
                        e0dVar = new e0d();
                    }
                    e0d e0dVar2 = e0dVar;
                    e0dVar2.lastUpdateTime = System.currentTimeMillis();
                    e0dVar2.id = i;
                    pm.h3(new dd7(sqVar, z77Var, this.c, e0dVar2, (byte) 6));
                    return;
                }
                return;
            case 3:
                pm.h3(new t00((cw6) obj2, tLObject, this.b, (yjf) obj, this.c, (byte) 5));
                return;
            case 4:
                pm.h3(new yi((g97) obj2, jxbVar, tLObject, this.c, this.b, (iqb) obj));
                return;
            case 5:
                gg7 gg7Var = (gg7) obj2;
                jkd jkdVar = (jkd) obj;
                if (i == gg7Var.u2) {
                    gg7Var.t2 = 0;
                    ynd yndVar = (ynd) tLObject;
                    if (yndVar != null && !yndVar.dialogs.isEmpty()) {
                        gg7Var.getMessagesStorage().s1(jkdVar.users, jkdVar.chats, true, true);
                        fmd fmdVar = new fmd();
                        fmdVar.chats = yndVar.chats;
                        fmdVar.users = yndVar.users;
                        fmdVar.dialogs = yndVar.dialogs;
                        fmdVar.messages = yndVar.messages;
                        gg7Var.getMessagesStorage().j1(fmdVar, 2);
                        pm.h3(new dd7(gg7Var, jkdVar, yndVar, this.c, (byte) 1));
                    } else {
                        pm.h3(new xa7(gg7Var, (byte) 27));
                    }
                    gg7Var.s2 = false;
                    return;
                }
                return;
            case 6:
                pm.h3(new t00((kh9) obj2, this.b, tLObject, (String) obj, this.c));
                return;
            case 7:
                pm.h3(new bb7((k61) obj2, (sy0[]) obj, this.b, this.c, (byte) 18));
                return;
            default:
                pm.h3(new t00((t8b) obj2, tLObject, this.b, (String) obj, this.c, (byte) 13));
                return;
        }
    }

    public ai(g97 g97Var, long j, int i, iqb iqbVar) {
        this.a = (byte) 4;
        this.d = g97Var;
        this.c = j;
        this.b = i;
        this.e = iqbVar;
    }

    public ai(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public ai(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
