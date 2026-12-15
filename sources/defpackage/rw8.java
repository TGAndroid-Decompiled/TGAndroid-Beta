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
public final class rw8 extends d6 {
    public final byte a;
    public final Object b;

    public rw8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        zy8 zy8Var;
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
                    ((tw8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((xw8) obj).a(false, false);
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((uuc) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    zy8 zy8Var2 = profileActivity.O;
                    if (zy8Var2 != null) {
                        opa opaVar = zy8Var2.b0;
                        if (opaVar != null && opaVar.h()) {
                            opaVar.j();
                        }
                        spa spaVar = zy8Var2.c0;
                        if (spaVar != null && spaVar.f) {
                            zy8Var2.v1(true);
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
                    zy8 zy8Var3 = profileActivity.O;
                    if (zy8Var3 == null || !zy8Var3.F(true)) {
                        if (!profileActivity.J0 && (zy8Var = profileActivity.O) != null && zy8Var.s0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.J0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new y89(bundle));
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
                w69 w69Var = (w69) obj;
                boolean z2 = w69Var.J;
                ioa ioaVar = w69Var.K;
                if (i == -1) {
                    w69Var.finishFragment();
                    return;
                } else if (i == 1 && w69Var.getParentActivity() != null) {
                    fd6 a = r69.a();
                    a.o(w69Var.w);
                    String obj2 = w69Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (w69Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(w69Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (w69Var.w != 1) {
                        str = "";
                    } else {
                        str = w69Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (w69Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = w69Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (w69Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = w69Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    ioaVar.a = a.c();
                    SharedPreferences e1 = oj7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        joa.a(ioaVar);
                        joa.x1 = ioaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        joa.y();
                    }
                    if (z2 || joa.x1 == ioaVar) {
                        ioaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, ioaVar.a);
                    }
                    edit.commit();
                    uv7.e().k(283, new Object[0]);
                    w69Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 6:
                ca9 ca9Var = (ca9) obj;
                ArrayList arrayList = ca9Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        ca9Var.finishFragment();
                        return;
                    } else {
                        ca9Var.f0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        fa9 c = ga9.f(ca9.a0(ca9Var)).c(intValue2);
                        if (c != null) {
                            ca9.i0(ca9Var.getParentActivity(), ca9.b0(ca9Var), null, c, ca9.c0(ca9Var), new sr0(this, intValue2, (byte) 5));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ca9Var.getResourceProvider(), ca9Var.getParentActivity());
                    String G = ki6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = G;
                    deVar.U = ki6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(ki6.M0(2131745963, null), new a88(this, (byte) 23));
                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                    ca9Var.showDialog(deVar);
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((rd9) obj).finishFragment();
                    return;
                }
                return;
            case 8:
                if (i == -1) {
                    ((km9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((bn9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((ly9) obj).finishFragment();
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
                cla claVar = (cla) obj;
                if (i == -1) {
                    if (claVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", claVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        claVar.presentFragment(new y89(bundle2));
                        return;
                    }
                    claVar.finishFragment();
                    return;
                } else if (i == 2) {
                    claVar.l0(new e(null));
                    return;
                } else {
                    return;
                }
            case 15:
                ((wna) obj).onBackPressed();
                return;
            case 16:
                if (i == -1) {
                    ((vbb) obj).finishFragment();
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
                    ((ipb) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                j1c j1cVar = (j1c) obj;
                if (i == -1) {
                    j1cVar.finishFragment();
                    return;
                } else if (i == 1) {
                    j1cVar.f0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((i3c) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((n7c) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((jac) obj).finishFragment();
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
                    ((xjc) obj).finishFragment();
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
                x4d x4dVar = (x4d) obj;
                if (i == -1) {
                    x4dVar.finishFragment();
                    return;
                } else if (i == 2) {
                    m1d.P0(x4d.e0(x4dVar), x4dVar.getResourceProvider(), x4dVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    x4dVar.u0();
                    return;
                } else {
                    return;
                }
        }
    }
}
