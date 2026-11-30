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
public final class fr8 extends d6 {
    public final byte a;
    public final Object b;

    public fr8(Object obj, byte b) {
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
                    ((PrivacySettingsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((jr8) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((nr8) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((hoc) obj).a(false, false);
                    return;
                }
                return;
            case 4:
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
                vu8 vu8Var = profileActivity.O;
                if (vu8Var == null || !vu8Var.E(true)) {
                    if (profileActivity.J0) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", profileActivity.f1);
                        bundle.putLong("user_id", profileActivity.e1);
                        profileActivity.presentFragment(new h39(bundle));
                        return;
                    }
                    profileActivity.finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                e19 e19Var = (e19) obj;
                boolean z2 = e19Var.J;
                pia piaVar = e19Var.K;
                if (i == -1) {
                    e19Var.finishFragment();
                    return;
                } else if (i == 1 && e19Var.getParentActivity() != null) {
                    s86 a = y09.a();
                    a.o(e19Var.w);
                    String obj2 = e19Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (e19Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(e19Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (e19Var.w != 1) {
                        str = "";
                    } else {
                        str = e19Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (e19Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = e19Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (e19Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = e19Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    piaVar.a = a.c();
                    SharedPreferences e1 = ef7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        qia.a(piaVar);
                        qia.x1 = piaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        qia.y();
                    }
                    if (z2 || qia.x1 == piaVar) {
                        piaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, piaVar.a);
                    }
                    edit.commit();
                    lq7.e().k(281, new Object[0]);
                    e19Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 7:
                l49 l49Var = (l49) obj;
                ArrayList arrayList = l49Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        l49Var.finishFragment();
                        return;
                    } else {
                        l49Var.d0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        o49 c = p49.f(l49.Y(l49Var)).c(intValue2);
                        if (c != null) {
                            l49.g0(l49Var.getParentActivity(), l49.Z(l49Var), null, c, l49.a0(l49Var), new jq0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l49Var.getResourceProvider(), l49Var.getParentActivity());
                    String G = xd6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = G;
                    idVar.U = xd6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(xd6.M0(2131746040, null), new o28(this, (byte) 23));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    l49Var.showDialog(idVar);
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((b89) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((eh9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((vh9) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((bt9) obj).finishFragment();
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
                mfa mfaVar = (mfa) obj;
                if (i == -1) {
                    if (mfaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", mfaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        mfaVar.presentFragment(new h39(bundle2));
                        return;
                    }
                    mfaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    mfaVar.j0(new e(null));
                    return;
                } else {
                    return;
                }
            case 16:
                ((dia) obj).onBackPressed();
                return;
            case 17:
                if (i == -1) {
                    ((q5b) obj).finishFragment();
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
                stickersActivity.n0(i);
                return;
            case 19:
                if (i == -1) {
                    ((yib) obj).finishFragment();
                    return;
                }
                return;
            case 20:
                vub vubVar = (vub) obj;
                if (i == -1) {
                    vubVar.finishFragment();
                    return;
                } else if (i == 1) {
                    vubVar.d0();
                    return;
                } else {
                    return;
                }
            case 21:
                if (i == -1) {
                    ((swb) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((y0c) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                if (i == -1) {
                    ((x3c) obj).finishFragment();
                    return;
                }
                return;
            case 24:
                if (i == -1) {
                    TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                    if (twoStepVerificationActivity.Y >= 0) {
                        twoStepVerificationActivity.B0();
                        return;
                    } else {
                        twoStepVerificationActivity.finishFragment();
                        return;
                    }
                }
                return;
            case 25:
                if (i == -1) {
                    ((ldc) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i == -1) {
                    if (userInfoActivity.onBackPressed(true)) {
                        userInfoActivity.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    userInfoActivity.g0(true);
                    return;
                } else {
                    return;
                }
            case 27:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i == -1) {
                    usersSelectActivity.finishFragment();
                    return;
                } else if (i == 1) {
                    usersSelectActivity.b0();
                    return;
                } else {
                    return;
                }
            default:
                kyc kycVar = (kyc) obj;
                if (i == -1) {
                    kycVar.finishFragment();
                    return;
                } else if (i == 2) {
                    zuc.N0(kyc.c0(kycVar), kycVar.getResourceProvider(), kycVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    kycVar.s0();
                    return;
                } else {
                    return;
                }
        }
    }
}
