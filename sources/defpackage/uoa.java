package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class uoa implements Runnable {
    public final pna H;
    public final long I;
    public final long J;
    public final long K;
    public final uk7 L;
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
    public final fi7 f;
    public final boolean h;
    public final fi7 n;
    public final fi7 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final nx1 y;

    public uoa(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, nx1 nx1Var, fi7 fi7Var, fi7 fi7Var2, fi7 fi7Var3, uk7 uk7Var, pna pnaVar, n0d n0dVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.N = n0dVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.O = str2;
        this.P = photo;
        this.Q = charSequence;
        this.f = fi7Var;
        this.h = z;
        this.n = fi7Var2;
        this.r = fi7Var3;
        this.R = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = nx1Var;
        this.H = pnaVar;
        this.I = j2;
        this.J = j3;
        this.K = j4;
        this.L = uk7Var;
        this.M = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uoa.run():void");
    }

    public uoa(fi7 fi7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, dqa dqaVar, long j, fi7 fi7Var2, fi7 fi7Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, nx1 nx1Var, pna pnaVar, boolean z2, long j2, boolean z3, long j3, long j4, uk7 uk7Var, lz8 lz8Var) {
        this.f = fi7Var;
        this.N = tL_inputPollAnswer;
        this.e = k5Var;
        this.O = tL_document;
        this.b = str;
        this.P = hashMap;
        this.Q = dqaVar;
        this.c = j;
        this.n = fi7Var2;
        this.r = fi7Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = nx1Var;
        this.H = pnaVar;
        this.s = z2;
        this.I = j2;
        this.M = z3;
        this.J = j3;
        this.K = j4;
        this.L = uk7Var;
        this.R = lz8Var;
    }
}
