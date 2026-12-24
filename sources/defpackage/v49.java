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
public final class v49 extends d6 {
    public final byte a;
    public final Object b;

    public v49(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        f79 f79Var;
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
                    ((z49) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((d59) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((l7d) obj).a(false, false);
                    return;
                }
                return;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    f79 f79Var2 = profileActivity.R;
                    if (f79Var2 != null) {
                        dza dzaVar = f79Var2.O;
                        if (dzaVar != null && dzaVar.h()) {
                            dzaVar.j();
                        }
                        gza gzaVar = f79Var2.P;
                        if (gzaVar != null && gzaVar.f) {
                            f79Var2.w1(true);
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
                    f79 f79Var3 = profileActivity.R;
                    if (f79Var3 == null || !f79Var3.E(true)) {
                        if (!profileActivity.M0 && (f79Var = profileActivity.R) != null && f79Var.u0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.M0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.i1);
                            bundle.putLong("user_id", profileActivity.h1);
                            profileActivity.presentFragment(new mh9(bundle));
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
                gf9 gf9Var = (gf9) obj;
                boolean z2 = gf9Var.M;
                xxa xxaVar = gf9Var.N;
                if (i == -1) {
                    gf9Var.finishFragment();
                    return;
                } else if (i == 1 && gf9Var.getParentActivity() != null) {
                    sj6 a = bf9.a();
                    a.o(gf9Var.w);
                    String obj2 = gf9Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (gf9Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(gf9Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (gf9Var.w != 1) {
                        str = "";
                    } else {
                        str = gf9Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (gf9Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = gf9Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (gf9Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = gf9Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    xxaVar.a = a.c();
                    SharedPreferences f1 = pq7.f1();
                    SharedPreferences.Editor edit = f1.edit();
                    if (z2) {
                        yxa.a(xxaVar);
                        yxa.x1 = xxaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = f1.getBoolean("proxy_enabled", false);
                        yxa.A();
                    }
                    if (z2 || yxa.x1 == xxaVar) {
                        xxaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, xxaVar.a);
                    }
                    edit.commit();
                    j38.e().k(287, new Object[0]);
                    gf9Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 7:
                ri9 ri9Var = (ri9) obj;
                ArrayList arrayList = ri9Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        ri9Var.finishFragment();
                        return;
                    } else {
                        ri9Var.l0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        ui9 c = vi9.f(ri9.g0(ri9Var)).c(intValue2);
                        if (c != null) {
                            ri9.o0(ri9Var.getParentActivity(), ri9.h0(ri9Var), null, c, ri9.i0(ri9Var), new it0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ri9Var.getResourceProvider(), ri9Var.getParentActivity());
                    String G = xo6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = G;
                    efVar.X = xo6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(xo6.M0(2131745882, null), new xc8(this, (byte) 28));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    ri9Var.showDialog(efVar);
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((gm9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((zu9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((rv9) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((g7a) obj).finishFragment();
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
                rua ruaVar = (rua) obj;
                if (i == -1) {
                    if (ruaVar.R) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", ruaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        ruaVar.presentFragment(new mh9(bundle2));
                        return;
                    }
                    ruaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    ruaVar.r0(new e(null));
                    return;
                } else {
                    return;
                }
            case 16:
                ((jxa) obj).onBackPressed();
                return;
            case 17:
                if (i == -1) {
                    ((llb) obj).finishFragment();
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
                    ((kzb) obj).finishFragment();
                    return;
                }
                return;
            case 20:
                qbc qbcVar = (qbc) obj;
                if (i == -1) {
                    qbcVar.finishFragment();
                    return;
                } else if (i == 1) {
                    qbcVar.l0();
                    return;
                } else {
                    return;
                }
            case 21:
                if (i == -1) {
                    ((vdc) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((aic) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                if (i == -1) {
                    ((wkc) obj).finishFragment();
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
                    ((uuc) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == 1) {
                    ((evc) obj).dismiss();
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
                    userInfoActivity.o0(true);
                    return;
                } else {
                    return;
                }
            case 28:
                if (i == -1) {
                    ((mxc) obj).dismiss();
                    return;
                }
                return;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i == -1) {
                    usersSelectActivity.finishFragment();
                    return;
                } else if (i == 1) {
                    usersSelectActivity.j0();
                    return;
                } else {
                    return;
                }
        }
    }
}
