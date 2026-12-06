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
public final class qu8 extends d6 {
    public final byte a;
    public final Object b;

    public qu8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        vw8 vw8Var;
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
                    ((su8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((wu8) obj).a(false, false);
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((gsc) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    vw8 vw8Var2 = profileActivity.O;
                    if (vw8Var2 != null) {
                        mna mnaVar = vw8Var2.b0;
                        if (mnaVar != null && mnaVar.h()) {
                            mnaVar.j();
                        }
                        pna pnaVar = vw8Var2.c0;
                        if (pnaVar != null && pnaVar.f) {
                            vw8Var2.v1(true);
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
                    vw8 vw8Var3 = profileActivity.O;
                    if (vw8Var3 == null || !vw8Var3.F(true)) {
                        if (!profileActivity.J0 && (vw8Var = profileActivity.O) != null && vw8Var.s0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.J0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new u69(bundle));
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
                q49 q49Var = (q49) obj;
                boolean z2 = q49Var.J;
                ema emaVar = q49Var.K;
                if (i == -1) {
                    q49Var.finishFragment();
                    return;
                } else if (i == 1 && q49Var.getParentActivity() != null) {
                    ab6 a = k49.a();
                    a.o(q49Var.w);
                    String obj2 = q49Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (q49Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(q49Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (q49Var.w != 1) {
                        str = "";
                    } else {
                        str = q49Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (q49Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = q49Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (q49Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = q49Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    emaVar.a = a.c();
                    SharedPreferences e1 = qh7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        fma.a(emaVar);
                        fma.w1 = emaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        fma.y();
                    }
                    if (z2 || fma.w1 == emaVar) {
                        emaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, emaVar.a);
                    }
                    edit.commit();
                    yt7.e().k(283, new Object[0]);
                    q49Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 6:
                z79 z79Var = (z79) obj;
                ArrayList arrayList = z79Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        z79Var.finishFragment();
                        return;
                    } else {
                        z79Var.e0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        c89 c = d89.f(z79.Z(z79Var)).c(intValue2);
                        if (c != null) {
                            z79.h0(z79Var.getParentActivity(), z79.a0(z79Var), null, c, z79.b0(z79Var), new mr0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z79Var.getResourceProvider(), z79Var.getParentActivity());
                    String G = fg6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = G;
                    wdVar.U = fg6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(fg6.M0(2131745996, null), new z58(this, (byte) 23));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    z79Var.showDialog(wdVar);
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((nb9) obj).finishFragment();
                    return;
                }
                return;
            case 8:
                if (i == -1) {
                    ((pk9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((gl9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((mw9) obj).finishFragment();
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
                yia yiaVar = (yia) obj;
                if (i == -1) {
                    if (yiaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", yiaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        yiaVar.presentFragment(new u69(bundle2));
                        return;
                    }
                    yiaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    yiaVar.k0(new e(null));
                    return;
                } else {
                    return;
                }
            case 15:
                ((qla) obj).onBackPressed();
                return;
            case 16:
                if (i == -1) {
                    ((l9b) obj).finishFragment();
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
                    ((smb) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                syb sybVar = (syb) obj;
                if (i == -1) {
                    sybVar.finishFragment();
                    return;
                } else if (i == 1) {
                    sybVar.e0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((p0c) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((v4c) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((r7c) obj).finishFragment();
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
                    ((jhc) obj).finishFragment();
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
                e2d e2dVar = (e2d) obj;
                if (i == -1) {
                    e2dVar.finishFragment();
                    return;
                } else if (i == 2) {
                    wyc.O0(e2d.d0(e2dVar), e2dVar.getResourceProvider(), e2dVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    e2dVar.t0();
                    return;
                } else {
                    return;
                }
        }
    }
}
