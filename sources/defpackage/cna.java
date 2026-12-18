package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class cna implements Runnable {
    public final yla H;
    public final long I;
    public final long J;
    public final long K;
    public final ij7 L;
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
    public final ug7 f;
    public final boolean h;
    public final ug7 n;
    public final ug7 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final ow1 y;

    public cna(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, ow1 ow1Var, ug7 ug7Var, ug7 ug7Var2, ug7 ug7Var3, ij7 ij7Var, yla ylaVar, byc bycVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.N = bycVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.O = str2;
        this.P = photo;
        this.Q = charSequence;
        this.f = ug7Var;
        this.h = z;
        this.n = ug7Var2;
        this.r = ug7Var3;
        this.R = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = ow1Var;
        this.H = ylaVar;
        this.I = j2;
        this.J = j3;
        this.K = j4;
        this.L = ij7Var;
        this.M = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cna.run():void");
    }

    public cna(ug7 ug7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, moa moaVar, long j, ug7 ug7Var2, ug7 ug7Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, ow1 ow1Var, yla ylaVar, boolean z2, long j2, boolean z3, long j3, long j4, ij7 ij7Var, yx8 yx8Var) {
        this.f = ug7Var;
        this.N = tL_inputPollAnswer;
        this.e = k5Var;
        this.O = tL_document;
        this.b = str;
        this.P = hashMap;
        this.Q = moaVar;
        this.c = j;
        this.n = ug7Var2;
        this.r = ug7Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = ow1Var;
        this.H = ylaVar;
        this.s = z2;
        this.I = j2;
        this.M = z3;
        this.J = j3;
        this.K = j4;
        this.L = ij7Var;
        this.R = yx8Var;
    }
}
