package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class e5a extends ka {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public jmb l;
    public jmb m;
    public qec n;
    public qec o;
    public View p;

    public e5a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static e5a b(String str) {
        e5a e5aVar = new e5a(8, false);
        e5aVar.f = str;
        return e5aVar;
    }

    public static e5a c(TLRPC.User user, boolean z) {
        e5a e5aVar = new e5a(3, true);
        e5aVar.c = user;
        e5aVar.d = null;
        e5aVar.j = z;
        return e5aVar;
    }

    @Override
    public final boolean a(ka kaVar) {
        boolean z;
        boolean z2;
        if (this != kaVar) {
            if (e5a.class == kaVar.getClass()) {
                e5a e5aVar = (e5a) kaVar;
                if (this.j == e5aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, e5aVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (e5aVar.l == null) {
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
            if (obj != null && e5a.class == obj.getClass()) {
                e5a e5aVar = (e5a) obj;
                int i = this.a;
                if (i == e5aVar.a) {
                    if (i != -1 || this.k == e5aVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = fh3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = e5aVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = e5aVar.d;
                                if (inputPeer2 != null) {
                                    j2 = fh3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == e5aVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, e5aVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, e5aVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, e5aVar.f) && this.h == e5aVar.h && this.i == e5aVar.i)) {
                                        if (this.a != 10 || this.p == e5aVar.p) {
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
