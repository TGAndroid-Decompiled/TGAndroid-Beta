package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class v9a implements Runnable {
    public final v8a H;
    public final long I;
    public final long J;
    public final long K;
    public final ha7 L;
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
    public final l5 e;
    public final z77 f;
    public final boolean h;
    public final z77 n;
    public final z77 r;
    public final boolean s;
    public final int w;
    public final e0d x;
    public final nu1 y;

    public v9a(int i, int i2, long j, long j2, long j3, long j4, l5 l5Var, nu1 nu1Var, z77 z77Var, z77 z77Var2, z77 z77Var3, ha7 ha7Var, v8a v8aVar, e0d e0dVar, bmf bmfVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, boolean z, boolean z2, boolean z3) {
        this.N = bmfVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = l5Var;
        this.O = str2;
        this.P = photo;
        this.Q = charSequence;
        this.f = z77Var;
        this.h = z;
        this.n = z77Var2;
        this.r = z77Var3;
        this.R = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = e0dVar;
        this.y = nu1Var;
        this.H = v8aVar;
        this.I = j2;
        this.J = j3;
        this.K = j4;
        this.L = ha7Var;
        this.M = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v9a.run():void");
    }

    public v9a(z77 z77Var, woc wocVar, l5 l5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, gba gbaVar, long j, z77 z77Var2, z77 z77Var3, boolean z, int i, int i2, e0d e0dVar, nu1 nu1Var, v8a v8aVar, boolean z2, long j2, boolean z3, long j3, long j4, ha7 ha7Var, tn8 tn8Var) {
        this.f = z77Var;
        this.N = wocVar;
        this.e = l5Var;
        this.O = tL_document;
        this.b = str;
        this.P = hashMap;
        this.Q = gbaVar;
        this.c = j;
        this.n = z77Var2;
        this.r = z77Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = e0dVar;
        this.y = nu1Var;
        this.H = v8aVar;
        this.s = z2;
        this.I = j2;
        this.M = z3;
        this.J = j3;
        this.K = j4;
        this.L = ha7Var;
        this.R = tn8Var;
    }
}
