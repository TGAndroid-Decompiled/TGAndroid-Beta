package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class kaa extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public ahb l;
    public ahb m;
    public ekc n;
    public ekc o;
    public View p;

    public kaa(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static kaa b(String str) {
        kaa kaaVar = new kaa(8, false);
        kaaVar.f = str;
        return kaaVar;
    }

    public static kaa c(TLRPC.User user, boolean z) {
        kaa kaaVar = new kaa(3, true);
        kaaVar.c = user;
        kaaVar.d = null;
        kaaVar.j = z;
        return kaaVar;
    }

    @Override
    public final boolean a(na naVar) {
        boolean z;
        boolean z2;
        if (this != naVar) {
            if (kaa.class == naVar.getClass()) {
                kaa kaaVar = (kaa) naVar;
                if (this.j == kaaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, kaaVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (kaaVar.l == null) {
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
            if (obj != null && kaa.class == obj.getClass()) {
                kaa kaaVar = (kaa) obj;
                int i = this.a;
                if (i == kaaVar.a) {
                    if (i != -1 || this.k == kaaVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = gi3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = kaaVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = kaaVar.d;
                                if (inputPeer2 != null) {
                                    j2 = gi3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == kaaVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, kaaVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, kaaVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, kaaVar.f) && this.h == kaaVar.h && this.i == kaaVar.i)) {
                                        if (this.a != 10 || this.p == kaaVar.p) {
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
