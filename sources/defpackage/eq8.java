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
public final class eq8 extends d6 {
    public final byte a;
    public final Object b;

    public eq8(Object obj, byte b) {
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
                    ((iq8) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((mq8) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((jnc) obj).a(false, false);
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
                vt8 vt8Var = profileActivity.O;
                if (vt8Var == null || !vt8Var.E(true)) {
                    if (profileActivity.J0) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", profileActivity.f1);
                        bundle.putLong("user_id", profileActivity.e1);
                        profileActivity.presentFragment(new i29(bundle));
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
                d09 d09Var = (d09) obj;
                boolean z2 = d09Var.J;
                qha qhaVar = d09Var.K;
                if (i == -1) {
                    d09Var.finishFragment();
                    return;
                } else if (i == 1 && d09Var.getParentActivity() != null) {
                    k86 a = yz8.a();
                    a.o(d09Var.w);
                    String obj2 = d09Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (d09Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(d09Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (d09Var.w != 1) {
                        str = "";
                    } else {
                        str = d09Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (d09Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = d09Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (d09Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = d09Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    qhaVar.a = a.c();
                    SharedPreferences f1 = ye7.f1();
                    SharedPreferences.Editor edit = f1.edit();
                    if (z2) {
                        rha.a(qhaVar);
                        rha.x1 = qhaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = f1.getBoolean("proxy_enabled", false);
                        rha.y();
                    }
                    if (z2 || rha.x1 == qhaVar) {
                        qhaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, qhaVar.a);
                    }
                    edit.commit();
                    op7.e().k(281, new Object[0]);
                    d09Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 7:
                m39 m39Var = (m39) obj;
                ArrayList arrayList = m39Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        m39Var.finishFragment();
                        return;
                    } else {
                        m39Var.e0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        p39 c = q39.f(m39.Z(m39Var)).c(intValue2);
                        if (c != null) {
                            m39.h0(m39Var.getParentActivity(), m39.a0(m39Var), null, c, m39.b0(m39Var), new jr0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m39Var.getResourceProvider(), m39Var.getParentActivity());
                    String G = nd6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = G;
                    ieVar.U = nd6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(nd6.M0(2131746016, null), new ez7(this, (byte) 26));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    m39Var.showDialog(ieVar);
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((c79) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((hg9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((yg9) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((cs9) obj).finishFragment();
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
                mea meaVar = (mea) obj;
                if (i == -1) {
                    if (meaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", meaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        meaVar.presentFragment(new i29(bundle2));
                        return;
                    }
                    meaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    meaVar.k0(new e(null));
                    return;
                } else {
                    return;
                }
            case 16:
                ((dha) obj).onBackPressed();
                return;
            case 17:
                if (i == -1) {
                    ((q4b) obj).finishFragment();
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
                stickersActivity.o0(i);
                return;
            case 19:
                if (i == -1) {
                    ((bib) obj).finishFragment();
                    return;
                }
                return;
            case 20:
                aub aubVar = (aub) obj;
                if (i == -1) {
                    aubVar.finishFragment();
                    return;
                } else if (i == 1) {
                    aubVar.e0();
                    return;
                } else {
                    return;
                }
            case 21:
                if (i == -1) {
                    ((xvb) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((b0c) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                if (i == -1) {
                    ((a3c) obj).finishFragment();
                    return;
                }
                return;
            case 24:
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
            case 25:
                if (i == -1) {
                    ((pcc) obj).finishFragment();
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
                    userInfoActivity.h0(true);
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
                    usersSelectActivity.c0();
                    return;
                } else {
                    return;
                }
            default:
                jxc jxcVar = (jxc) obj;
                if (i == -1) {
                    jxcVar.finishFragment();
                    return;
                } else if (i == 2) {
                    ytc.L0(jxc.d0(jxcVar), jxcVar.getResourceProvider(), jxcVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    jxcVar.t0();
                    return;
                } else {
                    return;
                }
        }
    }
}
