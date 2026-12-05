package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;
public final class ii4 extends ka {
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

    public static ii4 b(int i, String str, boolean z) {
        ?? kaVar = new ka(4, false);
        kaVar.k = i;
        kaVar.d = str;
        kaVar.l = z;
        return kaVar;
    }

    public static ii4 c(int i, String str, String str2, boolean z) {
        ?? kaVar = new ka(1, false);
        kaVar.g = z;
        kaVar.d = str;
        kaVar.i = str2;
        kaVar.j = i;
        return kaVar;
    }

    public static ii4 d(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            i = 3;
        } else {
            i = 6;
        }
        ?? kaVar = new ka(i, false);
        kaVar.d = str;
        return kaVar;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj != null && ii4.class == obj.getClass()) {
                ii4 ii4Var = (ii4) obj;
                int i = this.a;
                if (i == ii4Var.a) {
                    if (i == 11) {
                        if (!TextUtils.equals(this.d, ii4Var.d) || !TextUtils.equals(this.e, ii4Var.e)) {
                            return false;
                        }
                    } else if ((i != 0 && i != 1 && i != 3 && i != 4) || TextUtils.equals(this.d, ii4Var.d)) {
                        int i2 = this.a;
                        if (i2 == 0) {
                            if (this.f != ii4Var.f) {
                                return false;
                            }
                        } else if (i2 == 1) {
                            if (this.h != ii4Var.h || !TextUtils.equals(this.i, ii4Var.i) || this.j != ii4Var.j) {
                                return false;
                            }
                        } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = ii4Var.m)) {
                            if (TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                                boolean z = tL_exportedChatlistInvite3.revoked;
                                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = ii4Var.m;
                                if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != ii4Var.m.peers.size()) {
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
