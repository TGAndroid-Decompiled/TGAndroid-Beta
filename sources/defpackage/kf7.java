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
public final class kf7 implements Runnable {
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

    public kf7(rf4 rf4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, lh4 lh4Var) {
        this.e = rf4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = lh4Var;
    }

    @Override
    public final void run() {
        lh4 lh4Var;
        lh4 lh4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        LinearLayout linearLayout;
        int i = 0;
        switch (this.a) {
            case 0:
                ij7 ij7Var = (ij7) this.e;
                q54 q54Var = (e) this.f;
                u11 u11Var = (u11) this.h;
                boolean[] zArr = (boolean[]) this.n;
                TLRPC.User user = (TLRPC.User) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.s;
                if (q54Var == null) {
                    q54Var = LaunchActivity.S();
                }
                if (q54Var != null) {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    if (!zArr[0]) {
                        String E1 = ij7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            ij7.g5(E1, q54Var);
                            return;
                        } else if (user.bot_has_main_app) {
                            long j = user.id;
                            if (q54Var instanceof gw1) {
                                j = ((gw1) q54Var).a();
                            } else if (q54Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) q54Var).a();
                            }
                            if (q54Var.getParentLayout() instanceof ActionBarLayout) {
                                q54Var = ((ActionBarLayout) q54Var.getParentLayout()).getSheetFragment();
                            }
                            bm.w1(q54Var.getFragmentView());
                            z9d b = z9d.b(ij7Var.currentAccount, j, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity = LaunchActivity.I1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().l(b) == null) {
                                fy0 fy0Var = new fy0(q54Var.getContext(), q54Var.getResourceProvider());
                                fy0Var.B(true);
                                fy0Var.C0 = false;
                                fy0Var.m0 = q54Var.getParentActivity();
                                fy0Var.x(q54Var, b);
                                fy0Var.show();
                                return;
                            }
                            return;
                        } else {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (q54Var.getParentLayout() instanceof ActionBarLayout) {
                                    q54Var = ((ActionBarLayout) q54Var.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                bm.w1(q54Var.getFragmentView());
                                int i2 = ij7Var.currentAccount;
                                long j2 = user.id;
                                z9d b2 = z9d.b(i2, j2, j2, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity2 = LaunchActivity.I1;
                                if (launchActivity2 == null || launchActivity2.O() == null || LaunchActivity.I1.O().l(b2) == null) {
                                    fy0 fy0Var2 = new fy0(q54Var.getContext(), q54Var.getResourceProvider());
                                    fy0Var2.B(false);
                                    fy0Var2.C0 = true;
                                    fy0Var2.m0 = q54Var.getParentActivity();
                                    fy0Var2.x(q54Var, b2);
                                    fy0Var2.show();
                                    return;
                                }
                                return;
                            }
                            q54Var.presentFragment(gw1.da(user.id));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                rf4 rf4Var = (rf4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                lh4 lh4Var3 = (lh4) this.s;
                uf4 uf4Var = rf4Var.d;
                if (z3) {
                    uf4Var.n.remove(str3);
                } else {
                    uf4Var.h.remove(str3);
                }
                uf4 uf4Var2 = rf4Var.d;
                if (z4) {
                    int i3 = uf4Var2.s - 1;
                    uf4Var2.s = i3;
                    if (i3 < 1 && (lh4Var2 = (lh4) uf4Var2.f.poll()) != null) {
                        rf4Var.d.s++;
                        lh4Var2.c();
                    }
                } else {
                    int i4 = uf4Var2.r - 1;
                    uf4Var2.r = i4;
                    if (i4 < 1 && (lh4Var = (lh4) uf4Var2.e.poll()) != null) {
                        rf4Var.d.r++;
                        lh4Var.c();
                    }
                }
                zs5 zs5Var = rf4Var.d.F;
                if (zs5Var != null) {
                    Utilities.d.b(new jt0(zs5Var, zs5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, lh4Var3.t));
                    return;
                }
                return;
            case 2:
                yt7 yt7Var = (yt7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                cj7 cj7Var = (cj7) this.f;
                String str4 = (String) this.c;
                xa7 xa7Var = (xa7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                dd6 dd6Var = (dd6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    cj7Var.run();
                    v11.p(str4);
                    return;
                } else if (!yt7Var.c(xa7Var, characterStyle)) {
                    yt7Var.f(dd6Var, xa7Var, arrayList, characterStyle, true);
                    return;
                } else {
                    return;
                }
            default:
                o98 o98Var = (o98) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                g88 g88Var = (g88) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                d88 d88Var = (d88) this.s;
                String str5 = null;
                if (tL_error != null) {
                    if (g88Var != null) {
                        String str6 = tL_error.text;
                        g88Var.b.B1();
                    }
                    o98Var.Q1(fi6.M0(2131689472, null), tL_error.text);
                    return;
                }
                if (z7) {
                    if (tL_secureRequiredType != null) {
                        o98Var.L1(tL_secureRequiredType);
                    } else {
                        o98Var.L1(tL_secureRequiredType2);
                    }
                } else {
                    if (z8) {
                        o98Var.L1(tL_secureRequiredType2);
                    }
                    o98Var.L1(tL_secureRequiredType);
                }
                if (o98Var.b == 8) {
                    n98 n98Var = (n98) o98Var.r1.remove(tL_secureRequiredType2);
                    if (n98Var != null) {
                        o98Var.d0.removeView(n98Var);
                        View childAt = o98Var.d0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof n98) {
                            ((n98) childAt).setNeedDivider(false);
                        }
                    }
                    o98Var.V1();
                } else {
                    if (tL_secureRequiredType != null && arrayList2 != null && arrayList2.size() > 1) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) arrayList2.get(i5);
                                TLRPC.TL_secureValue m1 = o98Var.m1(tL_secureRequiredType3, false);
                                if (m1 != null) {
                                    TLRPC.TL_secureData tL_secureData2 = m1.data;
                                    if (tL_secureData2 != null) {
                                        str = o98.b1(tL_secureData2.data, o98Var.c1(tL_secureData2.secret, tL_secureData2.data_hash), m1.data.data_hash);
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
                        o98Var.P1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, i);
                    } else {
                        String str7 = str;
                        TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                        TLRPC.TL_secureValue m12 = o98Var.m1(tL_secureRequiredType2, false);
                        if (m12 != null && (tL_secureData = m12.data) != null) {
                            str5 = o98.b1(tL_secureData.data, o98Var.c1(tL_secureData.secret, tL_secureData.data_hash), m12.data.data_hash);
                        }
                        String str8 = str5;
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        o98Var.P1(tL_secureRequiredType2, null, str8, tL_secureRequiredType4, str7, z7, i);
                    }
                }
                if (d88Var != null) {
                    d88Var.run();
                    return;
                }
                return;
        }
    }

    public kf7(ij7 ij7Var, e eVar, u11 u11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = ij7Var;
        this.f = eVar;
        this.h = u11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public kf7(yt7 yt7Var, boolean z, boolean z2, cj7 cj7Var, Activity activity, String str, xa7 xa7Var, CharacterStyle characterStyle, dd6 dd6Var, ArrayList arrayList) {
        this.e = yt7Var;
        this.b = z;
        this.d = z2;
        this.f = cj7Var;
        this.c = str;
        this.h = xa7Var;
        this.n = characterStyle;
        this.r = dd6Var;
        this.s = arrayList;
    }

    public kf7(o98 o98Var, TLRPC.TL_error tL_error, g88 g88Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, d88 d88Var) {
        this.e = o98Var;
        this.f = tL_error;
        this.h = g88Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = d88Var;
    }
}
