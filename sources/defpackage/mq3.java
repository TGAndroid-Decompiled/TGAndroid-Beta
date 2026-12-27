package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mq3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public mq3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, z92 z92Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = z92Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq3.run():void");
    }

    public mq3(sb7 sb7Var, tb7 tb7Var, int i, rb7 rb7Var, boolean z) {
        this.a = (byte) 2;
        this.f = sb7Var;
        this.c = tb7Var;
        this.b = i;
        this.e = rb7Var;
        this.d = z;
    }

    public mq3(kq7 kq7Var, TLRPC.Chat chat, boolean z, int i, np1 np1Var) {
        this.a = (byte) 3;
        this.f = kq7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = np1Var;
    }

    public mq3(ce8 ce8Var, ai8 ai8Var, int i, boolean z, e26 e26Var) {
        this.a = (byte) 4;
        this.f = ce8Var;
        this.c = ai8Var;
        this.b = i;
        this.d = z;
        this.e = e26Var;
    }

    public mq3(wpa wpaVar, TLObject tLObject, ipa ipaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = wpaVar;
        this.e = tLObject;
        this.c = ipaVar;
        this.d = z;
        this.b = i;
    }

    public mq3(jgb jgbVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = jgbVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public mq3(wde wdeVar, int i, sad sadVar, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = wdeVar;
        this.b = i;
        this.c = sadVar;
        this.d = z;
        this.e = tLObject;
    }

    public mq3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
