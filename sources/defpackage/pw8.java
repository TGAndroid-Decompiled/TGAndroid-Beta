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
public final class pw8 extends d6 {
    public final byte a;
    public final Object b;

    public pw8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        xy8 xy8Var;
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
                    ((rw8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((vw8) obj).a(false, false);
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((suc) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    xy8 xy8Var2 = profileActivity.O;
                    if (xy8Var2 != null) {
                        mpa mpaVar = xy8Var2.b0;
                        if (mpaVar != null && mpaVar.h()) {
                            mpaVar.j();
                        }
                        qpa qpaVar = xy8Var2.c0;
                        if (qpaVar != null && qpaVar.f) {
                            xy8Var2.v1(true);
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
                    xy8 xy8Var3 = profileActivity.O;
                    if (xy8Var3 == null || !xy8Var3.F(true)) {
                        if (!profileActivity.J0 && (xy8Var = profileActivity.O) != null && xy8Var.s0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.J0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new w89(bundle));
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
                u69 u69Var = (u69) obj;
                boolean z2 = u69Var.J;
                goa goaVar = u69Var.K;
                if (i == -1) {
                    u69Var.finishFragment();
                    return;
                } else if (i == 1 && u69Var.getParentActivity() != null) {
                    dd6 a = p69.a();
                    a.o(u69Var.w);
                    String obj2 = u69Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (u69Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(u69Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (u69Var.w != 1) {
                        str = "";
                    } else {
                        str = u69Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (u69Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = u69Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (u69Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = u69Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    goaVar.a = a.c();
                    SharedPreferences e1 = mj7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        hoa.a(goaVar);
                        hoa.x1 = goaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        hoa.y();
                    }
                    if (z2 || hoa.x1 == goaVar) {
                        goaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, goaVar.a);
                    }
                    edit.commit();
                    sv7.e().k(283, new Object[0]);
                    u69Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 6:
                aa9 aa9Var = (aa9) obj;
                ArrayList arrayList = aa9Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        aa9Var.finishFragment();
                        return;
                    } else {
                        aa9Var.f0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        da9 c = ea9.f(aa9.a0(aa9Var)).c(intValue2);
                        if (c != null) {
                            aa9.i0(aa9Var.getParentActivity(), aa9.b0(aa9Var), null, c, aa9.c0(aa9Var), new sr0(this, intValue2, (byte) 5));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aa9Var.getResourceProvider(), aa9Var.getParentActivity());
                    String G = ii6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = G;
                    deVar.U = ii6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(ii6.M0(2131745963, null), new y78(this, (byte) 23));
                    alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                    aa9Var.showDialog(deVar);
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((pd9) obj).finishFragment();
                    return;
                }
                return;
            case 8:
                if (i == -1) {
                    ((im9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((zm9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((jy9) obj).finishFragment();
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
                ala alaVar = (ala) obj;
                if (i == -1) {
                    if (alaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", alaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        alaVar.presentFragment(new w89(bundle2));
                        return;
                    }
                    alaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    alaVar.l0(new e(null));
                    return;
                } else {
                    return;
                }
            case 15:
                ((una) obj).onBackPressed();
                return;
            case 16:
                if (i == -1) {
                    ((tbb) obj).finishFragment();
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
                    ((gpb) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                h1c h1cVar = (h1c) obj;
                if (i == -1) {
                    h1cVar.finishFragment();
                    return;
                } else if (i == 1) {
                    h1cVar.f0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((g3c) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((l7c) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((hac) obj).finishFragment();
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
                    ((vjc) obj).finishFragment();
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
                v4d v4dVar = (v4d) obj;
                if (i == -1) {
                    v4dVar.finishFragment();
                    return;
                } else if (i == 2) {
                    k1d.P0(v4d.e0(v4dVar), v4dVar.getResourceProvider(), v4dVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    v4dVar.u0();
                    return;
                } else {
                    return;
                }
        }
    }
}
