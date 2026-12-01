package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class um0 extends ja {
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

    public static um0 b(int i, TLRPC.Chat chat, boolean z) {
        ?? jaVar = new ja(9, false);
        jaVar.e = chat;
        jaVar.d = null;
        jaVar.g = z;
        jaVar.i = i;
        return jaVar;
    }

    public static um0 c(CharSequence charSequence, boolean z) {
        ?? jaVar = new ja(7, false);
        jaVar.c = charSequence;
        jaVar.g = z;
        return jaVar;
    }

    public static um0 d(TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption, int i, long j, boolean z, boolean z2) {
        ?? jaVar = new ja(17, z);
        jaVar.i = i;
        jaVar.h = j;
        jaVar.m = tL_starsGiveawayOption;
        jaVar.g = z2;
        return jaVar;
    }

    public static um0 e(int i, int i2, ArrayList arrayList, boolean z) {
        boolean z2;
        if (i2 == i) {
            z2 = true;
        } else {
            z2 = false;
        }
        ?? jaVar = new ja(11, z2);
        jaVar.l = i;
        jaVar.g = z;
        jaVar.f = arrayList;
        return jaVar;
    }

    public static um0 f(String str) {
        ?? jaVar = new ja(6, false);
        jaVar.c = str;
        return jaVar;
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
    public final boolean a(ja jaVar) {
        um0 um0Var;
        int i;
        int i2;
        if (this != jaVar) {
            if (um0.class == jaVar.getClass() && (i = (um0Var = (um0) jaVar).a) == (i2 = this.a)) {
                if (i2 == 0) {
                    if (this.g == um0Var.g) {
                        return true;
                    }
                    return false;
                } else if (i == 17) {
                    if (this.i == um0Var.i && this.h == um0Var.h && this.m == um0Var.m && this.g == um0Var.g && this.b == um0Var.b) {
                        return true;
                    }
                    return false;
                } else if (i2 == 5) {
                    if (this.i == um0Var.i && g(this.k, um0Var.k)) {
                        return true;
                    }
                    return false;
                } else if (i2 == 13 && this.i == um0Var.i && TextUtils.equals(this.c, um0Var.c)) {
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
            if (obj != null && um0.class == obj.getClass()) {
                um0 um0Var = (um0) obj;
                int i = this.a;
                if (i == um0Var.a) {
                    if (i != 0) {
                        if (i == 17) {
                            if (this.i == um0Var.i && this.m == um0Var.m) {
                                return true;
                            }
                            return false;
                        } else if (i == 5) {
                            return g(this.k, um0Var.k);
                        } else {
                            if (i == 13) {
                                return TextUtils.equals(this.c, um0Var.c);
                            }
                            if (this.e == um0Var.e && this.f == um0Var.f && this.d == um0Var.d && this.m == um0Var.m && this.g == um0Var.g && this.i == um0Var.i && this.j == um0Var.j && this.h == um0Var.h && this.l == um0Var.l && TextUtils.equals(this.c, um0Var.c)) {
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
