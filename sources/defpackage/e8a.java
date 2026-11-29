package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class e8a implements Runnable {
    public final byte a;
    public final CharSequence b;
    public final k5 c;
    public final long d;
    public final long e;
    public final boolean f;
    public final int h;
    public final int n;

    public e8a(CharSequence charSequence, k5 k5Var, long j, long j2, boolean z, int i, int i2, byte b) {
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
        s67 s67Var;
        TLRPC.TL_forumTopic f;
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
                CharSequence G = jaa.G(charSequence);
                int i3 = k5Var.a;
                int u1 = ye7.t1(i3).u1();
                if (G != null && G.length() != 0) {
                    int ceil = (int) Math.ceil(G.length() / u1);
                    char c = 0;
                    int i4 = 1;
                    if (j != 0 && (f = ye7.t1(i3).h4.f(-j2, j)) != null && (message = f.topicStartMessage) != null) {
                        s67Var = new s67(i3, message, false, false);
                        s67Var.p = true;
                    } else {
                        s67Var = null;
                    }
                    int i5 = 0;
                    while (i5 < ceil) {
                        int i6 = i5 + 1;
                        CharSequence[] charSequenceArr = new CharSequence[i4];
                        charSequenceArr[c] = G.subSequence(i5 * u1, Math.min(i6 * u1, G.length()));
                        ArrayList Y = iu6.d0(i3).Y(charSequenceArr, i4, i4);
                        int i7 = i;
                        char c2 = c;
                        boolean z2 = i4;
                        int i8 = ceil;
                        CharSequence charSequence2 = G;
                        int i9 = i2;
                        int i10 = u1;
                        s67 s67Var2 = s67Var;
                        haa b = haa.b(charSequenceArr[c].toString(), j2, s67Var2, s67Var, null, true, null, null, null, z, i7, i9, null, false);
                        b.w = Y;
                        if (i5 == 0) {
                            b.O = 0L;
                        }
                        jaa.B(i3).q0(b);
                        G = charSequence2;
                        s67Var = s67Var2;
                        i = i7;
                        i2 = i9;
                        i5 = i6;
                        u1 = i10;
                        c = c2;
                        i4 = z2;
                        ceil = i8;
                    }
                    return;
                }
                return;
            case 1:
                Utilities.d.c(new e8a(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 2));
                return;
            default:
                hm.c3(new e8a(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                return;
        }
    }
}
