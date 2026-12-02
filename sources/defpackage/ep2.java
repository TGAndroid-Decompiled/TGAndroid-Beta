package defpackage;

import android.appwidget.AppWidgetManager;
import android.content.SharedPreferences;
import android.os.Bundle;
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
public final class ep2 extends d6 {
    public final byte a;
    public final Object b;

    public ep2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        bra braVar;
        yk3 yk3Var;
        int i3;
        long j;
        a aVar;
        a aVar2;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((gp2) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((np2) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((yp2) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                nq2 nq2Var = ((hq2) obj).n;
                if (i == -1) {
                    if (nq2Var.D1) {
                        nq2Var.dismiss();
                        return;
                    }
                    nq2Var.q1.d.g3.O(false);
                    nq2Var.j1.D(0);
                    return;
                } else if (i == 3) {
                    nq2Var.i1.a(true, true);
                    nq2Var.n0(false);
                    nq2Var.I1 = null;
                    nq2Var.w1.g3.O(true);
                    nq2Var.u1.r.getText().clear();
                    nq2Var.u1.r.requestFocus();
                    ol.F3(nq2Var.u1.r);
                    return;
                } else {
                    return;
                }
            case 4:
                nq2 nq2Var2 = ((iq2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", nq2Var2.k1);
                    nq2Var2.p1.presentFragment(new np2(bundle));
                    nq2Var2.dismiss();
                    return;
                } else if (i == 3) {
                    nq2Var2.h1.a(true, true);
                    nq2Var2.n0(false);
                    TextUtils.isEmpty(nq2Var2.H1);
                    nq2Var2.H1 = null;
                    nq2Var2.v1.h(0L, nq2Var2.k1, 0L, 0L, null, false, null, true);
                    nq2Var2.t1.r.getText().clear();
                    nq2Var2.t1.r.requestFocus();
                    ol.F3(nq2Var2.t1.r);
                    return;
                } else {
                    return;
                }
            case 5:
                nq2 nq2Var3 = ((hq2) obj).n;
                if (i == -1) {
                    nq2Var3.q1.d.g3.O(false);
                    nq2Var3.j1.D(0);
                    return;
                }
                return;
            case 6:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    braVar = ((e) contactsActivity).simpleActionBar;
                    if (braVar.N()) {
                        contactsActivity.i0();
                        return;
                    } else {
                        contactsActivity.finishFragment();
                        return;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    am6 am6Var = contactsActivity.a0;
                    int m = am6Var.m();
                    pd pdVar = alertDialog$Builder.a;
                    if (m == 1) {
                        pdVar.S = pf6.M0(2131751507, null);
                        pdVar.U = pf6.M0(2131751508, null);
                    } else {
                        pdVar.S = pf6.G(am6Var.m(), "DeleteContactsTitle", new Object[0]);
                        pdVar.U = pf6.M0(2131751506, null);
                    }
                    alertDialog$Builder.j(pf6.M0(2131751555, null), new cw2(contactsActivity));
                    alertDialog$Builder.g(pf6.M0(2131752562, null), new dw2((byte) 0));
                    pdVar.show();
                    pdVar.h();
                    return;
                } else if (i == 1) {
                    mka.G0 = !mka.G0;
                    SharedPreferences.Editor edit = zg7.e1().edit();
                    edit.putBoolean("sortContactsByName", mka.G0);
                    edit.apply();
                    contactsActivity.r = mka.G0;
                    ira iraVar = contactsActivity.n;
                    if (iraVar != null) {
                        o79 iconView = iraVar.getIconView();
                        if (contactsActivity.r) {
                            i2 = 2131232110;
                        } else {
                            i2 = 2131232109;
                        }
                        ol.M3(iconView, i2);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.f0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(j63.g).withEndAction(new aw2(contactsActivity, (byte) 1));
                    contactsActivity.f0 = withEndAction;
                    withEndAction.start();
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((h03) obj).finishFragment();
                    return;
                }
                return;
            case 8:
                if (i == -1) {
                    ((DataAutoDownloadActivity) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((DataSettingsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((za3) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((zh3) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                rl3 rl3Var = (rl3) obj;
                ArrayList arrayList = rl3Var.K2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (yk3Var = rl3Var.D0) != null) {
                    HashMap hashMap = yk3Var.C0;
                    rl3 rl3Var2 = yk3Var.M0;
                    if (i == 202) {
                        if (rl3Var2 != null && rl3Var2.getParentActivity() != null) {
                            ArrayList arrayList2 = new ArrayList(hashMap.values());
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rl3Var2.getParentActivity());
                            String G = pf6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                            pd pdVar2 = alertDialog$Builder2.a;
                            pdVar2.S = G;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) pf6.M0(2131746033, null));
                            pdVar2.U = spannableStringBuilder;
                            alertDialog$Builder2.g(pf6.M0(2131752562, null), new dx9((byte) 17));
                            alertDialog$Builder2.j(pf6.M0(2131751555, null), new k2a(yk3Var, arrayList2, (byte) 0));
                            TextView textView = (TextView) alertDialog$Builder2.o().c(-1);
                            if (textView != null) {
                                vub.X(textView, xtb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i == 203) {
                        if (yk3Var.N()) {
                            rl3Var2.showDialog(new dq8((e) rl3Var2, 2, true));
                            return;
                        }
                        return;
                    } else if (i == 200) {
                        if (hashMap.size() == 1) {
                            yk3Var.i0((t87) hashMap.values().iterator().next());
                            return;
                        }
                        return;
                    } else if (i == 201) {
                        rl3 rl3Var3 = new rl3(jg4.j(3, "onlySelect", "dialogsType", true));
                        rl3Var3.E2 = new jk9(yk3Var, (byte) 22);
                        rl3Var2.presentFragment(rl3Var3);
                        return;
                    } else {
                        return;
                    }
                } else if (i == -1) {
                    jk3 jk3Var = rl3Var.H3;
                    if (jk3Var != null && jk3Var.c()) {
                        aVar2 = ((e) rl3Var).actionBar;
                        if (aVar2.B()) {
                            yk3 yk3Var2 = rl3Var.D0;
                            if (yk3Var2 != null && yk3Var2.getVisibility() == 0) {
                                yk3 yk3Var3 = rl3Var.D0;
                                if (yk3Var3.B0) {
                                    yk3Var3.Q(false);
                                    return;
                                }
                            }
                            rl3Var.A3(true);
                            return;
                        }
                        rl3Var.H3.a();
                        yk3 yk3Var4 = rl3Var.D0;
                        if (yk3Var4 != null) {
                            yk3Var4.R();
                            return;
                        }
                        return;
                    }
                    fl3 fl3Var = rl3Var.A0;
                    if (fl3Var == null || !fl3Var.n) {
                        aVar = ((e) rl3Var).actionBar;
                        if (aVar.B()) {
                            yk3 yk3Var5 = rl3Var.D0;
                            if (yk3Var5 != null && yk3Var5.getVisibility() == 0) {
                                yk3 yk3Var6 = rl3Var.D0;
                                if (yk3Var6.B0) {
                                    yk3Var6.Q(false);
                                    return;
                                }
                            }
                            rl3Var.A3(true);
                            return;
                        } else if (rl3Var.n2 || rl3Var.Y2 != 0 || rl3Var.a3 != 0) {
                            rl3Var.finishFragment();
                            return;
                        } else {
                            return;
                        }
                    }
                    fl3Var.setIsEditing(false);
                    rl3Var.d5(false);
                    return;
                } else if (i == 1) {
                    if (rl3Var.getParentActivity() != null) {
                        mka.v = true;
                        mka.x();
                        int[] iArr = new int[2];
                        rl3Var.g0.getLocationInWindow(iArr);
                        ((LaunchActivity) rl3Var.getParentActivity()).K0(false, true, (rl3Var.g0.getMeasuredWidth() / 2) + iArr[0], (rl3Var.g0.getMeasuredHeight() / 2) + iArr[1], new bf3(this, (byte) 7));
                        rl3Var.getNotificationsController().Y();
                        rl3Var.U2();
                        return;
                    }
                    return;
                } else if (i == 3) {
                    rl3Var.k5(true, true, true, false);
                    rl3Var.Z.b(true);
                    return;
                } else if (i == 11) {
                    rl3Var.E4(rl3Var.F1);
                    return;
                } else if (i == 109) {
                    wj4 wj4Var = new wj4(rl3Var, arrayList);
                    wj4Var.p1 = new dv2(this, (byte) 26);
                    rl3Var.showDialog(wj4Var);
                    return;
                } else if (i == 110) {
                    fg7 fg7Var = (fg7) rl3Var.getMessagesController().T0().get(rl3Var.f0[0].h);
                    ArrayList y0 = wj4.y0(rl3Var, fg7Var, arrayList, false, false);
                    if (fg7Var != null) {
                        i3 = fg7Var.i.size();
                    } else {
                        i3 = 0;
                    }
                    if (y0.size() + i3 > 100) {
                        rl3Var.showDialog(qj.K(rl3Var.getParentActivity(), pf6.M0(2131750767, null), pf6.M0(2131750768, null)).a);
                        return;
                    }
                    if (!y0.isEmpty()) {
                        ArrayList arrayList3 = fg7Var.i;
                        LongSparseIntArray longSparseIntArray = fg7Var.j;
                        arrayList3.addAll(y0);
                        for (int i5 = 0; i5 < y0.size(); i5++) {
                            Long l = (Long) y0.get(i5);
                            fg7Var.h.remove(l);
                            longSparseIntArray.delete(l.longValue());
                        }
                        if (fg7Var.c()) {
                            fg7Var.i.clear();
                        }
                        hi4.z0(fg7Var, fg7Var.g, fg7Var.b, fg7Var.c, fg7Var.n, fg7Var.m, fg7Var.h, fg7Var.i, longSparseIntArray, false, false, true, false, false, rl3Var, null);
                    }
                    if (y0.size() == 1) {
                        j = ((Long) y0.get(0)).longValue();
                    } else {
                        j = 0;
                    }
                    UndoView w3 = rl3Var.w3();
                    if (w3 != null) {
                        w3.k(j, 21, Integer.valueOf(y0.size()), fg7Var, null, null);
                    }
                    rl3Var.A3(false);
                    return;
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    rl3Var.K4(rl3Var.K2, i, true, false, null);
                    return;
                } else {
                    return;
                }
            case 13:
                vw3 vw3Var = (vw3) obj;
                int i6 = vw3Var.x;
                ArrayList arrayList4 = vw3Var.e;
                int i7 = vw3Var.y;
                if (i == -1) {
                    if (vw3Var.E == null) {
                        vw3Var.c0();
                        return;
                    } else {
                        vw3Var.finishFragment();
                        return;
                    }
                } else if (i == 1 && vw3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        arrayList5.add(oj7.a(((Long) arrayList4.get(i8)).longValue(), 0L));
                    }
                    pj7 messagesStorage = vw3Var.getMessagesStorage();
                    messagesStorage.a.c(new ji7(messagesStorage, i7, arrayList5, (byte) 1));
                    SharedPreferences.Editor edit2 = vw3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String k = dn9.k(i7, "account");
                    i4 = ((e) vw3Var).currentAccount;
                    edit2.putInt(k, i4);
                    edit2.putInt("type" + i7, i6);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(vw3Var.getParentActivity());
                    if (i6 == 0) {
                        ChatsWidgetProvider.a(vw3Var.getParentActivity(), appWidgetManager, i7);
                    } else {
                        ContactsWidgetProvider.a(vw3Var.getParentActivity(), appWidgetManager, i7);
                    }
                    rw3 rw3Var = vw3Var.E;
                    if (rw3Var != null) {
                        rw3Var.e();
                        return;
                    } else {
                        vw3Var.c0();
                        return;
                    }
                } else {
                    return;
                }
            case 14:
                if (i == -1) {
                    ((k54) obj).finishFragment();
                    return;
                }
                return;
            case 15:
                dh4 dh4Var = (dh4) obj;
                if (i == -1) {
                    if (dh4Var.Z(true)) {
                        dh4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    dh4Var.h0();
                    return;
                } else {
                    return;
                }
            case 16:
                hi4 hi4Var = (hi4) obj;
                if (i == -1) {
                    if (hi4Var.k0(true)) {
                        hi4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    hi4Var.w0();
                    return;
                } else {
                    return;
                }
            case 17:
                if (i == -1) {
                    ((FiltersSetupActivity) obj).finishFragment();
                    return;
                }
                return;
            case 18:
                sw4 sw4Var = (sw4) obj;
                if (i == -1) {
                    Runnable runnable = sw4Var.W;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                } else if (i >= 10) {
                    sw4Var.f((bs6) sw4Var.j0.get(i - 10), false);
                    return;
                } else {
                    return;
                }
            case 19:
                if (i == -1) {
                    ((k05) obj).dismiss();
                    return;
                }
                return;
            case 20:
                if (i == -1) {
                    ((h15) obj).dismiss();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((w45) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                j95 j95Var = (j95) obj;
                if (i == -1) {
                    if (j95Var.onBackPressed(true)) {
                        j95Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    j95Var.c0();
                    return;
                } else {
                    return;
                }
            case 23:
                mg5 mg5Var = (mg5) obj;
                if (i == -1) {
                    if (mg5Var.h0(true)) {
                        mg5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    mg5Var.s0();
                    return;
                } else {
                    return;
                }
            case 24:
                if (i == -1) {
                    ((sg5) obj).finishFragment();
                    return;
                }
                return;
            case 25:
                if (i == -1) {
                    ((xg5) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == -1) {
                    ((hh5) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((oi5) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                ik5 ik5Var = (ik5) obj;
                if (i == -1) {
                    if (ik5.d0(ik5Var).B()) {
                        ik5.e0(ik5Var).A();
                        ik5Var.w.clear();
                        ol.e0(ik5Var.a, new ym0((byte) 16));
                        return;
                    }
                    ik5Var.finishFragment();
                    return;
                }
                return;
            default:
                if (i == -1) {
                    ((up5) obj).finishFragment();
                    return;
                }
                return;
        }
    }
}
