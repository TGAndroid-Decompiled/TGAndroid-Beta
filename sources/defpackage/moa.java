package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class moa implements Runnable {
    public final hna H;
    public final long I;
    public final long J;
    public final long K;
    public final kk7 L;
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
    public final vh7 f;
    public final boolean h;
    public final vh7 n;
    public final vh7 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final gx1 y;

    public moa(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, gx1 gx1Var, vh7 vh7Var, vh7 vh7Var2, vh7 vh7Var3, kk7 kk7Var, hna hnaVar, sje sjeVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.N = sjeVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.O = str2;
        this.P = photo;
        this.Q = charSequence;
        this.f = vh7Var;
        this.h = z;
        this.n = vh7Var2;
        this.r = vh7Var3;
        this.R = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = gx1Var;
        this.H = hnaVar;
        this.I = j2;
        this.J = j3;
        this.K = j4;
        this.L = kk7Var;
        this.M = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moa.run():void");
    }

    public moa(vh7 vh7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, vpa vpaVar, long j, vh7 vh7Var2, vh7 vh7Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, gx1 gx1Var, hna hnaVar, boolean z2, long j2, boolean z3, long j3, long j4, kk7 kk7Var, gz8 gz8Var) {
        this.f = vh7Var;
        this.N = tL_inputPollAnswer;
        this.e = k5Var;
        this.O = tL_document;
        this.b = str;
        this.P = hashMap;
        this.Q = vpaVar;
        this.c = j;
        this.n = vh7Var2;
        this.r = vh7Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = gx1Var;
        this.H = hnaVar;
        this.s = z2;
        this.I = j2;
        this.M = z3;
        this.J = j3;
        this.K = j4;
        this.L = kk7Var;
        this.R = gz8Var;
    }
}
