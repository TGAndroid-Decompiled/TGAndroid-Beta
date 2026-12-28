package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class kea implements Runnable {
    public final fda H;
    public final long I;
    public final long J;
    public final long K;
    public final hd7 L;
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
    public final j5 e;
    public final xa7 f;
    public final boolean h;
    public final xa7 n;
    public final xa7 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final pv1 y;

    public kea(int i, int i2, long j, long j2, long j3, long j4, j5 j5Var, pv1 pv1Var, xa7 xa7Var, xa7 xa7Var2, xa7 xa7Var3, hd7 hd7Var, fda fdaVar, daf dafVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.N = dafVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = j5Var;
        this.O = str2;
        this.P = photo;
        this.Q = charSequence;
        this.f = xa7Var;
        this.h = z;
        this.n = xa7Var2;
        this.r = xa7Var3;
        this.R = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = pv1Var;
        this.H = fdaVar;
        this.I = j2;
        this.J = j3;
        this.K = j4;
        this.L = hd7Var;
        this.M = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kea.run():void");
    }

    public kea(xa7 xa7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, j5 j5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, ufa ufaVar, long j, xa7 xa7Var2, xa7 xa7Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, pv1 pv1Var, fda fdaVar, boolean z2, long j2, boolean z3, long j3, long j4, hd7 hd7Var, wq8 wq8Var) {
        this.f = xa7Var;
        this.N = tL_inputPollAnswer;
        this.e = j5Var;
        this.O = tL_document;
        this.b = str;
        this.P = hashMap;
        this.Q = ufaVar;
        this.c = j;
        this.n = xa7Var2;
        this.r = xa7Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = pv1Var;
        this.H = fdaVar;
        this.s = z2;
        this.I = j2;
        this.M = z3;
        this.J = j3;
        this.K = j4;
        this.L = hd7Var;
        this.R = wq8Var;
    }
}
