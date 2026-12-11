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
public final class ne7 implements Runnable {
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

    public ne7(df4 df4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, xg4 xg4Var) {
        this.e = df4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = xg4Var;
    }

    @Override
    public final void run() {
        xg4 xg4Var;
        xg4 xg4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        LinearLayout linearLayout;
        int i = 0;
        switch (this.a) {
            case 0:
                li7 li7Var = (li7) this.e;
                c54 c54Var = (e) this.f;
                u11 u11Var = (u11) this.h;
                boolean[] zArr = (boolean[]) this.n;
                TLRPC.User user = (TLRPC.User) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.s;
                if (c54Var == null) {
                    c54Var = LaunchActivity.S();
                }
                if (c54Var != null) {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    if (!zArr[0]) {
                        String E1 = li7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            li7.g5(E1, c54Var);
                            return;
                        } else if (user.bot_has_main_app) {
                            long j = user.id;
                            if (c54Var instanceof hw1) {
                                j = ((hw1) c54Var).a();
                            } else if (c54Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) c54Var).a();
                            }
                            if (c54Var.getParentLayout() instanceof ActionBarLayout) {
                                c54Var = ((ActionBarLayout) c54Var.getParentLayout()).getSheetFragment();
                            }
                            am.w1(c54Var.getFragmentView());
                            e8d b = e8d.b(li7Var.currentAccount, j, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity = LaunchActivity.I1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().l(b) == null) {
                                fy0 fy0Var = new fy0(c54Var.getContext(), c54Var.getResourceProvider());
                                fy0Var.B(true);
                                fy0Var.C0 = false;
                                fy0Var.m0 = c54Var.getParentActivity();
                                fy0Var.x(c54Var, b);
                                fy0Var.show();
                                return;
                            }
                            return;
                        } else {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (c54Var.getParentLayout() instanceof ActionBarLayout) {
                                    c54Var = ((ActionBarLayout) c54Var.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                am.w1(c54Var.getFragmentView());
                                int i2 = li7Var.currentAccount;
                                long j2 = user.id;
                                e8d b2 = e8d.b(i2, j2, j2, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity2 = LaunchActivity.I1;
                                if (launchActivity2 == null || launchActivity2.O() == null || LaunchActivity.I1.O().l(b2) == null) {
                                    fy0 fy0Var2 = new fy0(c54Var.getContext(), c54Var.getResourceProvider());
                                    fy0Var2.B(false);
                                    fy0Var2.C0 = true;
                                    fy0Var2.m0 = c54Var.getParentActivity();
                                    fy0Var2.x(c54Var, b2);
                                    fy0Var2.show();
                                    return;
                                }
                                return;
                            }
                            c54Var.presentFragment(hw1.ha(user.id));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                df4 df4Var = (df4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                xg4 xg4Var3 = (xg4) this.s;
                gf4 gf4Var = df4Var.d;
                if (z3) {
                    gf4Var.n.remove(str3);
                } else {
                    gf4Var.h.remove(str3);
                }
                gf4 gf4Var2 = df4Var.d;
                if (z4) {
                    int i3 = gf4Var2.s - 1;
                    gf4Var2.s = i3;
                    if (i3 < 1 && (xg4Var2 = (xg4) gf4Var2.f.poll()) != null) {
                        df4Var.d.s++;
                        xg4Var2.c();
                    }
                } else {
                    int i4 = gf4Var2.r - 1;
                    gf4Var2.r = i4;
                    if (i4 < 1 && (xg4Var = (xg4) gf4Var2.e.poll()) != null) {
                        df4Var.d.r++;
                        xg4Var.c();
                    }
                }
                es5 es5Var = df4Var.d.F;
                if (es5Var != null) {
                    Utilities.d.b(new jt0(es5Var, es5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, xg4Var3.t));
                    return;
                }
                return;
            case 2:
                bt7 bt7Var = (bt7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                fi7 fi7Var = (fi7) this.f;
                String str4 = (String) this.c;
                ca7 ca7Var = (ca7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                hc6 hc6Var = (hc6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    fi7Var.run();
                    v11.p(str4);
                    return;
                } else if (!bt7Var.c(ca7Var, characterStyle)) {
                    bt7Var.f(hc6Var, ca7Var, arrayList, characterStyle, true);
                    return;
                } else {
                    return;
                }
            default:
                m88 m88Var = (m88) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                f78 f78Var = (f78) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                c78 c78Var = (c78) this.s;
                String str5 = null;
                if (tL_error != null) {
                    if (f78Var != null) {
                        String str6 = tL_error.text;
                        f78Var.b.B1();
                    }
                    m88Var.Q1(jh6.M0(2131689472, null), tL_error.text);
                    return;
                }
                if (z7) {
                    if (tL_secureRequiredType != null) {
                        m88Var.L1(tL_secureRequiredType);
                    } else {
                        m88Var.L1(tL_secureRequiredType2);
                    }
                } else {
                    if (z8) {
                        m88Var.L1(tL_secureRequiredType2);
                    }
                    m88Var.L1(tL_secureRequiredType);
                }
                if (m88Var.b == 8) {
                    l88 l88Var = (l88) m88Var.r1.remove(tL_secureRequiredType2);
                    if (l88Var != null) {
                        m88Var.d0.removeView(l88Var);
                        View childAt = m88Var.d0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof l88) {
                            ((l88) childAt).setNeedDivider(false);
                        }
                    }
                    m88Var.V1();
                } else {
                    if (tL_secureRequiredType != null && arrayList2 != null && arrayList2.size() > 1) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) arrayList2.get(i5);
                                TLRPC.TL_secureValue m1 = m88Var.m1(tL_secureRequiredType3, false);
                                if (m1 != null) {
                                    TLRPC.TL_secureData tL_secureData2 = m1.data;
                                    if (tL_secureData2 != null) {
                                        str = m88.b1(tL_secureData2.data, m88Var.c1(tL_secureData2.secret, tL_secureData2.data_hash), m1.data.data_hash);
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
                        m88Var.P1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, i);
                    } else {
                        String str7 = str;
                        TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                        TLRPC.TL_secureValue m12 = m88Var.m1(tL_secureRequiredType2, false);
                        if (m12 != null && (tL_secureData = m12.data) != null) {
                            str5 = m88.b1(tL_secureData.data, m88Var.c1(tL_secureData.secret, tL_secureData.data_hash), m12.data.data_hash);
                        }
                        String str8 = str5;
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        m88Var.P1(tL_secureRequiredType2, null, str8, tL_secureRequiredType4, str7, z7, i);
                    }
                }
                if (c78Var != null) {
                    c78Var.run();
                    return;
                }
                return;
        }
    }

    public ne7(li7 li7Var, e eVar, u11 u11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = li7Var;
        this.f = eVar;
        this.h = u11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public ne7(bt7 bt7Var, boolean z, boolean z2, fi7 fi7Var, Activity activity, String str, ca7 ca7Var, CharacterStyle characterStyle, hc6 hc6Var, ArrayList arrayList) {
        this.e = bt7Var;
        this.b = z;
        this.d = z2;
        this.f = fi7Var;
        this.c = str;
        this.h = ca7Var;
        this.n = characterStyle;
        this.r = hc6Var;
        this.s = arrayList;
    }

    public ne7(m88 m88Var, TLRPC.TL_error tL_error, f78 f78Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, c78 c78Var) {
        this.e = m88Var;
        this.f = tL_error;
        this.h = f78Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = c78Var;
    }
}
