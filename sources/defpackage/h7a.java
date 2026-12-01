package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class h7a extends ja {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public gnb l;
    public gnb m;
    public rgc n;
    public rgc o;
    public View p;

    public h7a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static h7a b(String str) {
        h7a h7aVar = new h7a(8, false);
        h7aVar.f = str;
        return h7aVar;
    }

    public static h7a c(TLRPC.User user, boolean z) {
        h7a h7aVar = new h7a(3, true);
        h7aVar.c = user;
        h7aVar.d = null;
        h7aVar.j = z;
        return h7aVar;
    }

    @Override
    public final boolean a(ja jaVar) {
        boolean z;
        boolean z2;
        if (this != jaVar) {
            if (h7a.class == jaVar.getClass()) {
                h7a h7aVar = (h7a) jaVar;
                if (this.j == h7aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, h7aVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (h7aVar.l == null) {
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
            if (obj != null && h7a.class == obj.getClass()) {
                h7a h7aVar = (h7a) obj;
                int i = this.a;
                if (i == h7aVar.a) {
                    if (i != -1 || this.k == h7aVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = bh3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = h7aVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = h7aVar.d;
                                if (inputPeer2 != null) {
                                    j2 = bh3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == h7aVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, h7aVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, h7aVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, h7aVar.f) && this.h == h7aVar.h && this.i == h7aVar.i)) {
                                        if (this.a != 10 || this.p == h7aVar.p) {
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
