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
public final class nf7 implements Runnable {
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

    public nf7(tf4 tf4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, nh4 nh4Var) {
        this.e = tf4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = nh4Var;
    }

    @Override
    public final void run() {
        nh4 nh4Var;
        nh4 nh4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        LinearLayout linearLayout;
        int i = 0;
        switch (this.a) {
            case 0:
                lj7 lj7Var = (lj7) this.e;
                s54 s54Var = (e) this.f;
                u11 u11Var = (u11) this.h;
                boolean[] zArr = (boolean[]) this.n;
                TLRPC.User user = (TLRPC.User) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.s;
                if (s54Var == null) {
                    s54Var = LaunchActivity.S();
                }
                if (s54Var != null) {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    if (!zArr[0]) {
                        String E1 = lj7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            lj7.g5(E1, s54Var);
                            return;
                        } else if (user.bot_has_main_app) {
                            long j = user.id;
                            if (s54Var instanceof gw1) {
                                j = ((gw1) s54Var).a();
                            } else if (s54Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) s54Var).a();
                            }
                            if (s54Var.getParentLayout() instanceof ActionBarLayout) {
                                s54Var = ((ActionBarLayout) s54Var.getParentLayout()).getSheetFragment();
                            }
                            bm.w1(s54Var.getFragmentView());
                            iad b = iad.b(lj7Var.currentAccount, j, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity = LaunchActivity.I1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().l(b) == null) {
                                fy0 fy0Var = new fy0(s54Var.getContext(), s54Var.getResourceProvider());
                                fy0Var.B(true);
                                fy0Var.C0 = false;
                                fy0Var.m0 = s54Var.getParentActivity();
                                fy0Var.x(s54Var, b);
                                fy0Var.show();
                                return;
                            }
                            return;
                        } else {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (s54Var.getParentLayout() instanceof ActionBarLayout) {
                                    s54Var = ((ActionBarLayout) s54Var.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                bm.w1(s54Var.getFragmentView());
                                int i2 = lj7Var.currentAccount;
                                long j2 = user.id;
                                iad b2 = iad.b(i2, j2, j2, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity2 = LaunchActivity.I1;
                                if (launchActivity2 == null || launchActivity2.O() == null || LaunchActivity.I1.O().l(b2) == null) {
                                    fy0 fy0Var2 = new fy0(s54Var.getContext(), s54Var.getResourceProvider());
                                    fy0Var2.B(false);
                                    fy0Var2.C0 = true;
                                    fy0Var2.m0 = s54Var.getParentActivity();
                                    fy0Var2.x(s54Var, b2);
                                    fy0Var2.show();
                                    return;
                                }
                                return;
                            }
                            s54Var.presentFragment(gw1.da(user.id));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                tf4 tf4Var = (tf4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                nh4 nh4Var3 = (nh4) this.s;
                wf4 wf4Var = tf4Var.d;
                if (z3) {
                    wf4Var.n.remove(str3);
                } else {
                    wf4Var.h.remove(str3);
                }
                wf4 wf4Var2 = tf4Var.d;
                if (z4) {
                    int i3 = wf4Var2.s - 1;
                    wf4Var2.s = i3;
                    if (i3 < 1 && (nh4Var2 = (nh4) wf4Var2.f.poll()) != null) {
                        tf4Var.d.s++;
                        nh4Var2.c();
                    }
                } else {
                    int i4 = wf4Var2.r - 1;
                    wf4Var2.r = i4;
                    if (i4 < 1 && (nh4Var = (nh4) wf4Var2.e.poll()) != null) {
                        tf4Var.d.r++;
                        nh4Var.c();
                    }
                }
                bt5 bt5Var = tf4Var.d.F;
                if (bt5Var != null) {
                    Utilities.d.b(new jt0(bt5Var, bt5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, nh4Var3.t));
                    return;
                }
                return;
            case 2:
                bu7 bu7Var = (bu7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                fj7 fj7Var = (fj7) this.f;
                String str4 = (String) this.c;
                ab7 ab7Var = (ab7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                fd6 fd6Var = (fd6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    fj7Var.run();
                    v11.p(str4);
                    return;
                } else if (!bu7Var.c(ab7Var, characterStyle)) {
                    bu7Var.f(fd6Var, ab7Var, arrayList, characterStyle, true);
                    return;
                } else {
                    return;
                }
            default:
                r98 r98Var = (r98) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                j88 j88Var = (j88) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                g88 g88Var = (g88) this.s;
                String str5 = null;
                if (tL_error != null) {
                    if (j88Var != null) {
                        String str6 = tL_error.text;
                        j88Var.b.B1();
                    }
                    r98Var.Q1(hi6.M0(2131689472, null), tL_error.text);
                    return;
                }
                if (z7) {
                    if (tL_secureRequiredType != null) {
                        r98Var.L1(tL_secureRequiredType);
                    } else {
                        r98Var.L1(tL_secureRequiredType2);
                    }
                } else {
                    if (z8) {
                        r98Var.L1(tL_secureRequiredType2);
                    }
                    r98Var.L1(tL_secureRequiredType);
                }
                if (r98Var.b == 8) {
                    q98 q98Var = (q98) r98Var.r1.remove(tL_secureRequiredType2);
                    if (q98Var != null) {
                        r98Var.d0.removeView(q98Var);
                        View childAt = r98Var.d0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof q98) {
                            ((q98) childAt).setNeedDivider(false);
                        }
                    }
                    r98Var.V1();
                } else {
                    if (tL_secureRequiredType != null && arrayList2 != null && arrayList2.size() > 1) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) arrayList2.get(i5);
                                TLRPC.TL_secureValue m1 = r98Var.m1(tL_secureRequiredType3, false);
                                if (m1 != null) {
                                    TLRPC.TL_secureData tL_secureData2 = m1.data;
                                    if (tL_secureData2 != null) {
                                        str = r98.b1(tL_secureData2.data, r98Var.c1(tL_secureData2.secret, tL_secureData2.data_hash), m1.data.data_hash);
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
                        r98Var.P1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, i);
                    } else {
                        String str7 = str;
                        TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                        TLRPC.TL_secureValue m12 = r98Var.m1(tL_secureRequiredType2, false);
                        if (m12 != null && (tL_secureData = m12.data) != null) {
                            str5 = r98.b1(tL_secureData.data, r98Var.c1(tL_secureData.secret, tL_secureData.data_hash), m12.data.data_hash);
                        }
                        String str8 = str5;
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        r98Var.P1(tL_secureRequiredType2, null, str8, tL_secureRequiredType4, str7, z7, i);
                    }
                }
                if (g88Var != null) {
                    g88Var.run();
                    return;
                }
                return;
        }
    }

    public nf7(lj7 lj7Var, e eVar, u11 u11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = lj7Var;
        this.f = eVar;
        this.h = u11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public nf7(bu7 bu7Var, boolean z, boolean z2, fj7 fj7Var, Activity activity, String str, ab7 ab7Var, CharacterStyle characterStyle, fd6 fd6Var, ArrayList arrayList) {
        this.e = bu7Var;
        this.b = z;
        this.d = z2;
        this.f = fj7Var;
        this.c = str;
        this.h = ab7Var;
        this.n = characterStyle;
        this.r = fd6Var;
        this.s = arrayList;
    }

    public nf7(r98 r98Var, TLRPC.TL_error tL_error, j88 j88Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, g88 g88Var) {
        this.e = r98Var;
        this.f = tL_error;
        this.h = j88Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = g88Var;
    }
}
