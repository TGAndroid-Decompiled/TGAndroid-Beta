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
public final class fp2 extends d6 {
    public final byte a;
    public final Object b;

    public fp2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        bra braVar;
        zk3 zk3Var;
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
                    ((hp2) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((op2) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((zp2) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                oq2 oq2Var = ((iq2) obj).n;
                if (i == -1) {
                    if (oq2Var.D1) {
                        oq2Var.dismiss();
                        return;
                    }
                    oq2Var.q1.d.g3.O(false);
                    oq2Var.j1.D(0);
                    return;
                } else if (i == 3) {
                    oq2Var.i1.a(true, true);
                    oq2Var.n0(false);
                    oq2Var.I1 = null;
                    oq2Var.w1.g3.O(true);
                    oq2Var.u1.r.getText().clear();
                    oq2Var.u1.r.requestFocus();
                    pl.G3(oq2Var.u1.r);
                    return;
                } else {
                    return;
                }
            case 4:
                oq2 oq2Var2 = ((jq2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", oq2Var2.k1);
                    oq2Var2.p1.presentFragment(new op2(bundle));
                    oq2Var2.dismiss();
                    return;
                } else if (i == 3) {
                    oq2Var2.h1.a(true, true);
                    oq2Var2.n0(false);
                    TextUtils.isEmpty(oq2Var2.H1);
                    oq2Var2.H1 = null;
                    oq2Var2.v1.h(0L, oq2Var2.k1, 0L, 0L, null, false, null, true);
                    oq2Var2.t1.r.getText().clear();
                    oq2Var2.t1.r.requestFocus();
                    pl.G3(oq2Var2.t1.r);
                    return;
                } else {
                    return;
                }
            case 5:
                oq2 oq2Var3 = ((iq2) obj).n;
                if (i == -1) {
                    oq2Var3.q1.d.g3.O(false);
                    oq2Var3.j1.D(0);
                    return;
                }
                return;
            case 6:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    braVar = ((e) contactsActivity).simpleActionBar;
                    if (braVar.M()) {
                        contactsActivity.h0();
                        return;
                    } else {
                        contactsActivity.finishFragment();
                        return;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    bm6 bm6Var = contactsActivity.a0;
                    int m = bm6Var.m();
                    qd qdVar = alertDialog$Builder.a;
                    if (m == 1) {
                        qdVar.S = qf6.M0(2131751507, null);
                        qdVar.U = qf6.M0(2131751508, null);
                    } else {
                        qdVar.S = qf6.G(bm6Var.m(), "DeleteContactsTitle", new Object[0]);
                        qdVar.U = qf6.M0(2131751506, null);
                    }
                    alertDialog$Builder.j(qf6.M0(2131751555, null), new dw2(contactsActivity));
                    alertDialog$Builder.g(qf6.M0(2131752562, null), new ew2((byte) 0));
                    qdVar.show();
                    qdVar.h();
                    return;
                } else if (i == 1) {
                    mka.G0 = !mka.G0;
                    SharedPreferences.Editor edit = ah7.e1().edit();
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
                        pl.N3(iconView, i2);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.f0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(k63.g).withEndAction(new bw2(contactsActivity, (byte) 1));
                    contactsActivity.f0 = withEndAction;
                    withEndAction.start();
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((i03) obj).finishFragment();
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
                    ((ab3) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((ai3) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                sl3 sl3Var = (sl3) obj;
                ArrayList arrayList = sl3Var.K2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (zk3Var = sl3Var.D0) != null) {
                    HashMap hashMap = zk3Var.C0;
                    sl3 sl3Var2 = zk3Var.M0;
                    if (i == 202) {
                        if (sl3Var2 != null && sl3Var2.getParentActivity() != null) {
                            ArrayList arrayList2 = new ArrayList(hashMap.values());
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(sl3Var2.getParentActivity());
                            String G = qf6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                            qd qdVar2 = alertDialog$Builder2.a;
                            qdVar2.S = G;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) pl.U2(qf6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) qf6.M0(2131746033, null));
                            qdVar2.U = spannableStringBuilder;
                            alertDialog$Builder2.g(qf6.M0(2131752562, null), new dx9((byte) 17));
                            alertDialog$Builder2.j(qf6.M0(2131751555, null), new k2a(zk3Var, arrayList2, (byte) 0));
                            TextView textView = (TextView) alertDialog$Builder2.o().c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i == 203) {
                        if (zk3Var.N()) {
                            sl3Var2.showDialog(new dq8((e) sl3Var2, 2, true));
                            return;
                        }
                        return;
                    } else if (i == 200) {
                        if (hashMap.size() == 1) {
                            zk3Var.i0((u87) hashMap.values().iterator().next());
                            return;
                        }
                        return;
                    } else if (i == 201) {
                        sl3 sl3Var3 = new sl3(en4.j(3, "onlySelect", "dialogsType", true));
                        sl3Var3.E2 = new jk9(zk3Var, (byte) 22);
                        sl3Var2.presentFragment(sl3Var3);
                        return;
                    } else {
                        return;
                    }
                } else if (i == -1) {
                    kk3 kk3Var = sl3Var.H3;
                    if (kk3Var != null && kk3Var.c()) {
                        aVar2 = ((e) sl3Var).actionBar;
                        if (aVar2.B()) {
                            zk3 zk3Var2 = sl3Var.D0;
                            if (zk3Var2 != null && zk3Var2.getVisibility() == 0) {
                                zk3 zk3Var3 = sl3Var.D0;
                                if (zk3Var3.B0) {
                                    zk3Var3.Q(false);
                                    return;
                                }
                            }
                            sl3Var.A3(true);
                            return;
                        }
                        sl3Var.H3.a();
                        zk3 zk3Var4 = sl3Var.D0;
                        if (zk3Var4 != null) {
                            zk3Var4.R();
                            return;
                        }
                        return;
                    }
                    gl3 gl3Var = sl3Var.A0;
                    if (gl3Var == null || !gl3Var.n) {
                        aVar = ((e) sl3Var).actionBar;
                        if (aVar.B()) {
                            zk3 zk3Var5 = sl3Var.D0;
                            if (zk3Var5 != null && zk3Var5.getVisibility() == 0) {
                                zk3 zk3Var6 = sl3Var.D0;
                                if (zk3Var6.B0) {
                                    zk3Var6.Q(false);
                                    return;
                                }
                            }
                            sl3Var.A3(true);
                            return;
                        } else if (sl3Var.n2 || sl3Var.Y2 != 0 || sl3Var.a3 != 0) {
                            sl3Var.finishFragment();
                            return;
                        } else {
                            return;
                        }
                    }
                    gl3Var.setIsEditing(false);
                    sl3Var.d5(false);
                    return;
                } else if (i == 1) {
                    if (sl3Var.getParentActivity() != null) {
                        mka.v = true;
                        mka.x();
                        int[] iArr = new int[2];
                        sl3Var.g0.getLocationInWindow(iArr);
                        ((LaunchActivity) sl3Var.getParentActivity()).K0(false, true, (sl3Var.g0.getMeasuredWidth() / 2) + iArr[0], (sl3Var.g0.getMeasuredHeight() / 2) + iArr[1], new cf3(this, (byte) 7));
                        sl3Var.getNotificationsController().Y();
                        sl3Var.U2();
                        return;
                    }
                    return;
                } else if (i == 3) {
                    sl3Var.k5(true, true, true, false);
                    sl3Var.Z.b(true);
                    return;
                } else if (i == 11) {
                    sl3Var.E4(sl3Var.F1);
                    return;
                } else if (i == 109) {
                    wj4 wj4Var = new wj4(sl3Var, arrayList);
                    wj4Var.p1 = new ev2(this, (byte) 26);
                    sl3Var.showDialog(wj4Var);
                    return;
                } else if (i == 110) {
                    gg7 gg7Var = (gg7) sl3Var.getMessagesController().T0().get(sl3Var.f0[0].h);
                    ArrayList y0 = wj4.y0(sl3Var, gg7Var, arrayList, false, false);
                    if (gg7Var != null) {
                        i3 = gg7Var.i.size();
                    } else {
                        i3 = 0;
                    }
                    if (y0.size() + i3 > 100) {
                        sl3Var.showDialog(rj.K(sl3Var.getParentActivity(), qf6.M0(2131750767, null), qf6.M0(2131750768, null)).a);
                        return;
                    }
                    if (!y0.isEmpty()) {
                        ArrayList arrayList3 = gg7Var.i;
                        LongSparseIntArray longSparseIntArray = gg7Var.j;
                        arrayList3.addAll(y0);
                        for (int i5 = 0; i5 < y0.size(); i5++) {
                            Long l = (Long) y0.get(i5);
                            gg7Var.h.remove(l);
                            longSparseIntArray.delete(l.longValue());
                        }
                        if (gg7Var.c()) {
                            gg7Var.i.clear();
                        }
                        hi4.z0(gg7Var, gg7Var.g, gg7Var.b, gg7Var.c, gg7Var.n, gg7Var.m, gg7Var.h, gg7Var.i, longSparseIntArray, false, false, true, false, false, sl3Var, null);
                    }
                    if (y0.size() == 1) {
                        j = ((Long) y0.get(0)).longValue();
                    } else {
                        j = 0;
                    }
                    UndoView w3 = sl3Var.w3();
                    if (w3 != null) {
                        w3.k(j, 21, Integer.valueOf(y0.size()), gg7Var, null, null);
                    }
                    sl3Var.A3(false);
                    return;
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    sl3Var.K4(sl3Var.K2, i, true, false, null);
                    return;
                } else {
                    return;
                }
            case 13:
                ww3 ww3Var = (ww3) obj;
                int i6 = ww3Var.x;
                ArrayList arrayList4 = ww3Var.e;
                int i7 = ww3Var.y;
                if (i == -1) {
                    if (ww3Var.E == null) {
                        ww3Var.c0();
                        return;
                    } else {
                        ww3Var.finishFragment();
                        return;
                    }
                } else if (i == 1 && ww3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        arrayList5.add(oj7.a(((Long) arrayList4.get(i8)).longValue(), 0L));
                    }
                    pj7 messagesStorage = ww3Var.getMessagesStorage();
                    messagesStorage.a.b(new li7(messagesStorage, i7, arrayList5, (byte) 1));
                    SharedPreferences.Editor edit2 = ww3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String j2 = ep9.j(i7, "account");
                    i4 = ((e) ww3Var).currentAccount;
                    edit2.putInt(j2, i4);
                    edit2.putInt("type" + i7, i6);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(ww3Var.getParentActivity());
                    if (i6 == 0) {
                        ChatsWidgetProvider.a(ww3Var.getParentActivity(), appWidgetManager, i7);
                    } else {
                        ContactsWidgetProvider.a(ww3Var.getParentActivity(), appWidgetManager, i7);
                    }
                    sw3 sw3Var = ww3Var.E;
                    if (sw3Var != null) {
                        sw3Var.e();
                        return;
                    } else {
                        ww3Var.c0();
                        return;
                    }
                } else {
                    return;
                }
            case 14:
                if (i == -1) {
                    ((l54) obj).finishFragment();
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
                tw4 tw4Var = (tw4) obj;
                if (i == -1) {
                    Runnable runnable = tw4Var.W;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                } else if (i >= 10) {
                    tw4Var.f((cs6) tw4Var.j0.get(i - 10), false);
                    return;
                } else {
                    return;
                }
            case 19:
                if (i == -1) {
                    ((l05) obj).dismiss();
                    return;
                }
                return;
            case 20:
                if (i == -1) {
                    ((i15) obj).dismiss();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((x45) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                k95 k95Var = (k95) obj;
                if (i == -1) {
                    if (k95Var.onBackPressed(true)) {
                        k95Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    k95Var.c0();
                    return;
                } else {
                    return;
                }
            case 23:
                ng5 ng5Var = (ng5) obj;
                if (i == -1) {
                    if (ng5Var.h0(true)) {
                        ng5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ng5Var.s0();
                    return;
                } else {
                    return;
                }
            case 24:
                if (i == -1) {
                    ((tg5) obj).finishFragment();
                    return;
                }
                return;
            case 25:
                if (i == -1) {
                    ((yg5) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == -1) {
                    ((ih5) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((pi5) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                jk5 jk5Var = (jk5) obj;
                if (i == -1) {
                    if (jk5.d0(jk5Var).B()) {
                        jk5.e0(jk5Var).A();
                        jk5Var.w.clear();
                        pl.e0(jk5Var.a, new zm0((byte) 16));
                        return;
                    }
                    jk5Var.finishFragment();
                    return;
                }
                return;
            default:
                if (i == -1) {
                    ((vp5) obj).finishFragment();
                    return;
                }
                return;
        }
    }
}
