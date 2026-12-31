package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class nz7 {
    public final byte a;
    public final int b;
    public final boolean c;
    public final int d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public long i;
    public final int j;
    public boolean k;
    public final String l;
    public final int m;

    public nz7(int i, int i2, boolean z, int i3, long j, long j2, long j3, long j4, int i4, String str, int i5) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = i3;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
        this.j = i4;
        this.l = TextUtils.isEmpty(str) ? null : str;
        this.m = i5;
    }

    public static String a(pbd pbdVar) {
        if (pbdVar instanceof vbd) {
            return ((vbd) pbdVar).counterparty_address;
        }
        if (pbdVar instanceof tbd) {
            return ((tbd) pbdVar).counterparty_address;
        }
        if (pbdVar instanceof ubd) {
            return ((ubd) pbdVar).counterparty_address;
        }
        if (pbdVar instanceof wbd) {
            return ((wbd) pbdVar).counterparty_address;
        }
        if (pbdVar instanceof xbd) {
            return ((xbd) pbdVar).counterparty_address;
        }
        return null;
    }

    public static defpackage.nz7 c(org.telegram.tgnet.tl.TL_wallet.walletTransaction r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz7.c(org.telegram.tgnet.tl.TL_wallet$walletTransaction):nz7");
    }

    public static nz7 d(int i, TL_wallet.walletTransaction wallettransaction, long j, long j2, long j3, String str) {
        long j4;
        long j5 = wallettransaction.amount;
        if (j5 != 0) {
            j4 = Math.abs(j5);
        } else {
            j4 = j;
        }
        return new nz7(i, 2131232882, true, 0, j4, j2, 0L, j3, 0, str, 2131742425);
    }

    public static SpannableStringBuilder f(int i, long j) {
        return n2b.j1(true, rf6.a0(null, null, i, "⭐️ " + c.u(j, false)), 0.7f, null);
    }

    public final CharSequence b() {
        byte b = this.a;
        long j = this.e;
        long j2 = this.f;
        switch (b) {
            case 0:
                if (j2 == 0) {
                    j2 = Math.abs(j);
                }
                return f(2131742466, j2);
            case 1:
                if (j != 0) {
                    j2 = Math.abs(j);
                }
                return f(2131742455, j2);
            case 2:
                return f(2131742465, Math.abs(j));
            case 3:
                if (j2 != 0) {
                    return f(2131742459, j2);
                }
                return rf6.M0(2131742460, null);
            case 4:
                return rf6.M0(2131742458, null);
            case 5:
                return rf6.M0(2131742461, null);
            case 6:
                return rf6.M0(2131742464, null);
            case 7:
                return rf6.M0(2131742463, null);
            case 8:
                return rf6.M0(2131742462, null);
            case 9:
                return f(2131742457, j2);
            default:
                return "";
        }
    }

    public final String e() {
        switch (this.a) {
            case 0:
                return rf6.M0(2131742452, null);
            case 1:
                return rf6.M0(2131742449, null);
            case 2:
                return rf6.M0(2131742454, null);
            case 3:
                return rf6.M0(2131742451, null);
            case 4:
                return rf6.M0(2131742450, null);
            case 5:
                return rf6.M0(2131742461, null);
            case 6:
                return rf6.M0(2131742464, null);
            case 7:
                return rf6.M0(2131742463, null);
            case 8:
                return rf6.M0(2131742462, null);
            case 9:
                return rf6.M0(2131742453, null);
            default:
                return "";
        }
    }
}
