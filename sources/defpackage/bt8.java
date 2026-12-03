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
public final class bt8 extends d6 {
    public final byte a;
    public final Object b;

    public bt8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        qw8 qw8Var;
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
                    ((dt8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((ht8) obj).a(false, false);
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((kqc) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    qw8 qw8Var2 = profileActivity.O;
                    if (qw8Var2 != null) {
                        sla slaVar = qw8Var2.b0;
                        if (slaVar != null && slaVar.h()) {
                            slaVar.j();
                        }
                        vla vlaVar = qw8Var2.c0;
                        if (vlaVar != null && vlaVar.f) {
                            qw8Var2.v1(true);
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
                    qw8 qw8Var3 = profileActivity.O;
                    if (qw8Var3 == null || !qw8Var3.F(true)) {
                        if (!profileActivity.J0 && (qw8Var = profileActivity.O) != null && qw8Var.s0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.J0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new c59(bundle));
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
                z29 z29Var = (z29) obj;
                boolean z2 = z29Var.J;
                lka lkaVar = z29Var.K;
                if (i == -1) {
                    z29Var.finishFragment();
                    return;
                } else if (i == 1 && z29Var.getParentActivity() != null) {
                    la6 a = t29.a();
                    a.o(z29Var.w);
                    String obj2 = z29Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (z29Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(z29Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (z29Var.w != 1) {
                        str = "";
                    } else {
                        str = z29Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (z29Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = z29Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (z29Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = z29Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    lkaVar.a = a.c();
                    SharedPreferences e1 = ah7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        mka.a(lkaVar);
                        mka.w1 = lkaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        mka.y();
                    }
                    if (z2 || mka.w1 == lkaVar) {
                        lkaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, lkaVar.a);
                    }
                    edit.commit();
                    es7.e().k(281, new Object[0]);
                    z29Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 6:
                h69 h69Var = (h69) obj;
                ArrayList arrayList = h69Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        h69Var.finishFragment();
                        return;
                    } else {
                        h69Var.e0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        k69 c = l69.f(h69.Z(h69Var)).c(intValue2);
                        if (c != null) {
                            h69.h0(h69Var.getParentActivity(), h69.a0(h69Var), null, c, h69.b0(h69Var), new hr0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h69Var.getResourceProvider(), h69Var.getParentActivity());
                    String G = qf6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = G;
                    qdVar.U = qf6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(qf6.M0(2131746035, null), new i48(this, (byte) 23));
                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                    h69Var.showDialog(qdVar);
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((x99) obj).finishFragment();
                    return;
                }
                return;
            case 8:
                if (i == -1) {
                    ((yi9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((pj9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((uu9) obj).finishFragment();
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
                gha ghaVar = (gha) obj;
                if (i == -1) {
                    if (ghaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", ghaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        ghaVar.presentFragment(new c59(bundle2));
                        return;
                    }
                    ghaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    ghaVar.k0(new e(null));
                    return;
                } else {
                    return;
                }
            case 15:
                ((zja) obj).onBackPressed();
                return;
            case 16:
                if (i == -1) {
                    ((p7b) obj).finishFragment();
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
                    ((xkb) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                uwb uwbVar = (uwb) obj;
                if (i == -1) {
                    uwbVar.finishFragment();
                    return;
                } else if (i == 1) {
                    uwbVar.e0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((syb) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((a3c) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((x5c) obj).finishFragment();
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
                    ((nfc) obj).finishFragment();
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
                k0d k0dVar = (k0d) obj;
                if (i == -1) {
                    k0dVar.finishFragment();
                    return;
                } else if (i == 2) {
                    ywc.O0(k0d.d0(k0dVar), k0dVar.getResourceProvider(), k0dVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    k0dVar.t0();
                    return;
                } else {
                    return;
                }
        }
    }
}
