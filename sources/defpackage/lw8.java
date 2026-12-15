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
public final class lw8 extends d6 {
    public final byte a;
    public final Object b;

    public lw8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        sy8 sy8Var;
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
                    ((nw8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((rw8) obj).a(false, false);
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((iuc) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    sy8 sy8Var2 = profileActivity.O;
                    if (sy8Var2 != null) {
                        ipa ipaVar = sy8Var2.b0;
                        if (ipaVar != null && ipaVar.h()) {
                            ipaVar.j();
                        }
                        mpa mpaVar = sy8Var2.c0;
                        if (mpaVar != null && mpaVar.f) {
                            sy8Var2.v1(true);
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
                    sy8 sy8Var3 = profileActivity.O;
                    if (sy8Var3 == null || !sy8Var3.F(true)) {
                        if (!profileActivity.J0 && (sy8Var = profileActivity.O) != null && sy8Var.s0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.J0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new s89(bundle));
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
                q69 q69Var = (q69) obj;
                boolean z2 = q69Var.J;
                coa coaVar = q69Var.K;
                if (i == -1) {
                    q69Var.finishFragment();
                    return;
                } else if (i == 1 && q69Var.getParentActivity() != null) {
                    ad6 a = l69.a();
                    a.o(q69Var.w);
                    String obj2 = q69Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (q69Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(q69Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (q69Var.w != 1) {
                        str = "";
                    } else {
                        str = q69Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (q69Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = q69Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (q69Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = q69Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    coaVar.a = a.c();
                    SharedPreferences e1 = ij7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        doa.a(coaVar);
                        doa.x1 = coaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        doa.y();
                    }
                    if (z2 || doa.x1 == coaVar) {
                        coaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, coaVar.a);
                    }
                    edit.commit();
                    ov7.e().k(283, new Object[0]);
                    q69Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 6:
                w99 w99Var = (w99) obj;
                ArrayList arrayList = w99Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        w99Var.finishFragment();
                        return;
                    } else {
                        w99Var.f0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        z99 c = aa9.f(w99.a0(w99Var)).c(intValue2);
                        if (c != null) {
                            w99.i0(w99Var.getParentActivity(), w99.b0(w99Var), null, c, w99.c0(w99Var), new sr0(this, intValue2, (byte) 5));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w99Var.getResourceProvider(), w99Var.getParentActivity());
                    String G = fi6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = G;
                    deVar.U = fi6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(fi6.M0(2131745963, null), new u78(this, (byte) 23));
                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                    w99Var.showDialog(deVar);
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((ld9) obj).finishFragment();
                    return;
                }
                return;
            case 8:
                if (i == -1) {
                    ((em9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((vm9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((fy9) obj).finishFragment();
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
                wka wkaVar = (wka) obj;
                if (i == -1) {
                    if (wkaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", wkaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        wkaVar.presentFragment(new s89(bundle2));
                        return;
                    }
                    wkaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    wkaVar.l0(new e(null));
                    return;
                } else {
                    return;
                }
            case 15:
                ((qna) obj).onBackPressed();
                return;
            case 16:
                if (i == -1) {
                    ((pbb) obj).finishFragment();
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
                    ((vob) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                y0c y0cVar = (y0c) obj;
                if (i == -1) {
                    y0cVar.finishFragment();
                    return;
                } else if (i == 1) {
                    y0cVar.f0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((w2c) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((c7c) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((y9c) obj).finishFragment();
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
                    ((mjc) obj).finishFragment();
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
                j4d j4dVar = (j4d) obj;
                if (i == -1) {
                    j4dVar.finishFragment();
                    return;
                } else if (i == 2) {
                    z0d.P0(j4d.e0(j4dVar), j4dVar.getResourceProvider(), j4dVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    j4dVar.u0();
                    return;
                } else {
                    return;
                }
        }
    }
}
