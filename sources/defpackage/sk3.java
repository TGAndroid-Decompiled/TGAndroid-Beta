package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sk3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public sk3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, t62 t62Var) {
        this.a = (byte) 7;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = t62Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk3.run():void");
    }

    public sk3(v07 v07Var, w07 w07Var, int i, u07 u07Var, boolean z) {
        this.a = (byte) 2;
        this.f = v07Var;
        this.c = w07Var;
        this.b = i;
        this.e = u07Var;
        this.d = z;
    }

    public sk3(ef7 ef7Var, TLRPC.Chat chat, boolean z, int i, vm1 vm1Var) {
        this.a = (byte) 3;
        this.f = ef7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = vm1Var;
    }

    public sk3(r08 r08Var, o48 o48Var, int i, boolean z, bs5 bs5Var) {
        this.a = (byte) 4;
        this.f = r08Var;
        this.c = o48Var;
        this.b = i;
        this.d = z;
        this.e = bs5Var;
    }

    public sk3(kba kbaVar, TLObject tLObject, vaa vaaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = kbaVar;
        this.e = tLObject;
        this.c = vaaVar;
        this.d = z;
        this.b = i;
    }

    public sk3(jdc jdcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = jdcVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public sk3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 6;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
