package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class e9a extends ka {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public npb l;
    public npb m;
    public ejc n;
    public ejc o;
    public View p;

    public e9a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static e9a b(String str) {
        e9a e9aVar = new e9a(8, false);
        e9aVar.f = str;
        return e9aVar;
    }

    public static e9a c(TLRPC.User user, boolean z) {
        e9a e9aVar = new e9a(3, true);
        e9aVar.c = user;
        e9aVar.d = null;
        e9aVar.j = z;
        return e9aVar;
    }

    @Override
    public final boolean a(ka kaVar) {
        boolean z;
        boolean z2;
        if (this != kaVar) {
            if (e9a.class == kaVar.getClass()) {
                e9a e9aVar = (e9a) kaVar;
                if (this.j == e9aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, e9aVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (e9aVar.l == null) {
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
            if (obj != null && e9a.class == obj.getClass()) {
                e9a e9aVar = (e9a) obj;
                int i = this.a;
                if (i == e9aVar.a) {
                    if (i != -1 || this.k == e9aVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = uh3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = e9aVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = e9aVar.d;
                                if (inputPeer2 != null) {
                                    j2 = uh3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == e9aVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, e9aVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, e9aVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, e9aVar.f) && this.h == e9aVar.h && this.i == e9aVar.i)) {
                                        if (this.a != 10 || this.p == e9aVar.p) {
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
