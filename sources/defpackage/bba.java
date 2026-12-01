package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class bba implements Runnable {
    public final x9a E;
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
    public final a87 f;
    public final boolean h;
    public final a87 n;
    public final a87 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final dv1 y;

    public bba(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, dv1 dv1Var, a87 a87Var, a87 a87Var2, a87 a87Var3, la7 la7Var, x9a x9aVar, sjc sjcVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.K = sjcVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.L = str2;
        this.M = photo;
        this.N = charSequence;
        this.f = a87Var;
        this.h = z;
        this.n = a87Var2;
        this.r = a87Var3;
        this.O = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = dv1Var;
        this.E = x9aVar;
        this.F = j2;
        this.G = j3;
        this.H = j4;
        this.I = la7Var;
        this.J = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bba.run():void");
    }

    public bba(a87 a87Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, mca mcaVar, long j, a87 a87Var2, a87 a87Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, dv1 dv1Var, x9a x9aVar, boolean z2, long j2, boolean z3, long j3, long j4, la7 la7Var, an8 an8Var) {
        this.f = a87Var;
        this.K = tL_inputPollAnswer;
        this.e = k5Var;
        this.L = tL_document;
        this.b = str;
        this.M = hashMap;
        this.N = mcaVar;
        this.c = j;
        this.n = a87Var2;
        this.r = a87Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = dv1Var;
        this.E = x9aVar;
        this.s = z2;
        this.F = j2;
        this.J = z3;
        this.G = j3;
        this.H = j4;
        this.I = la7Var;
        this.O = an8Var;
    }
}
