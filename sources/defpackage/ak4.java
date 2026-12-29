package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;
public final class ak4 extends la {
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

    public static ak4 b(int i, String str, boolean z) {
        ?? laVar = new la(4, false);
        laVar.k = i;
        laVar.d = str;
        laVar.l = z;
        return laVar;
    }

    public static ak4 c(int i, String str, String str2, boolean z) {
        ?? laVar = new la(1, false);
        laVar.g = z;
        laVar.d = str;
        laVar.i = str2;
        laVar.j = i;
        return laVar;
    }

    public static ak4 d(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            i = 3;
        } else {
            i = 6;
        }
        ?? laVar = new la(i, false);
        laVar.d = str;
        return laVar;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj != null && ak4.class == obj.getClass()) {
                ak4 ak4Var = (ak4) obj;
                int i = this.a;
                if (i == ak4Var.a) {
                    if (i == 11) {
                        if (!TextUtils.equals(this.d, ak4Var.d) || !TextUtils.equals(this.e, ak4Var.e)) {
                            return false;
                        }
                    } else if ((i != 0 && i != 1 && i != 3 && i != 4) || TextUtils.equals(this.d, ak4Var.d)) {
                        int i2 = this.a;
                        if (i2 == 0) {
                            if (this.f != ak4Var.f) {
                                return false;
                            }
                        } else if (i2 == 1) {
                            if (this.h != ak4Var.h || !TextUtils.equals(this.i, ak4Var.i) || this.j != ak4Var.j) {
                                return false;
                            }
                        } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = ak4Var.m)) {
                            if (TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                                boolean z = tL_exportedChatlistInvite3.revoked;
                                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = ak4Var.m;
                                if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != ak4Var.m.peers.size()) {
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
