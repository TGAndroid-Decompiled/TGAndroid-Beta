package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class rka extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public tld l;
    public tld m;
    public cge n;
    public cge o;
    public View p;

    public rka(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static rka b(String str) {
        rka rkaVar = new rka(8, false);
        rkaVar.f = str;
        return rkaVar;
    }

    public static rka c(TLRPC.User user, boolean z) {
        rka rkaVar = new rka(3, true);
        rkaVar.c = user;
        rkaVar.d = null;
        rkaVar.j = z;
        return rkaVar;
    }

    @Override
    public final boolean a(na naVar) {
        boolean z;
        boolean z2;
        if (this != naVar) {
            if (rka.class == naVar.getClass()) {
                rka rkaVar = (rka) naVar;
                if (this.j == rkaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, rkaVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (rkaVar.l == null) {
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
            if (obj != null && rka.class == obj.getClass()) {
                rka rkaVar = (rka) obj;
                int i = this.a;
                if (i == rkaVar.a) {
                    if (i != -1 || this.k == rkaVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = dm3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = rkaVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = rkaVar.d;
                                if (inputPeer2 != null) {
                                    j2 = dm3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == rkaVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, rkaVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, rkaVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, rkaVar.f) && this.h == rkaVar.h && this.i == rkaVar.i)) {
                                        if (this.a != 10 || this.p == rkaVar.p) {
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
