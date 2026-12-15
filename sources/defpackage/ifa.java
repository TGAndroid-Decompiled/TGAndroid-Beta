package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ifa implements Runnable {
    public final dea E;
    public final long F;
    public final long G;
    public final long H;
    public final sd7 I;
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
    public final db7 f;
    public final boolean h;
    public final db7 n;
    public final db7 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final vv1 y;

    public ifa(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, vv1 vv1Var, db7 db7Var, db7 db7Var2, db7 db7Var3, sd7 sd7Var, dea deaVar, bpc bpcVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.K = bpcVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.L = str2;
        this.M = photo;
        this.N = charSequence;
        this.f = db7Var;
        this.h = z;
        this.n = db7Var2;
        this.r = db7Var3;
        this.O = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = vv1Var;
        this.E = deaVar;
        this.F = j2;
        this.G = j3;
        this.H = j4;
        this.I = sd7Var;
        this.J = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ifa.run():void");
    }

    public ifa(db7 db7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, sga sgaVar, long j, db7 db7Var2, db7 db7Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, vv1 vv1Var, dea deaVar, boolean z2, long j2, boolean z3, long j3, long j4, sd7 sd7Var, hr8 hr8Var) {
        this.f = db7Var;
        this.K = tL_inputPollAnswer;
        this.e = k5Var;
        this.L = tL_document;
        this.b = str;
        this.M = hashMap;
        this.N = sgaVar;
        this.c = j;
        this.n = db7Var2;
        this.r = db7Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = vv1Var;
        this.E = deaVar;
        this.s = z2;
        this.F = j2;
        this.J = z3;
        this.G = j3;
        this.H = j4;
        this.I = sd7Var;
        this.O = hr8Var;
    }
}
