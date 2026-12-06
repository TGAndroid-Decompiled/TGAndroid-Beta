package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class mn0 extends ma {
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

    public static mn0 b(int i, TLRPC.Chat chat, boolean z) {
        ?? maVar = new ma(9, false);
        maVar.e = chat;
        maVar.d = null;
        maVar.g = z;
        maVar.i = i;
        return maVar;
    }

    public static mn0 c(CharSequence charSequence, boolean z) {
        ?? maVar = new ma(7, false);
        maVar.c = charSequence;
        maVar.g = z;
        return maVar;
    }

    public static mn0 d(TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption, int i, long j, boolean z, boolean z2) {
        ?? maVar = new ma(17, z);
        maVar.i = i;
        maVar.h = j;
        maVar.m = tL_starsGiveawayOption;
        maVar.g = z2;
        return maVar;
    }

    public static mn0 e(int i, int i2, ArrayList arrayList, boolean z) {
        boolean z2;
        if (i2 == i) {
            z2 = true;
        } else {
            z2 = false;
        }
        ?? maVar = new ma(11, z2);
        maVar.l = i;
        maVar.g = z;
        maVar.f = arrayList;
        return maVar;
    }

    public static mn0 f(String str) {
        ?? maVar = new ma(6, false);
        maVar.c = str;
        return maVar;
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
    public final boolean a(ma maVar) {
        mn0 mn0Var;
        int i;
        int i2;
        if (this != maVar) {
            if (mn0.class == maVar.getClass() && (i = (mn0Var = (mn0) maVar).a) == (i2 = this.a)) {
                if (i2 == 0) {
                    if (this.g == mn0Var.g) {
                        return true;
                    }
                    return false;
                } else if (i == 17) {
                    if (this.i == mn0Var.i && this.h == mn0Var.h && this.m == mn0Var.m && this.g == mn0Var.g && this.b == mn0Var.b) {
                        return true;
                    }
                    return false;
                } else if (i2 == 5) {
                    if (this.i == mn0Var.i && g(this.k, mn0Var.k)) {
                        return true;
                    }
                    return false;
                } else if (i2 == 13 && this.i == mn0Var.i && TextUtils.equals(this.c, mn0Var.c)) {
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
            if (obj != null && mn0.class == obj.getClass()) {
                mn0 mn0Var = (mn0) obj;
                int i = this.a;
                if (i == mn0Var.a) {
                    if (i != 0) {
                        if (i == 17) {
                            if (this.i == mn0Var.i && this.m == mn0Var.m) {
                                return true;
                            }
                            return false;
                        } else if (i == 5) {
                            return g(this.k, mn0Var.k);
                        } else {
                            if (i == 13) {
                                return TextUtils.equals(this.c, mn0Var.c);
                            }
                            if (this.e == mn0Var.e && this.f == mn0Var.f && this.d == mn0Var.d && this.m == mn0Var.m && this.g == mn0Var.g && this.i == mn0Var.i && this.j == mn0Var.j && this.h == mn0Var.h && this.l == mn0Var.l && TextUtils.equals(this.c, mn0Var.c)) {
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
