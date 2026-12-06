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
public final class jp2 extends d6 {
    public final byte a;
    public final Object b;

    public jp2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        ata ataVar;
        el3 el3Var;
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
                    ((lp2) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((sp2) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((dq2) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                sq2 sq2Var = ((mq2) obj).n;
                if (i == -1) {
                    if (sq2Var.D1) {
                        sq2Var.dismiss();
                        return;
                    }
                    sq2Var.q1.d.h3.O(false);
                    sq2Var.j1.E(0);
                    return;
                } else if (i == 3) {
                    sq2Var.i1.a(true, true);
                    sq2Var.n0(false);
                    sq2Var.I1 = null;
                    sq2Var.w1.h3.O(true);
                    sq2Var.u1.r.getText().clear();
                    sq2Var.u1.r.requestFocus();
                    ul.G3(sq2Var.u1.r);
                    return;
                } else {
                    return;
                }
            case 4:
                sq2 sq2Var2 = ((nq2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", sq2Var2.k1);
                    sq2Var2.p1.presentFragment(new sp2(bundle));
                    sq2Var2.dismiss();
                    return;
                } else if (i == 3) {
                    sq2Var2.h1.a(true, true);
                    sq2Var2.n0(false);
                    TextUtils.isEmpty(sq2Var2.H1);
                    sq2Var2.H1 = null;
                    sq2Var2.v1.h(0L, sq2Var2.k1, 0L, 0L, null, false, null, true);
                    sq2Var2.t1.r.getText().clear();
                    sq2Var2.t1.r.requestFocus();
                    ul.G3(sq2Var2.t1.r);
                    return;
                } else {
                    return;
                }
            case 5:
                sq2 sq2Var3 = ((mq2) obj).n;
                if (i == -1) {
                    sq2Var3.q1.d.h3.O(false);
                    sq2Var3.j1.E(0);
                    return;
                }
                return;
            case 6:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    ataVar = ((e) contactsActivity).simpleActionBar;
                    if (ataVar.M()) {
                        contactsActivity.h0();
                        return;
                    } else {
                        contactsActivity.finishFragment();
                        return;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    qm6 qm6Var = contactsActivity.a0;
                    int m = qm6Var.m();
                    wd wdVar = alertDialog$Builder.a;
                    if (m == 1) {
                        wdVar.S = fg6.M0(2131751508, null);
                        wdVar.U = fg6.M0(2131751509, null);
                    } else {
                        wdVar.S = fg6.G(qm6Var.m(), "DeleteContactsTitle", new Object[0]);
                        wdVar.U = fg6.M0(2131751507, null);
                    }
                    alertDialog$Builder.j(fg6.M0(2131751556, null), new hw2(contactsActivity));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), new iw2((byte) 0));
                    wdVar.show();
                    wdVar.k();
                    return;
                } else if (i == 1) {
                    fma.G0 = !fma.G0;
                    SharedPreferences.Editor edit = qh7.e1().edit();
                    edit.putBoolean("sortContactsByName", fma.G0);
                    edit.apply();
                    contactsActivity.r = fma.G0;
                    hta htaVar = contactsActivity.n;
                    if (htaVar != null) {
                        g99 iconView = htaVar.getIconView();
                        if (contactsActivity.r) {
                            i2 = 2131232110;
                        } else {
                            i2 = 2131232109;
                        }
                        ul.N3(iconView, i2);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.f0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(n63.g).withEndAction(new fw2(contactsActivity, (byte) 1));
                    contactsActivity.f0 = withEndAction;
                    withEndAction.start();
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((m03) obj).finishFragment();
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
                    ((eb3) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((fi3) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                xl3 xl3Var = (xl3) obj;
                ArrayList arrayList = xl3Var.K2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (el3Var = xl3Var.D0) != null) {
                    HashMap hashMap = el3Var.C0;
                    xl3 xl3Var2 = el3Var.M0;
                    if (i == 202) {
                        if (xl3Var2 != null && xl3Var2.getParentActivity() != null) {
                            ArrayList arrayList2 = new ArrayList(hashMap.values());
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xl3Var2.getParentActivity());
                            String G = fg6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                            wd wdVar2 = alertDialog$Builder2.a;
                            wdVar2.S = G;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) ul.U2(fg6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) fg6.M0(2131745994, null));
                            wdVar2.U = spannableStringBuilder;
                            alertDialog$Builder2.g(fg6.M0(2131752563, null), new kw9((byte) 21));
                            alertDialog$Builder2.j(fg6.M0(2131751556, null), new bf8(el3Var, arrayList2, (byte) 29));
                            TextView textView = (TextView) alertDialog$Builder2.o().f(-1);
                            if (textView != null) {
                                qwb.X(textView, svb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i == 203) {
                        if (el3Var.O()) {
                            xl3Var2.showDialog(new tr8((e) xl3Var2, 2, true));
                            return;
                        }
                        return;
                    } else if (i == 200) {
                        if (hashMap.size() == 1) {
                            el3Var.p((k97) hashMap.values().iterator().next());
                            return;
                        }
                        return;
                    } else if (i == 201) {
                        xl3 xl3Var3 = new xl3(xg4.j(3, "onlySelect", "dialogsType", true));
                        xl3Var3.E2 = new am9(el3Var, (byte) 22);
                        xl3Var2.presentFragment(xl3Var3);
                        return;
                    } else {
                        return;
                    }
                } else if (i == -1) {
                    pk3 pk3Var = xl3Var.H3;
                    if (pk3Var != null && pk3Var.c()) {
                        aVar2 = ((e) xl3Var).actionBar;
                        if (aVar2.C()) {
                            el3 el3Var2 = xl3Var.D0;
                            if (el3Var2 != null && el3Var2.getVisibility() == 0) {
                                el3 el3Var3 = xl3Var.D0;
                                if (el3Var3.B0) {
                                    el3Var3.R(false);
                                    return;
                                }
                            }
                            xl3Var.z3(true);
                            return;
                        }
                        xl3Var.H3.a();
                        el3 el3Var4 = xl3Var.D0;
                        if (el3Var4 != null) {
                            el3Var4.S();
                            return;
                        }
                        return;
                    }
                    ll3 ll3Var = xl3Var.A0;
                    if (ll3Var == null || !ll3Var.n) {
                        aVar = ((e) xl3Var).actionBar;
                        if (aVar.C()) {
                            el3 el3Var5 = xl3Var.D0;
                            if (el3Var5 != null && el3Var5.getVisibility() == 0) {
                                el3 el3Var6 = xl3Var.D0;
                                if (el3Var6.B0) {
                                    el3Var6.R(false);
                                    return;
                                }
                            }
                            xl3Var.z3(true);
                            return;
                        } else if (xl3Var.n2 || xl3Var.Y2 != 0 || xl3Var.a3 != 0) {
                            xl3Var.finishFragment();
                            return;
                        } else {
                            return;
                        }
                    }
                    ll3Var.setIsEditing(false);
                    xl3Var.d5(false);
                    return;
                } else if (i == 1) {
                    if (xl3Var.getParentActivity() != null) {
                        fma.w = true;
                        fma.x();
                        int[] iArr = new int[2];
                        xl3Var.g0.getLocationInWindow(iArr);
                        ((LaunchActivity) xl3Var.getParentActivity()).K0(false, true, (xl3Var.g0.getMeasuredWidth() / 2) + iArr[0], (xl3Var.g0.getMeasuredHeight() / 2) + iArr[1], new hf3(this, (byte) 7));
                        xl3Var.getNotificationsController().Y();
                        xl3Var.T2();
                        return;
                    }
                    return;
                } else if (i == 3) {
                    xl3Var.k5(true, true, true, false);
                    xl3Var.Z.b(true);
                    return;
                } else if (i == 11) {
                    xl3Var.E4(xl3Var.F1);
                    return;
                } else if (i == 109) {
                    ik4 ik4Var = new ik4(xl3Var, arrayList);
                    ik4Var.p1 = new yv2(this, (byte) 26);
                    xl3Var.showDialog(ik4Var);
                    return;
                } else if (i == 110) {
                    wg7 wg7Var = (wg7) xl3Var.getMessagesController().T0().get(xl3Var.f0[0].h);
                    ArrayList y0 = ik4.y0(xl3Var, wg7Var, arrayList, false, false);
                    if (wg7Var != null) {
                        i3 = wg7Var.i.size();
                    } else {
                        i3 = 0;
                    }
                    if (y0.size() + i3 > 100) {
                        xl3Var.showDialog(xj.K(xl3Var.getParentActivity(), fg6.M0(2131750768, null), fg6.M0(2131750769, null)).a);
                        return;
                    }
                    if (!y0.isEmpty()) {
                        ArrayList arrayList3 = wg7Var.i;
                        LongSparseIntArray longSparseIntArray = wg7Var.j;
                        arrayList3.addAll(y0);
                        for (int i5 = 0; i5 < y0.size(); i5++) {
                            Long l = (Long) y0.get(i5);
                            wg7Var.h.remove(l);
                            longSparseIntArray.delete(l.longValue());
                        }
                        if (wg7Var.c()) {
                            wg7Var.i.clear();
                        }
                        vi4.z0(wg7Var, wg7Var.g, wg7Var.b, wg7Var.c, wg7Var.n, wg7Var.m, wg7Var.h, wg7Var.i, longSparseIntArray, false, false, true, false, false, xl3Var, null);
                    }
                    if (y0.size() == 1) {
                        j = ((Long) y0.get(0)).longValue();
                    } else {
                        j = 0;
                    }
                    UndoView v3 = xl3Var.v3();
                    if (v3 != null) {
                        v3.k(j, 21, Integer.valueOf(y0.size()), wg7Var, null, null);
                    }
                    xl3Var.z3(false);
                    return;
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    xl3Var.K4(xl3Var.K2, i, true, false, null);
                    return;
                } else {
                    return;
                }
            case 13:
                bx3 bx3Var = (bx3) obj;
                int i6 = bx3Var.x;
                ArrayList arrayList4 = bx3Var.e;
                int i7 = bx3Var.y;
                if (i == -1) {
                    if (bx3Var.E == null) {
                        bx3Var.c0();
                        return;
                    } else {
                        bx3Var.finishFragment();
                        return;
                    }
                } else if (i == 1 && bx3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        arrayList5.add(fk7.a(((Long) arrayList4.get(i8)).longValue(), 0L));
                    }
                    gk7 messagesStorage = bx3Var.getMessagesStorage();
                    messagesStorage.a.b(new bj7(messagesStorage, i7, arrayList5, (byte) 1));
                    SharedPreferences.Editor edit2 = bx3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String k = to9.k(i7, "account");
                    i4 = ((e) bx3Var).currentAccount;
                    edit2.putInt(k, i4);
                    edit2.putInt("type" + i7, i6);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(bx3Var.getParentActivity());
                    if (i6 == 0) {
                        ChatsWidgetProvider.a(bx3Var.getParentActivity(), appWidgetManager, i7);
                    } else {
                        ContactsWidgetProvider.a(bx3Var.getParentActivity(), appWidgetManager, i7);
                    }
                    xw3 xw3Var = bx3Var.E;
                    if (xw3Var != null) {
                        xw3Var.m();
                        return;
                    } else {
                        bx3Var.c0();
                        return;
                    }
                } else {
                    return;
                }
            case 14:
                if (i == -1) {
                    ((p54) obj).finishFragment();
                    return;
                }
                return;
            case 15:
                rh4 rh4Var = (rh4) obj;
                if (i == -1) {
                    if (rh4Var.Z(true)) {
                        rh4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    rh4Var.h0();
                    return;
                } else {
                    return;
                }
            case 16:
                vi4 vi4Var = (vi4) obj;
                if (i == -1) {
                    if (vi4Var.k0(true)) {
                        vi4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    vi4Var.w0();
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
                hx4 hx4Var = (hx4) obj;
                if (i == -1) {
                    Runnable runnable = hx4Var.W;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                } else if (i >= 10) {
                    hx4Var.f((ss6) hx4Var.j0.get(i - 10), false);
                    return;
                } else {
                    return;
                }
            case 19:
                if (i == -1) {
                    ((z05) obj).dismiss();
                    return;
                }
                return;
            case 20:
                if (i == -1) {
                    ((w15) obj).dismiss();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((l55) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                y95 y95Var = (y95) obj;
                if (i == -1) {
                    if (y95Var.onBackPressed(true)) {
                        y95Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    y95Var.c0();
                    return;
                } else {
                    return;
                }
            case 23:
                ah5 ah5Var = (ah5) obj;
                if (i == -1) {
                    if (ah5Var.h0(true)) {
                        ah5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ah5Var.s0();
                    return;
                } else {
                    return;
                }
            case 24:
                if (i == -1) {
                    ((gh5) obj).finishFragment();
                    return;
                }
                return;
            case 25:
                if (i == -1) {
                    ((lh5) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == -1) {
                    ((wh5) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((dj5) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                xk5 xk5Var = (xk5) obj;
                if (i == -1) {
                    if (xk5.d0(xk5Var).C()) {
                        xk5.e0(xk5Var).B();
                        xk5Var.w.clear();
                        ul.e0(xk5Var.a, new en0((byte) 16));
                        return;
                    }
                    xk5Var.finishFragment();
                    return;
                }
                return;
            default:
                if (i == -1) {
                    ((jq5) obj).finishFragment();
                    return;
                }
                return;
        }
    }
}
