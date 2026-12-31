package defpackage;

import android.app.Activity;
import android.os.Vibrator;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.UsersSelectActivity;
public final class u4f extends e6 {
    public final byte a;
    public final Object b;

    public u4f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        ure ureVar;
        ure ureVar2;
        String obj;
        String M0;
        fo5 fo5Var;
        int i2;
        byte b = this.a;
        String str = null;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                y4f y4fVar = (y4f) obj2;
                if (i == -1) {
                    y4fVar.finishFragment();
                    return;
                } else if (i == 1) {
                    if (y4fVar.e.getText() == null) {
                        obj = null;
                    } else {
                        obj = y4fVar.e.getText().toString();
                    }
                    if (TextUtils.isEmpty(obj)) {
                        Vibrator vibrator = (Vibrator) y4fVar.getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        pm.E3(y4fVar.e);
                        return;
                    } else if (!y4fVar.r) {
                        bf bfVar = new bf(3, null, y4fVar.getParentActivity());
                        bfVar.r(500L);
                        y4fVar.r = true;
                        ?? tLMethod = new TLMethod();
                        tLMethod.peer = y4fVar.getMessagesController().n1(y4fVar.a);
                        tLMethod.title = obj;
                        long j = y4fVar.b;
                        if (j != 0) {
                            tLMethod.icon_emoji_id = j;
                            tLMethod.flags |= 8;
                        }
                        tLMethod.random_id = Utilities.b.nextLong();
                        tLMethod.icon_color = y4fVar.I;
                        tLMethod.flags |= 1;
                        ConnectionsManager.getInstance(y4f.e0(y4fVar)).sendRequest(tLMethod, new t4f(this, obj, bfVar, (byte) 0));
                        return;
                    } else {
                        return;
                    }
                } else if (i == 2) {
                    if (y4fVar.e.getText() != null) {
                        str = y4fVar.e.getText().toString();
                    }
                    if (TextUtils.isEmpty(str)) {
                        Vibrator vibrator2 = (Vibrator) y4fVar.getParentActivity().getSystemService("vibrator");
                        if (vibrator2 != null) {
                            vibrator2.vibrate(200L);
                        }
                        pm.E3(y4fVar.e);
                        return;
                    }
                    if (!y4fVar.x.title.equals(str) || y4fVar.x.icon_emoji_id != y4fVar.b) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.peer = y4fVar.getMessagesController().n1(y4fVar.a);
                        fyb fybVar = y4fVar.x;
                        tLMethod2.topic_id = fybVar.id;
                        if (!fybVar.title.equals(str)) {
                            tLMethod2.title = str;
                            tLMethod2.flags |= 1;
                        }
                        long j2 = y4fVar.x.icon_emoji_id;
                        long j3 = y4fVar.b;
                        if (j2 != j3) {
                            tLMethod2.icon_emoji_id = j3;
                            tLMethod2.flags |= 2;
                        }
                        ConnectionsManager.getInstance(y4f.f0(y4fVar)).sendRequest(tLMethod2, new mf1((byte) 2));
                    }
                    if (y4fVar.d != null) {
                        fyb fybVar2 = y4fVar.x;
                        if (fybVar2.id == 1 && (!ureVar.d.h) != fybVar2.hidden) {
                            ?? tLMethod3 = new TLMethod();
                            tLMethod3.peer = y4fVar.getMessagesController().n1(y4fVar.a);
                            tLMethod3.topic_id = y4fVar.x.id;
                            tLMethod3.hidden = !y4fVar.d.d.h;
                            tLMethod3.flags |= 8;
                            ConnectionsManager.getInstance(y4f.i0(y4fVar)).sendRequest(tLMethod3, new mf1((byte) 2));
                        }
                    }
                    fyb fybVar3 = y4fVar.x;
                    long j4 = y4fVar.b;
                    fybVar3.icon_emoji_id = j4;
                    int i3 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                    int i4 = fybVar3.flags;
                    if (i3 != 0) {
                        fybVar3.flags = i4 | 1;
                    } else {
                        fybVar3.flags = i4 & (-2);
                    }
                    fybVar3.title = str;
                    if (y4fVar.d != null) {
                        fybVar3.hidden = !ureVar2.d.h;
                    }
                    r5f r5fVar = y4fVar.getMessagesController().m4;
                    long j5 = y4fVar.a;
                    r5fVar.getMessagesStorage().n2(j5, y4fVar.x, 35);
                    r5fVar.z(-j5, true);
                    y4fVar.finishFragment();
                    return;
                } else {
                    return;
                }
            case 1:
                if (i == -1) {
                    ((o6f) obj2).finishFragment();
                    return;
                }
                return;
            case 2:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                if (i == -1) {
                    if (twoStepVerificationActivity.b0 >= 0) {
                        twoStepVerificationActivity.K0();
                        return;
                    } else {
                        twoStepVerificationActivity.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    twoStepVerificationActivity.F0();
                    return;
                } else {
                    return;
                }
            case 3:
                nef nefVar = (nef) obj2;
                if (i == -1) {
                    if (nefVar.M >= 0) {
                        fo5Var = ((e) nefVar).parentLayout;
                        if (fo5Var.getFragmentStack().size() == 1) {
                            nefVar.P0();
                            return;
                        }
                    }
                    nefVar.finishFragment();
                    return;
                } else if (i == 2) {
                    nefVar.K0();
                    return;
                } else if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nefVar.getParentActivity());
                    led ledVar = nefVar.X;
                    if (ledVar != null && ledVar.has_password) {
                        M0 = rf6.M0(2131752529, null);
                    } else {
                        M0 = rf6.M0(2131752521, null);
                    }
                    String M02 = rf6.M0(2131752528, null);
                    String M03 = rf6.M0(2131754946, null);
                    bf bfVar2 = alertDialog$Builder.a;
                    bfVar2.X = M0;
                    bfVar2.V = M02;
                    alertDialog$Builder.j(M03, new i9b(this, (byte) 19));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    nefVar.showDialog(bfVar2);
                    TextView textView = (TextView) bfVar2.d(-1);
                    if (textView != null) {
                        bwe.X(textView, ave.k7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 4:
                if (i == -1) {
                    ((mgf) obj2).finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == 1) {
                    ((ugf) obj2).dismiss();
                    return;
                }
                return;
            case 6:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj2;
                if (i == -1) {
                    if (userInfoActivity.onBackPressed(true)) {
                        userInfoActivity.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    userInfoActivity.o0(true);
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((ajf) obj2).dismiss();
                    return;
                }
                return;
            case 8:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj2;
                if (i == -1) {
                    usersSelectActivity.finishFragment();
                    return;
                } else if (i == 1) {
                    usersSelectActivity.j0();
                    return;
                } else {
                    return;
                }
            case 9:
                e3g e3gVar = (e3g) obj2;
                if (i == -1) {
                    e3gVar.finishFragment();
                    return;
                } else if (i == 2) {
                    Activity parentActivity = e3gVar.getParentActivity();
                    i2 = ((e) e3gVar).currentAccount;
                    wzf.Y0(i2, e3gVar.getResourceProvider(), parentActivity);
                    return;
                } else if (i == 3) {
                    e3gVar.A0();
                    return;
                } else {
                    return;
                }
            default:
                o8g o8gVar = (o8g) obj2;
                z77 z77Var = o8gVar.n;
                if (i == -1) {
                    o8gVar.finishFragment();
                    return;
                } else if (i == 1) {
                    if (z77Var != null) {
                        z77Var.k.with_my_score = false;
                        o8gVar.showDialog(bia.B0(o8gVar.getParentActivity(), z77Var, null, false, o8gVar.h));
                        return;
                    }
                    return;
                } else if (i == 2) {
                    o8g.f0(o8gVar.d, z77Var, o8gVar.getParentActivity(), o8gVar.r, o8gVar.e);
                    return;
                } else {
                    return;
                }
        }
    }
}
