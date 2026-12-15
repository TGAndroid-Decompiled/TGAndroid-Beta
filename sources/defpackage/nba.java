package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class nba extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public msb l;
    public msb m;
    public zlc n;
    public zlc o;
    public View p;

    public nba(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static nba b(String str) {
        nba nbaVar = new nba(8, false);
        nbaVar.f = str;
        return nbaVar;
    }

    public static nba c(TLRPC.User user, boolean z) {
        nba nbaVar = new nba(3, true);
        nbaVar.c = user;
        nbaVar.d = null;
        nbaVar.j = z;
        return nbaVar;
    }

    @Override
    public final boolean a(na naVar) {
        boolean z;
        boolean z2;
        if (this != naVar) {
            if (nba.class == naVar.getClass()) {
                nba nbaVar = (nba) naVar;
                if (this.j == nbaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, nbaVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (nbaVar.l == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z != z2) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        long j;
        if (this != obj) {
            if (obj != null && nba.class == obj.getClass()) {
                nba nbaVar = (nba) obj;
                int i = this.a;
                if (i == nbaVar.a) {
                    if (i != -1 || this.k == nbaVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = si3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = nbaVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = nbaVar.d;
                                if (inputPeer2 != null) {
                                    j2 = si3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == nbaVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, nbaVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, nbaVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, nbaVar.f) && this.h == nbaVar.h && this.i == nbaVar.i)) {
                                        if (this.a != 10 || this.p == nbaVar.p) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
