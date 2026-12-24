package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class una implements Runnable {
    public final byte a;
    public final CharSequence b;
    public final k5 c;
    public final long d;
    public final long e;
    public final boolean f;
    public final int h;
    public final int n;

    public una(CharSequence charSequence, k5 k5Var, long j, long j2, boolean z, int i, int i2, byte b) {
        this.a = b;
        this.b = charSequence;
        this.c = k5Var;
        this.d = j;
        this.e = j2;
        this.f = z;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final void run() {
        fi7 fi7Var;
        TLRPC.TL_forumTopic g;
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                CharSequence charSequence = this.b;
                k5 k5Var = this.c;
                long j = this.d;
                long j2 = this.e;
                boolean z = this.f;
                int i = this.h;
                int i2 = this.n;
                CharSequence G = eqa.G(charSequence);
                int i3 = k5Var.a;
                int w1 = pq7.v1(i3).w1();
                if (G != null && G.length() != 0) {
                    int ceil = (int) Math.ceil(G.length() / w1);
                    char c = 0;
                    int i4 = 1;
                    if (j != 0 && (g = pq7.v1(i3).m4.g(-j2, j)) != null && (message = g.topicStartMessage) != null) {
                        fi7Var = new fi7(i3, message, false, false);
                        fi7Var.p = true;
                    } else {
                        fi7Var = null;
                    }
                    int i5 = 0;
                    while (i5 < ceil) {
                        int i6 = i5 + 1;
                        CharSequence[] charSequenceArr = new CharSequence[i4];
                        charSequenceArr[c] = G.subSequence(i5 * w1, Math.min(i6 * w1, G.length()));
                        ArrayList Z = x57.e0(i3).Z(charSequenceArr, i4, i4);
                        int i7 = i;
                        char c2 = c;
                        boolean z2 = i4;
                        int i8 = ceil;
                        CharSequence charSequence2 = G;
                        int i9 = i2;
                        int i10 = w1;
                        fi7 fi7Var2 = fi7Var;
                        cqa b = cqa.b(charSequenceArr[c].toString(), j2, fi7Var2, fi7Var, null, true, null, null, null, z, i7, i9, null, false);
                        b.w = Z;
                        if (i5 == 0) {
                            b.Q = 0L;
                        }
                        eqa.B(i3).q0(b);
                        G = charSequence2;
                        fi7Var = fi7Var2;
                        i = i7;
                        i2 = i9;
                        i5 = i6;
                        w1 = i10;
                        c = c2;
                        i4 = z2;
                        ceil = i8;
                    }
                    return;
                }
                return;
            case 1:
                Utilities.d.b(new una(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 2));
                return;
            default:
                cn.g3(new una(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                return;
        }
    }
}
