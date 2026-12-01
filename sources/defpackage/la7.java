package defpackage;

import org.telegram.tgnet.TLRPC;
public final class la7 {
    public final nj a;
    public final long b;

    public la7(nj njVar, long j) {
        this.a = njVar;
        this.b = j;
    }

    public static la7 a() {
        return new la7(nj.h(0L, oj.a), 0L);
    }

    public static la7 b(TLRPC.SuggestedPost suggestedPost) {
        if (suggestedPost == null) {
            return a();
        }
        return new la7(nj.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        nj njVar = this.a;
        if (njVar != null && !njVar.l()) {
            suggestedPost.price = njVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
