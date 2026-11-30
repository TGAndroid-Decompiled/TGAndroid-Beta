package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class h98 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public h98(o98 o98Var, j63 j63Var, TL_stories.StoryItem storyItem) {
        this.a = (byte) 1;
        this.c = o98Var;
        this.d = j63Var;
        this.b = storyItem;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h98.run():void");
    }

    public h98(ba8 ba8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 2;
        this.c = ba8Var;
        this.b = tL_error;
        this.d = tLObject;
    }

    public h98(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
