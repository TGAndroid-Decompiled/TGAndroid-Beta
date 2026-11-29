package defpackage;

import android.appwidget.AppWidgetManager;
import android.content.Intent;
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
import org.telegram.ui.ChatsWidgetConfigActivity;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
public final class qh2 extends d6 {
    public final byte a;
    public final Object b;

    public qh2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        eoa eoaVar;
        hk3 hk3Var;
        int i3;
        long j;
        a aVar;
        a aVar2;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                sh2 sh2Var = (sh2) obj;
                if (i == -1) {
                    if (sh2Var.onBackPressed(true)) {
                        sh2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    sh2Var.f0();
                    return;
                } else {
                    return;
                }
            case 1:
                if (i == -1) {
                    ((wo2) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((dp2) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((op2) obj).finishFragment();
                    return;
                }
                return;
            case 4:
                dq2 dq2Var = ((xp2) obj).n;
                if (i == -1) {
                    if (dq2Var.H1) {
                        dq2Var.dismiss();
                        return;
                    }
                    dq2Var.u1.d.g3.O(false);
                    dq2Var.n1.F(0);
                    return;
                } else if (i == 3) {
                    dq2Var.m1.a(true, true);
                    dq2Var.s0(false);
                    dq2Var.M1 = null;
                    dq2Var.A1.g3.O(true);
                    dq2Var.y1.r.getText().clear();
                    dq2Var.y1.r.requestFocus();
                    hm.E3(dq2Var.y1.r);
                    return;
                } else {
                    return;
                }
            case 5:
                dq2 dq2Var2 = ((yp2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", dq2Var2.o1);
                    dq2Var2.t1.presentFragment(new dp2(bundle));
                    dq2Var2.dismiss();
                    return;
                } else if (i == 3) {
                    dq2Var2.l1.a(true, true);
                    dq2Var2.s0(false);
                    TextUtils.isEmpty(dq2Var2.L1);
                    dq2Var2.L1 = null;
                    dq2Var2.z1.h(0L, dq2Var2.o1, 0L, 0L, null, false, null, true);
                    dq2Var2.x1.r.getText().clear();
                    dq2Var2.x1.r.requestFocus();
                    hm.E3(dq2Var2.x1.r);
                    return;
                } else {
                    return;
                }
            case 6:
                dq2 dq2Var3 = ((xp2) obj).n;
                if (i == -1) {
                    dq2Var3.u1.d.g3.O(false);
                    dq2Var3.n1.F(0);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    eoaVar = ((e) contactsActivity).simpleActionBar;
                    if (eoaVar.z()) {
                        contactsActivity.i0();
                        return;
                    } else {
                        contactsActivity.finishFragment();
                        return;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    zj6 zj6Var = contactsActivity.a0;
                    int m = zj6Var.m();
                    ie ieVar = alertDialog$Builder.a;
                    if (m == 1) {
                        ieVar.S = nd6.M0(2131751483, null);
                        ieVar.U = nd6.M0(2131751484, null);
                    } else {
                        ieVar.S = nd6.G(zj6Var.m(), "DeleteContactsTitle", new Object[0]);
                        ieVar.U = nd6.M0(2131751482, null);
                    }
                    alertDialog$Builder.j(nd6.M0(2131751531, null), new lv2(contactsActivity));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), new mv2((byte) 0));
                    ieVar.show();
                    ieVar.h();
                    return;
                } else if (i == 1) {
                    rha.H0 = !rha.H0;
                    SharedPreferences.Editor edit = ye7.f1().edit();
                    edit.putBoolean("sortContactsByName", rha.H0);
                    edit.apply();
                    contactsActivity.r = rha.H0;
                    moa moaVar = contactsActivity.n;
                    if (moaVar != null) {
                        t49 iconView = moaVar.getIconView();
                        if (contactsActivity.r) {
                            i2 = 2131232108;
                        } else {
                            i2 = 2131232107;
                        }
                        hm.L3(iconView, i2);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.f0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(r53.g).withEndAction(new jv2(contactsActivity, (byte) 1));
                    contactsActivity.f0 = withEndAction;
                    withEndAction.start();
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((qz2) obj).finishFragment();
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
                    ((ia3) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((kh3) obj).finishFragment();
                    return;
                }
                return;
            case 13:
                bl3 bl3Var = (bl3) obj;
                ArrayList arrayList = bl3Var.K2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (hk3Var = bl3Var.D0) != null) {
                    HashMap hashMap = hk3Var.C0;
                    bl3 bl3Var2 = hk3Var.M0;
                    if (i == 202) {
                        if (bl3Var2 != null && bl3Var2.getParentActivity() != null) {
                            ArrayList arrayList2 = new ArrayList(hashMap.values());
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bl3Var2.getParentActivity());
                            String G = nd6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                            ie ieVar2 = alertDialog$Builder2.a;
                            ieVar2.S = G;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) nd6.M0(2131746014, null));
                            ieVar2.U = spannableStringBuilder;
                            alertDialog$Builder2.g(nd6.M0(2131752538, null), new ou9((byte) 13));
                            alertDialog$Builder2.j(nd6.M0(2131751531, null), new sz9(hk3Var, arrayList2, (byte) 0));
                            TextView textView = (TextView) alertDialog$Builder2.o().c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i == 203) {
                        if (hk3Var.P()) {
                            bl3Var2.showDialog(new jn8((e) bl3Var2, 2, true));
                            return;
                        }
                        return;
                    } else if (i == 200) {
                        if (hashMap.size() == 1) {
                            hk3Var.r((s67) hashMap.values().iterator().next());
                            return;
                        }
                        return;
                    } else if (i == 201) {
                        bl3 bl3Var3 = new bl3(te4.j(3, "onlySelect", "dialogsType", true));
                        bl3Var3.E2 = new y89(hk3Var, (byte) 25);
                        bl3Var2.presentFragment(bl3Var3);
                        return;
                    } else {
                        return;
                    }
                } else if (i == -1) {
                    sj3 sj3Var = bl3Var.H3;
                    if (sj3Var != null && sj3Var.c()) {
                        aVar2 = ((e) bl3Var).actionBar;
                        if (aVar2.z()) {
                            hk3 hk3Var2 = bl3Var.D0;
                            if (hk3Var2 != null && hk3Var2.getVisibility() == 0) {
                                hk3 hk3Var3 = bl3Var.D0;
                                if (hk3Var3.B0) {
                                    hk3Var3.S(false);
                                    return;
                                }
                            }
                            bl3Var.A3(true);
                            return;
                        }
                        bl3Var.H3.a();
                        hk3 hk3Var4 = bl3Var.D0;
                        if (hk3Var4 != null) {
                            hk3Var4.T();
                            return;
                        }
                        return;
                    }
                    ok3 ok3Var = bl3Var.A0;
                    if (ok3Var == null || !ok3Var.n) {
                        aVar = ((e) bl3Var).actionBar;
                        if (aVar.z()) {
                            hk3 hk3Var5 = bl3Var.D0;
                            if (hk3Var5 != null && hk3Var5.getVisibility() == 0) {
                                hk3 hk3Var6 = bl3Var.D0;
                                if (hk3Var6.B0) {
                                    hk3Var6.S(false);
                                    return;
                                }
                            }
                            bl3Var.A3(true);
                            return;
                        } else if (bl3Var.n2 || bl3Var.Y2 != 0 || bl3Var.a3 != 0) {
                            bl3Var.finishFragment();
                            return;
                        } else {
                            return;
                        }
                    }
                    ok3Var.setIsEditing(false);
                    bl3Var.d5(false);
                    return;
                } else if (i == 1) {
                    if (bl3Var.getParentActivity() != null) {
                        rha.w = true;
                        rha.x();
                        int[] iArr = new int[2];
                        bl3Var.g0.getLocationInWindow(iArr);
                        ((LaunchActivity) bl3Var.getParentActivity()).K0(false, true, (bl3Var.g0.getMeasuredWidth() / 2) + iArr[0], (bl3Var.g0.getMeasuredHeight() / 2) + iArr[1], new ke3(this, (byte) 7));
                        bl3Var.getNotificationsController().Y();
                        bl3Var.U2();
                        return;
                    }
                    return;
                } else if (i == 3) {
                    bl3Var.k5(true, true, true, false);
                    bl3Var.Z.b(true);
                    return;
                } else if (i == 11) {
                    bl3Var.E4(bl3Var.F1);
                    return;
                } else if (i == 109) {
                    gi4 gi4Var = new gi4(bl3Var, arrayList);
                    gi4Var.t1 = new uh2(this, (byte) 28);
                    bl3Var.showDialog(gi4Var);
                    return;
                } else if (i == 110) {
                    ee7 ee7Var = (ee7) bl3Var.getMessagesController().U0().get(bl3Var.f0[0].h);
                    ArrayList E0 = gi4.E0(bl3Var, ee7Var, arrayList, false, false);
                    if (ee7Var != null) {
                        i3 = ee7Var.i.size();
                    } else {
                        i3 = 0;
                    }
                    if (E0.size() + i3 > 100) {
                        bl3Var.showDialog(jk.K(bl3Var.getParentActivity(), nd6.M0(2131750743, null), nd6.M0(2131750744, null)).a);
                        return;
                    }
                    if (!E0.isEmpty()) {
                        ArrayList arrayList3 = ee7Var.i;
                        LongSparseIntArray longSparseIntArray = ee7Var.j;
                        arrayList3.addAll(E0);
                        for (int i5 = 0; i5 < E0.size(); i5++) {
                            Long l = (Long) E0.get(i5);
                            ee7Var.h.remove(l);
                            longSparseIntArray.delete(l.longValue());
                        }
                        if (ee7Var.c()) {
                            ee7Var.i.clear();
                        }
                        rg4.z0(ee7Var, ee7Var.g, ee7Var.b, ee7Var.c, ee7Var.n, ee7Var.m, ee7Var.h, ee7Var.i, longSparseIntArray, false, false, true, false, false, bl3Var, null);
                    }
                    if (E0.size() == 1) {
                        j = ((Long) E0.get(0)).longValue();
                    } else {
                        j = 0;
                    }
                    UndoView w3 = bl3Var.w3();
                    if (w3 != null) {
                        w3.k(j, 21, Integer.valueOf(E0.size()), ee7Var, null, null);
                    }
                    bl3Var.A3(false);
                    return;
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    bl3Var.K4(bl3Var.K2, i, true, false, null);
                    return;
                } else {
                    return;
                }
            case 14:
                xv3 xv3Var = (xv3) obj;
                int i6 = xv3Var.x;
                ArrayList arrayList4 = xv3Var.e;
                int i7 = xv3Var.y;
                if (i == -1) {
                    if (xv3Var.E == null) {
                        xv3Var.c0();
                        return;
                    } else {
                        xv3Var.finishFragment();
                        return;
                    }
                } else if (i == 1 && xv3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        arrayList5.add(mh7.a(((Long) arrayList4.get(i8)).longValue(), 0L));
                    }
                    nh7 messagesStorage = xv3Var.getMessagesStorage();
                    messagesStorage.a.c(new gg7(messagesStorage, i7, arrayList5, (byte) 1));
                    SharedPreferences.Editor edit2 = xv3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String k = mk9.k(i7, "account");
                    i4 = ((e) xv3Var).currentAccount;
                    edit2.putInt(k, i4);
                    edit2.putInt("type" + i7, i6);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(xv3Var.getParentActivity());
                    if (i6 == 0) {
                        ChatsWidgetProvider.a(xv3Var.getParentActivity(), appWidgetManager, i7);
                    } else {
                        ContactsWidgetProvider.a(xv3Var.getParentActivity(), appWidgetManager, i7);
                    }
                    uh2 uh2Var = xv3Var.E;
                    if (uh2Var != null) {
                        byte b2 = uh2Var.a;
                        Object obj2 = uh2Var.b;
                        switch (b2) {
                            case 0:
                                ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) obj2;
                                int i9 = ChatsWidgetConfigActivity.G;
                                Intent intent = new Intent();
                                intent.putExtra("appWidgetId", chatsWidgetConfigActivity.F);
                                chatsWidgetConfigActivity.setResult(-1, intent);
                                chatsWidgetConfigActivity.finish();
                                return;
                            default:
                                ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) obj2;
                                int i10 = ContactsWidgetConfigActivity.G;
                                Intent intent2 = new Intent();
                                intent2.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
                                contactsWidgetConfigActivity.setResult(-1, intent2);
                                contactsWidgetConfigActivity.finish();
                                return;
                        }
                    }
                    xv3Var.c0();
                    return;
                } else {
                    return;
                }
            case 15:
                if (i == -1) {
                    ((m44) obj).finishFragment();
                    return;
                }
                return;
            case 16:
                nf4 nf4Var = (nf4) obj;
                if (i == -1) {
                    if (nf4Var.Z(true)) {
                        nf4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    nf4Var.h0();
                    return;
                } else {
                    return;
                }
            case 17:
                rg4 rg4Var = (rg4) obj;
                if (i == -1) {
                    if (rg4Var.k0(true)) {
                        rg4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    rg4Var.w0();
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
                    cv4Var.f((bq6) cv4Var.j0.get(i - 10), false);
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((uy4) obj).dismiss();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((rz4) obj).dismiss();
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
                j75 j75Var = (j75) obj;
                if (i == -1) {
                    if (j75Var.onBackPressed(true)) {
                        j75Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    j75Var.c0();
                    return;
                } else {
                    return;
                }
            case 24:
                le5 le5Var = (le5) obj;
                if (i == -1) {
                    if (le5Var.h0(true)) {
                        le5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    le5Var.s0();
                    return;
                } else {
                    return;
                }
            case 25:
                if (i == -1) {
                    ((re5) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == -1) {
                    ((we5) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((gf5) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                if (i == -1) {
                    ((ng5) obj).finishFragment();
                    return;
                }
                return;
            default:
                ii5 ii5Var = (ii5) obj;
                if (i == -1) {
                    if (ii5.d0(ii5Var).z()) {
                        ii5.e0(ii5Var).y();
                        ii5Var.w.clear();
                        hm.d0(ii5Var.a, new bn0((byte) 16));
                        return;
                    }
                    ii5Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
