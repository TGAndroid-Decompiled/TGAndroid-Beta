package defpackage;

import org.telegram.tgnet.TLRPC;
public final class db7 {
    public final vj a;
    public final long b;

    public db7(vj vjVar, long j) {
        this.a = vjVar;
        this.b = j;
    }

    public static db7 a() {
        return new db7(vj.h(0L, wj.a), 0L);
    }

    public static db7 b(TLRPC.SuggestedPost suggestedPost) {
        if (suggestedPost == null) {
            return a();
        }
        return new db7(vj.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        vj vjVar = this.a;
        if (vjVar != null && !vjVar.l()) {
            suggestedPost.price = vjVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
