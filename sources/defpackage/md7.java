package defpackage;

import org.telegram.tgnet.TLRPC;
public final class md7 {
    public final ik a;
    public final long b;

    public md7(ik ikVar, long j) {
        this.a = ikVar;
        this.b = j;
    }

    public static md7 a() {
        return new md7(ik.h(0L, jk.a), 0L);
    }

    public static md7 b(TLRPC.SuggestedPost suggestedPost) {
        if (suggestedPost == null) {
            return a();
        }
        return new md7(ik.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        ik ikVar = this.a;
        if (ikVar != null && !ikVar.l()) {
            suggestedPost.price = ikVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
