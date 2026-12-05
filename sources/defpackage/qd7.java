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
public final class qd7 implements Runnable {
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

    public qd7(we4 we4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, qg4 qg4Var) {
        this.e = we4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = qg4Var;
    }

    @Override
    public final void run() {
        qg4 qg4Var;
        qg4 qg4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        LinearLayout linearLayout;
        int i = 0;
        switch (this.a) {
            case 0:
                kh7 kh7Var = (kh7) this.e;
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
                        String E1 = kh7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            kh7.g5(E1, w44Var);
                            return;
                        } else if (user.bot_has_main_app) {
                            long j = user.id;
                            if (w44Var instanceof bw1) {
                                j = ((bw1) w44Var).a();
                            } else if (w44Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) w44Var).a();
                            }
                            if (w44Var.getParentLayout() instanceof ActionBarLayout) {
                                w44Var = ((ActionBarLayout) w44Var.getParentLayout()).getSheetFragment();
                            }
                            pl.v1(w44Var.getFragmentView());
                            m7d b = m7d.b(kh7Var.currentAccount, j, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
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
                                int i2 = kh7Var.currentAccount;
                                long j2 = user.id;
                                m7d b2 = m7d.b(i2, j2, j2, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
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
                            w44Var.presentFragment(bw1.ga(user.id));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                we4 we4Var = (we4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                qg4 qg4Var3 = (qg4) this.s;
                ze4 ze4Var = we4Var.d;
                if (z3) {
                    ze4Var.n.remove(str3);
                } else {
                    ze4Var.h.remove(str3);
                }
                ze4 ze4Var2 = we4Var.d;
                if (z4) {
                    int i3 = ze4Var2.s - 1;
                    ze4Var2.s = i3;
                    if (i3 < 1 && (qg4Var2 = (qg4) ze4Var2.f.poll()) != null) {
                        we4Var.d.s++;
                        qg4Var2.c();
                    }
                } else {
                    int i4 = ze4Var2.r - 1;
                    ze4Var2.r = i4;
                    if (i4 < 1 && (qg4Var = (qg4) ze4Var2.e.poll()) != null) {
                        we4Var.d.r++;
                        qg4Var.c();
                    }
                }
                uq5 uq5Var = we4Var.d.F;
                if (uq5Var != null) {
                    Utilities.d.b(new zs0(uq5Var, uq5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, qg4Var3.t));
                    return;
                }
                return;
            case 2:
                bs7 bs7Var = (bs7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                wh7 wh7Var = (wh7) this.f;
                String str4 = (String) this.c;
                e97 e97Var = (e97) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                ya6 ya6Var = (ya6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    wh7Var.run();
                    l11.p(str4);
                    return;
                } else if (!bs7Var.c(e97Var, characterStyle)) {
                    bs7Var.f(ya6Var, e97Var, arrayList, characterStyle, true);
                    return;
                } else {
                    return;
                }
            default:
                k78 k78Var = (k78) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                e68 e68Var = (e68) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                b68 b68Var = (b68) this.s;
                String str5 = null;
                if (tL_error != null) {
                    if (e68Var != null) {
                        String str6 = tL_error.text;
                        e68Var.b.A1();
                    }
                    k78Var.P1(ag6.M0(2131689472, null), tL_error.text);
                    return;
                }
                if (z7) {
                    if (tL_secureRequiredType != null) {
                        k78Var.K1(tL_secureRequiredType);
                    } else {
                        k78Var.K1(tL_secureRequiredType2);
                    }
                } else {
                    if (z8) {
                        k78Var.K1(tL_secureRequiredType2);
                    }
                    k78Var.K1(tL_secureRequiredType);
                }
                if (k78Var.b == 8) {
                    j78 j78Var = (j78) k78Var.r1.remove(tL_secureRequiredType2);
                    if (j78Var != null) {
                        k78Var.d0.removeView(j78Var);
                        View childAt = k78Var.d0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof j78) {
                            ((j78) childAt).setNeedDivider(false);
                        }
                    }
                    k78Var.U1();
                } else {
                    if (tL_secureRequiredType != null && arrayList2 != null && arrayList2.size() > 1) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) arrayList2.get(i5);
                                TLRPC.TL_secureValue l1 = k78Var.l1(tL_secureRequiredType3, false);
                                if (l1 != null) {
                                    TLRPC.TL_secureData tL_secureData2 = l1.data;
                                    if (tL_secureData2 != null) {
                                        str = k78.a1(tL_secureData2.data, k78Var.b1(tL_secureData2.secret, tL_secureData2.data_hash), l1.data.data_hash);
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
                        k78Var.O1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, i);
                    } else {
                        String str7 = str;
                        TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                        TLRPC.TL_secureValue l12 = k78Var.l1(tL_secureRequiredType2, false);
                        if (l12 != null && (tL_secureData = l12.data) != null) {
                            str5 = k78.a1(tL_secureData.data, k78Var.b1(tL_secureData.secret, tL_secureData.data_hash), l12.data.data_hash);
                        }
                        String str8 = str5;
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        k78Var.O1(tL_secureRequiredType2, null, str8, tL_secureRequiredType4, str7, z7, i);
                    }
                }
                if (b68Var != null) {
                    b68Var.run();
                    return;
                }
                return;
        }
    }

    public qd7(kh7 kh7Var, e eVar, k11 k11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = kh7Var;
        this.f = eVar;
        this.h = k11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public qd7(bs7 bs7Var, boolean z, boolean z2, wh7 wh7Var, Activity activity, String str, e97 e97Var, CharacterStyle characterStyle, ya6 ya6Var, ArrayList arrayList) {
        this.e = bs7Var;
        this.b = z;
        this.d = z2;
        this.f = wh7Var;
        this.c = str;
        this.h = e97Var;
        this.n = characterStyle;
        this.r = ya6Var;
        this.s = arrayList;
    }

    public qd7(k78 k78Var, TLRPC.TL_error tL_error, e68 e68Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, b68 b68Var) {
        this.e = k78Var;
        this.f = tL_error;
        this.h = e68Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = b68Var;
    }
}
