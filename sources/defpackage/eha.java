package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class eha implements Runnable {
    public final zfa E;
    public final long F;
    public final long G;
    public final long H;
    public final te7 I;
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
    public final fc7 f;
    public final boolean h;
    public final fc7 n;
    public final fc7 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final ov1 y;

    public eha(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, ov1 ov1Var, fc7 fc7Var, fc7 fc7Var2, fc7 fc7Var3, te7 te7Var, zfa zfaVar, fsc fscVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.K = fscVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.L = str2;
        this.M = photo;
        this.N = charSequence;
        this.f = fc7Var;
        this.h = z;
        this.n = fc7Var2;
        this.r = fc7Var3;
        this.O = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = ov1Var;
        this.E = zfaVar;
        this.F = j2;
        this.G = j3;
        this.H = j4;
        this.I = te7Var;
        this.J = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eha.run():void");
    }

    public eha(fc7 fc7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, oia oiaVar, long j, fc7 fc7Var2, fc7 fc7Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, ov1 ov1Var, zfa zfaVar, boolean z2, long j2, boolean z3, long j3, long j4, te7 te7Var, xs8 xs8Var) {
        this.f = fc7Var;
        this.K = tL_inputPollAnswer;
        this.e = k5Var;
        this.L = tL_document;
        this.b = str;
        this.M = hashMap;
        this.N = oiaVar;
        this.c = j;
        this.n = fc7Var2;
        this.r = fc7Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = ov1Var;
        this.E = zfaVar;
        this.s = z2;
        this.F = j2;
        this.J = z3;
        this.G = j3;
        this.H = j4;
        this.I = te7Var;
        this.O = xs8Var;
    }
}
