package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class la8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public la8(sa8 sa8Var, d73 d73Var, TL_stories.StoryItem storyItem) {
        this.a = (byte) 1;
        this.c = sa8Var;
        this.d = d73Var;
        this.b = storyItem;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la8.run():void");
    }

    public la8(gb8 gb8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 2;
        this.c = gb8Var;
        this.b = tL_error;
        this.d = tLObject;
    }

    public la8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
