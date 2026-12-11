package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pc7 {
    public final hk a;
    public final long b;

    public pc7(hk hkVar, long j) {
        this.a = hkVar;
        this.b = j;
    }

    public static pc7 a() {
        return new pc7(hk.h(0L, ik.a), 0L);
    }

    public static pc7 b(TLRPC.SuggestedPost suggestedPost) {
        if (suggestedPost == null) {
            return a();
        }
        return new pc7(hk.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        hk hkVar = this.a;
        if (hkVar != null && !hkVar.l()) {
            suggestedPost.price = hkVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
