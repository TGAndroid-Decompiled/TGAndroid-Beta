package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class una implements Runnable {
    public final pma H;
    public final long I;
    public final long J;
    public final long K;
    public final fk7 L;
    public final boolean M;
    public final Object N;
    public final Object O;
    public final Object P;
    public final Object Q;
    public final Object R;
    public final byte a = 1;
    public final String b;
    public final long c;
    public final int d;
    public final k5 e;
    public final qh7 f;
    public final boolean h;
    public final qh7 n;
    public final qh7 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final lx1 y;

    public una(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, lx1 lx1Var, qh7 qh7Var, qh7 qh7Var2, qh7 qh7Var3, fk7 fk7Var, pma pmaVar, bzc bzcVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.N = bzcVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.O = str2;
        this.P = photo;
        this.Q = charSequence;
        this.f = qh7Var;
        this.h = z;
        this.n = qh7Var2;
        this.r = qh7Var3;
        this.R = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = lx1Var;
        this.H = pmaVar;
        this.I = j2;
        this.J = j3;
        this.K = j4;
        this.L = fk7Var;
        this.M = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.una.run():void");
    }

    public una(qh7 qh7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, dpa dpaVar, long j, qh7 qh7Var2, qh7 qh7Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, lx1 lx1Var, pma pmaVar, boolean z2, long j2, boolean z3, long j3, long j4, fk7 fk7Var, ly8 ly8Var) {
        this.f = qh7Var;
        this.N = tL_inputPollAnswer;
        this.e = k5Var;
        this.O = tL_document;
        this.b = str;
        this.P = hashMap;
        this.Q = dpaVar;
        this.c = j;
        this.n = qh7Var2;
        this.r = qh7Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = lx1Var;
        this.H = pmaVar;
        this.s = z2;
        this.I = j2;
        this.M = z3;
        this.J = j3;
        this.K = j4;
        this.L = fk7Var;
        this.R = ly8Var;
    }
}
