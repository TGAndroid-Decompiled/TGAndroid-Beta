package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;
public final class ej4 extends na {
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
    public TL_chatlists.TL_exportedChatlistInvite m;

    public static ej4 b(int i, String str, boolean z) {
        ?? naVar = new na(4, false);
        naVar.k = i;
        naVar.d = str;
        naVar.l = z;
        return naVar;
    }

    public static ej4 c(int i, String str, String str2, boolean z) {
        ?? naVar = new na(1, false);
        naVar.g = z;
        naVar.d = str;
        naVar.i = str2;
        naVar.j = i;
        return naVar;
    }

    public static ej4 d(String str) {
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
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj != null && ej4.class == obj.getClass()) {
                ej4 ej4Var = (ej4) obj;
                int i = this.a;
                if (i == ej4Var.a) {
                    if (i == 11) {
                        if (!TextUtils.equals(this.d, ej4Var.d) || !TextUtils.equals(this.e, ej4Var.e)) {
                            return false;
                        }
                    } else if ((i != 0 && i != 1 && i != 3 && i != 4) || TextUtils.equals(this.d, ej4Var.d)) {
                        int i2 = this.a;
                        if (i2 == 0) {
                            if (this.f != ej4Var.f) {
                                return false;
                            }
                        } else if (i2 == 1) {
                            if (this.h != ej4Var.h || !TextUtils.equals(this.i, ej4Var.i) || this.j != ej4Var.j) {
                                return false;
                            }
                        } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = ej4Var.m)) {
                            if (TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                                boolean z = tL_exportedChatlistInvite3.revoked;
                                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = ej4Var.m;
                                if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != ej4Var.m.peers.size()) {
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
