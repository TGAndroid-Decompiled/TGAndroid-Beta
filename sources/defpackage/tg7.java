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
public final class tg7 implements Runnable {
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

    public tg7(rf4 rf4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, lh4 lh4Var) {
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
                pk7 pk7Var = (pk7) this.e;
                r54 r54Var = (e) this.f;
                r11 r11Var = (r11) this.h;
                boolean[] zArr = (boolean[]) this.n;
                TLRPC.User user = (TLRPC.User) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.s;
                if (r54Var == null) {
                    r54Var = LaunchActivity.T();
                }
                if (r54Var != null) {
                    if (r11Var != null) {
                        r11Var.b();
                    }
                    if (!zArr[0]) {
                        String G1 = pk7Var.G1(user.restriction_reason);
                        if (!TextUtils.isEmpty(G1)) {
                            pk7.i5(G1, r54Var);
                            return;
                        } else if (user.bot_has_main_app) {
                            long j = user.id;
                            if (r54Var instanceof zv1) {
                                j = ((zv1) r54Var).a();
                            } else if (r54Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) r54Var).a();
                            }
                            if (r54Var.getParentLayout() instanceof ActionBarLayout) {
                                r54Var = ((ActionBarLayout) r54Var.getParentLayout()).getSheetFragment();
                            }
                            bm.x1(r54Var.getFragmentView());
                            sdd b = sdd.b(pk7Var.currentAccount, j, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity = LaunchActivity.L1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.L1.P().l(b) == null) {
                                by0 by0Var = new by0(r54Var.getContext(), r54Var.getResourceProvider());
                                by0Var.B(true);
                                by0Var.C0 = false;
                                by0Var.m0 = r54Var.getParentActivity();
                                by0Var.x(r54Var, b);
                                by0Var.show();
                                return;
                            }
                            return;
                        } else {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (r54Var.getParentLayout() instanceof ActionBarLayout) {
                                    r54Var = ((ActionBarLayout) r54Var.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                bm.x1(r54Var.getFragmentView());
                                int i2 = pk7Var.currentAccount;
                                long j2 = user.id;
                                sdd b2 = sdd.b(i2, j2, j2, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity2 = LaunchActivity.L1;
                                if (launchActivity2 == null || launchActivity2.P() == null || LaunchActivity.L1.P().l(b2) == null) {
                                    by0 by0Var2 = new by0(r54Var.getContext(), r54Var.getResourceProvider());
                                    by0Var2.B(false);
                                    by0Var2.C0 = true;
                                    by0Var2.m0 = r54Var.getParentActivity();
                                    by0Var2.x(r54Var, b2);
                                    by0Var2.show();
                                    return;
                                }
                                return;
                            }
                            r54Var.presentFragment(zv1.fa(user.id));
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
                pt5 pt5Var = rf4Var.d.F;
                if (pt5Var != null) {
                    Utilities.d.b(new ft0(pt5Var, pt5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, lh4Var3.t));
                    return;
                }
                return;
            case 2:
                hv7 hv7Var = (hv7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                ki7 ki7Var = (ki7) this.f;
                String str4 = (String) this.c;
                fc7 fc7Var = (fc7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                ud6 ud6Var = (ud6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    ki7Var.run();
                    s11.p(str4);
                    return;
                } else if (!hv7Var.c(fc7Var, characterStyle)) {
                    hv7Var.f(ud6Var, fc7Var, arrayList, characterStyle, true);
                    return;
                } else {
                    return;
                }
            default:
                jb8 jb8Var = (jb8) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                ca8 ca8Var = (ca8) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                z98 z98Var = (z98) this.s;
                String str5 = null;
                if (tL_error != null) {
                    if (ca8Var != null) {
                        String str6 = tL_error.text;
                        ca8Var.b.B1();
                    }
                    jb8Var.Q1(wi6.M0(2131689472, null), tL_error.text);
                    return;
                }
                if (z7) {
                    if (tL_secureRequiredType != null) {
                        jb8Var.L1(tL_secureRequiredType);
                    } else {
                        jb8Var.L1(tL_secureRequiredType2);
                    }
                } else {
                    if (z8) {
                        jb8Var.L1(tL_secureRequiredType2);
                    }
                    jb8Var.L1(tL_secureRequiredType);
                }
                if (jb8Var.b == 8) {
                    ib8 ib8Var = (ib8) jb8Var.r1.remove(tL_secureRequiredType2);
                    if (ib8Var != null) {
                        jb8Var.d0.removeView(ib8Var);
                        View childAt = jb8Var.d0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof ib8) {
                            ((ib8) childAt).setNeedDivider(false);
                        }
                    }
                    jb8Var.V1();
                } else {
                    if (tL_secureRequiredType != null && arrayList2 != null && arrayList2.size() > 1) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) arrayList2.get(i5);
                                TLRPC.TL_secureValue m1 = jb8Var.m1(tL_secureRequiredType3, false);
                                if (m1 != null) {
                                    TLRPC.TL_secureData tL_secureData2 = m1.data;
                                    if (tL_secureData2 != null) {
                                        str = jb8.b1(tL_secureData2.data, jb8Var.c1(tL_secureData2.secret, tL_secureData2.data_hash), m1.data.data_hash);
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
                        jb8Var.P1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, i);
                    } else {
                        String str7 = str;
                        TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                        TLRPC.TL_secureValue m12 = jb8Var.m1(tL_secureRequiredType2, false);
                        if (m12 != null && (tL_secureData = m12.data) != null) {
                            str5 = jb8.b1(tL_secureData.data, jb8Var.c1(tL_secureData.secret, tL_secureData.data_hash), m12.data.data_hash);
                        }
                        String str8 = str5;
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        jb8Var.P1(tL_secureRequiredType2, null, str8, tL_secureRequiredType4, str7, z7, i);
                    }
                }
                if (z98Var != null) {
                    z98Var.run();
                    return;
                }
                return;
        }
    }

    public tg7(pk7 pk7Var, e eVar, r11 r11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = pk7Var;
        this.f = eVar;
        this.h = r11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public tg7(hv7 hv7Var, boolean z, boolean z2, ki7 ki7Var, Activity activity, String str, fc7 fc7Var, CharacterStyle characterStyle, ud6 ud6Var, ArrayList arrayList) {
        this.e = hv7Var;
        this.b = z;
        this.d = z2;
        this.f = ki7Var;
        this.c = str;
        this.h = fc7Var;
        this.n = characterStyle;
        this.r = ud6Var;
        this.s = arrayList;
    }

    public tg7(jb8 jb8Var, TLRPC.TL_error tL_error, ca8 ca8Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, z98 z98Var) {
        this.e = jb8Var;
        this.f = tL_error;
        this.h = ca8Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = z98Var;
    }
}
