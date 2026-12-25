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
public final class em7 implements Runnable {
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

    public em7(jk4 jk4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, fm4 fm4Var) {
        this.e = jk4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = fm4Var;
    }

    @Override
    public final void run() {
        fm4 fm4Var;
        fm4 fm4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        LinearLayout linearLayout;
        int i = 0;
        switch (this.a) {
            case 0:
                cq7 cq7Var = (cq7) this.e;
                r94 r94Var = (e) this.f;
                j31 j31Var = (j31) this.h;
                boolean[] zArr = (boolean[]) this.n;
                TLRPC.User user = (TLRPC.User) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.s;
                if (r94Var == null) {
                    r94Var = LaunchActivity.T();
                }
                if (r94Var != null) {
                    if (j31Var != null) {
                        j31Var.b();
                    }
                    if (!zArr[0]) {
                        String I1 = cq7Var.I1(user.restriction_reason);
                        if (!TextUtils.isEmpty(I1)) {
                            cq7.l5(I1, r94Var);
                            return;
                        } else if (user.bot_has_main_app) {
                            long j = user.id;
                            if (r94Var instanceof wx1) {
                                j = ((wx1) r94Var).a();
                            } else if (r94Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) r94Var).a();
                            }
                            if (r94Var.getParentLayout() instanceof ActionBarLayout) {
                                r94Var = ((ActionBarLayout) r94Var.getParentLayout()).getSheetFragment();
                            }
                            cn.x1(r94Var.getFragmentView());
                            amd b = amd.b(cq7Var.currentAccount, j, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().l(b) == null) {
                                rz0 rz0Var = new rz0(r94Var.getContext(), r94Var.getResourceProvider());
                                rz0Var.B(true);
                                rz0Var.F0 = false;
                                rz0Var.p0 = r94Var.getParentActivity();
                                rz0Var.x(r94Var, b);
                                rz0Var.show();
                                return;
                            }
                            return;
                        } else {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (r94Var.getParentLayout() instanceof ActionBarLayout) {
                                    r94Var = ((ActionBarLayout) r94Var.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                cn.x1(r94Var.getFragmentView());
                                int i2 = cq7Var.currentAccount;
                                long j2 = user.id;
                                amd b2 = amd.b(i2, j2, j2, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity2 = LaunchActivity.N1;
                                if (launchActivity2 == null || launchActivity2.P() == null || LaunchActivity.N1.P().l(b2) == null) {
                                    rz0 rz0Var2 = new rz0(r94Var.getContext(), r94Var.getResourceProvider());
                                    rz0Var2.B(false);
                                    rz0Var2.F0 = true;
                                    rz0Var2.p0 = r94Var.getParentActivity();
                                    rz0Var2.x(r94Var, b2);
                                    rz0Var2.show();
                                    return;
                                }
                                return;
                            }
                            r94Var.presentFragment(wx1.oa(user.id));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                jk4 jk4Var = (jk4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                fm4 fm4Var3 = (fm4) this.s;
                mk4 mk4Var = jk4Var.d;
                if (z3) {
                    mk4Var.n.remove(str3);
                } else {
                    mk4Var.h.remove(str3);
                }
                mk4 mk4Var2 = jk4Var.d;
                if (z4) {
                    int i3 = mk4Var2.s - 1;
                    mk4Var2.s = i3;
                    if (i3 < 1 && (fm4Var2 = (fm4) mk4Var2.f.poll()) != null) {
                        jk4Var.d.s++;
                        fm4Var2.c();
                    }
                } else {
                    int i4 = mk4Var2.r - 1;
                    mk4Var2.r = i4;
                    if (i4 < 1 && (fm4Var = (fm4) mk4Var2.e.poll()) != null) {
                        jk4Var.d.r++;
                        fm4Var.c();
                    }
                }
                cz5 cz5Var = jk4Var.d.I;
                if (cz5Var != null) {
                    Utilities.d.b(new wu0(cz5Var, cz5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, fm4Var3.t));
                    return;
                }
                return;
            case 2:
                d18 d18Var = (d18) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                gn7 gn7Var = (gn7) this.f;
                String str4 = (String) this.c;
                qh7 qh7Var = (qh7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                tj6 tj6Var = (tj6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    gn7Var.run();
                    k31.p(str4);
                    return;
                } else if (!d18Var.c(qh7Var, characterStyle)) {
                    d18Var.f(tj6Var, qh7Var, arrayList, characterStyle, true);
                    return;
                } else {
                    return;
                }
            default:
                wg8 wg8Var = (wg8) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                pf8 pf8Var = (pf8) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                mf8 mf8Var = (mf8) this.s;
                String str5 = null;
                if (tL_error != null) {
                    if (pf8Var != null) {
                        String str6 = tL_error.text;
                        pf8Var.b.I1();
                    }
                    wg8Var.X1(uo6.M0(2131689472, null), tL_error.text);
                    return;
                }
                if (z7) {
                    if (tL_secureRequiredType != null) {
                        wg8Var.S1(tL_secureRequiredType);
                    } else {
                        wg8Var.S1(tL_secureRequiredType2);
                    }
                } else {
                    if (z8) {
                        wg8Var.S1(tL_secureRequiredType2);
                    }
                    wg8Var.S1(tL_secureRequiredType);
                }
                if (wg8Var.b == 8) {
                    vg8 vg8Var = (vg8) wg8Var.u1.remove(tL_secureRequiredType2);
                    if (vg8Var != null) {
                        wg8Var.g0.removeView(vg8Var);
                        View childAt = wg8Var.g0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof vg8) {
                            ((vg8) childAt).setNeedDivider(false);
                        }
                    }
                    wg8Var.c2();
                } else {
                    if (tL_secureRequiredType != null && arrayList2 != null && arrayList2.size() > 1) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) arrayList2.get(i5);
                                TLRPC.TL_secureValue t1 = wg8Var.t1(tL_secureRequiredType3, false);
                                if (t1 != null) {
                                    TLRPC.TL_secureData tL_secureData2 = t1.data;
                                    if (tL_secureData2 != null) {
                                        str = wg8.i1(tL_secureData2.data, wg8Var.j1(tL_secureData2.secret, tL_secureData2.data_hash), t1.data.data_hash);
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
                        wg8Var.W1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, i);
                    } else {
                        String str7 = str;
                        TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                        TLRPC.TL_secureValue t12 = wg8Var.t1(tL_secureRequiredType2, false);
                        if (t12 != null && (tL_secureData = t12.data) != null) {
                            str5 = wg8.i1(tL_secureData.data, wg8Var.j1(tL_secureData.secret, tL_secureData.data_hash), t12.data.data_hash);
                        }
                        String str8 = str5;
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        wg8Var.W1(tL_secureRequiredType2, null, str8, tL_secureRequiredType4, str7, z7, i);
                    }
                }
                if (mf8Var != null) {
                    mf8Var.run();
                    return;
                }
                return;
        }
    }

    public em7(cq7 cq7Var, e eVar, j31 j31Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = cq7Var;
        this.f = eVar;
        this.h = j31Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public em7(d18 d18Var, boolean z, boolean z2, gn7 gn7Var, Activity activity, String str, qh7 qh7Var, CharacterStyle characterStyle, tj6 tj6Var, ArrayList arrayList) {
        this.e = d18Var;
        this.b = z;
        this.d = z2;
        this.f = gn7Var;
        this.c = str;
        this.h = qh7Var;
        this.n = characterStyle;
        this.r = tj6Var;
        this.s = arrayList;
    }

    public em7(wg8 wg8Var, TLRPC.TL_error tL_error, pf8 pf8Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, mf8 mf8Var) {
        this.e = wg8Var;
        this.f = tL_error;
        this.h = pf8Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = mf8Var;
    }
}
