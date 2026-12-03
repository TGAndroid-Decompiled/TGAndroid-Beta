package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class ad7 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final Serializable c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public ad7(ne4 ne4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, hg4 hg4Var) {
        this.e = ne4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = hg4Var;
    }

    @Override
    public final void run() {
        hg4 hg4Var;
        hg4 hg4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        LinearLayout linearLayout;
        int i = 0;
        switch (this.a) {
            case 0:
                ah7 ah7Var = (ah7) this.e;
                w44 w44Var = (e) this.f;
                k11 k11Var = (k11) this.h;
                boolean[] zArr = (boolean[]) this.n;
                TLRPC.User user = (TLRPC.User) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.s;
                if (w44Var == null) {
                    w44Var = LaunchActivity.S();
                }
                if (w44Var != null) {
                    if (k11Var != null) {
                        k11Var.b();
                    }
                    if (!zArr[0]) {
                        String E1 = ah7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            ah7.g5(E1, w44Var);
                            return;
                        } else if (user.bot_has_main_app) {
                            long j = user.id;
                            if (w44Var instanceof cw1) {
                                j = ((cw1) w44Var).a();
                            } else if (w44Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) w44Var).a();
                            }
                            if (w44Var.getParentLayout() instanceof ActionBarLayout) {
                                w44Var = ((ActionBarLayout) w44Var.getParentLayout()).getSheetFragment();
                            }
                            pl.v1(w44Var.getFragmentView());
                            x5d b = x5d.b(ah7Var.currentAccount, j, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().l(b) == null) {
                                vx0 vx0Var = new vx0(w44Var.getContext(), w44Var.getResourceProvider());
                                vx0Var.B(true);
                                vx0Var.C0 = false;
                                vx0Var.m0 = w44Var.getParentActivity();
                                vx0Var.x(w44Var, b);
                                vx0Var.show();
                                return;
                            }
                            return;
                        } else {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (w44Var.getParentLayout() instanceof ActionBarLayout) {
                                    w44Var = ((ActionBarLayout) w44Var.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                pl.v1(w44Var.getFragmentView());
                                int i2 = ah7Var.currentAccount;
                                long j2 = user.id;
                                x5d b2 = x5d.b(i2, j2, j2, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity2 = LaunchActivity.H1;
                                if (launchActivity2 == null || launchActivity2.O() == null || LaunchActivity.H1.O().l(b2) == null) {
                                    vx0 vx0Var2 = new vx0(w44Var.getContext(), w44Var.getResourceProvider());
                                    vx0Var2.B(false);
                                    vx0Var2.C0 = true;
                                    vx0Var2.m0 = w44Var.getParentActivity();
                                    vx0Var2.x(w44Var, b2);
                                    vx0Var2.show();
                                    return;
                                }
                                return;
                            }
                            w44Var.presentFragment(cw1.ga(user.id));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                ne4 ne4Var = (ne4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                hg4 hg4Var3 = (hg4) this.s;
                qe4 qe4Var = ne4Var.d;
                if (z3) {
                    qe4Var.n.remove(str3);
                } else {
                    qe4Var.h.remove(str3);
                }
                qe4 qe4Var2 = ne4Var.d;
                if (z4) {
                    int i3 = qe4Var2.s - 1;
                    qe4Var2.s = i3;
                    if (i3 < 1 && (hg4Var2 = (hg4) qe4Var2.f.poll()) != null) {
                        ne4Var.d.s++;
                        hg4Var2.c();
                    }
                } else {
                    int i4 = qe4Var2.r - 1;
                    qe4Var2.r = i4;
                    if (i4 < 1 && (hg4Var = (hg4) qe4Var2.e.poll()) != null) {
                        ne4Var.d.r++;
                        hg4Var.c();
                    }
                }
                nq5 nq5Var = ne4Var.d.F;
                if (nq5Var != null) {
                    Utilities.d.b(new zs0(nq5Var, nq5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, hg4Var3.t));
                    return;
                }
                return;
            case 2:
                gr7 gr7Var = (gr7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                vh7 vh7Var = (vh7) this.f;
                String str4 = (String) this.c;
                u87 u87Var = (u87) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                oa6 oa6Var = (oa6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    vh7Var.run();
                    l11.p(str4);
                    return;
                } else if (!gr7Var.c(u87Var, characterStyle)) {
                    gr7Var.f(oa6Var, u87Var, arrayList, characterStyle, true);
                    return;
                } else {
                    return;
                }
            default:
                b68 b68Var = (b68) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                u48 u48Var = (u48) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                r48 r48Var = (r48) this.s;
                String str5 = null;
                if (tL_error != null) {
                    if (u48Var != null) {
                        String str6 = tL_error.text;
                        u48Var.b.A1();
                    }
                    b68Var.P1(qf6.M0(2131689472, null), tL_error.text);
                    return;
                }
                if (z7) {
                    if (tL_secureRequiredType != null) {
                        b68Var.K1(tL_secureRequiredType);
                    } else {
                        b68Var.K1(tL_secureRequiredType2);
                    }
                } else {
                    if (z8) {
                        b68Var.K1(tL_secureRequiredType2);
                    }
                    b68Var.K1(tL_secureRequiredType);
                }
                if (b68Var.b == 8) {
                    a68 a68Var = (a68) b68Var.r1.remove(tL_secureRequiredType2);
                    if (a68Var != null) {
                        b68Var.d0.removeView(a68Var);
                        View childAt = b68Var.d0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof a68) {
                            ((a68) childAt).setNeedDivider(false);
                        }
                    }
                    b68Var.U1();
                } else {
                    if (tL_secureRequiredType != null && arrayList2 != null && arrayList2.size() > 1) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) arrayList2.get(i5);
                                TLRPC.TL_secureValue l1 = b68Var.l1(tL_secureRequiredType3, false);
                                if (l1 != null) {
                                    TLRPC.TL_secureData tL_secureData2 = l1.data;
                                    if (tL_secureData2 != null) {
                                        str = b68.a1(tL_secureData2.data, b68Var.b1(tL_secureData2.secret, tL_secureData2.data_hash), l1.data.data_hash);
                                    } else {
                                        str = null;
                                    }
                                    tL_secureRequiredType = tL_secureRequiredType3;
                                } else {
                                    i5++;
                                }
                            } else {
                                str = null;
                            }
                        }
                        if (tL_secureRequiredType == null) {
                            tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList2.get(0);
                        }
                    } else {
                        str = null;
                    }
                    if (z8) {
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        b68Var.O1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, i);
                    } else {
                        String str7 = str;
                        TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                        TLRPC.TL_secureValue l12 = b68Var.l1(tL_secureRequiredType2, false);
                        if (l12 != null && (tL_secureData = l12.data) != null) {
                            str5 = b68.a1(tL_secureData.data, b68Var.b1(tL_secureData.secret, tL_secureData.data_hash), l12.data.data_hash);
                        }
                        String str8 = str5;
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        b68Var.O1(tL_secureRequiredType2, null, str8, tL_secureRequiredType4, str7, z7, i);
                    }
                }
                if (r48Var != null) {
                    r48Var.run();
                    return;
                }
                return;
        }
    }

    public ad7(ah7 ah7Var, e eVar, k11 k11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = ah7Var;
        this.f = eVar;
        this.h = k11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public ad7(gr7 gr7Var, boolean z, boolean z2, vh7 vh7Var, Activity activity, String str, u87 u87Var, CharacterStyle characterStyle, oa6 oa6Var, ArrayList arrayList) {
        this.e = gr7Var;
        this.b = z;
        this.d = z2;
        this.f = vh7Var;
        this.c = str;
        this.h = u87Var;
        this.n = characterStyle;
        this.r = oa6Var;
        this.s = arrayList;
    }

    public ad7(b68 b68Var, TLRPC.TL_error tL_error, u48 u48Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, r48 r48Var) {
        this.e = b68Var;
        this.f = tL_error;
        this.h = u48Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = r48Var;
    }
}
