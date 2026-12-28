package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
public final class jo0 extends la {
    public CharSequence c;
    public p5c d;
    public tub e;
    public Object f;
    public boolean g;
    public long h;
    public int i;
    public int j;
    public List k;
    public byte l;
    public TLObject m;

    public static jo0 b(int i, tub tubVar, boolean z) {
        ?? laVar = new la(9, false);
        laVar.e = tubVar;
        laVar.d = null;
        laVar.g = z;
        laVar.i = i;
        return laVar;
    }

    public static jo0 c(CharSequence charSequence, boolean z) {
        ?? laVar = new la(7, false);
        laVar.c = charSequence;
        laVar.g = z;
        return laVar;
    }

    public static jo0 d(mqc mqcVar, int i, long j, boolean z, boolean z2) {
        ?? laVar = new la(17, z);
        laVar.i = i;
        laVar.h = j;
        laVar.m = mqcVar;
        laVar.g = z2;
        return laVar;
    }

    public static jo0 e(int i, int i2, ArrayList arrayList, boolean z) {
        boolean z2;
        if (i2 == i) {
            z2 = true;
        } else {
            z2 = false;
        }
        ?? laVar = new la(11, z2);
        laVar.l = i;
        laVar.g = z;
        laVar.f = arrayList;
        return laVar;
    }

    public static jo0 f(String str) {
        ?? laVar = new la(6, false);
        laVar.c = str;
        return laVar;
    }

    public static boolean g(List list, List list2) {
        if (list == null) {
            if (list2 == null) {
                return true;
            }
        } else if (list2 == null || list.size() != list2.size()) {
            return false;
        } else {
            for (int i = 0; i < list.size(); i++) {
                if (((Integer) list.get(i)).intValue() != ((Integer) list2.get(i)).intValue()) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean a(la laVar) {
        jo0 jo0Var;
        int i;
        int i2;
        if (this != laVar) {
            if (jo0.class == laVar.getClass() && (i = (jo0Var = (jo0) laVar).a) == (i2 = this.a)) {
                if (i2 == 0) {
                    if (this.g == jo0Var.g) {
                        return true;
                    }
                    return false;
                } else if (i == 17) {
                    if (this.i == jo0Var.i && this.h == jo0Var.h && this.m == jo0Var.m && this.g == jo0Var.g && this.b == jo0Var.b) {
                        return true;
                    }
                    return false;
                } else if (i2 == 5) {
                    if (this.i == jo0Var.i && g(this.k, jo0Var.k)) {
                        return true;
                    }
                    return false;
                } else if (i2 == 13 && this.i == jo0Var.i && TextUtils.equals(this.c, jo0Var.c)) {
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && jo0.class == obj.getClass()) {
                jo0 jo0Var = (jo0) obj;
                int i = this.a;
                if (i == jo0Var.a) {
                    if (i != 0) {
                        if (i == 17) {
                            if (this.i == jo0Var.i && this.m == jo0Var.m) {
                                return true;
                            }
                            return false;
                        } else if (i == 5) {
                            return g(this.k, jo0Var.k);
                        } else {
                            if (i == 13) {
                                return TextUtils.equals(this.c, jo0Var.c);
                            }
                            if (this.e == jo0Var.e && this.f == jo0Var.f && this.d == jo0Var.d && this.m == jo0Var.m && this.g == jo0Var.g && this.i == jo0Var.i && this.j == jo0Var.j && this.h == jo0Var.h && this.l == jo0Var.l && TextUtils.equals(this.c, jo0Var.c)) {
                                return true;
                            }
                            return false;
                        }
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
