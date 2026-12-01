package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class e7a extends ja {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public dnb l;
    public dnb m;
    public ogc n;
    public ogc o;
    public View p;

    public e7a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static e7a b(String str) {
        e7a e7aVar = new e7a(8, false);
        e7aVar.f = str;
        return e7aVar;
    }

    public static e7a c(TLRPC.User user, boolean z) {
        e7a e7aVar = new e7a(3, true);
        e7aVar.c = user;
        e7aVar.d = null;
        e7aVar.j = z;
        return e7aVar;
    }

    @Override
    public final boolean a(ja jaVar) {
        boolean z;
        boolean z2;
        if (this != jaVar) {
            if (e7a.class == jaVar.getClass()) {
                e7a e7aVar = (e7a) jaVar;
                if (this.j == e7aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, e7aVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (e7aVar.l == null) {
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
            if (obj != null && e7a.class == obj.getClass()) {
                e7a e7aVar = (e7a) obj;
                int i = this.a;
                if (i == e7aVar.a) {
                    if (i != -1 || this.k == e7aVar.k) {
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
                            TLRPC.User user2 = e7aVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = e7aVar.d;
                                if (inputPeer2 != null) {
                                    j2 = bh3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == e7aVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, e7aVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, e7aVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, e7aVar.f) && this.h == e7aVar.h && this.i == e7aVar.i)) {
                                        if (this.a != 10 || this.p == e7aVar.p) {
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
