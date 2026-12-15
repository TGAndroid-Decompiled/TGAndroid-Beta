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
        yua yuaVar;
        ul3 ul3Var;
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
                    yuaVar = ((e) contactsActivity).simpleActionBar;
                    if (yuaVar.M()) {
                        contactsActivity.i0();
                        return;
                    } else {
                        contactsActivity.finishFragment();
                        return;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    ro6 ro6Var = contactsActivity.a0;
                    int m = ro6Var.m();
                    de deVar = alertDialog$Builder.a;
                    if (m == 1) {
                        deVar.S = fi6.M0(2131751509, null);
                        deVar.U = fi6.M0(2131751510, null);
                    } else {
                        deVar.S = fi6.G(ro6Var.m(), "DeleteContactsTitle", new Object[0]);
                        deVar.U = fi6.M0(2131751508, null);
                    }
                    alertDialog$Builder.j(fi6.M0(2131751557, null), new xw2(contactsActivity));
                    alertDialog$Builder.g(fi6.M0(2131752564, null), new yw2((byte) 0));
                    deVar.show();
                    deVar.i();
                    return;
                } else if (i == 1) {
                    doa.H0 = !doa.H0;
                    SharedPreferences.Editor edit = ij7.e1().edit();
                    edit.putBoolean("sortContactsByName", doa.H0);
                    edit.apply();
                    contactsActivity.r = doa.H0;
                    fva fvaVar = contactsActivity.n;
                    if (fvaVar != null) {
                        db9 iconView = fvaVar.getIconView();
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
                    ((wi3) obj).finishFragment();
                    return;
                }
                return;
            case 13:
                nm3 nm3Var = (nm3) obj;
                ArrayList arrayList = nm3Var.K2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (ul3Var = nm3Var.D0) != null) {
                    HashMap hashMap = ul3Var.C0;
                    nm3 nm3Var2 = ul3Var.M0;
                    if (i == 202) {
                        if (nm3Var2 != null && nm3Var2.getParentActivity() != null) {
                            ArrayList arrayList2 = new ArrayList(hashMap.values());
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nm3Var2.getParentActivity());
                            String G = fi6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                            de deVar2 = alertDialog$Builder2.a;
                            deVar2.S = G;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) fi6.M0(2131745961, null));
                            deVar2.U = spannableStringBuilder;
                            alertDialog$Builder2.g(fi6.M0(2131752564, null), new dy9((byte) 22));
                            alertDialog$Builder2.j(fi6.M0(2131751557, null), new u0a(ul3Var, arrayList2, (byte) 1));
                            TextView textView = (TextView) alertDialog$Builder2.o().d(-1);
                            if (textView != null) {
                                xyb.X(textView, vxb.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i == 203) {
                        if (ul3Var.O()) {
                            nm3Var2.showDialog(new ot8((e) nm3Var2, 2, true));
                            return;
                        }
                        return;
                    } else if (i == 200) {
                        if (hashMap.size() == 1) {
                            ul3Var.p((xa7) hashMap.values().iterator().next());
                            return;
                        }
                        return;
                    } else if (i == 201) {
                        nm3 nm3Var3 = new nm3(go4.j(3, "onlySelect", "dialogsType", true));
                        nm3Var3.E2 = new qn9(ul3Var, (byte) 22);
                        nm3Var2.presentFragment(nm3Var3);
                        return;
                    } else {
                        return;
                    }
                } else if (i == -1) {
                    fl3 fl3Var = nm3Var.H3;
                    if (fl3Var != null && fl3Var.c()) {
                        aVar2 = ((e) nm3Var).actionBar;
                        if (aVar2.C()) {
                            ul3 ul3Var2 = nm3Var.D0;
                            if (ul3Var2 != null && ul3Var2.getVisibility() == 0) {
                                ul3 ul3Var3 = nm3Var.D0;
                                if (ul3Var3.B0) {
                                    ul3Var3.R(false);
                                    return;
                                }
                            }
                            nm3Var.A3(true);
                            return;
                        }
                        nm3Var.H3.a();
                        ul3 ul3Var4 = nm3Var.D0;
                        if (ul3Var4 != null) {
                            ul3Var4.S();
                            return;
                        }
                        return;
                    }
                    bm3 bm3Var = nm3Var.A0;
                    if (bm3Var == null || !bm3Var.n) {
                        aVar = ((e) nm3Var).actionBar;
                        if (aVar.C()) {
                            ul3 ul3Var5 = nm3Var.D0;
                            if (ul3Var5 != null && ul3Var5.getVisibility() == 0) {
                                ul3 ul3Var6 = nm3Var.D0;
                                if (ul3Var6.B0) {
                                    ul3Var6.R(false);
                                    return;
                                }
                            }
                            nm3Var.A3(true);
                            return;
                        } else if (nm3Var.n2 || nm3Var.Y2 != 0 || nm3Var.a3 != 0) {
                            nm3Var.finishFragment();
                            return;
                        } else {
                            return;
                        }
                    }
                    bm3Var.setIsEditing(false);
                    nm3Var.e5(false);
                    return;
                } else if (i == 1) {
                    if (nm3Var.getParentActivity() != null) {
                        doa.w = true;
                        doa.x();
                        int[] iArr = new int[2];
                        nm3Var.g0.getLocationInWindow(iArr);
                        ((LaunchActivity) nm3Var.getParentActivity()).K0(false, true, (nm3Var.g0.getMeasuredWidth() / 2) + iArr[0], (nm3Var.g0.getMeasuredHeight() / 2) + iArr[1], new xf3(this, (byte) 7));
                        nm3Var.getNotificationsController().Y();
                        nm3Var.U2();
                        return;
                    }
                    return;
                } else if (i == 3) {
                    nm3Var.l5(true, true, true, false);
                    nm3Var.Z.b(true);
                    return;
                } else if (i == 11) {
                    nm3Var.F4(nm3Var.F1);
                    return;
                } else if (i == 109) {
                    yk4 yk4Var = new yk4(nm3Var, arrayList);
                    yk4Var.p1 = new ow2(this, (byte) 26);
                    nm3Var.showDialog(yk4Var);
                    return;
                } else if (i == 110) {
                    ni7 ni7Var = (ni7) nm3Var.getMessagesController().T0().get(nm3Var.f0[0].h);
                    ArrayList y0 = yk4.y0(nm3Var, ni7Var, arrayList, false, false);
                    if (ni7Var != null) {
                        i3 = ni7Var.i.size();
                    } else {
                        i3 = 0;
                    }
                    if (y0.size() + i3 > 100) {
                        nm3Var.showDialog(dk.K(nm3Var.getParentActivity(), fi6.M0(2131750769, null), fi6.M0(2131750770, null)).a);
                        return;
                    }
                    if (!y0.isEmpty()) {
                        ArrayList arrayList3 = ni7Var.i;
                        LongSparseIntArray longSparseIntArray = ni7Var.j;
                        arrayList3.addAll(y0);
                        for (int i5 = 0; i5 < y0.size(); i5++) {
                            Long l = (Long) y0.get(i5);
                            ni7Var.h.remove(l);
                            longSparseIntArray.delete(l.longValue());
                        }
                        if (ni7Var.c()) {
                            ni7Var.i.clear();
                        }
                        kj4.A0(ni7Var, ni7Var.g, ni7Var.b, ni7Var.c, ni7Var.n, ni7Var.m, ni7Var.h, ni7Var.i, longSparseIntArray, false, false, true, false, false, nm3Var, null);
                    }
                    if (y0.size() == 1) {
                        j = ((Long) y0.get(0)).longValue();
                    } else {
                        j = 0;
                    }
                    UndoView w3 = nm3Var.w3();
                    if (w3 != null) {
                        w3.k(j, 21, Integer.valueOf(y0.size()), ni7Var, null, null);
                    }
                    nm3Var.A3(false);
                    return;
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    nm3Var.L4(nm3Var.K2, i, true, false, null);
                    return;
                } else {
                    return;
                }
            case 14:
                rx3 rx3Var = (rx3) obj;
                int i6 = rx3Var.x;
                ArrayList arrayList4 = rx3Var.e;
                int i7 = rx3Var.y;
                if (i == -1) {
                    if (rx3Var.E == null) {
                        rx3Var.d0();
                        return;
                    } else {
                        rx3Var.finishFragment();
                        return;
                    }
                } else if (i == 1 && rx3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        arrayList5.add(vl7.a(((Long) arrayList4.get(i8)).longValue(), 0L));
                    }
                    wl7 messagesStorage = rx3Var.getMessagesStorage();
                    messagesStorage.a.b(new sk7(messagesStorage, i7, arrayList5, (byte) 1));
                    SharedPreferences.Editor edit2 = rx3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String j2 = ms9.j(i7, "account");
                    i4 = ((e) rx3Var).currentAccount;
                    edit2.putInt(j2, i4);
                    edit2.putInt("type" + i7, i6);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(rx3Var.getParentActivity());
                    if (i6 == 0) {
                        ChatsWidgetProvider.a(rx3Var.getParentActivity(), appWidgetManager, i7);
                    } else {
                        ContactsWidgetProvider.a(rx3Var.getParentActivity(), appWidgetManager, i7);
                    }
                    nx3 nx3Var = rx3Var.E;
                    if (nx3Var != null) {
                        nx3Var.f();
                        return;
                    } else {
                        rx3Var.d0();
                        return;
                    }
                } else {
                    return;
                }
            case 15:
                if (i == -1) {
                    ((f64) obj).finishFragment();
                    return;
                }
                return;
            case 16:
                hi4 hi4Var = (hi4) obj;
                if (i == -1) {
                    if (hi4Var.a0(true)) {
                        hi4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    hi4Var.i0();
                    return;
                } else {
                    return;
                }
            case 17:
                kj4 kj4Var = (kj4) obj;
                if (i == -1) {
                    if (kj4Var.l0(true)) {
                        kj4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    kj4Var.x0();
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
                yx4 yx4Var = (yx4) obj;
                if (i == -1) {
                    Runnable runnable = yx4Var.W;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                } else if (i >= 10) {
                    yx4Var.f((gu6) yx4Var.j0.get(i - 10), false);
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((r25) obj).dismiss();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((n35) obj).dismiss();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((f75) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                vb5 vb5Var = (vb5) obj;
                if (i == -1) {
                    if (vb5Var.onBackPressed(true)) {
                        vb5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    vb5Var.d0();
                    return;
                } else {
                    return;
                }
            case 24:
                zi5 zi5Var = (zi5) obj;
                if (i == -1) {
                    if (zi5Var.i0(true)) {
                        zi5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    zi5Var.t0();
                    return;
                } else {
                    return;
                }
            case 25:
                ej5 ej5Var = (ej5) obj;
                if (i == -1) {
                    ej5Var.finishFragment();
                    return;
                } else if (i == 1 && !ej5Var.L) {
                    if (ej5Var.c.a.length() == 0) {
                        Vibrator vibrator = (Vibrator) ej5Var.getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        bm.C3(ej5Var.c);
                        return;
                    }
                    ej5Var.L = true;
                    bm.w1(ej5Var.c);
                    ej5Var.c.setEnabled(false);
                    bva bvaVar = ej5Var.w;
                    if (bvaVar != null) {
                        bvaVar.b(true);
                    }
                    if (ej5Var.M.g()) {
                        ej5Var.K = true;
                        return;
                    } else {
                        ej5Var.U = ej5Var.getMessagesController().S(ej5Var.c.getText().toString(), ej5Var.J, null, ej5Var.O, ej5Var.R, ej5Var.T, ej5Var.S, ej5Var.V, ej5Var);
                        return;
                    }
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((jj5) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((uj5) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                if (i == -1) {
                    ((bl5) obj).finishFragment();
                    return;
                }
                return;
            default:
                if (i == -1) {
                    ((hs5) obj).finishFragment();
                    return;
                }
                return;
        }
    }
}
