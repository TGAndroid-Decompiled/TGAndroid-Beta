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
public final class ey8 extends d6 {
    public final byte a;
    public final Object b;

    public ey8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        o09 o09Var;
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
                    ((iy8) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((my8) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((byc) obj).a(false, false);
                    return;
                }
                return;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    o09 o09Var2 = profileActivity.O;
                    if (o09Var2 != null) {
                        mra mraVar = o09Var2.L;
                        if (mraVar != null && mraVar.h()) {
                            mraVar.j();
                        }
                        pra praVar = o09Var2.M;
                        if (praVar != null && praVar.f) {
                            o09Var2.w1(true);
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
                    o09 o09Var3 = profileActivity.O;
                    if (o09Var3 == null || !o09Var3.E(true)) {
                        if (!profileActivity.J0 && (o09Var = profileActivity.O) != null && o09Var.u0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.J0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new sa9(bundle));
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
                q89 q89Var = (q89) obj;
                boolean z2 = q89Var.J;
                gqa gqaVar = q89Var.K;
                if (i == -1) {
                    q89Var.finishFragment();
                    return;
                } else if (i == 1 && q89Var.getParentActivity() != null) {
                    rd6 a = l89.a();
                    a.o(q89Var.w);
                    String obj2 = q89Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (q89Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(q89Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (q89Var.w != 1) {
                        str = "";
                    } else {
                        str = q89Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (q89Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = q89Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (q89Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = q89Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    gqaVar.a = a.c();
                    SharedPreferences e1 = pk7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        hqa.a(gqaVar);
                        hqa.y1 = gqaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        hqa.A();
                    }
                    if (z2 || hqa.y1 == gqaVar) {
                        gqaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, gqaVar.a);
                    }
                    edit.commit();
                    xw7.e().k(286, new Object[0]);
                    q89Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 7:
                xb9 xb9Var = (xb9) obj;
                ArrayList arrayList = xb9Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        xb9Var.finishFragment();
                        return;
                    } else {
                        xb9Var.e0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        ac9 c = bc9.f(xb9.Z(xb9Var)).c(intValue2);
                        if (c != null) {
                            xb9.h0(xb9Var.getParentActivity(), xb9.a0(xb9Var), null, c, xb9.b0(xb9Var), new qr0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xb9Var.getResourceProvider(), xb9Var.getParentActivity());
                    String G = wi6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = G;
                    deVar.U = wi6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(wi6.M0(2131745913, null), new e78(this, (byte) 26));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                    xb9Var.showDialog(deVar);
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((mf9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((ho9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((yo9) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((f0a) obj).finishFragment();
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
                bna bnaVar = (bna) obj;
                if (i == -1) {
                    if (bnaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", bnaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        bnaVar.presentFragment(new sa9(bundle2));
                        return;
                    }
                    bnaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    bnaVar.k0(new e(null));
                    return;
                } else {
                    return;
                }
            case 16:
                ((tpa) obj).onBackPressed();
                return;
            case 17:
                if (i == -1) {
                    ((pdb) obj).finishFragment();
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
                stickersActivity.p0(i);
                return;
            case 19:
                if (i == -1) {
                    ((orb) obj).finishFragment();
                    return;
                }
                return;
            case 20:
                t3c t3cVar = (t3c) obj;
                if (i == -1) {
                    t3cVar.finishFragment();
                    return;
                } else if (i == 1) {
                    t3cVar.e0();
                    return;
                } else {
                    return;
                }
            case 21:
                if (i == -1) {
                    ((x5c) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((cac) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                if (i == -1) {
                    ((ycc) obj).finishFragment();
                    return;
                }
                return;
            case 24:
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
            case 25:
                if (i == -1) {
                    ((lmc) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == 1) {
                    ((wmc) obj).dismiss();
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
                    userInfoActivity.h0(true);
                    return;
                } else {
                    return;
                }
            case 28:
                if (i == -1) {
                    ((dpc) obj).dismiss();
                    return;
                }
                return;
            default:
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
        }
    }
}
