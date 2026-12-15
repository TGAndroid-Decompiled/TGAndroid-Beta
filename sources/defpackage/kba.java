package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class kba extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public fsb l;
    public fsb m;
    public ulc n;
    public ulc o;
    public View p;

    public kba(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static kba b(String str) {
        kba kbaVar = new kba(8, false);
        kbaVar.f = str;
        return kbaVar;
    }

    public static kba c(TLRPC.User user, boolean z) {
        kba kbaVar = new kba(3, true);
        kbaVar.c = user;
        kbaVar.d = null;
        kbaVar.j = z;
        return kbaVar;
    }

    @Override
    public final boolean a(na naVar) {
        boolean z;
        boolean z2;
        if (this != naVar) {
            if (kba.class == naVar.getClass()) {
                kba kbaVar = (kba) naVar;
                if (this.j == kbaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, kbaVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (kbaVar.l == null) {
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
            if (obj != null && kba.class == obj.getClass()) {
                kba kbaVar = (kba) obj;
                int i = this.a;
                if (i == kbaVar.a) {
                    if (i != -1 || this.k == kbaVar.k) {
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
                            TLRPC.User user2 = kbaVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = kbaVar.d;
                                if (inputPeer2 != null) {
                                    j2 = si3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == kbaVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, kbaVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, kbaVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, kbaVar.f) && this.h == kbaVar.h && this.i == kbaVar.i)) {
                                        if (this.a != 10 || this.p == kbaVar.p) {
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
