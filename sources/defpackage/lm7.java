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
public final class lm7 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final Serializable c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public lm7(ek4 ek4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, am4 am4Var) {
        this.e = ek4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = am4Var;
    }

    @Override
    public final void run() {
        am4 am4Var;
        am4 am4Var2;
        String str;
        v7c v7cVar;
        LinearLayout linearLayout;
        int i = 0;
        switch (this.a) {
            case 0:
                kq7 kq7Var = (kq7) this.e;
                n94 n94Var = (e) this.f;
                f31 f31Var = (f31) this.h;
                boolean[] zArr = (boolean[]) this.n;
                TLRPC.User user = (TLRPC.User) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.s;
                if (n94Var == null) {
                    n94Var = LaunchActivity.T();
                }
                if (n94Var != null) {
                    if (f31Var != null) {
                        f31Var.b();
                    }
                    if (!zArr[0]) {
                        String I1 = kq7Var.I1(user.restriction_reason);
                        if (!TextUtils.isEmpty(I1)) {
                            kq7.m5(I1, n94Var);
                            return;
                        } else if (user.bot_has_main_app) {
                            long j = user.id;
                            if (n94Var instanceof rx1) {
                                j = ((rx1) n94Var).a();
                            } else if (n94Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) n94Var).a();
                            }
                            if (n94Var.getParentLayout() instanceof ActionBarLayout) {
                                n94Var = ((ActionBarLayout) n94Var.getParentLayout()).getSheetFragment();
                            }
                            an.x1(n94Var.getFragmentView());
                            o6f b = o6f.b(kq7Var.currentAccount, j, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().l(b) == null) {
                                nz0 nz0Var = new nz0(n94Var.getContext(), n94Var.getResourceProvider());
                                nz0Var.B(true);
                                nz0Var.F0 = false;
                                nz0Var.p0 = n94Var.getParentActivity();
                                nz0Var.x(n94Var, b);
                                nz0Var.show();
                                return;
                            }
                            return;
                        } else {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (n94Var.getParentLayout() instanceof ActionBarLayout) {
                                    n94Var = ((ActionBarLayout) n94Var.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                an.x1(n94Var.getFragmentView());
                                int i2 = kq7Var.currentAccount;
                                long j2 = user.id;
                                o6f b2 = o6f.b(i2, j2, j2, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity2 = LaunchActivity.N1;
                                if (launchActivity2 == null || launchActivity2.P() == null || LaunchActivity.N1.P().l(b2) == null) {
                                    nz0 nz0Var2 = new nz0(n94Var.getContext(), n94Var.getResourceProvider());
                                    nz0Var2.B(false);
                                    nz0Var2.F0 = true;
                                    nz0Var2.p0 = n94Var.getParentActivity();
                                    nz0Var2.x(n94Var, b2);
                                    nz0Var2.show();
                                    return;
                                }
                                return;
                            }
                            n94Var.presentFragment(rx1.ra(user.id));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                ek4 ek4Var = (ek4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                am4 am4Var3 = (am4) this.s;
                hk4 hk4Var = ek4Var.d;
                if (z3) {
                    hk4Var.n.remove(str3);
                } else {
                    hk4Var.h.remove(str3);
                }
                hk4 hk4Var2 = ek4Var.d;
                if (z4) {
                    int i3 = hk4Var2.s - 1;
                    hk4Var2.s = i3;
                    if (i3 < 1 && (am4Var2 = (am4) hk4Var2.f.poll()) != null) {
                        ek4Var.d.s++;
                        am4Var2.c();
                    }
                } else {
                    int i4 = hk4Var2.r - 1;
                    hk4Var2.r = i4;
                    if (i4 < 1 && (am4Var = (am4) hk4Var2.e.poll()) != null) {
                        ek4Var.d.r++;
                        am4Var.c();
                    }
                }
                xy5 xy5Var = ek4Var.d.I;
                if (xy5Var != null) {
                    Utilities.d.b(new ru0(xy5Var, xy5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, am4Var3.t));
                    return;
                }
                return;
            case 2:
                m18 m18Var = (m18) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                rn7 rn7Var = (rn7) this.f;
                String str4 = (String) this.c;
                vh7 vh7Var = (vh7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                pj6 pj6Var = (pj6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    rn7Var.run();
                    g31.p(str4);
                    return;
                } else if (!m18Var.c(vh7Var, characterStyle)) {
                    m18Var.f(pj6Var, vh7Var, arrayList, characterStyle, true);
                    return;
                } else {
                    return;
                }
            default:
                rh8 rh8Var = (rh8) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                kg8 kg8Var = (kg8) this.h;
                boolean z7 = this.b;
                e8c e8cVar = (e8c) this.n;
                e8c e8cVar2 = (e8c) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                hg8 hg8Var = (hg8) this.s;
                String str5 = null;
                if (tL_error != null) {
                    if (kg8Var != null) {
                        String str6 = tL_error.text;
                        kg8Var.b.I1();
                    }
                    rh8Var.X1(qo6.M0(2131689472, null), tL_error.text);
                    return;
                }
                if (z7) {
                    if (e8cVar != null) {
                        rh8Var.S1(e8cVar);
                    } else {
                        rh8Var.S1(e8cVar2);
                    }
                } else {
                    if (z8) {
                        rh8Var.S1(e8cVar2);
                    }
                    rh8Var.S1(e8cVar);
                }
                if (rh8Var.b == 8) {
                    qh8 qh8Var = (qh8) rh8Var.u1.remove(e8cVar2);
                    if (qh8Var != null) {
                        rh8Var.g0.removeView(qh8Var);
                        View childAt = rh8Var.g0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof qh8) {
                            ((qh8) childAt).setNeedDivider(false);
                        }
                    }
                    rh8Var.c2();
                } else {
                    if (e8cVar != null && arrayList2 != null && arrayList2.size() > 1) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                e8c e8cVar3 = (e8c) arrayList2.get(i5);
                                TLRPC.TL_secureValue t1 = rh8Var.t1(e8cVar3, false);
                                if (t1 != null) {
                                    v7c v7cVar2 = t1.data;
                                    if (v7cVar2 != null) {
                                        str = rh8.i1(v7cVar2.data, rh8Var.j1(v7cVar2.secret, v7cVar2.data_hash), t1.data.data_hash);
                                    } else {
                                        str = null;
                                    }
                                    e8cVar = e8cVar3;
                                } else {
                                    i5++;
                                }
                            } else {
                                str = null;
                            }
                        }
                        if (e8cVar == null) {
                            e8cVar = (e8c) arrayList2.get(0);
                        }
                    } else {
                        str = null;
                    }
                    if (z8) {
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        rh8Var.W1(e8cVar2, null, null, e8cVar, str, z7, i);
                    } else {
                        String str7 = str;
                        e8c e8cVar4 = e8cVar;
                        TLRPC.TL_secureValue t12 = rh8Var.t1(e8cVar2, false);
                        if (t12 != null && (v7cVar = t12.data) != null) {
                            str5 = rh8.i1(v7cVar.data, rh8Var.j1(v7cVar.secret, v7cVar.data_hash), t12.data.data_hash);
                        }
                        String str8 = str5;
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        rh8Var.W1(e8cVar2, null, str8, e8cVar4, str7, z7, i);
                    }
                }
                if (hg8Var != null) {
                    hg8Var.run();
                    return;
                }
                return;
        }
    }

    public lm7(kq7 kq7Var, e eVar, f31 f31Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = kq7Var;
        this.f = eVar;
        this.h = f31Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public lm7(m18 m18Var, boolean z, boolean z2, rn7 rn7Var, Activity activity, String str, vh7 vh7Var, CharacterStyle characterStyle, pj6 pj6Var, ArrayList arrayList) {
        this.e = m18Var;
        this.b = z;
        this.d = z2;
        this.f = rn7Var;
        this.c = str;
        this.h = vh7Var;
        this.n = characterStyle;
        this.r = pj6Var;
        this.s = arrayList;
    }

    public lm7(rh8 rh8Var, TLRPC.TL_error tL_error, kg8 kg8Var, boolean z, e8c e8cVar, e8c e8cVar2, boolean z2, ArrayList arrayList, hg8 hg8Var) {
        this.e = rh8Var;
        this.f = tL_error;
        this.h = kg8Var;
        this.b = z;
        this.n = e8cVar;
        this.r = e8cVar2;
        this.d = z2;
        this.c = arrayList;
        this.s = hg8Var;
    }
}
