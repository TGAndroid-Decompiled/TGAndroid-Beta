package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class s8a implements Runnable {
    public final n7a E;
    public final long F;
    public final long G;
    public final long H;
    public final i87 I;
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
    public final y57 f;
    public final boolean h;
    public final y57 n;
    public final y57 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final ru1 y;

    public s8a(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, ru1 ru1Var, y57 y57Var, y57 y57Var2, y57 y57Var3, i87 i87Var, n7a n7aVar, fhc fhcVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.K = fhcVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.L = str2;
        this.M = photo;
        this.N = charSequence;
        this.f = y57Var;
        this.h = z;
        this.n = y57Var2;
        this.r = y57Var3;
        this.O = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = ru1Var;
        this.E = n7aVar;
        this.F = j2;
        this.G = j3;
        this.H = j4;
        this.I = i87Var;
        this.J = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s8a.run():void");
    }

    public s8a(y57 y57Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, daa daaVar, long j, y57 y57Var2, y57 y57Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, ru1 ru1Var, n7a n7aVar, boolean z2, long j2, boolean z3, long j3, long j4, i87 i87Var, mk8 mk8Var) {
        this.f = y57Var;
        this.K = tL_inputPollAnswer;
        this.e = k5Var;
        this.L = tL_document;
        this.b = str;
        this.M = hashMap;
        this.N = daaVar;
        this.c = j;
        this.n = y57Var2;
        this.r = y57Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = ru1Var;
        this.E = n7aVar;
        this.s = z2;
        this.F = j2;
        this.J = z3;
        this.G = j3;
        this.H = j4;
        this.I = i87Var;
        this.O = mk8Var;
    }
}
