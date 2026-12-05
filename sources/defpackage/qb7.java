package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qb7 {
    public final wj a;
    public final long b;

    public qb7(wj wjVar, long j) {
        this.a = wjVar;
        this.b = j;
    }

    public static qb7 a() {
        return new qb7(wj.h(0L, xj.a), 0L);
    }

    public static qb7 b(TLRPC.SuggestedPost suggestedPost) {
        if (suggestedPost == null) {
            return a();
        }
        return new qb7(wj.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        wj wjVar = this.a;
        if (wjVar != null && !wjVar.l()) {
            suggestedPost.price = wjVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
