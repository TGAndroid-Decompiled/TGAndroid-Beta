package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uk7 {
    public final jl a;
    public final long b;

    public uk7(jl jlVar, long j) {
        this.a = jlVar;
        this.b = j;
    }

    public static uk7 a() {
        return new uk7(jl.h(0L, kl.a), 0L);
    }

    public static uk7 b(TLRPC.SuggestedPost suggestedPost) {
        if (suggestedPost == null) {
            return a();
        }
        return new uk7(jl.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        jl jlVar = this.a;
        if (jlVar != null && !jlVar.l()) {
            suggestedPost.price = jlVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
