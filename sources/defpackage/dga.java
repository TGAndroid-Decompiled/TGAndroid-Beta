package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class dga implements Runnable {
    public final zea H;
    public final long I;
    public final long J;
    public final long K;
    public final ne7 L;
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
    public final dc7 f;
    public final boolean h;
    public final dc7 n;
    public final dc7 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final pv1 y;

    public dga(int i, int i2, long j, long j2, long j3, long j4, j5 j5Var, pv1 pv1Var, dc7 dc7Var, dc7 dc7Var2, dc7 dc7Var3, ne7 ne7Var, zea zeaVar, ydf ydfVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.N = ydfVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = j5Var;
        this.O = str2;
        this.P = photo;
        this.Q = charSequence;
        this.f = dc7Var;
        this.h = z;
        this.n = dc7Var2;
        this.r = dc7Var3;
        this.R = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = pv1Var;
        this.H = zeaVar;
        this.I = j2;
        this.J = j3;
        this.K = j4;
        this.L = ne7Var;
        this.M = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dga.run():void");
    }

    public dga(dc7 dc7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, j5 j5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, nha nhaVar, long j, dc7 dc7Var2, dc7 dc7Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, pv1 pv1Var, zea zeaVar, boolean z2, long j2, boolean z3, long j3, long j4, ne7 ne7Var, os8 os8Var) {
        this.f = dc7Var;
        this.N = tL_inputPollAnswer;
        this.e = j5Var;
        this.O = tL_document;
        this.b = str;
        this.P = hashMap;
        this.Q = nhaVar;
        this.c = j;
        this.n = dc7Var2;
        this.r = dc7Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = pv1Var;
        this.H = zeaVar;
        this.s = z2;
        this.I = j2;
        this.M = z3;
        this.J = j3;
        this.K = j4;
        this.L = ne7Var;
        this.R = os8Var;
    }
}
