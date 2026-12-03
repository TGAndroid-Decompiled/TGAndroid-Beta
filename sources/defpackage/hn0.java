package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class hn0 extends ka {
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

    public static hn0 b(int i, TLRPC.Chat chat, boolean z) {
        ?? kaVar = new ka(9, false);
        kaVar.e = chat;
        kaVar.d = null;
        kaVar.g = z;
        kaVar.i = i;
        return kaVar;
    }

    public static hn0 c(CharSequence charSequence, boolean z) {
        ?? kaVar = new ka(7, false);
        kaVar.c = charSequence;
        kaVar.g = z;
        return kaVar;
    }

    public static hn0 d(TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption, int i, long j, boolean z, boolean z2) {
        ?? kaVar = new ka(17, z);
        kaVar.i = i;
        kaVar.h = j;
        kaVar.m = tL_starsGiveawayOption;
        kaVar.g = z2;
        return kaVar;
    }

    public static hn0 e(int i, int i2, ArrayList arrayList, boolean z) {
        boolean z2;
        if (i2 == i) {
            z2 = true;
        } else {
            z2 = false;
        }
        ?? kaVar = new ka(11, z2);
        kaVar.l = i;
        kaVar.g = z;
        kaVar.f = arrayList;
        return kaVar;
    }

    public static hn0 f(String str) {
        ?? kaVar = new ka(6, false);
        kaVar.c = str;
        return kaVar;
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
    public final boolean a(ka kaVar) {
        hn0 hn0Var;
        int i;
        int i2;
        if (this != kaVar) {
            if (hn0.class == kaVar.getClass() && (i = (hn0Var = (hn0) kaVar).a) == (i2 = this.a)) {
                if (i2 == 0) {
                    if (this.g == hn0Var.g) {
                        return true;
                    }
                    return false;
                } else if (i == 17) {
                    if (this.i == hn0Var.i && this.h == hn0Var.h && this.m == hn0Var.m && this.g == hn0Var.g && this.b == hn0Var.b) {
                        return true;
                    }
                    return false;
                } else if (i2 == 5) {
                    if (this.i == hn0Var.i && g(this.k, hn0Var.k)) {
                        return true;
                    }
                    return false;
                } else if (i2 == 13 && this.i == hn0Var.i && TextUtils.equals(this.c, hn0Var.c)) {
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
            if (obj != null && hn0.class == obj.getClass()) {
                hn0 hn0Var = (hn0) obj;
                int i = this.a;
                if (i == hn0Var.a) {
                    if (i != 0) {
                        if (i == 17) {
                            if (this.i == hn0Var.i && this.m == hn0Var.m) {
                                return true;
                            }
                            return false;
                        } else if (i == 5) {
                            return g(this.k, hn0Var.k);
                        } else {
                            if (i == 13) {
                                return TextUtils.equals(this.c, hn0Var.c);
                            }
                            if (this.e == hn0Var.e && this.f == hn0Var.f && this.d == hn0Var.d && this.m == hn0Var.m && this.g == hn0Var.g && this.i == hn0Var.i && this.j == hn0Var.j && this.h == hn0Var.h && this.l == hn0Var.l && TextUtils.equals(this.c, hn0Var.c)) {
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
