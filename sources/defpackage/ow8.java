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
public final class ow8 extends d6 {
    public final byte a;
    public final Object b;

    public ow8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        wy8 wy8Var;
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
                    ((qw8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((uw8) obj).a(false, false);
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((quc) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    wy8 wy8Var2 = profileActivity.O;
                    if (wy8Var2 != null) {
                        lpa lpaVar = wy8Var2.b0;
                        if (lpaVar != null && lpaVar.h()) {
                            lpaVar.j();
                        }
                        ppa ppaVar = wy8Var2.c0;
                        if (ppaVar != null && ppaVar.f) {
                            wy8Var2.v1(true);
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
                    wy8 wy8Var3 = profileActivity.O;
                    if (wy8Var3 == null || !wy8Var3.F(true)) {
                        if (!profileActivity.J0 && (wy8Var = profileActivity.O) != null && wy8Var.s0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.J0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new v89(bundle));
                            return;
                        } else {
                            profileActivity.finishFragment();
                            return;
                        }
                    }
                    return;
                }
            case 4:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                t69 t69Var = (t69) obj;
                boolean z2 = t69Var.J;
                foa foaVar = t69Var.K;
                if (i == -1) {
                    t69Var.finishFragment();
                    return;
                } else if (i == 1 && t69Var.getParentActivity() != null) {
                    cd6 a = o69.a();
                    a.o(t69Var.w);
                    String obj2 = t69Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (t69Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(t69Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (t69Var.w != 1) {
                        str = "";
                    } else {
                        str = t69Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (t69Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = t69Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (t69Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = t69Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    foaVar.a = a.c();
                    SharedPreferences e1 = lj7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        goa.a(foaVar);
                        goa.x1 = foaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        goa.y();
                    }
                    if (z2 || goa.x1 == foaVar) {
                        foaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, foaVar.a);
                    }
                    edit.commit();
                    rv7.e().k(283, new Object[0]);
                    t69Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 6:
                z99 z99Var = (z99) obj;
                ArrayList arrayList = z99Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        z99Var.finishFragment();
                        return;
                    } else {
                        z99Var.f0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        ca9 c = da9.f(z99.a0(z99Var)).c(intValue2);
                        if (c != null) {
                            z99.i0(z99Var.getParentActivity(), z99.b0(z99Var), null, c, z99.c0(z99Var), new sr0(this, intValue2, (byte) 5));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z99Var.getResourceProvider(), z99Var.getParentActivity());
                    String G = hi6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = G;
                    deVar.U = hi6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(hi6.M0(2131745963, null), new x78(this, (byte) 23));
                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                    z99Var.showDialog(deVar);
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((od9) obj).finishFragment();
                    return;
                }
                return;
            case 8:
                if (i == -1) {
                    ((hm9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((ym9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((iy9) obj).finishFragment();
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
                zka zkaVar = (zka) obj;
                if (i == -1) {
                    if (zkaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", zkaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        zkaVar.presentFragment(new v89(bundle2));
                        return;
                    }
                    zkaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    zkaVar.l0(new e(null));
                    return;
                } else {
                    return;
                }
            case 15:
                ((tna) obj).onBackPressed();
                return;
            case 16:
                if (i == -1) {
                    ((sbb) obj).finishFragment();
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
                stickersActivity.p0(i);
                return;
            case 18:
                if (i == -1) {
                    ((cpb) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                f1c f1cVar = (f1c) obj;
                if (i == -1) {
                    f1cVar.finishFragment();
                    return;
                } else if (i == 1) {
                    f1cVar.f0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((e3c) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((j7c) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((fac) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i == -1) {
                    if (twoStepVerificationActivity.Y >= 0) {
                        twoStepVerificationActivity.D0();
                        return;
                    } else {
                        twoStepVerificationActivity.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    twoStepVerificationActivity.z0();
                    return;
                } else {
                    return;
                }
            case 24:
                if (i == -1) {
                    ((tjc) obj).finishFragment();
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
                    userInfoActivity.i0(true);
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
                    usersSelectActivity.d0();
                    return;
                } else {
                    return;
                }
            default:
                t4d t4dVar = (t4d) obj;
                if (i == -1) {
                    t4dVar.finishFragment();
                    return;
                } else if (i == 2) {
                    i1d.P0(t4d.e0(t4dVar), t4dVar.getResourceProvider(), t4dVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    t4dVar.u0();
                    return;
                } else {
                    return;
                }
        }
    }
}
