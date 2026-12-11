package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ex8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ex8(String str, ykc ykcVar, e eVar, xkc xkcVar) {
        this.a = (byte) 7;
        this.d = str;
        this.b = ykcVar;
        this.c = eVar;
        this.e = xkcVar;
    }

    private final void a() {
        d3b d3bVar = (d3b) this.b;
        TLObject tLObject = (TLObject) this.c;
        ep9 ep9Var = (ep9) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (tLObject instanceof TLRPC.TL_messages_chatFull) {
            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject;
            li7.s1(d3bVar.a).k4(tL_messages_chatFull.users, false);
            li7.s1(d3bVar.a).d4(tL_messages_chatFull.chats, false);
            li7.s1(d3bVar.a).c4(tL_messages_chatFull.full_chat);
            if (!tL_messages_chatFull.full_chat.stargifts_available) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d3bVar.H0, d3bVar.getContext());
                String M0 = jh6.M0(2131750215, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131750216, null);
                j10.u(null, 2131747489, alertDialog$Builder, null);
                return;
            }
            ep9Var.run();
            return;
        }
        e41 Z = d3bVar.j().Z(tL_error);
        Z.u = true;
        Z.j();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ex8.run():void");
    }

    public ex8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public ex8(nu7 nu7Var, TLObject tLObject, Object obj, String str, byte b) {
        this.a = b;
        this.b = nu7Var;
        this.c = tLObject;
        this.e = obj;
        this.d = str;
    }
}
