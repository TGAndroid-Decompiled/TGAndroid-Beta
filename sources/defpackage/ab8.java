package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ab8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ab8(hb8 hb8Var, w73 w73Var, TL_stories.StoryItem storyItem) {
        this.a = (byte) 1;
        this.c = hb8Var;
        this.d = w73Var;
        this.b = storyItem;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab8.run():void");
    }

    public ab8(vb8 vb8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 2;
        this.c = vb8Var;
        this.b = tL_error;
        this.d = tLObject;
    }

    public ab8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
