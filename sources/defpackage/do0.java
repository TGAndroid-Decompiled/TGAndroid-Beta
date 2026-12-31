package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
public final class do0 extends na {
    public CharSequence c;
    public h4c d;
    public iqb e;
    public Object f;
    public boolean g;
    public long h;
    public int i;
    public int j;
    public List k;
    public byte l;
    public TLObject m;

    public static do0 b(int i, iqb iqbVar, boolean z) {
        ?? naVar = new na(9, false);
        naVar.e = iqbVar;
        naVar.d = null;
        naVar.g = z;
        naVar.i = i;
        return naVar;
    }

    public static do0 c(CharSequence charSequence, boolean z) {
        ?? naVar = new na(7, false);
        naVar.c = charSequence;
        naVar.g = z;
        return naVar;
    }

    public static do0 d(byc bycVar, int i, long j, boolean z, boolean z2) {
        ?? naVar = new na(17, z);
        naVar.i = i;
        naVar.h = j;
        naVar.m = bycVar;
        naVar.g = z2;
        return naVar;
    }

    public static do0 e(int i, int i2, ArrayList arrayList, boolean z) {
        boolean z2;
        if (i2 == i) {
            z2 = true;
        } else {
            z2 = false;
        }
        ?? naVar = new na(11, z2);
        naVar.l = i;
        naVar.g = z;
        naVar.f = arrayList;
        return naVar;
    }

    public static do0 f(String str) {
        ?? naVar = new na(6, false);
        naVar.c = str;
        return naVar;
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
    public final boolean a(na naVar) {
        do0 do0Var;
        int i;
        int i2;
        if (this != naVar) {
            if (do0.class == naVar.getClass() && (i = (do0Var = (do0) naVar).a) == (i2 = this.a)) {
                if (i2 == 0) {
                    if (this.g == do0Var.g) {
                        return true;
                    }
                    return false;
                } else if (i == 17) {
                    if (this.i == do0Var.i && this.h == do0Var.h && this.m == do0Var.m && this.g == do0Var.g && this.b == do0Var.b) {
                        return true;
                    }
                    return false;
                } else if (i2 == 5) {
                    if (this.i == do0Var.i && g(this.k, do0Var.k)) {
                        return true;
                    }
                    return false;
                } else if (i2 == 13 && this.i == do0Var.i && TextUtils.equals(this.c, do0Var.c)) {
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
            if (obj != null && do0.class == obj.getClass()) {
                do0 do0Var = (do0) obj;
                int i = this.a;
                if (i == do0Var.a) {
                    if (i != 0) {
                        if (i == 17) {
                            if (this.i == do0Var.i && this.m == do0Var.m) {
                                return true;
                            }
                            return false;
                        } else if (i == 5) {
                            return g(this.k, do0Var.k);
                        } else {
                            if (i == 13) {
                                return TextUtils.equals(this.c, do0Var.c);
                            }
                            if (this.e == do0Var.e && this.f == do0Var.f && this.d == do0Var.d && this.m == do0Var.m && this.g == do0Var.g && this.i == do0Var.i && this.j == do0Var.j && this.h == do0Var.h && this.l == do0Var.l && TextUtils.equals(this.c, do0Var.c)) {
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
