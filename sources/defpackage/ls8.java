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
public final class ls8 extends d6 {
    public final byte a;
    public final Object b;

    public ls8(Object obj, byte b) {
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
                    ((ns8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((rs8) obj).a(false, false);
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((mpc) obj).a(false, false);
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
                yv8 yv8Var = profileActivity.O;
                if (yv8Var == null || !yv8Var.E(true)) {
                    if (profileActivity.J0) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", profileActivity.f1);
                        bundle.putLong("user_id", profileActivity.e1);
                        profileActivity.presentFragment(new j49(bundle));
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
                h29 h29Var = (h29) obj;
                boolean z2 = h29Var.J;
                uja ujaVar = h29Var.K;
                if (i == -1) {
                    h29Var.finishFragment();
                    return;
                } else if (i == 1 && h29Var.getParentActivity() != null) {
                    q96 a = b29.a();
                    a.o(h29Var.w);
                    String obj2 = h29Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (h29Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(h29Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (h29Var.w != 1) {
                        str = "";
                    } else {
                        str = h29Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (h29Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = h29Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (h29Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = h29Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    ujaVar.a = a.c();
                    SharedPreferences e1 = fg7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        vja.a(ujaVar);
                        vja.x1 = ujaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        vja.y();
                    }
                    if (z2 || vja.x1 == ujaVar) {
                        ujaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, ujaVar.a);
                    }
                    edit.commit();
                    nr7.e().k(281, new Object[0]);
                    h29Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 6:
                n59 n59Var = (n59) obj;
                ArrayList arrayList = n59Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        n59Var.finishFragment();
                        return;
                    } else {
                        n59Var.d0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        q59 c = r59.f(n59.Y(n59Var)).c(intValue2);
                        if (c != null) {
                            n59.g0(n59Var.getParentActivity(), n59.Z(n59Var), null, c, n59.a0(n59Var), new uq0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n59Var.getResourceProvider(), n59Var.getParentActivity());
                    String G = ve6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = G;
                    hdVar.U = ve6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(ve6.M0(2131746040, null), new d38(this, (byte) 24));
                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                    n59Var.showDialog(hdVar);
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((d99) obj).finishFragment();
                    return;
                }
                return;
            case 8:
                if (i == -1) {
                    ((ii9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((zi9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((du9) obj).finishFragment();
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
                qga qgaVar = (qga) obj;
                if (i == -1) {
                    if (qgaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", qgaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        qgaVar.presentFragment(new j49(bundle2));
                        return;
                    }
                    qgaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    qgaVar.j0(new e(null));
                    return;
                } else {
                    return;
                }
            case 15:
                ((ija) obj).onBackPressed();
                return;
            case 16:
                if (i == -1) {
                    ((v6b) obj).finishFragment();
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
                stickersActivity.n0(i);
                return;
            case 18:
                if (i == -1) {
                    ((dkb) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                awb awbVar = (awb) obj;
                if (i == -1) {
                    awbVar.finishFragment();
                    return;
                } else if (i == 1) {
                    awbVar.d0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((zxb) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((f2c) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((c5c) obj).finishFragment();
                    return;
                }
                return;
            case 23:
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
            case 24:
                if (i == -1) {
                    ((qec) obj).finishFragment();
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
                    userInfoActivity.g0(true);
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
                    usersSelectActivity.b0();
                    return;
                } else {
                    return;
                }
            default:
                nzc nzcVar = (nzc) obj;
                if (i == -1) {
                    nzcVar.finishFragment();
                    return;
                } else if (i == 2) {
                    cwc.N0(nzc.c0(nzcVar), nzcVar.getResourceProvider(), nzcVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    nzcVar.s0();
                    return;
                } else {
                    return;
                }
        }
    }
}
