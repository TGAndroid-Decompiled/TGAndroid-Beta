package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class caa extends ma {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public tib l;
    public tib m;
    public ujc n;
    public ujc o;
    public View p;

    public caa(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static caa b(String str) {
        caa caaVar = new caa(8, false);
        caaVar.f = str;
        return caaVar;
    }

    public static caa c(TLRPC.User user, boolean z) {
        caa caaVar = new caa(3, true);
        caaVar.c = user;
        caaVar.d = null;
        caaVar.j = z;
        return caaVar;
    }

    @Override
    public final boolean a(ma maVar) {
        boolean z;
        boolean z2;
        if (this != maVar) {
            if (caa.class == maVar.getClass()) {
                caa caaVar = (caa) maVar;
                if (this.j == caaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, caaVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (caaVar.l == null) {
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
            if (obj != null && caa.class == obj.getClass()) {
                caa caaVar = (caa) obj;
                int i = this.a;
                if (i == caaVar.a) {
                    if (i != -1 || this.k == caaVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = fi3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = caaVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = caaVar.d;
                                if (inputPeer2 != null) {
                                    j2 = fi3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == caaVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, caaVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, caaVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, caaVar.f) && this.h == caaVar.h && this.i == caaVar.i)) {
                                        if (this.a != 10 || this.p == caaVar.p) {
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
