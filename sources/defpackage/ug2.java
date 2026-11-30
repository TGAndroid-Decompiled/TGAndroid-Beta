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
public final class ug2 extends d6 {
    public final byte a;
    public final Object b;

    public ug2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        cpa cpaVar;
        mj3 mj3Var;
        int i3;
        long j;
        a aVar;
        a aVar2;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wg2 wg2Var = (wg2) obj;
                if (i == -1) {
                    if (wg2Var.onBackPressed(true)) {
                        wg2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    wg2Var.e0();
                    return;
                } else {
                    return;
                }
            case 1:
                if (i == -1) {
                    ((ao2) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((ho2) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((so2) obj).finishFragment();
                    return;
                }
                return;
            case 4:
                hp2 hp2Var = ((ap2) obj).n;
                if (i == -1) {
                    if (hp2Var.H1) {
                        hp2Var.dismiss();
                        return;
                    }
                    hp2Var.u1.d.g3.O(false);
                    hp2Var.n1.F(0);
                    return;
                } else if (i == 3) {
                    hp2Var.m1.a(true, true);
                    hp2Var.s0(false);
                    hp2Var.M1 = null;
                    hp2Var.A1.g3.O(true);
                    hp2Var.y1.r.getText().clear();
                    hp2Var.y1.r.requestFocus();
                    hl.F3(hp2Var.y1.r);
                    return;
                } else {
                    return;
                }
            case 5:
                hp2 hp2Var2 = ((bp2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", hp2Var2.o1);
                    hp2Var2.t1.presentFragment(new ho2(bundle));
                    hp2Var2.dismiss();
                    return;
                } else if (i == 3) {
                    hp2Var2.l1.a(true, true);
                    hp2Var2.s0(false);
                    TextUtils.isEmpty(hp2Var2.L1);
                    hp2Var2.L1 = null;
                    hp2Var2.z1.h(0L, hp2Var2.o1, 0L, 0L, null, false, null, true);
                    hp2Var2.x1.r.getText().clear();
                    hp2Var2.x1.r.requestFocus();
                    hl.F3(hp2Var2.x1.r);
                    return;
                } else {
                    return;
                }
            case 6:
                hp2 hp2Var3 = ((ap2) obj).n;
                if (i == -1) {
                    hp2Var3.u1.d.g3.O(false);
                    hp2Var3.n1.F(0);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    cpaVar = ((e) contactsActivity).simpleActionBar;
                    if (cpaVar.y()) {
                        contactsActivity.h0();
                        return;
                    } else {
                        contactsActivity.finishFragment();
                        return;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    ik6 ik6Var = contactsActivity.a0;
                    int m = ik6Var.m();
                    id idVar = alertDialog$Builder.a;
                    if (m == 1) {
                        idVar.S = xd6.M0(2131751507, null);
                        idVar.U = xd6.M0(2131751508, null);
                    } else {
                        idVar.S = xd6.G(ik6Var.m(), "DeleteContactsTitle", new Object[0]);
                        idVar.U = xd6.M0(2131751506, null);
                    }
                    alertDialog$Builder.j(xd6.M0(2131751555, null), new qu2(contactsActivity));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), new ru2((byte) 0));
                    idVar.show();
                    idVar.h();
                    return;
                } else if (i == 1) {
                    qia.H0 = !qia.H0;
                    SharedPreferences.Editor edit = ef7.e1().edit();
                    edit.putBoolean("sortContactsByName", qia.H0);
                    edit.apply();
                    contactsActivity.r = qia.H0;
                    kpa kpaVar = contactsActivity.n;
                    if (kpaVar != null) {
                        s59 iconView = kpaVar.getIconView();
                        if (contactsActivity.r) {
                            i2 = 2131232110;
                        } else {
                            i2 = 2131232109;
                        }
                        hl.M3(iconView, i2);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.f0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(v43.g).withEndAction(new ou2(contactsActivity, (byte) 1));
                    contactsActivity.f0 = withEndAction;
                    withEndAction.start();
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((vy2) obj).finishFragment();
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
                    ((m93) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((ng3) obj).finishFragment();
                    return;
                }
                return;
            case 13:
                gk3 gk3Var = (gk3) obj;
                ArrayList arrayList = gk3Var.K2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (mj3Var = gk3Var.D0) != null) {
                    HashMap hashMap = mj3Var.C0;
                    gk3 gk3Var2 = mj3Var.M0;
                    if (i == 202) {
                        if (gk3Var2 != null && gk3Var2.getParentActivity() != null) {
                            ArrayList arrayList2 = new ArrayList(hashMap.values());
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gk3Var2.getParentActivity());
                            String G = xd6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                            id idVar2 = alertDialog$Builder2.a;
                            idVar2.S = G;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) xd6.M0(2131746038, null));
                            idVar2.U = spannableStringBuilder;
                            alertDialog$Builder2.g(xd6.M0(2131752562, null), new bv9((byte) 18));
                            alertDialog$Builder2.j(xd6.M0(2131751555, null), new r0a(mj3Var, arrayList2, (byte) 0));
                            TextView textView = (TextView) alertDialog$Builder2.o().c(-1);
                            if (textView != null) {
                                vsb.X(textView, xrb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i == 203) {
                        if (mj3Var.P()) {
                            gk3Var2.showDialog(new io8((e) gk3Var2, 2, true));
                            return;
                        }
                        return;
                    } else if (i == 200) {
                        if (hashMap.size() == 1) {
                            mj3Var.r((a77) hashMap.values().iterator().next());
                            return;
                        }
                        return;
                    } else if (i == 201) {
                        gk3 gk3Var3 = new gk3(se4.j(3, "onlySelect", "dialogsType", true));
                        gk3Var3.E2 = new pi9(mj3Var, (byte) 22);
                        gk3Var2.presentFragment(gk3Var3);
                        return;
                    } else {
                        return;
                    }
                } else if (i == -1) {
                    xi3 xi3Var = gk3Var.H3;
                    if (xi3Var != null && xi3Var.c()) {
                        aVar2 = ((e) gk3Var).actionBar;
                        if (aVar2.y()) {
                            mj3 mj3Var2 = gk3Var.D0;
                            if (mj3Var2 != null && mj3Var2.getVisibility() == 0) {
                                mj3 mj3Var3 = gk3Var.D0;
                                if (mj3Var3.B0) {
                                    mj3Var3.S(false);
                                    return;
                                }
                            }
                            gk3Var.z3(true);
                            return;
                        }
                        gk3Var.H3.a();
                        mj3 mj3Var4 = gk3Var.D0;
                        if (mj3Var4 != null) {
                            mj3Var4.T();
                            return;
                        }
                        return;
                    }
                    tj3 tj3Var = gk3Var.A0;
                    if (tj3Var == null || !tj3Var.n) {
                        aVar = ((e) gk3Var).actionBar;
                        if (aVar.y()) {
                            mj3 mj3Var5 = gk3Var.D0;
                            if (mj3Var5 != null && mj3Var5.getVisibility() == 0) {
                                mj3 mj3Var6 = gk3Var.D0;
                                if (mj3Var6.B0) {
                                    mj3Var6.S(false);
                                    return;
                                }
                            }
                            gk3Var.z3(true);
                            return;
                        } else if (gk3Var.n2 || gk3Var.Y2 != 0 || gk3Var.a3 != 0) {
                            gk3Var.finishFragment();
                            return;
                        } else {
                            return;
                        }
                    }
                    tj3Var.setIsEditing(false);
                    gk3Var.c5(false);
                    return;
                } else if (i == 1) {
                    if (gk3Var.getParentActivity() != null) {
                        qia.w = true;
                        qia.x();
                        int[] iArr = new int[2];
                        gk3Var.g0.getLocationInWindow(iArr);
                        ((LaunchActivity) gk3Var.getParentActivity()).K0(false, true, (gk3Var.g0.getMeasuredWidth() / 2) + iArr[0], (gk3Var.g0.getMeasuredHeight() / 2) + iArr[1], new lh3(this, (byte) 5));
                        gk3Var.getNotificationsController().Y();
                        gk3Var.T2();
                        return;
                    }
                    return;
                } else if (i == 3) {
                    gk3Var.j5(true, true, true, false);
                    gk3Var.Z.b(true);
                    return;
                } else if (i == 11) {
                    gk3Var.D4(gk3Var.F1);
                    return;
                } else if (i == 109) {
                    ei4 ei4Var = new ei4(gk3Var, arrayList);
                    ei4Var.t1 = new hu2(this, (byte) 25);
                    gk3Var.showDialog(ei4Var);
                    return;
                } else if (i == 110) {
                    ke7 ke7Var = (ke7) gk3Var.getMessagesController().T0().get(gk3Var.f0[0].h);
                    ArrayList E0 = ei4.E0(gk3Var, ke7Var, arrayList, false, false);
                    if (ke7Var != null) {
                        i3 = ke7Var.i.size();
                    } else {
                        i3 = 0;
                    }
                    if (E0.size() + i3 > 100) {
                        gk3Var.showDialog(jj.K(gk3Var.getParentActivity(), xd6.M0(2131750767, null), xd6.M0(2131750768, null)).a);
                        return;
                    }
                    if (!E0.isEmpty()) {
                        ArrayList arrayList3 = ke7Var.i;
                        LongSparseIntArray longSparseIntArray = ke7Var.j;
                        arrayList3.addAll(E0);
                        for (int i5 = 0; i5 < E0.size(); i5++) {
                            Long l = (Long) E0.get(i5);
                            ke7Var.h.remove(l);
                            longSparseIntArray.delete(l.longValue());
                        }
                        if (ke7Var.c()) {
                            ke7Var.i.clear();
                        }
                        qg4.y0(ke7Var, ke7Var.g, ke7Var.b, ke7Var.c, ke7Var.n, ke7Var.m, ke7Var.h, ke7Var.i, longSparseIntArray, false, false, true, false, false, gk3Var, null);
                    }
                    if (E0.size() == 1) {
                        j = ((Long) E0.get(0)).longValue();
                    } else {
                        j = 0;
                    }
                    UndoView v3 = gk3Var.v3();
                    if (v3 != null) {
                        v3.k(j, 21, Integer.valueOf(E0.size()), ke7Var, null, null);
                    }
                    gk3Var.z3(false);
                    return;
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    gk3Var.J4(gk3Var.K2, i, true, false, null);
                    return;
                } else {
                    return;
                }
            case 14:
                ev3 ev3Var = (ev3) obj;
                int i6 = ev3Var.x;
                ArrayList arrayList4 = ev3Var.e;
                int i7 = ev3Var.y;
                if (i == -1) {
                    if (ev3Var.E == null) {
                        ev3Var.b0();
                        return;
                    } else {
                        ev3Var.finishFragment();
                        return;
                    }
                } else if (i == 1 && ev3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        arrayList5.add(th7.a(((Long) arrayList4.get(i8)).longValue(), 0L));
                    }
                    uh7 messagesStorage = ev3Var.getMessagesStorage();
                    messagesStorage.a.c(new mg7(messagesStorage, i7, arrayList5, (byte) 1));
                    SharedPreferences.Editor edit2 = ev3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String j2 = jl9.j(i7, "account");
                    i4 = ((e) ev3Var).currentAccount;
                    edit2.putInt(j2, i4);
                    edit2.putInt("type" + i7, i6);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(ev3Var.getParentActivity());
                    if (i6 == 0) {
                        ChatsWidgetProvider.a(ev3Var.getParentActivity(), appWidgetManager, i7);
                    } else {
                        ContactsWidgetProvider.a(ev3Var.getParentActivity(), appWidgetManager, i7);
                    }
                    av3 av3Var = ev3Var.E;
                    if (av3Var != null) {
                        av3Var.g();
                        return;
                    } else {
                        ev3Var.b0();
                        return;
                    }
                } else {
                    return;
                }
            case 15:
                if (i == -1) {
                    ((t34) obj).finishFragment();
                    return;
                }
                return;
            case 16:
                mf4 mf4Var = (mf4) obj;
                if (i == -1) {
                    if (mf4Var.Y(true)) {
                        mf4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    mf4Var.g0();
                    return;
                } else {
                    return;
                }
            case 17:
                qg4 qg4Var = (qg4) obj;
                if (i == -1) {
                    if (qg4Var.j0(true)) {
                        qg4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    qg4Var.v0();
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
                cv4 cv4Var = (cv4) obj;
                if (i == -1) {
                    Runnable runnable = cv4Var.W;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                } else if (i >= 10) {
                    cv4Var.f((kq6) cv4Var.j0.get(i - 10), false);
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((ty4) obj).dismiss();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((qz4) obj).dismiss();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((e35) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                r75 r75Var = (r75) obj;
                if (i == -1) {
                    if (r75Var.onBackPressed(true)) {
                        r75Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    r75Var.b0();
                    return;
                } else {
                    return;
                }
            case 24:
                te5 te5Var = (te5) obj;
                if (i == -1) {
                    if (te5Var.g0(true)) {
                        te5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    te5Var.r0();
                    return;
                } else {
                    return;
                }
            case 25:
                if (i == -1) {
                    ((ze5) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == -1) {
                    ((ff5) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((pf5) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                if (i == -1) {
                    ((wg5) obj).finishFragment();
                    return;
                }
                return;
            default:
                ri5 ri5Var = (ri5) obj;
                if (i == -1) {
                    if (ri5.c0(ri5Var).y()) {
                        ri5.d0(ri5Var).x();
                        ri5Var.w.clear();
                        hl.e0(ri5Var.a, new bm0((byte) 16));
                        return;
                    }
                    ri5Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
