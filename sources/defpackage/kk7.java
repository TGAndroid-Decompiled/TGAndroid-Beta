package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kk7 {
    public final hl a;
    public final long b;

    public kk7(hl hlVar, long j) {
        this.a = hlVar;
        this.b = j;
    }

    public static kk7 a() {
        return new kk7(hl.h(0L, il.a), 0L);
    }

    public static kk7 b(TLRPC.SuggestedPost suggestedPost) {
        if (suggestedPost == null) {
            return a();
        }
        return new kk7(hl.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        hl hlVar = this.a;
        if (hlVar != null && !hlVar.l()) {
            suggestedPost.price = hlVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
