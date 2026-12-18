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
public final class h39 extends d6 {
    public final byte a;
    public final Object b;

    public h39(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        s59 s59Var;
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
                    ((m39) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((q39) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((c5d) obj).a(false, false);
                    return;
                }
                return;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    s59 s59Var2 = profileActivity.R;
                    if (s59Var2 != null) {
                        mxa mxaVar = s59Var2.O;
                        if (mxaVar != null && mxaVar.h()) {
                            mxaVar.j();
                        }
                        pxa pxaVar = s59Var2.P;
                        if (pxaVar != null && pxaVar.f) {
                            s59Var2.v1(true);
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
                    s59 s59Var3 = profileActivity.R;
                    if (s59Var3 == null || !s59Var3.E(true)) {
                        if (!profileActivity.M0 && (s59Var = profileActivity.R) != null && s59Var.t0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.M0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.i1);
                            bundle.putLong("user_id", profileActivity.h1);
                            profileActivity.presentFragment(new tf9(bundle));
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
                od9 od9Var = (od9) obj;
                boolean z2 = od9Var.M;
                gwa gwaVar = od9Var.N;
                if (i == -1) {
                    od9Var.finishFragment();
                    return;
                } else if (i == 1 && od9Var.getParentActivity() != null) {
                    ji6 a = jd9.a();
                    a.o(od9Var.w);
                    String obj2 = od9Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (od9Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(od9Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (od9Var.w != 1) {
                        str = "";
                    } else {
                        str = od9Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (od9Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = od9Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (od9Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = od9Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    gwaVar.a = a.c();
                    SharedPreferences e1 = ep7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        hwa.a(gwaVar);
                        hwa.x1 = gwaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        hwa.y();
                    }
                    if (z2 || hwa.x1 == gwaVar) {
                        gwaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, gwaVar.a);
                    }
                    edit.commit();
                    v18.e().k(283, new Object[0]);
                    od9Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 7:
                xg9 xg9Var = (xg9) obj;
                ArrayList arrayList = xg9Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        xg9Var.finishFragment();
                        return;
                    } else {
                        xg9Var.l0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        ah9 c = bh9.f(xg9.g0(xg9Var)).c(intValue2);
                        if (c != null) {
                            xg9.o0(xg9Var.getParentActivity(), xg9.h0(xg9Var), null, c, xg9.i0(xg9Var), new is0(this, intValue2, (byte) 5));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xg9Var.getResourceProvider(), xg9Var.getParentActivity());
                    String G = on6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = G;
                    eeVar.X = on6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(on6.M0(2131745927, null), new td8(this, (byte) 25));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    xg9Var.showDialog(eeVar);
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((mk9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((it9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((au9) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((s5a) obj).finishFragment();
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
                ata ataVar = (ata) obj;
                if (i == -1) {
                    if (ataVar.R) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", ataVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        ataVar.presentFragment(new tf9(bundle2));
                        return;
                    }
                    ataVar.finishFragment();
                    return;
                } else if (i == 2) {
                    ataVar.r0(new e(null));
                    return;
                } else {
                    return;
                }
            case 16:
                ((tva) obj).onBackPressed();
                return;
            case 17:
                if (i == -1) {
                    ((njb) obj).finishFragment();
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
                stickersActivity.v0(i);
                return;
            case 19:
                if (i == -1) {
                    ((hxb) obj).finishFragment();
                    return;
                }
                return;
            case 20:
                o9c o9cVar = (o9c) obj;
                if (i == -1) {
                    o9cVar.finishFragment();
                    return;
                } else if (i == 1) {
                    o9cVar.l0();
                    return;
                } else {
                    return;
                }
            case 21:
                if (i == -1) {
                    ((qbc) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((ufc) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                if (i == -1) {
                    ((sic) obj).finishFragment();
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
                    ((msc) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == 1) {
                    ((wsc) obj).dismiss();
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
            default:
                ffd ffdVar = (ffd) obj;
                if (i == -1) {
                    ffdVar.finishFragment();
                    return;
                } else if (i == 2) {
                    vbd.W0(ffd.k0(ffdVar), ffdVar.getResourceProvider(), ffdVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    ffdVar.B0();
                    return;
                } else {
                    return;
                }
        }
    }
}
