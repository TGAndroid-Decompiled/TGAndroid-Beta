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
public final class tm7 implements Runnable {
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

    public tm7(lk4 lk4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, hm4 hm4Var) {
        this.e = lk4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = hm4Var;
    }

    @Override
    public final void run() {
        hm4 hm4Var;
        hm4 hm4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        LinearLayout linearLayout;
        int i = 0;
        switch (this.a) {
            case 0:
                pq7 pq7Var = (pq7) this.e;
                t94 t94Var = (e) this.f;
                l31 l31Var = (l31) this.h;
                boolean[] zArr = (boolean[]) this.n;
                TLRPC.User user = (TLRPC.User) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.s;
                if (t94Var == null) {
                    t94Var = LaunchActivity.T();
                }
                if (t94Var != null) {
                    if (l31Var != null) {
                        l31Var.b();
                    }
                    if (!zArr[0]) {
                        String H1 = pq7Var.H1(user.restriction_reason);
                        if (!TextUtils.isEmpty(H1)) {
                            pq7.k5(H1, t94Var);
                            return;
                        } else if (user.bot_has_main_app) {
                            long j = user.id;
                            if (t94Var instanceof yx1) {
                                j = ((yx1) t94Var).a();
                            } else if (t94Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) t94Var).a();
                            }
                            if (t94Var.getParentLayout() instanceof ActionBarLayout) {
                                t94Var = ((ActionBarLayout) t94Var.getParentLayout()).getSheetFragment();
                            }
                            cn.x1(t94Var.getFragmentView());
                            ind b = ind.b(pq7Var.currentAccount, j, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity = LaunchActivity.O1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.O1.P().l(b) == null) {
                                sz0 sz0Var = new sz0(t94Var.getContext(), t94Var.getResourceProvider());
                                sz0Var.B(true);
                                sz0Var.F0 = false;
                                sz0Var.p0 = t94Var.getParentActivity();
                                sz0Var.x(t94Var, b);
                                sz0Var.show();
                                return;
                            }
                            return;
                        } else {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (t94Var.getParentLayout() instanceof ActionBarLayout) {
                                    t94Var = ((ActionBarLayout) t94Var.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                cn.x1(t94Var.getFragmentView());
                                int i2 = pq7Var.currentAccount;
                                long j2 = user.id;
                                ind b2 = ind.b(i2, j2, j2, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity2 = LaunchActivity.O1;
                                if (launchActivity2 == null || launchActivity2.P() == null || LaunchActivity.O1.P().l(b2) == null) {
                                    sz0 sz0Var2 = new sz0(t94Var.getContext(), t94Var.getResourceProvider());
                                    sz0Var2.B(false);
                                    sz0Var2.F0 = true;
                                    sz0Var2.p0 = t94Var.getParentActivity();
                                    sz0Var2.x(t94Var, b2);
                                    sz0Var2.show();
                                    return;
                                }
                                return;
                            }
                            t94Var.presentFragment(yx1.na(user.id));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                lk4 lk4Var = (lk4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                hm4 hm4Var3 = (hm4) this.s;
                ok4 ok4Var = lk4Var.d;
                if (z3) {
                    ok4Var.n.remove(str3);
                } else {
                    ok4Var.h.remove(str3);
                }
                ok4 ok4Var2 = lk4Var.d;
                if (z4) {
                    int i3 = ok4Var2.s - 1;
                    ok4Var2.s = i3;
                    if (i3 < 1 && (hm4Var2 = (hm4) ok4Var2.f.poll()) != null) {
                        lk4Var.d.s++;
                        hm4Var2.c();
                    }
                } else {
                    int i4 = ok4Var2.r - 1;
                    ok4Var2.r = i4;
                    if (i4 < 1 && (hm4Var = (hm4) ok4Var2.e.poll()) != null) {
                        lk4Var.d.r++;
                        hm4Var.c();
                    }
                }
                gz5 gz5Var = lk4Var.d.I;
                if (gz5Var != null) {
                    Utilities.d.b(new xu0(gz5Var, gz5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, hm4Var3.t));
                    return;
                }
                return;
            case 2:
                r18 r18Var = (r18) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                vn7 vn7Var = (vn7) this.f;
                String str4 = (String) this.c;
                fi7 fi7Var = (fi7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                vj6 vj6Var = (vj6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    vn7Var.run();
                    m31.p(str4);
                    return;
                } else if (!r18Var.c(fi7Var, characterStyle)) {
                    r18Var.f(vj6Var, fi7Var, arrayList, characterStyle, true);
                    return;
                } else {
                    return;
                }
            default:
                wh8 wh8Var = (wh8) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                pg8 pg8Var = (pg8) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                mg8 mg8Var = (mg8) this.s;
                String str5 = null;
                if (tL_error != null) {
                    if (pg8Var != null) {
                        String str6 = tL_error.text;
                        pg8Var.b.I1();
                    }
                    wh8Var.X1(xo6.M0(2131689472, null), tL_error.text);
                    return;
                }
                if (z7) {
                    if (tL_secureRequiredType != null) {
                        wh8Var.S1(tL_secureRequiredType);
                    } else {
                        wh8Var.S1(tL_secureRequiredType2);
                    }
                } else {
                    if (z8) {
                        wh8Var.S1(tL_secureRequiredType2);
                    }
                    wh8Var.S1(tL_secureRequiredType);
                }
                if (wh8Var.b == 8) {
                    vh8 vh8Var = (vh8) wh8Var.u1.remove(tL_secureRequiredType2);
                    if (vh8Var != null) {
                        wh8Var.g0.removeView(vh8Var);
                        View childAt = wh8Var.g0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof vh8) {
                            ((vh8) childAt).setNeedDivider(false);
                        }
                    }
                    wh8Var.c2();
                } else {
                    if (tL_secureRequiredType != null && arrayList2 != null && arrayList2.size() > 1) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) arrayList2.get(i5);
                                TLRPC.TL_secureValue t1 = wh8Var.t1(tL_secureRequiredType3, false);
                                if (t1 != null) {
                                    TLRPC.TL_secureData tL_secureData2 = t1.data;
                                    if (tL_secureData2 != null) {
                                        str = wh8.i1(tL_secureData2.data, wh8Var.j1(tL_secureData2.secret, tL_secureData2.data_hash), t1.data.data_hash);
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
                        wh8Var.W1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, i);
                    } else {
                        String str7 = str;
                        TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                        TLRPC.TL_secureValue t12 = wh8Var.t1(tL_secureRequiredType2, false);
                        if (t12 != null && (tL_secureData = t12.data) != null) {
                            str5 = wh8.i1(tL_secureData.data, wh8Var.j1(tL_secureData.secret, tL_secureData.data_hash), t12.data.data_hash);
                        }
                        String str8 = str5;
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        wh8Var.W1(tL_secureRequiredType2, null, str8, tL_secureRequiredType4, str7, z7, i);
                    }
                }
                if (mg8Var != null) {
                    mg8Var.run();
                    return;
                }
                return;
        }
    }

    public tm7(pq7 pq7Var, e eVar, l31 l31Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = pq7Var;
        this.f = eVar;
        this.h = l31Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public tm7(r18 r18Var, boolean z, boolean z2, vn7 vn7Var, Activity activity, String str, fi7 fi7Var, CharacterStyle characterStyle, vj6 vj6Var, ArrayList arrayList) {
        this.e = r18Var;
        this.b = z;
        this.d = z2;
        this.f = vn7Var;
        this.c = str;
        this.h = fi7Var;
        this.n = characterStyle;
        this.r = vj6Var;
        this.s = arrayList;
    }

    public tm7(wh8 wh8Var, TLRPC.TL_error tL_error, pg8 pg8Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, mg8 mg8Var) {
        this.e = wh8Var;
        this.f = tL_error;
        this.h = pg8Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = mg8Var;
    }
}
