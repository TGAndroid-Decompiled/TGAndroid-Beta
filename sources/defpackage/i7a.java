package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class i7a extends ja {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public hnb l;
    public hnb m;
    public ugc n;
    public ugc o;
    public View p;

    public i7a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static i7a b(String str) {
        i7a i7aVar = new i7a(8, false);
        i7aVar.f = str;
        return i7aVar;
    }

    public static i7a c(TLRPC.User user, boolean z) {
        i7a i7aVar = new i7a(3, true);
        i7aVar.c = user;
        i7aVar.d = null;
        i7aVar.j = z;
        return i7aVar;
    }

    @Override
    public final boolean a(ja jaVar) {
        boolean z;
        boolean z2;
        if (this != jaVar) {
            if (i7a.class == jaVar.getClass()) {
                i7a i7aVar = (i7a) jaVar;
                if (this.j == i7aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, i7aVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (i7aVar.l == null) {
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
            if (obj != null && i7a.class == obj.getClass()) {
                i7a i7aVar = (i7a) obj;
                int i = this.a;
                if (i == i7aVar.a) {
                    if (i != -1 || this.k == i7aVar.k) {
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
                            TLRPC.User user2 = i7aVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = i7aVar.d;
                                if (inputPeer2 != null) {
                                    j2 = bh3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == i7aVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, i7aVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, i7aVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, i7aVar.f) && this.h == i7aVar.h && this.i == i7aVar.i)) {
                                        if (this.a != 10 || this.p == i7aVar.p) {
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
