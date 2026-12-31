package defpackage;

import android.text.TextUtils;
import android.view.View;
public final class th4 extends na {
    public View.OnClickListener c;
    public String d;
    public String e;
    public boolean f;
    public boolean g;
    public long h;
    public String i;
    public short j;
    public int k;
    public boolean l;
    public oxb m;

    public static th4 b(int i, String str, boolean z) {
        ?? naVar = new na(4, false);
        naVar.k = i;
        naVar.d = str;
        naVar.l = z;
        return naVar;
    }

    public static th4 c(int i, String str, String str2, boolean z) {
        ?? naVar = new na(1, false);
        naVar.g = z;
        naVar.d = str;
        naVar.i = str2;
        naVar.j = i;
        return naVar;
    }

    public static th4 d(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            i = 3;
        } else {
            i = 6;
        }
        ?? naVar = new na(i, false);
        naVar.d = str;
        return naVar;
    }

    public final boolean equals(Object obj) {
        oxb oxbVar;
        oxb oxbVar2;
        if (this != obj) {
            if (obj != null && th4.class == obj.getClass()) {
                th4 th4Var = (th4) obj;
                int i = this.a;
                if (i == th4Var.a) {
                    if (i == 11) {
                        if (!TextUtils.equals(this.d, th4Var.d) || !TextUtils.equals(this.e, th4Var.e)) {
                            return false;
                        }
                    } else if ((i != 0 && i != 1 && i != 3 && i != 4) || TextUtils.equals(this.d, th4Var.d)) {
                        int i2 = this.a;
                        if (i2 == 0) {
                            if (this.f != th4Var.f) {
                                return false;
                            }
                        } else if (i2 == 1) {
                            if (this.h != th4Var.h || !TextUtils.equals(this.i, th4Var.i) || this.j != th4Var.j) {
                                return false;
                            }
                        } else if (i2 == 7 && (oxbVar = this.m) != (oxbVar2 = th4Var.m)) {
                            if (TextUtils.equals(oxbVar.url, oxbVar2.url)) {
                                oxb oxbVar3 = this.m;
                                boolean z = oxbVar3.revoked;
                                oxb oxbVar4 = th4Var.m;
                                if (z != oxbVar4.revoked || !TextUtils.equals(oxbVar3.title, oxbVar4.title) || this.m.peers.size() != th4Var.m.peers.size()) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        }
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }
}
