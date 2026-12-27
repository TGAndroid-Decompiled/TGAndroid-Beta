package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.UsersSelectActivity;
public final class q49 extends d6 {
    public final byte a;
    public final Object b;

    public q49(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        a79 a79Var;
        a aVar;
        a aVar2;
        int intValue;
        String str;
        String str2;
        String str3;
        byte b = this.a;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((PrivacySettingsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((u49) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((y49) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((sqe) obj).a(false, false);
                    return;
                }
                return;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    a79 a79Var2 = profileActivity.R;
                    if (a79Var2 != null) {
                        uya uyaVar = a79Var2.O;
                        if (uyaVar != null && uyaVar.h()) {
                            uyaVar.j();
                        }
                        xya xyaVar = a79Var2.P;
                        if (xyaVar != null && xyaVar.f) {
                            a79Var2.w1(true);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i != -1) {
                    aVar = ((e) profileActivity).actionBar;
                    if (aVar != null) {
                        aVar2 = ((e) profileActivity).actionBar;
                        d6Var = aVar2.getActionBarMenuOnItemClick();
                    }
                    if (d6Var != null) {
                        d6Var.b(i);
                        return;
                    }
                    return;
                } else {
                    a79 a79Var3 = profileActivity.R;
                    if (a79Var3 == null || !a79Var3.E(true)) {
                        if (!profileActivity.M0 && (a79Var = profileActivity.R) != null && a79Var.u0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.M0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.i1);
                            bundle.putLong("user_id", profileActivity.h1);
                            profileActivity.presentFragment(new hh9(bundle));
                            return;
                        } else {
                            profileActivity.finishFragment();
                            return;
                        }
                    }
                    return;
                }
            case 5:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                df9 df9Var = (df9) obj;
                boolean z2 = df9Var.M;
                oxa oxaVar = df9Var.N;
                if (i == -1) {
                    df9Var.finishFragment();
                    return;
                } else if (i == 1 && df9Var.getParentActivity() != null) {
                    mj6 a = ye9.a();
                    a.o(df9Var.w);
                    String obj2 = df9Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (df9Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(df9Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (df9Var.w != 1) {
                        str = "";
                    } else {
                        str = df9Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (df9Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = df9Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (df9Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = df9Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    oxaVar.a = a.c();
                    SharedPreferences g1 = kq7.g1();
                    SharedPreferences.Editor edit = g1.edit();
                    if (z2) {
                        pxa.a(oxaVar);
                        pxa.x1 = oxaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = g1.getBoolean("proxy_enabled", false);
                        pxa.A();
                    }
                    if (z2 || pxa.x1 == oxaVar) {
                        oxaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, oxaVar.a);
                    }
                    edit.commit();
                    e38.e().k(287, new Object[0]);
                    df9Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 7:
                li9 li9Var = (li9) obj;
                ArrayList arrayList = li9Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        li9Var.finishFragment();
                        return;
                    } else {
                        li9Var.m0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        oi9 c = pi9.f(li9.h0(li9Var)).c(intValue2);
                        if (c != null) {
                            li9.p0(li9Var.getParentActivity(), li9.i0(li9Var), null, c, li9.j0(li9Var), new dt0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, li9Var.getResourceProvider(), li9Var.getParentActivity());
                    String G = qo6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = G;
                    dfVar.X = qo6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(qo6.M0(2131745885, null), new ha8(this, (byte) 29));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    li9Var.showDialog(dfVar);
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((am9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((uu9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((mv9) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((z6a) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((SaveToGallerySettingsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 13:
                if (i == -1) {
                    ((SecretMediaViewer) obj).c(true, false);
                    return;
                }
                return;
            case 14:
                if (i == -1) {
                    ((SessionsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 15:
                jua juaVar = (jua) obj;
                if (i == -1) {
                    if (juaVar.R) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", juaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        juaVar.presentFragment(new hh9(bundle2));
                        return;
                    }
                    juaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    juaVar.s0(new e(null));
                    return;
                } else {
                    return;
                }
            case 16:
                ((bxa) obj).onBackPressed();
                return;
            case 17:
                if (i == -1) {
                    ((elb) obj).finishFragment();
                    return;
                }
                return;
            case 18:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i == -1) {
                    if (stickersActivity.onBackPressed(true)) {
                        stickersActivity.finishFragment();
                        return;
                    }
                    return;
                }
                stickersActivity.w0(i);
                return;
            case 19:
                if (i == -1) {
                    ((dzb) obj).finishFragment();
                    return;
                }
                return;
            case 20:
                tud tudVar = (tud) obj;
                if (i == -1) {
                    tudVar.finishFragment();
                    return;
                } else if (i == 1) {
                    tudVar.m0();
                    return;
                } else {
                    return;
                }
            case 21:
                if (i == -1) {
                    ((axd) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((d1e) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                if (i == -1) {
                    ((a4e) obj).finishFragment();
                    return;
                }
                return;
            case 24:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i == -1) {
                    if (twoStepVerificationActivity.b0 >= 0) {
                        twoStepVerificationActivity.K0();
                        return;
                    } else {
                        twoStepVerificationActivity.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    twoStepVerificationActivity.G0();
                    return;
                } else {
                    return;
                }
            case 25:
                if (i == -1) {
                    ((yde) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == 1) {
                    ((iee) obj).dismiss();
                    return;
                }
                return;
            case 27:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i == -1) {
                    if (userInfoActivity.onBackPressed(true)) {
                        userInfoActivity.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    userInfoActivity.p0(true);
                    return;
                } else {
                    return;
                }
            case 28:
                if (i == -1) {
                    ((sge) obj).dismiss();
                    return;
                }
                return;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i == -1) {
                    usersSelectActivity.finishFragment();
                    return;
                } else if (i == 1) {
                    usersSelectActivity.k0();
                    return;
                } else {
                    return;
                }
        }
    }
}
