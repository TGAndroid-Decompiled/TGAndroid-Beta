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
public final class lc7 implements Runnable {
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

    public lc7(sd4 sd4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, lf4 lf4Var) {
        this.e = sd4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = lf4Var;
    }

    @Override
    public final void run() {
        lf4 lf4Var;
        lf4 lf4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        LinearLayout linearLayout;
        int i = 0;
        switch (this.a) {
            case 0:
                fg7 fg7Var = (fg7) this.e;
                b44 b44Var = (e) this.f;
                x01 x01Var = (x01) this.h;
                boolean[] zArr = (boolean[]) this.n;
                TLRPC.User user = (TLRPC.User) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.s;
                if (b44Var == null) {
                    b44Var = LaunchActivity.S();
                }
                if (b44Var != null) {
                    if (x01Var != null) {
                        x01Var.b();
                    }
                    if (!zArr[0]) {
                        String E1 = fg7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            fg7.f5(E1, b44Var);
                            return;
                        } else if (user.bot_has_main_app) {
                            long j = user.id;
                            if (b44Var instanceof ov1) {
                                j = ((ov1) b44Var).a();
                            } else if (b44Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) b44Var).a();
                            }
                            if (b44Var.getParentLayout() instanceof ActionBarLayout) {
                                b44Var = ((ActionBarLayout) b44Var.getParentLayout()).getSheetFragment();
                            }
                            gl.u1(b44Var.getFragmentView());
                            x4d b = x4d.b(fg7Var.currentAccount, j, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().l(b) == null) {
                                ix0 ix0Var = new ix0(b44Var.getContext(), b44Var.getResourceProvider());
                                ix0Var.B(true);
                                ix0Var.C0 = false;
                                ix0Var.m0 = b44Var.getParentActivity();
                                ix0Var.x(b44Var, b);
                                ix0Var.show();
                                return;
                            }
                            return;
                        } else {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (b44Var.getParentLayout() instanceof ActionBarLayout) {
                                    b44Var = ((ActionBarLayout) b44Var.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                gl.u1(b44Var.getFragmentView());
                                int i2 = fg7Var.currentAccount;
                                long j2 = user.id;
                                x4d b2 = x4d.b(i2, j2, j2, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity2 = LaunchActivity.H1;
                                if (launchActivity2 == null || launchActivity2.O() == null || LaunchActivity.H1.O().l(b2) == null) {
                                    ix0 ix0Var2 = new ix0(b44Var.getContext(), b44Var.getResourceProvider());
                                    ix0Var2.B(false);
                                    ix0Var2.C0 = true;
                                    ix0Var2.m0 = b44Var.getParentActivity();
                                    ix0Var2.x(b44Var, b2);
                                    ix0Var2.show();
                                    return;
                                }
                                return;
                            }
                            b44Var.presentFragment(ov1.fa(user.id));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                sd4 sd4Var = (sd4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                lf4 lf4Var3 = (lf4) this.s;
                vd4 vd4Var = sd4Var.d;
                if (z3) {
                    vd4Var.n.remove(str3);
                } else {
                    vd4Var.h.remove(str3);
                }
                vd4 vd4Var2 = sd4Var.d;
                if (z4) {
                    int i3 = vd4Var2.s - 1;
                    vd4Var2.s = i3;
                    if (i3 < 1 && (lf4Var2 = (lf4) vd4Var2.f.poll()) != null) {
                        sd4Var.d.s++;
                        lf4Var2.c();
                    }
                } else {
                    int i4 = vd4Var2.r - 1;
                    vd4Var2.r = i4;
                    if (i4 < 1 && (lf4Var = (lf4) vd4Var2.e.poll()) != null) {
                        sd4Var.d.r++;
                        lf4Var.c();
                    }
                }
                sp5 sp5Var = sd4Var.d.F;
                if (sp5Var != null) {
                    Utilities.d.c(new ms0(sp5Var, sp5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, lf4Var3.t));
                    return;
                }
                return;
            case 2:
                pq7 pq7Var = (pq7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                zg7 zg7Var = (zg7) this.f;
                String str4 = (String) this.c;
                a87 a87Var = (a87) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                t96 t96Var = (t96) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    zg7Var.run();
                    y01.p(str4);
                    return;
                } else if (!pq7Var.c(a87Var, characterStyle)) {
                    pq7Var.f(t96Var, a87Var, arrayList, characterStyle, true);
                    return;
                } else {
                    return;
                }
            default:
                j58 j58Var = (j58) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                d48 d48Var = (d48) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                a48 a48Var = (a48) this.s;
                String str5 = null;
                if (tL_error != null) {
                    if (d48Var != null) {
                        String str6 = tL_error.text;
                        d48Var.b.z1();
                    }
                    j58Var.O1(ve6.M0(2131689472, null), tL_error.text);
                    return;
                }
                if (z7) {
                    if (tL_secureRequiredType != null) {
                        j58Var.J1(tL_secureRequiredType);
                    } else {
                        j58Var.J1(tL_secureRequiredType2);
                    }
                } else {
                    if (z8) {
                        j58Var.J1(tL_secureRequiredType2);
                    }
                    j58Var.J1(tL_secureRequiredType);
                }
                if (j58Var.b == 8) {
                    i58 i58Var = (i58) j58Var.r1.remove(tL_secureRequiredType2);
                    if (i58Var != null) {
                        j58Var.d0.removeView(i58Var);
                        View childAt = j58Var.d0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof i58) {
                            ((i58) childAt).setNeedDivider(false);
                        }
                    }
                    j58Var.T1();
                } else {
                    if (tL_secureRequiredType != null && arrayList2 != null && arrayList2.size() > 1) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) arrayList2.get(i5);
                                TLRPC.TL_secureValue k1 = j58Var.k1(tL_secureRequiredType3, false);
                                if (k1 != null) {
                                    TLRPC.TL_secureData tL_secureData2 = k1.data;
                                    if (tL_secureData2 != null) {
                                        str = j58.Z0(tL_secureData2.data, j58Var.a1(tL_secureData2.secret, tL_secureData2.data_hash), k1.data.data_hash);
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
                        j58Var.N1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, i);
                    } else {
                        String str7 = str;
                        TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                        TLRPC.TL_secureValue k12 = j58Var.k1(tL_secureRequiredType2, false);
                        if (k12 != null && (tL_secureData = k12.data) != null) {
                            str5 = j58.Z0(tL_secureData.data, j58Var.a1(tL_secureData.secret, tL_secureData.data_hash), k12.data.data_hash);
                        }
                        String str8 = str5;
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        j58Var.N1(tL_secureRequiredType2, null, str8, tL_secureRequiredType4, str7, z7, i);
                    }
                }
                if (a48Var != null) {
                    a48Var.run();
                    return;
                }
                return;
        }
    }

    public lc7(fg7 fg7Var, e eVar, x01 x01Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = fg7Var;
        this.f = eVar;
        this.h = x01Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public lc7(pq7 pq7Var, boolean z, boolean z2, zg7 zg7Var, Activity activity, String str, a87 a87Var, CharacterStyle characterStyle, t96 t96Var, ArrayList arrayList) {
        this.e = pq7Var;
        this.b = z;
        this.d = z2;
        this.f = zg7Var;
        this.c = str;
        this.h = a87Var;
        this.n = characterStyle;
        this.r = t96Var;
        this.s = arrayList;
    }

    public lc7(j58 j58Var, TLRPC.TL_error tL_error, d48 d48Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, a48 a48Var) {
        this.e = j58Var;
        this.f = tL_error;
        this.h = d48Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = a48Var;
    }
}
