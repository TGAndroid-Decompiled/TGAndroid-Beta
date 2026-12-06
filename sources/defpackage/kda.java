package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class kda implements Runnable {
    public final gca E;
    public final long F;
    public final long G;
    public final long H;
    public final wb7 I;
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
    public final k97 f;
    public final boolean h;
    public final k97 n;
    public final k97 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final vv1 y;

    public kda(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, vv1 vv1Var, k97 k97Var, k97 k97Var2, k97 k97Var3, wb7 wb7Var, gca gcaVar, lmc lmcVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.K = lmcVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.L = str2;
        this.M = photo;
        this.N = charSequence;
        this.f = k97Var;
        this.h = z;
        this.n = k97Var2;
        this.r = k97Var3;
        this.O = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = vv1Var;
        this.E = gcaVar;
        this.F = j2;
        this.G = j3;
        this.H = j4;
        this.I = wb7Var;
        this.J = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kda.run():void");
    }

    public kda(k97 k97Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, uea ueaVar, long j, k97 k97Var2, k97 k97Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, vv1 vv1Var, gca gcaVar, boolean z2, long j2, boolean z3, long j3, long j4, wb7 wb7Var, gp8 gp8Var) {
        this.f = k97Var;
        this.K = tL_inputPollAnswer;
        this.e = k5Var;
        this.L = tL_document;
        this.b = str;
        this.M = hashMap;
        this.N = ueaVar;
        this.c = j;
        this.n = k97Var2;
        this.r = k97Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = vv1Var;
        this.E = gcaVar;
        this.s = z2;
        this.F = j2;
        this.J = z3;
        this.G = j3;
        this.H = j4;
        this.I = wb7Var;
        this.O = gp8Var;
    }
}
