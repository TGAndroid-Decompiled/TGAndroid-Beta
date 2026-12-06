package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;
public final class mi4 extends ma {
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

    public static mi4 b(int i, String str, boolean z) {
        ?? maVar = new ma(4, false);
        maVar.k = i;
        maVar.d = str;
        maVar.l = z;
        return maVar;
    }

    public static mi4 c(int i, String str, String str2, boolean z) {
        ?? maVar = new ma(1, false);
        maVar.g = z;
        maVar.d = str;
        maVar.i = str2;
        maVar.j = i;
        return maVar;
    }

    public static mi4 d(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            i = 3;
        } else {
            i = 6;
        }
        ?? maVar = new ma(i, false);
        maVar.d = str;
        return maVar;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj != null && mi4.class == obj.getClass()) {
                mi4 mi4Var = (mi4) obj;
                int i = this.a;
                if (i == mi4Var.a) {
                    if (i == 11) {
                        if (!TextUtils.equals(this.d, mi4Var.d) || !TextUtils.equals(this.e, mi4Var.e)) {
                            return false;
                        }
                    } else if ((i != 0 && i != 1 && i != 3 && i != 4) || TextUtils.equals(this.d, mi4Var.d)) {
                        int i2 = this.a;
                        if (i2 == 0) {
                            if (this.f != mi4Var.f) {
                                return false;
                            }
                        } else if (i2 == 1) {
                            if (this.h != mi4Var.h || !TextUtils.equals(this.i, mi4Var.i) || this.j != mi4Var.j) {
                                return false;
                            }
                        } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = mi4Var.m)) {
                            if (TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                                boolean z = tL_exportedChatlistInvite3.revoked;
                                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = mi4Var.m;
                                if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != mi4Var.m.peers.size()) {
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
