package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class e6a extends ka {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public anb l;
    public anb m;
    public mfc n;
    public mfc o;
    public View p;

    public e6a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static e6a b(String str) {
        e6a e6aVar = new e6a(8, false);
        e6aVar.f = str;
        return e6aVar;
    }

    public static e6a c(TLRPC.User user, boolean z) {
        e6a e6aVar = new e6a(3, true);
        e6aVar.c = user;
        e6aVar.d = null;
        e6aVar.j = z;
        return e6aVar;
    }

    @Override
    public final boolean a(ka kaVar) {
        boolean z;
        boolean z2;
        if (this != kaVar) {
            if (e6a.class == kaVar.getClass()) {
                e6a e6aVar = (e6a) kaVar;
                if (this.j == e6aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, e6aVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (e6aVar.l == null) {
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
            if (obj != null && e6a.class == obj.getClass()) {
                e6a e6aVar = (e6a) obj;
                int i = this.a;
                if (i == e6aVar.a) {
                    if (i != -1 || this.k == e6aVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = ig3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = e6aVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = e6aVar.d;
                                if (inputPeer2 != null) {
                                    j2 = ig3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == e6aVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, e6aVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, e6aVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, e6aVar.f) && this.h == e6aVar.h && this.i == e6aVar.i)) {
                                        if (this.a != 10 || this.p == e6aVar.p) {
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
