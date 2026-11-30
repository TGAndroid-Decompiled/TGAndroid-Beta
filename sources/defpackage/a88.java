package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class a88 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public a88(h88 h88Var, g63 g63Var, TL_stories.StoryItem storyItem) {
        this.a = (byte) 1;
        this.c = h88Var;
        this.d = g63Var;
        this.b = storyItem;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a88.run():void");
    }

    public a88(u88 u88Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 2;
        this.c = u88Var;
        this.b = tL_error;
        this.d = tLObject;
    }

    public a88(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
