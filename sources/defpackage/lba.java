package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class lba extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public jsb l;
    public jsb m;
    public wlc n;
    public wlc o;
    public View p;

    public lba(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static lba b(String str) {
        lba lbaVar = new lba(8, false);
        lbaVar.f = str;
        return lbaVar;
    }

    public static lba c(TLRPC.User user, boolean z) {
        lba lbaVar = new lba(3, true);
        lbaVar.c = user;
        lbaVar.d = null;
        lbaVar.j = z;
        return lbaVar;
    }

    @Override
    public final boolean a(na naVar) {
        boolean z;
        boolean z2;
        if (this != naVar) {
            if (lba.class == naVar.getClass()) {
                lba lbaVar = (lba) naVar;
                if (this.j == lbaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, lbaVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (lbaVar.l == null) {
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
            if (obj != null && lba.class == obj.getClass()) {
                lba lbaVar = (lba) obj;
                int i = this.a;
                if (i == lbaVar.a) {
                    if (i != -1 || this.k == lbaVar.k) {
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
                            TLRPC.User user2 = lbaVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = lbaVar.d;
                                if (inputPeer2 != null) {
                                    j2 = si3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == lbaVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, lbaVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, lbaVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, lbaVar.f) && this.h == lbaVar.h && this.i == lbaVar.i)) {
                                        if (this.a != 10 || this.p == lbaVar.p) {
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
