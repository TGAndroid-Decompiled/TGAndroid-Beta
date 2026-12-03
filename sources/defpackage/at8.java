package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.UsersSelectActivity;
public final class at8 extends d6 {
    public final byte a;
    public final Object b;

    public at8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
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
                    ((ct8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((gt8) obj).a(false, false);
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((jqc) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != -1) {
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
                }
                pw8 pw8Var = profileActivity.O;
                if (pw8Var == null || !pw8Var.E(true)) {
                    if (profileActivity.J0) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", profileActivity.f1);
                        bundle.putLong("user_id", profileActivity.e1);
                        profileActivity.presentFragment(new b59(bundle));
                        return;
                    }
                    profileActivity.finishFragment();
                    return;
                }
                return;
            case 4:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                y29 y29Var = (y29) obj;
                boolean z2 = y29Var.J;
                kka kkaVar = y29Var.K;
                if (i == -1) {
                    y29Var.finishFragment();
                    return;
                } else if (i == 1 && y29Var.getParentActivity() != null) {
                    ja6 a = s29.a();
                    a.o(y29Var.w);
                    String obj2 = y29Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (y29Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(y29Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (y29Var.w != 1) {
                        str = "";
                    } else {
                        str = y29Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (y29Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = y29Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (y29Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = y29Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    kkaVar.a = a.c();
                    SharedPreferences e1 = yg7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        lka.a(kkaVar);
                        lka.w1 = kkaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        lka.y();
                    }
                    if (z2 || lka.w1 == kkaVar) {
                        kkaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, kkaVar.a);
                    }
                    edit.commit();
                    ds7.e().k(281, new Object[0]);
                    y29Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 6:
                g69 g69Var = (g69) obj;
                ArrayList arrayList = g69Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        g69Var.finishFragment();
                        return;
                    } else {
                        g69Var.e0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        j69 c = k69.f(g69.Z(g69Var)).c(intValue2);
                        if (c != null) {
                            g69.h0(g69Var.getParentActivity(), g69.a0(g69Var), null, c, g69.b0(g69Var), new gr0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, g69Var.getResourceProvider(), g69Var.getParentActivity());
                    String G = of6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = G;
                    pdVar.U = of6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(of6.M0(2131746035, null), new h48(this, (byte) 23));
                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    g69Var.showDialog(pdVar);
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((v99) obj).finishFragment();
                    return;
                }
                return;
            case 8:
                if (i == -1) {
                    ((xi9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((oj9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((tu9) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((SaveToGallerySettingsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((SecretMediaViewer) obj).c(true, false);
                    return;
                }
                return;
            case 13:
                if (i == -1) {
                    ((SessionsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 14:
                fha fhaVar = (fha) obj;
                if (i == -1) {
                    if (fhaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", fhaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        fhaVar.presentFragment(new b59(bundle2));
                        return;
                    }
                    fhaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    fhaVar.k0(new e(null));
                    return;
                } else {
                    return;
                }
            case 15:
                ((yja) obj).onBackPressed();
                return;
            case 16:
                if (i == -1) {
                    ((o7b) obj).finishFragment();
                    return;
                }
                return;
            case 17:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i == -1) {
                    if (stickersActivity.onBackPressed(true)) {
                        stickersActivity.finishFragment();
                        return;
                    }
                    return;
                }
                stickersActivity.o0(i);
                return;
            case 18:
                if (i == -1) {
                    ((wkb) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                uwb uwbVar = (uwb) obj;
                if (i == -1) {
                    uwbVar.finishFragment();
                    return;
                } else if (i == 1) {
                    uwbVar.e0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((syb) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((z2c) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((w5c) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                if (i == -1) {
                    TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                    if (twoStepVerificationActivity.Y >= 0) {
                        twoStepVerificationActivity.C0();
                        return;
                    } else {
                        twoStepVerificationActivity.finishFragment();
                        return;
                    }
                }
                return;
            case 24:
                if (i == -1) {
                    ((mfc) obj).finishFragment();
                    return;
                }
                return;
            case 25:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i == -1) {
                    if (userInfoActivity.onBackPressed(true)) {
                        userInfoActivity.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    userInfoActivity.h0(true);
                    return;
                } else {
                    return;
                }
            case 26:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i == -1) {
                    usersSelectActivity.finishFragment();
                    return;
                } else if (i == 1) {
                    usersSelectActivity.c0();
                    return;
                } else {
                    return;
                }
            default:
                j0d j0dVar = (j0d) obj;
                if (i == -1) {
                    j0dVar.finishFragment();
                    return;
                } else if (i == 2) {
                    xwc.O0(j0d.d0(j0dVar), j0dVar.getResourceProvider(), j0dVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    j0dVar.t0();
                    return;
                } else {
                    return;
                }
        }
    }
}
