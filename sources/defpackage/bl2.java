package defpackage;

import android.appwidget.AppWidgetManager;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ChatsWidgetProvider;
import org.telegram.messenger.ContactsWidgetProvider;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
public final class bl2 extends d6 {
    public final byte a;
    public final Object b;

    public bl2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        v4b v4bVar;
        np3 np3Var;
        int i3;
        vp7 vp7Var;
        long j;
        a aVar;
        a aVar2;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dl2 dl2Var = (dl2) obj;
                if (i == -1) {
                    if (dl2Var.onBackPressed(true)) {
                        dl2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    dl2Var.m0();
                    return;
                } else {
                    return;
                }
            case 1:
                if (i == -1) {
                    ((js2) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((qs2) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((ct2) obj).finishFragment();
                    return;
                }
                return;
            case 4:
                qt2 qt2Var = ((kt2) obj).n;
                if (i == -1) {
                    if (qt2Var.G1) {
                        qt2Var.dismiss();
                        return;
                    }
                    qt2Var.t1.d.j3.O(false);
                    qt2Var.m1.E(0);
                    return;
                } else if (i == 3) {
                    qt2Var.l1.a(true, true);
                    qt2Var.n0(false);
                    qt2Var.L1 = null;
                    qt2Var.z1.j3.O(true);
                    qt2Var.x1.r.getText().clear();
                    qt2Var.x1.r.requestFocus();
                    cn.I3(qt2Var.x1.r);
                    return;
                } else {
                    return;
                }
            case 5:
                qt2 qt2Var2 = ((lt2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", qt2Var2.n1);
                    qt2Var2.s1.presentFragment(new qs2(bundle));
                    qt2Var2.dismiss();
                    return;
                } else if (i == 3) {
                    qt2Var2.k1.a(true, true);
                    qt2Var2.n0(false);
                    TextUtils.isEmpty(qt2Var2.K1);
                    qt2Var2.K1 = null;
                    qt2Var2.y1.h(0L, qt2Var2.n1, 0L, 0L, null, false, null, true);
                    qt2Var2.w1.r.getText().clear();
                    qt2Var2.w1.r.requestFocus();
                    cn.I3(qt2Var2.w1.r);
                    return;
                } else {
                    return;
                }
            case 6:
                qt2 qt2Var3 = ((kt2) obj).n;
                if (i == -1) {
                    qt2Var3.t1.d.j3.O(false);
                    qt2Var3.m1.E(0);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    v4bVar = ((e) contactsActivity).simpleActionBar;
                    if (v4bVar.M()) {
                        contactsActivity.o0();
                        return;
                    } else {
                        contactsActivity.finishFragment();
                        return;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    mv6 mv6Var = contactsActivity.d0;
                    int m = mv6Var.m();
                    ef efVar = alertDialog$Builder.a;
                    if (m == 1) {
                        efVar.V = xo6.M0(2131751473, null);
                        efVar.X = xo6.M0(2131751474, null);
                    } else {
                        efVar.V = xo6.G(mv6Var.m(), "DeleteContactsTitle", new Object[0]);
                        efVar.X = xo6.M0(2131751472, null);
                    }
                    alertDialog$Builder.j(xo6.M0(2131751521, null), new fz2(contactsActivity));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), new gs2((byte) 3));
                    efVar.show();
                    efVar.i();
                    return;
                } else if (i == 1) {
                    yxa.H0 = !yxa.H0;
                    SharedPreferences.Editor edit = pq7.f1().edit();
                    edit.putBoolean("sortContactsByName", yxa.H0);
                    edit.apply();
                    contactsActivity.r = yxa.H0;
                    c5b c5bVar = contactsActivity.n;
                    if (c5bVar != null) {
                        yj9 iconView = c5bVar.getIconView();
                        if (contactsActivity.r) {
                            i2 = 2131232117;
                        } else {
                            i2 = 2131232116;
                        }
                        cn.P3(iconView, i2);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.i0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(m93.g).withEndAction(new dz2(contactsActivity, (byte) 1));
                    contactsActivity.i0 = withEndAction;
                    withEndAction.start();
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((i33) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((DataAutoDownloadActivity) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((DataSettingsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((fe3) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((pm3) obj).finishFragment();
                    return;
                }
                return;
            case 13:
                gq3 gq3Var = (gq3) obj;
                ArrayList arrayList = gq3Var.N2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (np3Var = gq3Var.G0) != null) {
                    HashMap hashMap = np3Var.F0;
                    gq3 gq3Var2 = np3Var.P0;
                    if (i == 202) {
                        if (gq3Var2 != null && gq3Var2.getParentActivity() != null) {
                            ArrayList arrayList2 = new ArrayList(hashMap.values());
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gq3Var2.getParentActivity());
                            String G = xo6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                            ef efVar2 = alertDialog$Builder2.a;
                            efVar2.V = G;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) cn.W2(xo6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) xo6.M0(2131745880, null));
                            efVar2.X = spannableStringBuilder;
                            alertDialog$Builder2.g(xo6.M0(2131752532, null), new ov9((byte) 27));
                            alertDialog$Builder2.j(xo6.M0(2131751521, null), new l9a(np3Var, arrayList2, (byte) 3));
                            TextView textView = (TextView) alertDialog$Builder2.o().d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i == 203) {
                        if (np3Var.O()) {
                            gq3Var2.showDialog(new z19((e) gq3Var2, 2, true));
                            return;
                        }
                        return;
                    } else if (i == 200) {
                        if (hashMap.size() == 1) {
                            np3Var.k((fi7) hashMap.values().iterator().next());
                            return;
                        }
                        return;
                    } else if (i == 201) {
                        gq3 gq3Var3 = new gq3(rl4.k(3, "onlySelect", "dialogsType", true));
                        gq3Var3.H2 = new jk9(np3Var, (byte) 27);
                        gq3Var2.presentFragment(gq3Var3);
                        return;
                    } else {
                        return;
                    }
                } else if (i == -1) {
                    yo3 yo3Var = gq3Var.K3;
                    if (yo3Var != null && yo3Var.c()) {
                        aVar2 = ((e) gq3Var).actionBar;
                        if (aVar2.D()) {
                            np3 np3Var2 = gq3Var.G0;
                            if (np3Var2 != null && np3Var2.getVisibility() == 0) {
                                np3 np3Var3 = gq3Var.G0;
                                if (np3Var3.E0) {
                                    np3Var3.R(false);
                                    return;
                                }
                            }
                            gq3Var.H3(true);
                            return;
                        }
                        gq3Var.K3.a();
                        np3 np3Var4 = gq3Var.G0;
                        if (np3Var4 != null) {
                            np3Var4.S();
                            return;
                        }
                        return;
                    }
                    up3 up3Var = gq3Var.D0;
                    if (up3Var == null || !up3Var.n) {
                        aVar = ((e) gq3Var).actionBar;
                        if (aVar.D()) {
                            np3 np3Var5 = gq3Var.G0;
                            if (np3Var5 != null && np3Var5.getVisibility() == 0) {
                                np3 np3Var6 = gq3Var.G0;
                                if (np3Var6.E0) {
                                    np3Var6.R(false);
                                    return;
                                }
                            }
                            gq3Var.H3(true);
                            return;
                        } else if (gq3Var.q2 || gq3Var.b3 != 0 || gq3Var.d3 != 0) {
                            gq3Var.finishFragment();
                            return;
                        } else {
                            return;
                        }
                    }
                    up3Var.setIsEditing(false);
                    gq3Var.l5(false);
                    return;
                } else if (i == 1) {
                    if (gq3Var.getParentActivity() != null) {
                        yxa.v = true;
                        yxa.z();
                        int[] iArr = new int[2];
                        gq3Var.j0.getLocationInWindow(iArr);
                        ((LaunchActivity) gq3Var.getParentActivity()).L0(false, true, (gq3Var.j0.getMeasuredWidth() / 2) + iArr[0], (gq3Var.j0.getMeasuredHeight() / 2) + iArr[1], new kg3(this, (byte) 10));
                        gq3Var.getNotificationsController().Y();
                        gq3Var.b3();
                        return;
                    }
                    return;
                } else if (i == 3) {
                    gq3Var.s5(true, true, true, false);
                    gq3Var.c0.b(true);
                    return;
                } else if (i == 11) {
                    gq3Var.M4(gq3Var.I1);
                    return;
                } else if (i == 109) {
                    zp4 zp4Var = new zp4(gq3Var, arrayList);
                    zp4Var.s1 = new wq2(this, (byte) 28);
                    gq3Var.showDialog(zp4Var);
                    return;
                } else if (i == 110) {
                    vp7 vp7Var2 = (vp7) gq3Var.getMessagesController().U0().get(gq3Var.i0[0].h);
                    ArrayList z0 = zp4.z0(gq3Var, vp7Var2, arrayList, false, false);
                    if (vp7Var2 != null) {
                        i3 = vp7Var2.i.size();
                    } else {
                        i3 = 0;
                    }
                    if (z0.size() + i3 > 100) {
                        gq3Var.showDialog(el.K(gq3Var.getParentActivity(), xo6.M0(2131750733, null), xo6.M0(2131750734, null)).a);
                        return;
                    }
                    if (!z0.isEmpty()) {
                        ArrayList arrayList3 = vp7Var2.i;
                        LongSparseIntArray longSparseIntArray = vp7Var2.j;
                        arrayList3.addAll(z0);
                        for (int i5 = 0; i5 < z0.size(); i5++) {
                            Long l = (Long) z0.get(i5);
                            vp7Var2.h.remove(l);
                            longSparseIntArray.delete(l.longValue());
                        }
                        if (vp7Var2.c()) {
                            vp7Var2.i.clear();
                        }
                        vp7Var = vp7Var2;
                        go4.H0(vp7Var, vp7Var2.g, vp7Var2.b, vp7Var2.c, vp7Var2.n, vp7Var2.m, vp7Var2.h, vp7Var2.i, longSparseIntArray, false, false, true, false, false, gq3Var, null);
                    } else {
                        vp7Var = vp7Var2;
                    }
                    if (z0.size() == 1) {
                        j = ((Long) z0.get(0)).longValue();
                    } else {
                        j = 0;
                    }
                    UndoView D3 = gq3Var.D3();
                    if (D3 != null) {
                        D3.k(j, 21, Integer.valueOf(z0.size()), vp7Var, null, null);
                    }
                    gq3Var.H3(false);
                    return;
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    gq3Var.S4(gq3Var.N2, i, true, false, null);
                    return;
                } else {
                    return;
                }
            case 14:
                o14 o14Var = (o14) obj;
                int i6 = o14Var.x;
                ArrayList arrayList4 = o14Var.e;
                int i7 = o14Var.y;
                if (i == -1) {
                    if (o14Var.H == null) {
                        o14Var.j0();
                        return;
                    } else {
                        o14Var.finishFragment();
                        return;
                    }
                } else if (i == 1 && o14Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        arrayList5.add(dt7.a(((Long) arrayList4.get(i8)).longValue(), 0L));
                    }
                    et7 messagesStorage = o14Var.getMessagesStorage();
                    messagesStorage.a.b(new pr7(messagesStorage, i7, arrayList5, (byte) 1));
                    SharedPreferences.Editor edit2 = o14Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String m2 = dg9.m(i7, "account");
                    i4 = ((e) o14Var).currentAccount;
                    edit2.putInt(m2, i4);
                    edit2.putInt("type" + i7, i6);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(o14Var.getParentActivity());
                    if (i6 == 0) {
                        ChatsWidgetProvider.a(o14Var.getParentActivity(), appWidgetManager, i7);
                    } else {
                        ContactsWidgetProvider.a(o14Var.getParentActivity(), appWidgetManager, i7);
                    }
                    k14 k14Var = o14Var.H;
                    if (k14Var != null) {
                        k14Var.e();
                        return;
                    } else {
                        o14Var.j0();
                        return;
                    }
                } else {
                    return;
                }
            case 15:
                if (i == -1) {
                    ((ia4) obj).finishFragment();
                    return;
                }
                return;
            case 16:
                dn4 dn4Var = (dn4) obj;
                if (i == -1) {
                    if (dn4Var.g0(true)) {
                        dn4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    dn4Var.o0();
                    return;
                } else {
                    return;
                }
            case 17:
                go4 go4Var = (go4) obj;
                if (i == -1) {
                    if (go4Var.r0(true)) {
                        go4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    go4Var.E0();
                    return;
                } else {
                    return;
                }
            case 18:
                if (i == -1) {
                    ((FiltersSetupActivity) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                i35 i35Var = (i35) obj;
                if (i == -1) {
                    Runnable runnable = i35Var.c0;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                } else if (i >= 10) {
                    i35Var.f((q17) i35Var.m0.get(i - 10), false);
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((g85) obj).dismiss();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((c95) obj).dismiss();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((hd5) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                xh5 xh5Var = (xh5) obj;
                if (i == -1) {
                    if (xh5Var.onBackPressed(true)) {
                        xh5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    xh5Var.j0();
                    return;
                } else {
                    return;
                }
            case 24:
                ep5 ep5Var = (ep5) obj;
                if (i == -1) {
                    if (ep5Var.o0(true)) {
                        ep5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ep5Var.A0();
                    return;
                } else {
                    return;
                }
            case 25:
                jp5 jp5Var = (jp5) obj;
                if (i == -1) {
                    jp5Var.finishFragment();
                    return;
                } else if (i == 1 && !jp5Var.O) {
                    if (jp5Var.c.a.length() == 0) {
                        Vibrator vibrator = (Vibrator) jp5Var.getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        cn.D3(jp5Var.c);
                        return;
                    }
                    jp5Var.O = true;
                    cn.x1(jp5Var.c);
                    jp5Var.c.setEnabled(false);
                    y4b y4bVar = jp5Var.w;
                    if (y4bVar != null) {
                        y4bVar.b(true);
                    }
                    if (jp5Var.P.g()) {
                        jp5Var.N = true;
                        return;
                    } else {
                        jp5Var.X = jp5Var.getMessagesController().S(jp5Var.c.getText().toString(), jp5Var.M, null, jp5Var.R, jp5Var.U, jp5Var.W, jp5Var.V, jp5Var.Y, jp5Var);
                        return;
                    }
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((op5) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((yp5) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                if (i == -1) {
                    ((fr5) obj).finishFragment();
                    return;
                }
                return;
            default:
                if (i == -1) {
                    ((ly5) obj).finishFragment();
                    return;
                }
                return;
        }
    }
}
