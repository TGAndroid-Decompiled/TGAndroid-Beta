package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class rba implements Runnable {
    public final naa E;
    public final long F;
    public final long G;
    public final long H;
    public final fb7 I;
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
    public final u87 f;
    public final boolean h;
    public final u87 n;
    public final u87 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final rv1 y;

    public rba(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, rv1 rv1Var, u87 u87Var, u87 u87Var2, u87 u87Var3, fb7 fb7Var, naa naaVar, pkc pkcVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.K = pkcVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.L = str2;
        this.M = photo;
        this.N = charSequence;
        this.f = u87Var;
        this.h = z;
        this.n = u87Var2;
        this.r = u87Var3;
        this.O = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = rv1Var;
        this.E = naaVar;
        this.F = j2;
        this.G = j3;
        this.H = j4;
        this.I = fb7Var;
        this.J = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rba.run():void");
    }

    public rba(u87 u87Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, cda cdaVar, long j, u87 u87Var2, u87 u87Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, rv1 rv1Var, naa naaVar, boolean z2, long j2, boolean z3, long j3, long j4, fb7 fb7Var, qn8 qn8Var) {
        this.f = u87Var;
        this.K = tL_inputPollAnswer;
        this.e = k5Var;
        this.L = tL_document;
        this.b = str;
        this.M = hashMap;
        this.N = cdaVar;
        this.c = j;
        this.n = u87Var2;
        this.r = u87Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = rv1Var;
        this.E = naaVar;
        this.s = z2;
        this.F = j2;
        this.J = z3;
        this.G = j3;
        this.H = j4;
        this.I = fb7Var;
        this.O = qn8Var;
    }
}
