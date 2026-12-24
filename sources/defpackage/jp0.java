package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class jp0 extends na {
    public CharSequence c;
    public TLRPC.InputPeer d;
    public TLRPC.Chat e;
    public Object f;
    public boolean g;
    public long h;
    public int i;
    public int j;
    public List k;
    public byte l;
    public TLObject m;

    public static jp0 b(int i, TLRPC.Chat chat, boolean z) {
        ?? naVar = new na(9, false);
        naVar.e = chat;
        naVar.d = null;
        naVar.g = z;
        naVar.i = i;
        return naVar;
    }

    public static jp0 c(CharSequence charSequence, boolean z) {
        ?? naVar = new na(7, false);
        naVar.c = charSequence;
        naVar.g = z;
        return naVar;
    }

    public static jp0 d(TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption, int i, long j, boolean z, boolean z2) {
        ?? naVar = new na(17, z);
        naVar.i = i;
        naVar.h = j;
        naVar.m = tL_starsGiveawayOption;
        naVar.g = z2;
        return naVar;
    }

    public static jp0 e(int i, int i2, ArrayList arrayList, boolean z) {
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

    public static jp0 f(String str) {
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
        jp0 jp0Var;
        int i;
        int i2;
        if (this != naVar) {
            if (jp0.class == naVar.getClass() && (i = (jp0Var = (jp0) naVar).a) == (i2 = this.a)) {
                if (i2 == 0) {
                    if (this.g == jp0Var.g) {
                        return true;
                    }
                    return false;
                } else if (i == 17) {
                    if (this.i == jp0Var.i && this.h == jp0Var.h && this.m == jp0Var.m && this.g == jp0Var.g && this.b == jp0Var.b) {
                        return true;
                    }
                    return false;
                } else if (i2 == 5) {
                    if (this.i == jp0Var.i && g(this.k, jp0Var.k)) {
                        return true;
                    }
                    return false;
                } else if (i2 == 13 && this.i == jp0Var.i && TextUtils.equals(this.c, jp0Var.c)) {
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
            if (obj != null && jp0.class == obj.getClass()) {
                jp0 jp0Var = (jp0) obj;
                int i = this.a;
                if (i == jp0Var.a) {
                    if (i != 0) {
                        if (i == 17) {
                            if (this.i == jp0Var.i && this.m == jp0Var.m) {
                                return true;
                            }
                            return false;
                        } else if (i == 5) {
                            return g(this.k, jp0Var.k);
                        } else {
                            if (i == 13) {
                                return TextUtils.equals(this.c, jp0Var.c);
                            }
                            if (this.e == jp0Var.e && this.f == jp0Var.f && this.d == jp0Var.d && this.m == jp0Var.m && this.g == jp0Var.g && this.i == jp0Var.i && this.j == jp0Var.j && this.h == jp0Var.h && this.l == jp0Var.l && TextUtils.equals(this.c, jp0Var.c)) {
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
