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
public final class ku8 extends d6 {
    public final byte a;
    public final Object b;

    public ku8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        wx8 wx8Var;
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
                    ((mu8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((qu8) obj).a(false, false);
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((yrc) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    wx8 wx8Var2 = profileActivity.O;
                    if (wx8Var2 != null) {
                        ana anaVar = wx8Var2.b0;
                        if (anaVar != null && anaVar.h()) {
                            anaVar.j();
                        }
                        dna dnaVar = wx8Var2.c0;
                        if (dnaVar != null && dnaVar.f) {
                            wx8Var2.v1(true);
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
                    wx8 wx8Var3 = profileActivity.O;
                    if (wx8Var3 == null || !wx8Var3.F(true)) {
                        if (!profileActivity.J0 && (wx8Var = profileActivity.O) != null && wx8Var.s0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.J0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new l69(bundle));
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
                h49 h49Var = (h49) obj;
                boolean z2 = h49Var.J;
                sla slaVar = h49Var.K;
                if (i == -1) {
                    h49Var.finishFragment();
                    return;
                } else if (i == 1 && h49Var.getParentActivity() != null) {
                    va6 a = b49.a();
                    a.o(h49Var.w);
                    String obj2 = h49Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (h49Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(h49Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (h49Var.w != 1) {
                        str = "";
                    } else {
                        str = h49Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (h49Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = h49Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (h49Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = h49Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    slaVar.a = a.c();
                    SharedPreferences e1 = kh7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        tla.a(slaVar);
                        tla.w1 = slaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        tla.y();
                    }
                    if (z2 || tla.w1 == slaVar) {
                        slaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, slaVar.a);
                    }
                    edit.commit();
                    rt7.e().k(283, new Object[0]);
                    h49Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 6:
                q79 q79Var = (q79) obj;
                ArrayList arrayList = q79Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        q79Var.finishFragment();
                        return;
                    } else {
                        q79Var.e0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        t79 c = u79.f(q79.Z(q79Var)).c(intValue2);
                        if (c != null) {
                            q79.h0(q79Var.getParentActivity(), q79.a0(q79Var), null, c, q79.b0(q79Var), new hr0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, q79Var.getResourceProvider(), q79Var.getParentActivity());
                    String G = ag6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = G;
                    qdVar.U = ag6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(ag6.M0(2131745995, null), new r58(this, (byte) 23));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    q79Var.showDialog(qdVar);
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((eb9) obj).finishFragment();
                    return;
                }
                return;
            case 8:
                if (i == -1) {
                    ((ek9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((vk9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((bw9) obj).finishFragment();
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
                nia niaVar = (nia) obj;
                if (i == -1) {
                    if (niaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", niaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        niaVar.presentFragment(new l69(bundle2));
                        return;
                    }
                    niaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    niaVar.k0(new e(null));
                    return;
                } else {
                    return;
                }
            case 15:
                ((fla) obj).onBackPressed();
                return;
            case 16:
                if (i == -1) {
                    ((c9b) obj).finishFragment();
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
                    ((kmb) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                lyb lybVar = (lyb) obj;
                if (i == -1) {
                    lybVar.finishFragment();
                    return;
                } else if (i == 1) {
                    lybVar.e0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((i0c) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((o4c) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((l7c) obj).finishFragment();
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
                    ((chc) obj).finishFragment();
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
                x1d x1dVar = (x1d) obj;
                if (i == -1) {
                    x1dVar.finishFragment();
                    return;
                } else if (i == 2) {
                    pyc.O0(x1d.d0(x1dVar), x1dVar.getResourceProvider(), x1dVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    x1dVar.t0();
                    return;
                } else {
                    return;
                }
        }
    }
}
