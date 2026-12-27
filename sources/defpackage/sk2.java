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
public final class sk2 extends d6 {
    public final byte a;
    public final Object b;

    public sk2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        n4b n4bVar;
        gp3 gp3Var;
        int i3;
        long j;
        a aVar;
        a aVar2;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                uk2 uk2Var = (uk2) obj;
                if (i == -1) {
                    if (uk2Var.onBackPressed(true)) {
                        uk2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    uk2Var.n0();
                    return;
                } else {
                    return;
                }
            case 1:
                if (i == -1) {
                    ((bs2) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((is2) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((us2) obj).finishFragment();
                    return;
                }
                return;
            case 4:
                it2 it2Var = ((ct2) obj).n;
                if (i == -1) {
                    if (it2Var.G1) {
                        it2Var.dismiss();
                        return;
                    }
                    it2Var.t1.d.j3.O(false);
                    it2Var.m1.E(0);
                    return;
                } else if (i == 3) {
                    it2Var.l1.a(true, true);
                    it2Var.o0(false);
                    it2Var.L1 = null;
                    it2Var.z1.j3.O(true);
                    it2Var.x1.r.getText().clear();
                    it2Var.x1.r.requestFocus();
                    an.J3(it2Var.x1.r);
                    return;
                } else {
                    return;
                }
            case 5:
                it2 it2Var2 = ((dt2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", it2Var2.n1);
                    it2Var2.s1.presentFragment(new is2(bundle));
                    it2Var2.dismiss();
                    return;
                } else if (i == 3) {
                    it2Var2.k1.a(true, true);
                    it2Var2.o0(false);
                    TextUtils.isEmpty(it2Var2.K1);
                    it2Var2.K1 = null;
                    it2Var2.y1.h(0L, it2Var2.n1, 0L, 0L, null, false, null, true);
                    it2Var2.w1.r.getText().clear();
                    it2Var2.w1.r.requestFocus();
                    an.J3(it2Var2.w1.r);
                    return;
                } else {
                    return;
                }
            case 6:
                it2 it2Var3 = ((ct2) obj).n;
                if (i == -1) {
                    it2Var3.t1.d.j3.O(false);
                    it2Var3.m1.E(0);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    n4bVar = ((e) contactsActivity).simpleActionBar;
                    if (n4bVar.M()) {
                        contactsActivity.p0();
                        return;
                    } else {
                        contactsActivity.finishFragment();
                        return;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    fv6 fv6Var = contactsActivity.d0;
                    int m = fv6Var.m();
                    df dfVar = alertDialog$Builder.a;
                    if (m == 1) {
                        dfVar.V = qo6.M0(2131751473, null);
                        dfVar.X = qo6.M0(2131751474, null);
                    } else {
                        dfVar.V = qo6.G(fv6Var.m(), "DeleteContactsTitle", new Object[0]);
                        dfVar.X = qo6.M0(2131751472, null);
                    }
                    alertDialog$Builder.j(qo6.M0(2131751521, null), new xy2(contactsActivity));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), new yr2((byte) 3));
                    dfVar.show();
                    dfVar.i();
                    return;
                } else if (i == 1) {
                    pxa.H0 = !pxa.H0;
                    SharedPreferences.Editor edit = kq7.g1().edit();
                    edit.putBoolean("sortContactsByName", pxa.H0);
                    edit.apply();
                    contactsActivity.r = pxa.H0;
                    u4b u4bVar = contactsActivity.n;
                    if (u4bVar != null) {
                        tj9 iconView = u4bVar.getIconView();
                        if (contactsActivity.r) {
                            i2 = 2131232117;
                        } else {
                            i2 = 2131232116;
                        }
                        an.Q3(iconView, i2);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.i0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(d93.g).withEndAction(new vy2(contactsActivity, (byte) 1));
                    contactsActivity.i0 = withEndAction;
                    withEndAction.start();
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((a33) obj).finishFragment();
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
                    ((xd3) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((im3) obj).finishFragment();
                    return;
                }
                return;
            case 13:
                zp3 zp3Var = (zp3) obj;
                ArrayList arrayList = zp3Var.N2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (gp3Var = zp3Var.G0) != null) {
                    HashMap hashMap = gp3Var.F0;
                    zp3 zp3Var2 = gp3Var.P0;
                    if (i == 202) {
                        if (zp3Var2 != null && zp3Var2.getParentActivity() != null) {
                            ArrayList arrayList2 = new ArrayList(hashMap.values());
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(zp3Var2.getParentActivity());
                            String G = qo6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                            df dfVar2 = alertDialog$Builder2.a;
                            dfVar2.V = G;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) an.X2(qo6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) qo6.M0(2131745883, null));
                            dfVar2.X = spannableStringBuilder;
                            alertDialog$Builder2.g(qo6.M0(2131752532, null), new jv9((byte) 27));
                            alertDialog$Builder2.j(qo6.M0(2131751521, null), new m6a(gp3Var, arrayList2, (byte) 4));
                            TextView textView = (TextView) alertDialog$Builder2.o().d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i == 203) {
                        if (gp3Var.O()) {
                            zp3Var2.showDialog(new w19((e) zp3Var2, 2, true));
                            return;
                        }
                        return;
                    } else if (i == 200) {
                        if (hashMap.size() == 1) {
                            gp3Var.p((vh7) hashMap.values().iterator().next());
                            return;
                        }
                        return;
                    } else if (i == 201) {
                        zp3 zp3Var3 = new zp3(kl4.k(3, "onlySelect", "dialogsType", true));
                        zp3Var3.H2 = new ui9(gp3Var, (byte) 28);
                        zp3Var2.presentFragment(zp3Var3);
                        return;
                    } else {
                        return;
                    }
                } else if (i == -1) {
                    ro3 ro3Var = zp3Var.K3;
                    if (ro3Var != null && ro3Var.c()) {
                        aVar2 = ((e) zp3Var).actionBar;
                        if (aVar2.D()) {
                            gp3 gp3Var2 = zp3Var.G0;
                            if (gp3Var2 != null && gp3Var2.getVisibility() == 0) {
                                gp3 gp3Var3 = zp3Var.G0;
                                if (gp3Var3.E0) {
                                    gp3Var3.R(false);
                                    return;
                                }
                            }
                            zp3Var.H3(true);
                            return;
                        }
                        zp3Var.K3.a();
                        gp3 gp3Var4 = zp3Var.G0;
                        if (gp3Var4 != null) {
                            gp3Var4.S();
                            return;
                        }
                        return;
                    }
                    np3 np3Var = zp3Var.D0;
                    if (np3Var == null || !np3Var.n) {
                        aVar = ((e) zp3Var).actionBar;
                        if (aVar.D()) {
                            gp3 gp3Var5 = zp3Var.G0;
                            if (gp3Var5 != null && gp3Var5.getVisibility() == 0) {
                                gp3 gp3Var6 = zp3Var.G0;
                                if (gp3Var6.E0) {
                                    gp3Var6.R(false);
                                    return;
                                }
                            }
                            zp3Var.H3(true);
                            return;
                        } else if (zp3Var.q2 || zp3Var.b3 != 0 || zp3Var.d3 != 0) {
                            zp3Var.finishFragment();
                            return;
                        } else {
                            return;
                        }
                    }
                    np3Var.setIsEditing(false);
                    zp3Var.l5(false);
                    return;
                } else if (i == 1) {
                    if (zp3Var.getParentActivity() != null) {
                        pxa.v = true;
                        pxa.z();
                        int[] iArr = new int[2];
                        zp3Var.j0.getLocationInWindow(iArr);
                        ((LaunchActivity) zp3Var.getParentActivity()).L0(false, true, (zp3Var.j0.getMeasuredWidth() / 2) + iArr[0], (zp3Var.j0.getMeasuredHeight() / 2) + iArr[1], new bg3(this, (byte) 11));
                        zp3Var.getNotificationsController().Y();
                        zp3Var.b3();
                        return;
                    }
                    return;
                } else if (i == 3) {
                    zp3Var.s5(true, true, true, false);
                    zp3Var.c0.b(true);
                    return;
                } else if (i == 11) {
                    zp3Var.M4(zp3Var.I1);
                    return;
                } else if (i == 109) {
                    qp4 qp4Var = new qp4(zp3Var, arrayList);
                    qp4Var.s1 = new oq2(this, (byte) 28);
                    zp3Var.showDialog(qp4Var);
                    return;
                } else if (i == 110) {
                    qp7 qp7Var = (qp7) zp3Var.getMessagesController().V0().get(zp3Var.i0[0].h);
                    ArrayList z0 = qp4.z0(zp3Var, qp7Var, arrayList, false, false);
                    if (qp7Var != null) {
                        i3 = qp7Var.i.size();
                    } else {
                        i3 = 0;
                    }
                    if (z0.size() + i3 > 100) {
                        zp3Var.showDialog(dl.K(zp3Var.getParentActivity(), qo6.M0(2131750733, null), qo6.M0(2131750734, null)).a);
                        return;
                    }
                    if (!z0.isEmpty()) {
                        ArrayList arrayList3 = qp7Var.i;
                        LongSparseIntArray longSparseIntArray = qp7Var.j;
                        arrayList3.addAll(z0);
                        for (int i5 = 0; i5 < z0.size(); i5++) {
                            Long l = (Long) z0.get(i5);
                            qp7Var.h.remove(l);
                            longSparseIntArray.delete(l.longValue());
                        }
                        if (qp7Var.c()) {
                            qp7Var.i.clear();
                        }
                        zn4.H0(qp7Var, qp7Var.g, qp7Var.b, qp7Var.c, qp7Var.n, qp7Var.m, qp7Var.h, qp7Var.i, longSparseIntArray, false, false, true, false, false, zp3Var, null);
                    }
                    if (z0.size() == 1) {
                        j = ((Long) z0.get(0)).longValue();
                    } else {
                        j = 0;
                    }
                    UndoView D3 = zp3Var.D3();
                    if (D3 != null) {
                        D3.k(j, 21, Integer.valueOf(z0.size()), qp7Var, null, null);
                    }
                    zp3Var.H3(false);
                    return;
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    zp3Var.S4(zp3Var.N2, i, true, false, null);
                    return;
                } else {
                    return;
                }
            case 14:
                j14 j14Var = (j14) obj;
                int i6 = j14Var.x;
                ArrayList arrayList4 = j14Var.e;
                int i7 = j14Var.y;
                if (i == -1) {
                    if (j14Var.H == null) {
                        j14Var.k0();
                        return;
                    } else {
                        j14Var.finishFragment();
                        return;
                    }
                } else if (i == 1 && j14Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        arrayList5.add(zs7.a(((Long) arrayList4.get(i8)).longValue(), 0L));
                    }
                    at7 messagesStorage = j14Var.getMessagesStorage();
                    messagesStorage.a.b(new jr7(messagesStorage, i7, arrayList5, (byte) 1));
                    SharedPreferences.Editor edit2 = j14Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String i9 = ayb.i(i7, "account");
                    i4 = ((e) j14Var).currentAccount;
                    edit2.putInt(i9, i4);
                    edit2.putInt("type" + i7, i6);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(j14Var.getParentActivity());
                    if (i6 == 0) {
                        ChatsWidgetProvider.a(j14Var.getParentActivity(), appWidgetManager, i7);
                    } else {
                        ContactsWidgetProvider.a(j14Var.getParentActivity(), appWidgetManager, i7);
                    }
                    f14 f14Var = j14Var.H;
                    if (f14Var != null) {
                        f14Var.f();
                        return;
                    } else {
                        j14Var.k0();
                        return;
                    }
                } else {
                    return;
                }
            case 15:
                if (i == -1) {
                    ((ca4) obj).finishFragment();
                    return;
                }
                return;
            case 16:
                wm4 wm4Var = (wm4) obj;
                if (i == -1) {
                    if (wm4Var.h0(true)) {
                        wm4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    wm4Var.p0();
                    return;
                } else {
                    return;
                }
            case 17:
                zn4 zn4Var = (zn4) obj;
                if (i == -1) {
                    if (zn4Var.s0(true)) {
                        zn4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    zn4Var.E0();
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
                c35 c35Var = (c35) obj;
                if (i == -1) {
                    Runnable runnable = c35Var.c0;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                } else if (i >= 10) {
                    c35Var.f((j17) c35Var.m0.get(i - 10), false);
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((b85) obj).dismiss();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((x85) obj).dismiss();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((bd5) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                oh5 oh5Var = (oh5) obj;
                if (i == -1) {
                    if (oh5Var.onBackPressed(true)) {
                        oh5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    oh5Var.k0();
                    return;
                } else {
                    return;
                }
            case 24:
                vo5 vo5Var = (vo5) obj;
                if (i == -1) {
                    if (vo5Var.p0(true)) {
                        vo5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    vo5Var.A0();
                    return;
                } else {
                    return;
                }
            case 25:
                ap5 ap5Var = (ap5) obj;
                if (i == -1) {
                    ap5Var.finishFragment();
                    return;
                } else if (i == 1 && !ap5Var.O) {
                    if (ap5Var.c.a.length() == 0) {
                        Vibrator vibrator = (Vibrator) ap5Var.getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        an.E3(ap5Var.c);
                        return;
                    }
                    ap5Var.O = true;
                    an.x1(ap5Var.c);
                    ap5Var.c.setEnabled(false);
                    q4b q4bVar = ap5Var.w;
                    if (q4bVar != null) {
                        q4bVar.b(true);
                    }
                    if (ap5Var.P.g()) {
                        ap5Var.N = true;
                        return;
                    } else {
                        ap5Var.X = ap5Var.getMessagesController().S(ap5Var.c.getText().toString(), ap5Var.M, null, ap5Var.R, ap5Var.U, ap5Var.W, ap5Var.V, ap5Var.Y, ap5Var);
                        return;
                    }
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((fp5) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((pp5) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                if (i == -1) {
                    ((wq5) obj).finishFragment();
                    return;
                }
                return;
            default:
                if (i == -1) {
                    ((cy5) obj).finishFragment();
                    return;
                }
                return;
        }
    }
}
