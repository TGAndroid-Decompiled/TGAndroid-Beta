package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class efa implements Runnable {
    public final byte a;
    public final CharSequence b;
    public final j5 c;
    public final long d;
    public final long e;
    public final boolean f;
    public final int h;
    public final int n;

    public efa(CharSequence charSequence, j5 j5Var, long j, long j2, boolean z, int i, int i2, byte b) {
        this.a = b;
        this.b = charSequence;
        this.c = j5Var;
        this.d = j;
        this.e = j2;
        this.f = z;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final void run() {
        dc7 dc7Var;
        TLRPC.TL_forumTopic g;
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                CharSequence charSequence = this.b;
                j5 j5Var = this.c;
                long j = this.d;
                long j2 = this.e;
                boolean z = this.f;
                int i = this.h;
                int i2 = this.n;
                CharSequence G = oha.G(charSequence);
                int i3 = j5Var.a;
                int x1 = mk7.w1(i3).x1();
                if (G != null && G.length() != 0) {
                    int ceil = (int) Math.ceil(G.length() / x1);
                    char c = 0;
                    int i4 = 1;
                    if (j != 0 && (g = mk7.w1(i3).m4.g(-j2, j)) != null && (message = g.topicStartMessage) != null) {
                        dc7Var = new dc7(i3, message, false, false);
                        dc7Var.p = true;
                    } else {
                        dc7Var = null;
                    }
                    int i5 = 0;
                    while (i5 < ceil) {
                        int i6 = i5 + 1;
                        CharSequence[] charSequenceArr = new CharSequence[i4];
                        charSequenceArr[c] = G.subSequence(i5 * x1, Math.min(i6 * x1, G.length()));
                        ArrayList Z = zz6.e0(i3).Z(charSequenceArr, i4, i4);
                        int i7 = i;
                        char c2 = c;
                        boolean z2 = i4;
                        int i8 = ceil;
                        CharSequence charSequence2 = G;
                        int i9 = i2;
                        int i10 = x1;
                        dc7 dc7Var2 = dc7Var;
                        mha c3 = mha.c(charSequenceArr[c].toString(), j2, dc7Var2, dc7Var, null, true, null, null, null, z, i7, i9, null, false);
                        c3.w = Z;
                        if (i5 == 0) {
                            c3.Q = 0L;
                        }
                        oha.B(i3).q0(c3);
                        G = charSequence2;
                        dc7Var = dc7Var2;
                        i = i7;
                        i2 = i9;
                        i5 = i6;
                        x1 = i10;
                        c = c2;
                        i4 = z2;
                        ceil = i8;
                    }
                    return;
                }
                return;
            case 1:
                Utilities.d.b(new efa(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 2));
                return;
            default:
                nm.h3(new efa(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                return;
        }
    }
}
