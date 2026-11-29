package defpackage;

import android.text.TextUtils;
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
public final class eb7 implements Runnable {
    public final byte a = 2;
    public final boolean b;
    public final Serializable c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public eb7(xc4 xc4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, qe4 qe4Var) {
        this.e = xc4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = qe4Var;
    }

    @Override
    public final void run() {
        qe4 qe4Var;
        qe4 qe4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        LinearLayout linearLayout;
        int i = 0;
        switch (this.a) {
            case 0:
                ye7 ye7Var = (ye7) this.e;
                x34 x34Var = (e) this.f;
                l11 l11Var = (l11) this.h;
                boolean[] zArr = (boolean[]) this.n;
                TLRPC.User user = (TLRPC.User) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.s;
                if (x34Var == null) {
                    x34Var = LaunchActivity.S();
                }
                if (x34Var != null) {
                    if (l11Var != null) {
                        l11Var.b();
                    }
                    if (!zArr[0]) {
                        String F1 = ye7Var.F1(user.restriction_reason);
                        if (!TextUtils.isEmpty(F1)) {
                            ye7.g5(F1, x34Var);
                            return;
                        } else if (user.bot_has_main_app) {
                            long j = user.id;
                            if (x34Var instanceof zv1) {
                                j = ((zv1) x34Var).a();
                            } else if (x34Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) x34Var).a();
                            }
                            if (x34Var.getParentLayout() instanceof ActionBarLayout) {
                                x34Var = ((ActionBarLayout) x34Var.getParentLayout()).getSheetFragment();
                            }
                            hm.t1(x34Var.getFragmentView());
                            n2d b = n2d.b(ye7Var.currentAccount, j, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().l(b) == null) {
                                wx0 wx0Var = new wx0(x34Var.getContext(), x34Var.getResourceProvider());
                                wx0Var.B(true);
                                wx0Var.C0 = false;
                                wx0Var.m0 = x34Var.getParentActivity();
                                wx0Var.x(x34Var, b);
                                wx0Var.show();
                                return;
                            }
                            return;
                        } else {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (x34Var.getParentLayout() instanceof ActionBarLayout) {
                                    x34Var = ((ActionBarLayout) x34Var.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                hm.t1(x34Var.getFragmentView());
                                int i2 = ye7Var.currentAccount;
                                long j2 = user.id;
                                n2d b2 = n2d.b(i2, j2, j2, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity2 = LaunchActivity.H1;
                                if (launchActivity2 == null || launchActivity2.O() == null || LaunchActivity.H1.O().l(b2) == null) {
                                    wx0 wx0Var2 = new wx0(x34Var.getContext(), x34Var.getResourceProvider());
                                    wx0Var2.B(false);
                                    wx0Var2.C0 = true;
                                    wx0Var2.m0 = x34Var.getParentActivity();
                                    wx0Var2.x(x34Var, b2);
                                    wx0Var2.show();
                                    return;
                                }
                                return;
                            }
                            x34Var.presentFragment(zv1.ha(user.id));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                xc4 xc4Var = (xc4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                qe4 qe4Var3 = (qe4) this.s;
                ad4 ad4Var = xc4Var.d;
                if (z3) {
                    ad4Var.n.remove(str3);
                } else {
                    ad4Var.h.remove(str3);
                }
                ad4 ad4Var2 = xc4Var.d;
                if (z4) {
                    int i3 = ad4Var2.s - 1;
                    ad4Var2.s = i3;
                    if (i3 < 1 && (qe4Var2 = (qe4) ad4Var2.f.poll()) != null) {
                        xc4Var.d.s++;
                        qe4Var2.c();
                    }
                } else {
                    int i4 = ad4Var2.r - 1;
                    ad4Var2.r = i4;
                    if (i4 < 1 && (qe4Var = (qe4) ad4Var2.e.poll()) != null) {
                        xc4Var.d.r++;
                        qe4Var.c();
                    }
                }
                mo5 mo5Var = xc4Var.d.F;
                if (mo5Var != null) {
                    Utilities.d.c(new bt0(mo5Var, mo5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, qe4Var3.t));
                    return;
                }
                return;
            default:
                j38 j38Var = (j38) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                d28 d28Var = (d28) this.h;
                boolean z5 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z6 = this.d;
                ArrayList arrayList = (ArrayList) this.c;
                a28 a28Var = (a28) this.s;
                String str4 = null;
                if (tL_error != null) {
                    if (d28Var != null) {
                        String str5 = tL_error.text;
                        d28Var.b.A1();
                    }
                    j38Var.P1(nd6.M0(2131689472, null), tL_error.text);
                    return;
                }
                if (z5) {
                    if (tL_secureRequiredType != null) {
                        j38Var.K1(tL_secureRequiredType);
                    } else {
                        j38Var.K1(tL_secureRequiredType2);
                    }
                } else {
                    if (z6) {
                        j38Var.K1(tL_secureRequiredType2);
                    }
                    j38Var.K1(tL_secureRequiredType);
                }
                if (j38Var.b == 8) {
                    i38 i38Var = (i38) j38Var.r1.remove(tL_secureRequiredType2);
                    if (i38Var != null) {
                        j38Var.d0.removeView(i38Var);
                        View childAt = j38Var.d0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof i38) {
                            ((i38) childAt).setNeedDivider(false);
                        }
                    }
                    j38Var.U1();
                } else {
                    if (tL_secureRequiredType != null && arrayList != null && arrayList.size() > 1) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) arrayList.get(i5);
                                TLRPC.TL_secureValue l1 = j38Var.l1(tL_secureRequiredType3, false);
                                if (l1 != null) {
                                    TLRPC.TL_secureData tL_secureData2 = l1.data;
                                    if (tL_secureData2 != null) {
                                        str = j38.a1(tL_secureData2.data, j38Var.b1(tL_secureData2.secret, tL_secureData2.data_hash), l1.data.data_hash);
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
                            tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(0);
                        }
                    } else {
                        str = null;
                    }
                    if (z6) {
                        if (arrayList != null) {
                            i = arrayList.size();
                        }
                        j38Var.O1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z5, i);
                    } else {
                        String str6 = str;
                        TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                        TLRPC.TL_secureValue l12 = j38Var.l1(tL_secureRequiredType2, false);
                        if (l12 != null && (tL_secureData = l12.data) != null) {
                            str4 = j38.a1(tL_secureData.data, j38Var.b1(tL_secureData.secret, tL_secureData.data_hash), l12.data.data_hash);
                        }
                        String str7 = str4;
                        if (arrayList != null) {
                            i = arrayList.size();
                        }
                        j38Var.O1(tL_secureRequiredType2, null, str7, tL_secureRequiredType4, str6, z5, i);
                    }
                }
                if (a28Var != null) {
                    a28Var.run();
                    return;
                }
                return;
        }
    }

    public eb7(ye7 ye7Var, e eVar, l11 l11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = ye7Var;
        this.f = eVar;
        this.h = l11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public eb7(j38 j38Var, TLRPC.TL_error tL_error, d28 d28Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, a28 a28Var) {
        this.e = j38Var;
        this.f = tL_error;
        this.h = d28Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = a28Var;
    }
}
