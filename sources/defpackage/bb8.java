package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class bb8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public bb8(ib8 ib8Var, x73 x73Var, TL_stories.StoryItem storyItem) {
        this.a = (byte) 1;
        this.c = ib8Var;
        this.d = x73Var;
        this.b = storyItem;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb8.run():void");
    }

    public bb8(wb8 wb8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 2;
        this.c = wb8Var;
        this.b = tL_error;
        this.d = tLObject;
    }

    public bb8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
