package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fb7 {
    public final wj a;
    public final long b;

    public fb7(wj wjVar, long j) {
        this.a = wjVar;
        this.b = j;
    }

    public static fb7 a() {
        return new fb7(wj.h(0L, xj.a), 0L);
    }

    public static fb7 b(TLRPC.SuggestedPost suggestedPost) {
        if (suggestedPost == null) {
            return a();
        }
        return new fb7(wj.m(suggestedPost.price), suggestedPost.schedule_date);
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
