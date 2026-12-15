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
public final class ui2 extends d6 {
    public final byte a;
    public final Object b;

    public ui2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        cva cvaVar;
        vl3 vl3Var;
        int i3;
        long j;
        a aVar;
        a aVar2;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wi2 wi2Var = (wi2) obj;
                if (i == -1) {
                    if (wi2Var.onBackPressed(true)) {
                        wi2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    wi2Var.g0();
                    return;
                } else {
                    return;
                }
            case 1:
                if (i == -1) {
                    ((bq2) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((iq2) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((tq2) obj).finishFragment();
                    return;
                }
                return;
            case 4:
                ir2 ir2Var = ((cr2) obj).n;
                if (i == -1) {
                    if (ir2Var.D1) {
                        ir2Var.dismiss();
                        return;
                    }
                    ir2Var.q1.d.h3.O(false);
                    ir2Var.j1.E(0);
                    return;
                } else if (i == 3) {
                    ir2Var.i1.a(true, true);
                    ir2Var.n0(false);
                    ir2Var.I1 = null;
                    ir2Var.w1.h3.O(true);
                    ir2Var.u1.r.getText().clear();
                    ir2Var.u1.r.requestFocus();
                    bm.H3(ir2Var.u1.r);
                    return;
                } else {
                    return;
                }
            case 5:
                ir2 ir2Var2 = ((dr2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", ir2Var2.k1);
                    ir2Var2.p1.presentFragment(new iq2(bundle));
                    ir2Var2.dismiss();
                    return;
                } else if (i == 3) {
                    ir2Var2.h1.a(true, true);
                    ir2Var2.n0(false);
                    TextUtils.isEmpty(ir2Var2.H1);
                    ir2Var2.H1 = null;
                    ir2Var2.v1.h(0L, ir2Var2.k1, 0L, 0L, null, false, null, true);
                    ir2Var2.t1.r.getText().clear();
                    ir2Var2.t1.r.requestFocus();
                    bm.H3(ir2Var2.t1.r);
                    return;
                } else {
                    return;
                }
            case 6:
                ir2 ir2Var3 = ((cr2) obj).n;
                if (i == -1) {
                    ir2Var3.q1.d.h3.O(false);
                    ir2Var3.j1.E(0);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    cvaVar = ((e) contactsActivity).simpleActionBar;
                    if (cvaVar.M()) {
                        contactsActivity.i0();
                        return;
                    } else {
                        contactsActivity.finishFragment();
                        return;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    uo6 uo6Var = contactsActivity.a0;
                    int m = uo6Var.m();
                    de deVar = alertDialog$Builder.a;
                    if (m == 1) {
                        deVar.S = ii6.M0(2131751509, null);
                        deVar.U = ii6.M0(2131751510, null);
                    } else {
                        deVar.S = ii6.G(uo6Var.m(), "DeleteContactsTitle", new Object[0]);
                        deVar.U = ii6.M0(2131751508, null);
                    }
                    alertDialog$Builder.j(ii6.M0(2131751557, null), new xw2(contactsActivity));
                    alertDialog$Builder.g(ii6.M0(2131752564, null), new yw2((byte) 0));
                    deVar.show();
                    deVar.i();
                    return;
                } else if (i == 1) {
                    hoa.H0 = !hoa.H0;
                    SharedPreferences.Editor edit = mj7.e1().edit();
                    edit.putBoolean("sortContactsByName", hoa.H0);
                    edit.apply();
                    contactsActivity.r = hoa.H0;
                    jva jvaVar = contactsActivity.n;
                    if (jvaVar != null) {
                        hb9 iconView = jvaVar.getIconView();
                        if (contactsActivity.r) {
                            i2 = 2131232112;
                        } else {
                            i2 = 2131232111;
                        }
                        bm.O3(iconView, i2);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.f0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(f73.g).withEndAction(new vw2(contactsActivity, (byte) 1));
                    contactsActivity.f0 = withEndAction;
                    withEndAction.start();
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((b13) obj).finishFragment();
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
                    ((vb3) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((xi3) obj).finishFragment();
                    return;
                }
                return;
            case 13:
                om3 om3Var = (om3) obj;
                ArrayList arrayList = om3Var.K2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (vl3Var = om3Var.D0) != null) {
                    HashMap hashMap = vl3Var.C0;
                    om3 om3Var2 = vl3Var.M0;
                    if (i == 202) {
                        if (om3Var2 != null && om3Var2.getParentActivity() != null) {
                            ArrayList arrayList2 = new ArrayList(hashMap.values());
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(om3Var2.getParentActivity());
                            String G = ii6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                            de deVar2 = alertDialog$Builder2.a;
                            deVar2.S = G;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) bm.V2(ii6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) ii6.M0(2131745961, null));
                            deVar2.U = spannableStringBuilder;
                            alertDialog$Builder2.g(ii6.M0(2131752564, null), new hy9((byte) 22));
                            alertDialog$Builder2.j(ii6.M0(2131751557, null), new y0a(vl3Var, arrayList2, (byte) 1));
                            TextView textView = (TextView) alertDialog$Builder2.o().d(-1);
                            if (textView != null) {
                                gzb.X(textView, eyb.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i == 203) {
                        if (vl3Var.O()) {
                            om3Var2.showDialog(new st8((e) om3Var2, 2, true));
                            return;
                        }
                        return;
                    } else if (i == 200) {
                        if (hashMap.size() == 1) {
                            vl3Var.p((bb7) hashMap.values().iterator().next());
                            return;
                        }
                        return;
                    } else if (i == 201) {
                        om3 om3Var3 = new om3(jo4.j(3, "onlySelect", "dialogsType", true));
                        om3Var3.E2 = new un9(vl3Var, (byte) 22);
                        om3Var2.presentFragment(om3Var3);
                        return;
                    } else {
                        return;
                    }
                } else if (i == -1) {
                    gl3 gl3Var = om3Var.H3;
                    if (gl3Var != null && gl3Var.c()) {
                        aVar2 = ((e) om3Var).actionBar;
                        if (aVar2.C()) {
                            vl3 vl3Var2 = om3Var.D0;
                            if (vl3Var2 != null && vl3Var2.getVisibility() == 0) {
                                vl3 vl3Var3 = om3Var.D0;
                                if (vl3Var3.B0) {
                                    vl3Var3.R(false);
                                    return;
                                }
                            }
                            om3Var.A3(true);
                            return;
                        }
                        om3Var.H3.a();
                        vl3 vl3Var4 = om3Var.D0;
                        if (vl3Var4 != null) {
                            vl3Var4.S();
                            return;
                        }
                        return;
                    }
                    cm3 cm3Var = om3Var.A0;
                    if (cm3Var == null || !cm3Var.n) {
                        aVar = ((e) om3Var).actionBar;
                        if (aVar.C()) {
                            vl3 vl3Var5 = om3Var.D0;
                            if (vl3Var5 != null && vl3Var5.getVisibility() == 0) {
                                vl3 vl3Var6 = om3Var.D0;
                                if (vl3Var6.B0) {
                                    vl3Var6.R(false);
                                    return;
                                }
                            }
                            om3Var.A3(true);
                            return;
                        } else if (om3Var.n2 || om3Var.Y2 != 0 || om3Var.a3 != 0) {
                            om3Var.finishFragment();
                            return;
                        } else {
                            return;
                        }
                    }
                    cm3Var.setIsEditing(false);
                    om3Var.e5(false);
                    return;
                } else if (i == 1) {
                    if (om3Var.getParentActivity() != null) {
                        hoa.w = true;
                        hoa.x();
                        int[] iArr = new int[2];
                        om3Var.g0.getLocationInWindow(iArr);
                        ((LaunchActivity) om3Var.getParentActivity()).K0(false, true, (om3Var.g0.getMeasuredWidth() / 2) + iArr[0], (om3Var.g0.getMeasuredHeight() / 2) + iArr[1], new xf3(this, (byte) 7));
                        om3Var.getNotificationsController().Y();
                        om3Var.U2();
                        return;
                    }
                    return;
                } else if (i == 3) {
                    om3Var.l5(true, true, true, false);
                    om3Var.Z.b(true);
                    return;
                } else if (i == 11) {
                    om3Var.F4(om3Var.F1);
                    return;
                } else if (i == 109) {
                    bl4 bl4Var = new bl4(om3Var, arrayList);
                    bl4Var.p1 = new ow2(this, (byte) 26);
                    om3Var.showDialog(bl4Var);
                    return;
                } else if (i == 110) {
                    ri7 ri7Var = (ri7) om3Var.getMessagesController().T0().get(om3Var.f0[0].h);
                    ArrayList y0 = bl4.y0(om3Var, ri7Var, arrayList, false, false);
                    if (ri7Var != null) {
                        i3 = ri7Var.i.size();
                    } else {
                        i3 = 0;
                    }
                    if (y0.size() + i3 > 100) {
                        om3Var.showDialog(dk.K(om3Var.getParentActivity(), ii6.M0(2131750769, null), ii6.M0(2131750770, null)).a);
                        return;
                    }
                    if (!y0.isEmpty()) {
                        ArrayList arrayList3 = ri7Var.i;
                        LongSparseIntArray longSparseIntArray = ri7Var.j;
                        arrayList3.addAll(y0);
                        for (int i5 = 0; i5 < y0.size(); i5++) {
                            Long l = (Long) y0.get(i5);
                            ri7Var.h.remove(l);
                            longSparseIntArray.delete(l.longValue());
                        }
                        if (ri7Var.c()) {
                            ri7Var.i.clear();
                        }
                        nj4.A0(ri7Var, ri7Var.g, ri7Var.b, ri7Var.c, ri7Var.n, ri7Var.m, ri7Var.h, ri7Var.i, longSparseIntArray, false, false, true, false, false, om3Var, null);
                    }
                    if (y0.size() == 1) {
                        j = ((Long) y0.get(0)).longValue();
                    } else {
                        j = 0;
                    }
                    UndoView w3 = om3Var.w3();
                    if (w3 != null) {
                        w3.k(j, 21, Integer.valueOf(y0.size()), ri7Var, null, null);
                    }
                    om3Var.A3(false);
                    return;
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    om3Var.L4(om3Var.K2, i, true, false, null);
                    return;
                } else {
                    return;
                }
            case 14:
                ux3 ux3Var = (ux3) obj;
                int i6 = ux3Var.x;
                ArrayList arrayList4 = ux3Var.e;
                int i7 = ux3Var.y;
                if (i == -1) {
                    if (ux3Var.E == null) {
                        ux3Var.d0();
                        return;
                    } else {
                        ux3Var.finishFragment();
                        return;
                    }
                } else if (i == 1 && ux3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        arrayList5.add(zl7.a(((Long) arrayList4.get(i8)).longValue(), 0L));
                    }
                    am7 messagesStorage = ux3Var.getMessagesStorage();
                    messagesStorage.a.b(new lk7(messagesStorage, i7, arrayList5, (byte) 1));
                    SharedPreferences.Editor edit2 = ux3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String j2 = qs9.j(i7, "account");
                    i4 = ((e) ux3Var).currentAccount;
                    edit2.putInt(j2, i4);
                    edit2.putInt("type" + i7, i6);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(ux3Var.getParentActivity());
                    if (i6 == 0) {
                        ChatsWidgetProvider.a(ux3Var.getParentActivity(), appWidgetManager, i7);
                    } else {
                        ContactsWidgetProvider.a(ux3Var.getParentActivity(), appWidgetManager, i7);
                    }
                    qx3 qx3Var = ux3Var.E;
                    if (qx3Var != null) {
                        qx3Var.f();
                        return;
                    } else {
                        ux3Var.d0();
                        return;
                    }
                } else {
                    return;
                }
            case 15:
                if (i == -1) {
                    ((i64) obj).finishFragment();
                    return;
                }
                return;
            case 16:
                ki4 ki4Var = (ki4) obj;
                if (i == -1) {
                    if (ki4Var.a0(true)) {
                        ki4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ki4Var.i0();
                    return;
                } else {
                    return;
                }
            case 17:
                nj4 nj4Var = (nj4) obj;
                if (i == -1) {
                    if (nj4Var.l0(true)) {
                        nj4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    nj4Var.x0();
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
                by4 by4Var = (by4) obj;
                if (i == -1) {
                    Runnable runnable = by4Var.W;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                } else if (i >= 10) {
                    by4Var.f((ju6) by4Var.j0.get(i - 10), false);
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((u25) obj).dismiss();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((q35) obj).dismiss();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((i75) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                yb5 yb5Var = (yb5) obj;
                if (i == -1) {
                    if (yb5Var.onBackPressed(true)) {
                        yb5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    yb5Var.d0();
                    return;
                } else {
                    return;
                }
            case 24:
                cj5 cj5Var = (cj5) obj;
                if (i == -1) {
                    if (cj5Var.i0(true)) {
                        cj5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    cj5Var.t0();
                    return;
                } else {
                    return;
                }
            case 25:
                hj5 hj5Var = (hj5) obj;
                if (i == -1) {
                    hj5Var.finishFragment();
                    return;
                } else if (i == 1 && !hj5Var.L) {
                    if (hj5Var.c.a.length() == 0) {
                        Vibrator vibrator = (Vibrator) hj5Var.getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        bm.C3(hj5Var.c);
                        return;
                    }
                    hj5Var.L = true;
                    bm.w1(hj5Var.c);
                    hj5Var.c.setEnabled(false);
                    fva fvaVar = hj5Var.w;
                    if (fvaVar != null) {
                        fvaVar.b(true);
                    }
                    if (hj5Var.M.g()) {
                        hj5Var.K = true;
                        return;
                    } else {
                        hj5Var.U = hj5Var.getMessagesController().S(hj5Var.c.getText().toString(), hj5Var.J, null, hj5Var.O, hj5Var.R, hj5Var.T, hj5Var.S, hj5Var.V, hj5Var);
                        return;
                    }
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((mj5) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((xj5) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                if (i == -1) {
                    ((el5) obj).finishFragment();
                    return;
                }
                return;
            default:
                if (i == -1) {
                    ((ks5) obj).finishFragment();
                    return;
                }
                return;
        }
    }
}
