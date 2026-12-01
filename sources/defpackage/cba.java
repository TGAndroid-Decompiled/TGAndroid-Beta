package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class cba implements Runnable {
    public final y9a E;
    public final long F;
    public final long G;
    public final long H;
    public final la7 I;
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
    public final z77 f;
    public final boolean h;
    public final z77 n;
    public final z77 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final dv1 y;

    public cba(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, dv1 dv1Var, z77 z77Var, z77 z77Var2, z77 z77Var3, la7 la7Var, y9a y9aVar, vjc vjcVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.K = vjcVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.L = str2;
        this.M = photo;
        this.N = charSequence;
        this.f = z77Var;
        this.h = z;
        this.n = z77Var2;
        this.r = z77Var3;
        this.O = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = dv1Var;
        this.E = y9aVar;
        this.F = j2;
        this.G = j3;
        this.H = j4;
        this.I = la7Var;
        this.J = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cba.run():void");
    }

    public cba(z77 z77Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, nca ncaVar, long j, z77 z77Var2, z77 z77Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, dv1 dv1Var, y9a y9aVar, boolean z2, long j2, boolean z3, long j3, long j4, la7 la7Var, bn8 bn8Var) {
        this.f = z77Var;
        this.K = tL_inputPollAnswer;
        this.e = k5Var;
        this.L = tL_document;
        this.b = str;
        this.M = hashMap;
        this.N = ncaVar;
        this.c = j;
        this.n = z77Var2;
        this.r = z77Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = dv1Var;
        this.E = y9aVar;
        this.s = z2;
        this.F = j2;
        this.J = z3;
        this.G = j3;
        this.H = j4;
        this.I = la7Var;
        this.O = bn8Var;
    }
}
