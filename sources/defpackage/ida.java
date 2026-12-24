package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ida extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public sub l;
    public sub m;
    public poc n;
    public poc o;
    public View p;

    public ida(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static ida b(String str) {
        ida idaVar = new ida(8, false);
        idaVar.f = str;
        return idaVar;
    }

    public static ida c(TLRPC.User user, boolean z) {
        ida idaVar = new ida(3, true);
        idaVar.c = user;
        idaVar.d = null;
        idaVar.j = z;
        return idaVar;
    }

    @Override
    public final boolean a(na naVar) {
        boolean z;
        boolean z2;
        if (this != naVar) {
            if (ida.class == naVar.getClass()) {
                ida idaVar = (ida) naVar;
                if (this.j == idaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, idaVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (idaVar.l == null) {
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
            if (obj != null && ida.class == obj.getClass()) {
                ida idaVar = (ida) obj;
                int i = this.a;
                if (i == idaVar.a) {
                    if (i != -1 || this.k == idaVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = qi3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = idaVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = idaVar.d;
                                if (inputPeer2 != null) {
                                    j2 = qi3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == idaVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, idaVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, idaVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, idaVar.f) && this.h == idaVar.h && this.i == idaVar.i)) {
                                        if (this.a != 10 || this.p == idaVar.p) {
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
