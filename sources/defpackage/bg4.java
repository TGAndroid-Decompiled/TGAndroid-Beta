package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;
public final class bg4 extends ja {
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

    public static bg4 b(int i, String str, boolean z) {
        ?? jaVar = new ja(4, false);
        jaVar.k = i;
        jaVar.d = str;
        jaVar.l = z;
        return jaVar;
    }

    public static bg4 c(int i, String str, String str2, boolean z) {
        ?? jaVar = new ja(1, false);
        jaVar.g = z;
        jaVar.d = str;
        jaVar.i = str2;
        jaVar.j = i;
        return jaVar;
    }

    public static bg4 d(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            i = 3;
        } else {
            i = 6;
        }
        ?? jaVar = new ja(i, false);
        jaVar.d = str;
        return jaVar;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj != null && bg4.class == obj.getClass()) {
                bg4 bg4Var = (bg4) obj;
                int i = this.a;
                if (i == bg4Var.a) {
                    if (i == 11) {
                        if (!TextUtils.equals(this.d, bg4Var.d) || !TextUtils.equals(this.e, bg4Var.e)) {
                            return false;
                        }
                    } else if ((i != 0 && i != 1 && i != 3 && i != 4) || TextUtils.equals(this.d, bg4Var.d)) {
                        int i2 = this.a;
                        if (i2 == 0) {
                            if (this.f != bg4Var.f) {
                                return false;
                            }
                        } else if (i2 == 1) {
                            if (this.h != bg4Var.h || !TextUtils.equals(this.i, bg4Var.i) || this.j != bg4Var.j) {
                                return false;
                            }
                        } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = bg4Var.m)) {
                            if (TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                                boolean z = tL_exportedChatlistInvite3.revoked;
                                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = bg4Var.m;
                                if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != bg4Var.m.peers.size()) {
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
