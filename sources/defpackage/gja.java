package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class gja extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public n0c l;
    public n0c m;
    public puc n;
    public puc o;
    public View p;

    public gja(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static gja b(String str) {
        gja gjaVar = new gja(8, false);
        gjaVar.f = str;
        return gjaVar;
    }

    public static gja c(TLRPC.User user, boolean z) {
        gja gjaVar = new gja(3, true);
        gjaVar.c = user;
        gjaVar.d = null;
        gjaVar.j = z;
        return gjaVar;
    }

    @Override
    public final boolean a(na naVar) {
        boolean z;
        boolean z2;
        if (this != naVar) {
            if (gja.class == naVar.getClass()) {
                gja gjaVar = (gja) naVar;
                if (this.j == gjaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, gjaVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (gjaVar.l == null) {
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
            if (obj != null && gja.class == obj.getClass()) {
                gja gjaVar = (gja) obj;
                int i = this.a;
                if (i == gjaVar.a) {
                    if (i != -1 || this.k == gjaVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = gl3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = gjaVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = gjaVar.d;
                                if (inputPeer2 != null) {
                                    j2 = gl3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == gjaVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, gjaVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, gjaVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, gjaVar.f) && this.h == gjaVar.h && this.i == gjaVar.i)) {
                                        if (this.a != 10 || this.p == gjaVar.p) {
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
