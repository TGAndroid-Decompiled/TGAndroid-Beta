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
public final class ms8 extends d6 {
    public final byte a;
    public final Object b;

    public ms8(Object obj, byte b) {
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
                    ((os8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((ss8) obj).a(false, false);
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((ppc) obj).a(false, false);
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
                zv8 zv8Var = profileActivity.O;
                if (zv8Var == null || !zv8Var.E(true)) {
                    if (profileActivity.J0) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", profileActivity.f1);
                        bundle.putLong("user_id", profileActivity.e1);
                        profileActivity.presentFragment(new l49(bundle));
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
                i29 i29Var = (i29) obj;
                boolean z2 = i29Var.J;
                vja vjaVar = i29Var.K;
                if (i == -1) {
                    i29Var.finishFragment();
                    return;
                } else if (i == 1 && i29Var.getParentActivity() != null) {
                    q96 a = c29.a();
                    a.o(i29Var.w);
                    String obj2 = i29Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (i29Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(i29Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (i29Var.w != 1) {
                        str = "";
                    } else {
                        str = i29Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (i29Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = i29Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (i29Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = i29Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    vjaVar.a = a.c();
                    SharedPreferences e1 = fg7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        wja.a(vjaVar);
                        wja.x1 = vjaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        wja.y();
                    }
                    if (z2 || wja.x1 == vjaVar) {
                        vjaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, vjaVar.a);
                    }
                    edit.commit();
                    or7.e().k(281, new Object[0]);
                    i29Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 6:
                p59 p59Var = (p59) obj;
                ArrayList arrayList = p59Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        p59Var.finishFragment();
                        return;
                    } else {
                        p59Var.e0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        s59 c = t59.f(p59.Z(p59Var)).c(intValue2);
                        if (c != null) {
                            p59.h0(p59Var.getParentActivity(), p59.a0(p59Var), null, c, p59.b0(p59Var), new uq0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, p59Var.getResourceProvider(), p59Var.getParentActivity());
                    String G = ue6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = G;
                    hdVar.U = ue6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(ue6.M0(2131746035, null), new s38(this, (byte) 23));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    p59Var.showDialog(hdVar);
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((f99) obj).finishFragment();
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
                    ((eu9) obj).finishFragment();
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
                rga rgaVar = (rga) obj;
                if (i == -1) {
                    if (rgaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", rgaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        rgaVar.presentFragment(new l49(bundle2));
                        return;
                    }
                    rgaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    rgaVar.k0(new e(null));
                    return;
                } else {
                    return;
                }
            case 15:
                ((jja) obj).onBackPressed();
                return;
            case 16:
                if (i == -1) {
                    ((w6b) obj).finishFragment();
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
                    ((ekb) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                cwb cwbVar = (cwb) obj;
                if (i == -1) {
                    cwbVar.finishFragment();
                    return;
                } else if (i == 1) {
                    cwbVar.e0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((ayb) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((h2c) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((e5c) obj).finishFragment();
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
                    ((sec) obj).finishFragment();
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
                pzc pzcVar = (pzc) obj;
                if (i == -1) {
                    pzcVar.finishFragment();
                    return;
                } else if (i == 2) {
                    dwc.O0(pzc.d0(pzcVar), pzcVar.getResourceProvider(), pzcVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    pzcVar.t0();
                    return;
                } else {
                    return;
                }
        }
    }
}
