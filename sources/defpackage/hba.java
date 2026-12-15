package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class hba extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public yrb l;
    public yrb m;
    public nlc n;
    public nlc o;
    public View p;

    public hba(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static hba b(String str) {
        hba hbaVar = new hba(8, false);
        hbaVar.f = str;
        return hbaVar;
    }

    public static hba c(TLRPC.User user, boolean z) {
        hba hbaVar = new hba(3, true);
        hbaVar.c = user;
        hbaVar.d = null;
        hbaVar.j = z;
        return hbaVar;
    }

    @Override
    public final boolean a(na naVar) {
        boolean z;
        boolean z2;
        if (this != naVar) {
            if (hba.class == naVar.getClass()) {
                hba hbaVar = (hba) naVar;
                if (this.j == hbaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, hbaVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (hbaVar.l == null) {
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
            if (obj != null && hba.class == obj.getClass()) {
                hba hbaVar = (hba) obj;
                int i = this.a;
                if (i == hbaVar.a) {
                    if (i != -1 || this.k == hbaVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = ri3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = hbaVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = hbaVar.d;
                                if (inputPeer2 != null) {
                                    j2 = ri3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == hbaVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, hbaVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, hbaVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, hbaVar.f) && this.h == hbaVar.h && this.i == hbaVar.i)) {
                                        if (this.a != 10 || this.p == hbaVar.p) {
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
