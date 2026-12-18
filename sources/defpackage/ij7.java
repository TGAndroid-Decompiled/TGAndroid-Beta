package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ij7 {
    public final jk a;
    public final long b;

    public ij7(jk jkVar, long j) {
        this.a = jkVar;
        this.b = j;
    }

    public static ij7 a() {
        return new ij7(jk.h(0L, kk.a), 0L);
    }

    public static ij7 b(TLRPC.SuggestedPost suggestedPost) {
        if (suggestedPost == null) {
            return a();
        }
        return new ij7(jk.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        jk jkVar = this.a;
        if (jkVar != null && !jkVar.l()) {
            suggestedPost.price = jkVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
