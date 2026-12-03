package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class qba implements Runnable {
    public final maa E;
    public final long F;
    public final long G;
    public final long H;
    public final db7 I;
    public final boolean J;
    public final Object K;
    public final Object L;
    public final Object M;
    public final Object N;
    public final Object O;
    public final byte a = 1;
    public final String b;
    public final long c;
    public final int d;
    public final k5 e;
    public final s87 f;
    public final boolean h;
    public final s87 n;
    public final s87 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final qv1 y;

    public qba(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, qv1 qv1Var, s87 s87Var, s87 s87Var2, s87 s87Var3, db7 db7Var, maa maaVar, okc okcVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.K = okcVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.L = str2;
        this.M = photo;
        this.N = charSequence;
        this.f = s87Var;
        this.h = z;
        this.n = s87Var2;
        this.r = s87Var3;
        this.O = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = qv1Var;
        this.E = maaVar;
        this.F = j2;
        this.G = j3;
        this.H = j4;
        this.I = db7Var;
        this.J = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qba.run():void");
    }

    public qba(s87 s87Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, bda bdaVar, long j, s87 s87Var2, s87 s87Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, qv1 qv1Var, maa maaVar, boolean z2, long j2, boolean z3, long j3, long j4, db7 db7Var, pn8 pn8Var) {
        this.f = s87Var;
        this.K = tL_inputPollAnswer;
        this.e = k5Var;
        this.L = tL_document;
        this.b = str;
        this.M = hashMap;
        this.N = bdaVar;
        this.c = j;
        this.n = s87Var2;
        this.r = s87Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = qv1Var;
        this.E = maaVar;
        this.s = z2;
        this.F = j2;
        this.J = z3;
        this.G = j3;
        this.H = j4;
        this.I = db7Var;
        this.O = pn8Var;
    }
}
