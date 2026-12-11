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
public final class mv8 extends d6 {
    public final byte a;
    public final Object b;

    public mv8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        sx8 sx8Var;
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
                    ((ov8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((sv8) obj).a(false, false);
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((psc) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    sx8 sx8Var2 = profileActivity.O;
                    if (sx8Var2 != null) {
                        aoa aoaVar = sx8Var2.b0;
                        if (aoaVar != null && aoaVar.h()) {
                            aoaVar.j();
                        }
                        doa doaVar = sx8Var2.c0;
                        if (doaVar != null && doaVar.f) {
                            sx8Var2.v1(true);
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
                    sx8 sx8Var3 = profileActivity.O;
                    if (sx8Var3 == null || !sx8Var3.F(true)) {
                        if (!profileActivity.J0 && (sx8Var = profileActivity.O) != null && sx8Var.s0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.J0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new r79(bundle));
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
                p59 p59Var = (p59) obj;
                boolean z2 = p59Var.J;
                tma tmaVar = p59Var.K;
                if (i == -1) {
                    p59Var.finishFragment();
                    return;
                } else if (i == 1 && p59Var.getParentActivity() != null) {
                    ec6 a = k59.a();
                    a.o(p59Var.w);
                    String obj2 = p59Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (p59Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(p59Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (p59Var.w != 1) {
                        str = "";
                    } else {
                        str = p59Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (p59Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = p59Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (p59Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = p59Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    tmaVar.a = a.c();
                    SharedPreferences e1 = li7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        uma.a(tmaVar);
                        uma.w1 = tmaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        uma.y();
                    }
                    if (z2 || uma.w1 == tmaVar) {
                        tmaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, tmaVar.a);
                    }
                    edit.commit();
                    ru7.e().k(283, new Object[0]);
                    p59Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 6:
                v89 v89Var = (v89) obj;
                ArrayList arrayList = v89Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        v89Var.finishFragment();
                        return;
                    } else {
                        v89Var.f0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        y89 c = z89.f(v89.a0(v89Var)).c(intValue2);
                        if (c != null) {
                            v89.i0(v89Var.getParentActivity(), v89.b0(v89Var), null, c, v89.c0(v89Var), new sr0(this, intValue2, (byte) 5));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v89Var.getResourceProvider(), v89Var.getParentActivity());
                    String G = jh6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = G;
                    ceVar.U = jh6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(jh6.M0(2131745979, null), new e68(this, (byte) 24));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    v89Var.showDialog(ceVar);
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((jc9) obj).finishFragment();
                    return;
                }
                return;
            case 8:
                if (i == -1) {
                    ((bl9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((sl9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((zw9) obj).finishFragment();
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
                mja mjaVar = (mja) obj;
                if (i == -1) {
                    if (mjaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", mjaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        mjaVar.presentFragment(new r79(bundle2));
                        return;
                    }
                    mjaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    mjaVar.l0(new e(null));
                    return;
                } else {
                    return;
                }
            case 15:
                ((gma) obj).onBackPressed();
                return;
            case 16:
                if (i == -1) {
                    ((cab) obj).finishFragment();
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
                    ((knb) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                hzb hzbVar = (hzb) obj;
                if (i == -1) {
                    hzbVar.finishFragment();
                    return;
                } else if (i == 1) {
                    hzbVar.f0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((e1c) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((j5c) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((f8c) obj).finishFragment();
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
                    ((thc) obj).finishFragment();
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
                p2d p2dVar = (p2d) obj;
                if (i == -1) {
                    p2dVar.finishFragment();
                    return;
                } else if (i == 2) {
                    hzc.P0(p2d.e0(p2dVar), p2dVar.getResourceProvider(), p2dVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    p2dVar.u0();
                    return;
                } else {
                    return;
                }
        }
    }
}
