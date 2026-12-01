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
public final class is8 extends d6 {
    public final byte a;
    public final Object b;

    public is8(Object obj, byte b) {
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
                    ((ks8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((os8) obj).a(false, false);
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((jpc) obj).a(false, false);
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
                vv8 vv8Var = profileActivity.O;
                if (vv8Var == null || !vv8Var.E(true)) {
                    if (profileActivity.J0) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", profileActivity.f1);
                        bundle.putLong("user_id", profileActivity.e1);
                        profileActivity.presentFragment(new g49(bundle));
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
                e29 e29Var = (e29) obj;
                boolean z2 = e29Var.J;
                rja rjaVar = e29Var.K;
                if (i == -1) {
                    e29Var.finishFragment();
                    return;
                } else if (i == 1 && e29Var.getParentActivity() != null) {
                    q96 a = y19.a();
                    a.o(e29Var.w);
                    String obj2 = e29Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (e29Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(e29Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (e29Var.w != 1) {
                        str = "";
                    } else {
                        str = e29Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (e29Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = e29Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (e29Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = e29Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    rjaVar.a = a.c();
                    SharedPreferences e1 = fg7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        sja.a(rjaVar);
                        sja.x1 = rjaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        sja.y();
                    }
                    if (z2 || sja.x1 == rjaVar) {
                        rjaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, rjaVar.a);
                    }
                    edit.commit();
                    kr7.e().k(281, new Object[0]);
                    e29Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 6:
                k59 k59Var = (k59) obj;
                ArrayList arrayList = k59Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        k59Var.finishFragment();
                        return;
                    } else {
                        k59Var.d0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        n59 c = o59.f(k59.Y(k59Var)).c(intValue2);
                        if (c != null) {
                            k59.g0(k59Var.getParentActivity(), k59.Z(k59Var), null, c, k59.a0(k59Var), new uq0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k59Var.getResourceProvider(), k59Var.getParentActivity());
                    String G = ue6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = G;
                    hdVar.U = ue6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(ue6.M0(2131746040, null), new a38(this, (byte) 24));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    k59Var.showDialog(hdVar);
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((b99) obj).finishFragment();
                    return;
                }
                return;
            case 8:
                if (i == -1) {
                    ((fi9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((wi9) obj).finishFragment();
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
                nga ngaVar = (nga) obj;
                if (i == -1) {
                    if (ngaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", ngaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        ngaVar.presentFragment(new g49(bundle2));
                        return;
                    }
                    ngaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    ngaVar.j0(new e(null));
                    return;
                } else {
                    return;
                }
            case 15:
                ((fja) obj).onBackPressed();
                return;
            case 16:
                if (i == -1) {
                    ((s6b) obj).finishFragment();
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
                    ((akb) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                xvb xvbVar = (xvb) obj;
                if (i == -1) {
                    xvbVar.finishFragment();
                    return;
                } else if (i == 1) {
                    xvbVar.d0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((wxb) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((c2c) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((z4c) obj).finishFragment();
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
                    ((nec) obj).finishFragment();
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
                kzc kzcVar = (kzc) obj;
                if (i == -1) {
                    kzcVar.finishFragment();
                    return;
                } else if (i == 2) {
                    zvc.N0(kzc.c0(kzcVar), kzcVar.getResourceProvider(), kzcVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    kzcVar.s0();
                    return;
                } else {
                    return;
                }
        }
    }
}
