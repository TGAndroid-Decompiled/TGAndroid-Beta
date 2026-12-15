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
public final class qf7 implements Runnable {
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

    public qf7(uf4 uf4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, oh4 oh4Var) {
        this.e = uf4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = oh4Var;
    }

    @Override
    public final void run() {
        oh4 oh4Var;
        oh4 oh4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        LinearLayout linearLayout;
        int i = 0;
        switch (this.a) {
            case 0:
                oj7 oj7Var = (oj7) this.e;
                t54 t54Var = (e) this.f;
                u11 u11Var = (u11) this.h;
                boolean[] zArr = (boolean[]) this.n;
                TLRPC.User user = (TLRPC.User) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.s;
                if (t54Var == null) {
                    t54Var = LaunchActivity.S();
                }
                if (t54Var != null) {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    if (!zArr[0]) {
                        String E1 = oj7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            oj7.g5(E1, t54Var);
                            return;
                        } else if (user.bot_has_main_app) {
                            long j = user.id;
                            if (t54Var instanceof gw1) {
                                j = ((gw1) t54Var).a();
                            } else if (t54Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) t54Var).a();
                            }
                            if (t54Var.getParentLayout() instanceof ActionBarLayout) {
                                t54Var = ((ActionBarLayout) t54Var.getParentLayout()).getSheetFragment();
                            }
                            bm.w1(t54Var.getFragmentView());
                            mad b = mad.b(oj7Var.currentAccount, j, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity = LaunchActivity.I1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().l(b) == null) {
                                fy0 fy0Var = new fy0(t54Var.getContext(), t54Var.getResourceProvider());
                                fy0Var.B(true);
                                fy0Var.C0 = false;
                                fy0Var.m0 = t54Var.getParentActivity();
                                fy0Var.x(t54Var, b);
                                fy0Var.show();
                                return;
                            }
                            return;
                        } else {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (t54Var.getParentLayout() instanceof ActionBarLayout) {
                                    t54Var = ((ActionBarLayout) t54Var.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                bm.w1(t54Var.getFragmentView());
                                int i2 = oj7Var.currentAccount;
                                long j2 = user.id;
                                mad b2 = mad.b(i2, j2, j2, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity2 = LaunchActivity.I1;
                                if (launchActivity2 == null || launchActivity2.O() == null || LaunchActivity.I1.O().l(b2) == null) {
                                    fy0 fy0Var2 = new fy0(t54Var.getContext(), t54Var.getResourceProvider());
                                    fy0Var2.B(false);
                                    fy0Var2.C0 = true;
                                    fy0Var2.m0 = t54Var.getParentActivity();
                                    fy0Var2.x(t54Var, b2);
                                    fy0Var2.show();
                                    return;
                                }
                                return;
                            }
                            t54Var.presentFragment(gw1.da(user.id));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                uf4 uf4Var = (uf4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                oh4 oh4Var3 = (oh4) this.s;
                xf4 xf4Var = uf4Var.d;
                if (z3) {
                    xf4Var.n.remove(str3);
                } else {
                    xf4Var.h.remove(str3);
                }
                xf4 xf4Var2 = uf4Var.d;
                if (z4) {
                    int i3 = xf4Var2.s - 1;
                    xf4Var2.s = i3;
                    if (i3 < 1 && (oh4Var2 = (oh4) xf4Var2.f.poll()) != null) {
                        uf4Var.d.s++;
                        oh4Var2.c();
                    }
                } else {
                    int i4 = xf4Var2.r - 1;
                    xf4Var2.r = i4;
                    if (i4 < 1 && (oh4Var = (oh4) xf4Var2.e.poll()) != null) {
                        uf4Var.d.r++;
                        oh4Var.c();
                    }
                }
                et5 et5Var = uf4Var.d.F;
                if (et5Var != null) {
                    Utilities.d.b(new jt0(et5Var, et5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, oh4Var3.t));
                    return;
                }
                return;
            case 2:
                eu7 eu7Var = (eu7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                ij7 ij7Var = (ij7) this.f;
                String str4 = (String) this.c;
                db7 db7Var = (db7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                id6 id6Var = (id6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    ij7Var.run();
                    v11.p(str4);
                    return;
                } else if (!eu7Var.c(db7Var, characterStyle)) {
                    eu7Var.f(id6Var, db7Var, arrayList, characterStyle, true);
                    return;
                } else {
                    return;
                }
            default:
                u98 u98Var = (u98) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                m88 m88Var = (m88) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                j88 j88Var = (j88) this.s;
                String str5 = null;
                if (tL_error != null) {
                    if (m88Var != null) {
                        String str6 = tL_error.text;
                        m88Var.b.B1();
                    }
                    u98Var.Q1(ki6.M0(2131689472, null), tL_error.text);
                    return;
                }
                if (z7) {
                    if (tL_secureRequiredType != null) {
                        u98Var.L1(tL_secureRequiredType);
                    } else {
                        u98Var.L1(tL_secureRequiredType2);
                    }
                } else {
                    if (z8) {
                        u98Var.L1(tL_secureRequiredType2);
                    }
                    u98Var.L1(tL_secureRequiredType);
                }
                if (u98Var.b == 8) {
                    t98 t98Var = (t98) u98Var.r1.remove(tL_secureRequiredType2);
                    if (t98Var != null) {
                        u98Var.d0.removeView(t98Var);
                        View childAt = u98Var.d0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof t98) {
                            ((t98) childAt).setNeedDivider(false);
                        }
                    }
                    u98Var.V1();
                } else {
                    if (tL_secureRequiredType != null && arrayList2 != null && arrayList2.size() > 1) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) arrayList2.get(i5);
                                TLRPC.TL_secureValue m1 = u98Var.m1(tL_secureRequiredType3, false);
                                if (m1 != null) {
                                    TLRPC.TL_secureData tL_secureData2 = m1.data;
                                    if (tL_secureData2 != null) {
                                        str = u98.b1(tL_secureData2.data, u98Var.c1(tL_secureData2.secret, tL_secureData2.data_hash), m1.data.data_hash);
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
                        u98Var.P1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, i);
                    } else {
                        String str7 = str;
                        TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                        TLRPC.TL_secureValue m12 = u98Var.m1(tL_secureRequiredType2, false);
                        if (m12 != null && (tL_secureData = m12.data) != null) {
                            str5 = u98.b1(tL_secureData.data, u98Var.c1(tL_secureData.secret, tL_secureData.data_hash), m12.data.data_hash);
                        }
                        String str8 = str5;
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        u98Var.P1(tL_secureRequiredType2, null, str8, tL_secureRequiredType4, str7, z7, i);
                    }
                }
                if (j88Var != null) {
                    j88Var.run();
                    return;
                }
                return;
        }
    }

    public qf7(oj7 oj7Var, e eVar, u11 u11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = oj7Var;
        this.f = eVar;
        this.h = u11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public qf7(eu7 eu7Var, boolean z, boolean z2, ij7 ij7Var, Activity activity, String str, db7 db7Var, CharacterStyle characterStyle, id6 id6Var, ArrayList arrayList) {
        this.e = eu7Var;
        this.b = z;
        this.d = z2;
        this.f = ij7Var;
        this.c = str;
        this.h = db7Var;
        this.n = characterStyle;
        this.r = id6Var;
        this.s = arrayList;
    }

    public qf7(u98 u98Var, TLRPC.TL_error tL_error, m88 m88Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, j88 j88Var) {
        this.e = u98Var;
        this.f = tL_error;
        this.h = m88Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = j88Var;
    }
}
