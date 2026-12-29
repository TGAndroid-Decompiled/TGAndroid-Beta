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
public final class gi2 extends c6 {
    public final byte a;
    public final Object b;

    public gi2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        gva gvaVar;
        im3 im3Var;
        int i3;
        long j;
        a aVar;
        a aVar2;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ii2 ii2Var = (ii2) obj;
                if (i == -1) {
                    if (ii2Var.onBackPressed(true)) {
                        ii2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ii2Var.n0();
                    return;
                } else {
                    return;
                }
            case 1:
                if (i == -1) {
                    ((np2) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((up2) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((gq2) obj).finishFragment();
                    return;
                }
                return;
            case 4:
                uq2 uq2Var = ((oq2) obj).n;
                if (i == -1) {
                    if (uq2Var.G1) {
                        uq2Var.dismiss();
                        return;
                    }
                    uq2Var.t1.d.j3.O(false);
                    uq2Var.m1.E(0);
                    return;
                } else if (i == 3) {
                    uq2Var.l1.a(true, true);
                    uq2Var.o0(false);
                    uq2Var.L1 = null;
                    uq2Var.z1.j3.O(true);
                    uq2Var.x1.r.getText().clear();
                    uq2Var.x1.r.requestFocus();
                    nm.J3(uq2Var.x1.r);
                    return;
                } else {
                    return;
                }
            case 5:
                uq2 uq2Var2 = ((pq2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", uq2Var2.n1);
                    uq2Var2.s1.presentFragment(new up2(bundle));
                    uq2Var2.dismiss();
                    return;
                } else if (i == 3) {
                    uq2Var2.k1.a(true, true);
                    uq2Var2.o0(false);
                    TextUtils.isEmpty(uq2Var2.K1);
                    uq2Var2.K1 = null;
                    uq2Var2.y1.h(0L, uq2Var2.n1, 0L, 0L, null, false, null, true);
                    uq2Var2.w1.r.getText().clear();
                    uq2Var2.w1.r.requestFocus();
                    nm.J3(uq2Var2.w1.r);
                    return;
                } else {
                    return;
                }
            case 6:
                uq2 uq2Var3 = ((oq2) obj).n;
                if (i == -1) {
                    uq2Var3.t1.d.j3.O(false);
                    uq2Var3.m1.E(0);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    gvaVar = ((e) contactsActivity).simpleActionBar;
                    if (gvaVar.N()) {
                        contactsActivity.p0();
                        return;
                    } else {
                        contactsActivity.finishFragment();
                        return;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    sp6 sp6Var = contactsActivity.d0;
                    int m = sp6Var.m();
                    ze zeVar = alertDialog$Builder.a;
                    if (m == 1) {
                        zeVar.V = fj6.M0(2131751473, null);
                        zeVar.X = fj6.M0(2131751474, null);
                    } else {
                        zeVar.V = fj6.G(sp6Var.m(), "DeleteContactsTitle", new Object[0]);
                        zeVar.X = fj6.M0(2131751472, null);
                    }
                    alertDialog$Builder.j(fj6.M0(2131751521, null), new gw2(contactsActivity));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), new kp2((byte) 3));
                    zeVar.show();
                    zeVar.i();
                    return;
                } else if (i == 1) {
                    apa.H0 = !apa.H0;
                    SharedPreferences.Editor edit = mk7.g1().edit();
                    edit.putBoolean("sortContactsByName", apa.H0);
                    edit.apply();
                    contactsActivity.r = apa.H0;
                    nva nvaVar = contactsActivity.n;
                    if (nvaVar != null) {
                        lc9 iconView = nvaVar.getIconView();
                        if (contactsActivity.r) {
                            i2 = 2131232117;
                        } else {
                            i2 = 2131232116;
                        }
                        nm.Q3(iconView, i2);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.i0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(i63.g).withEndAction(new ew2(contactsActivity, (byte) 1));
                    contactsActivity.i0 = withEndAction;
                    withEndAction.start();
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((h03) obj).finishFragment();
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
                    ((bb3) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((lj3) obj).finishFragment();
                    return;
                }
                return;
            case 13:
                an3 an3Var = (an3) obj;
                ArrayList arrayList = an3Var.N2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (im3Var = an3Var.G0) != null) {
                    HashMap hashMap = im3Var.F0;
                    an3 an3Var2 = im3Var.P0;
                    if (i == 202) {
                        if (an3Var2 != null && an3Var2.getParentActivity() != null) {
                            ArrayList arrayList2 = new ArrayList(hashMap.values());
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(an3Var2.getParentActivity());
                            String G = fj6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                            ze zeVar2 = alertDialog$Builder2.a;
                            zeVar2.V = G;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) nm.X2(fj6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) fj6.M0(2131745850, null));
                            zeVar2.X = spannableStringBuilder;
                            alertDialog$Builder2.g(fj6.M0(2131752532, null), new yu9((byte) 26));
                            alertDialog$Builder2.j(fj6.M0(2131751521, null), new hv9(im3Var, arrayList2, (byte) 5));
                            TextView textView = (TextView) alertDialog$Builder2.o().d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i == 203) {
                        if (im3Var.O()) {
                            an3Var2.showDialog(new dv8((e) an3Var2, 2, true));
                            return;
                        }
                        return;
                    } else if (i == 200) {
                        if (hashMap.size() == 1) {
                            im3Var.m((dc7) hashMap.values().iterator().next());
                            return;
                        }
                        return;
                    } else if (i == 201) {
                        an3 an3Var3 = new an3(sh4.k(3, "onlySelect", "dialogsType", true));
                        an3Var3.H2 = new w6a(im3Var, (byte) 0);
                        an3Var2.presentFragment(an3Var3);
                        return;
                    } else {
                        return;
                    }
                } else if (i == -1) {
                    ul3 ul3Var = an3Var.K3;
                    if (ul3Var != null && ul3Var.c()) {
                        aVar2 = ((e) an3Var).actionBar;
                        if (aVar2.D()) {
                            im3 im3Var2 = an3Var.G0;
                            if (im3Var2 != null && im3Var2.getVisibility() == 0) {
                                im3 im3Var3 = an3Var.G0;
                                if (im3Var3.E0) {
                                    im3Var3.R(false);
                                    return;
                                }
                            }
                            an3Var.H3(true);
                            return;
                        }
                        an3Var.K3.a();
                        im3 im3Var4 = an3Var.G0;
                        if (im3Var4 != null) {
                            im3Var4.S();
                            return;
                        }
                        return;
                    }
                    om3 om3Var = an3Var.D0;
                    if (om3Var == null || !om3Var.n) {
                        aVar = ((e) an3Var).actionBar;
                        if (aVar.D()) {
                            im3 im3Var5 = an3Var.G0;
                            if (im3Var5 != null && im3Var5.getVisibility() == 0) {
                                im3 im3Var6 = an3Var.G0;
                                if (im3Var6.E0) {
                                    im3Var6.R(false);
                                    return;
                                }
                            }
                            an3Var.H3(true);
                            return;
                        } else if (an3Var.q2 || an3Var.b3 != 0 || an3Var.d3 != 0) {
                            an3Var.finishFragment();
                            return;
                        } else {
                            return;
                        }
                    }
                    om3Var.setIsEditing(false);
                    an3Var.l5(false);
                    return;
                } else if (i == 1) {
                    if (an3Var.getParentActivity() != null) {
                        apa.v = true;
                        apa.z();
                        int[] iArr = new int[2];
                        an3Var.j0.getLocationInWindow(iArr);
                        ((LaunchActivity) an3Var.getParentActivity()).L0(false, true, (an3Var.j0.getMeasuredWidth() / 2) + iArr[0], (an3Var.j0.getMeasuredHeight() / 2) + iArr[1], new fd3(this, (byte) 11));
                        an3Var.getNotificationsController().Y();
                        an3Var.b3();
                        return;
                    }
                    return;
                } else if (i == 3) {
                    an3Var.s5(true, true, true, false);
                    an3Var.c0.b(true);
                    return;
                } else if (i == 11) {
                    an3Var.M4(an3Var.I1);
                    return;
                } else if (i == 109) {
                    xl4 xl4Var = new xl4(an3Var, arrayList);
                    xl4Var.s1 = new ao2(this, (byte) 28);
                    an3Var.showDialog(xl4Var);
                    return;
                } else if (i == 110) {
                    sj7 sj7Var = (sj7) an3Var.getMessagesController().V0().get(an3Var.i0[0].h);
                    ArrayList z0 = xl4.z0(an3Var, sj7Var, arrayList, false, false);
                    if (sj7Var != null) {
                        i3 = sj7Var.i.size();
                    } else {
                        i3 = 0;
                    }
                    if (z0.size() + i3 > 100) {
                        an3Var.showDialog(qk.K(an3Var.getParentActivity(), fj6.M0(2131750733, null), fj6.M0(2131750734, null)).a);
                        return;
                    }
                    if (!z0.isEmpty()) {
                        ArrayList arrayList3 = sj7Var.i;
                        LongSparseIntArray longSparseIntArray = sj7Var.j;
                        arrayList3.addAll(z0);
                        for (int i5 = 0; i5 < z0.size(); i5++) {
                            Long l = (Long) z0.get(i5);
                            sj7Var.h.remove(l);
                            longSparseIntArray.delete(l.longValue());
                        }
                        if (sj7Var.c()) {
                            sj7Var.i.clear();
                        }
                        ik4.H0(sj7Var, sj7Var.g, sj7Var.b, sj7Var.c, sj7Var.n, sj7Var.m, sj7Var.h, sj7Var.i, longSparseIntArray, false, false, true, false, false, an3Var, null);
                    }
                    if (z0.size() == 1) {
                        j = ((Long) z0.get(0)).longValue();
                    } else {
                        j = 0;
                    }
                    UndoView D3 = an3Var.D3();
                    if (D3 != null) {
                        D3.k(j, 21, Integer.valueOf(z0.size()), sj7Var, null, null);
                    }
                    an3Var.H3(false);
                    return;
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    an3Var.S4(an3Var.N2, i, true, false, null);
                    return;
                } else {
                    return;
                }
            case 14:
                iy3 iy3Var = (iy3) obj;
                int i6 = iy3Var.x;
                ArrayList arrayList4 = iy3Var.e;
                int i7 = iy3Var.y;
                if (i == -1) {
                    if (iy3Var.H == null) {
                        iy3Var.k0();
                        return;
                    } else {
                        iy3Var.finishFragment();
                        return;
                    }
                } else if (i == 1 && iy3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        arrayList5.add(bn7.a(((Long) arrayList4.get(i8)).longValue(), 0L));
                    }
                    cn7 messagesStorage = iy3Var.getMessagesStorage();
                    messagesStorage.a.b(new jl7(messagesStorage, i7, arrayList5, (byte) 1));
                    SharedPreferences.Editor edit2 = iy3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String j2 = mob.j(i7, "account");
                    i4 = ((e) iy3Var).currentAccount;
                    edit2.putInt(j2, i4);
                    edit2.putInt("type" + i7, i6);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(iy3Var.getParentActivity());
                    if (i6 == 0) {
                        ChatsWidgetProvider.a(iy3Var.getParentActivity(), appWidgetManager, i7);
                    } else {
                        ContactsWidgetProvider.a(iy3Var.getParentActivity(), appWidgetManager, i7);
                    }
                    fy3 fy3Var = iy3Var.H;
                    if (fy3Var != null) {
                        fy3Var.k();
                        return;
                    } else {
                        iy3Var.k0();
                        return;
                    }
                } else {
                    return;
                }
            case 15:
                if (i == -1) {
                    ((n64) obj).finishFragment();
                    return;
                }
                return;
            case 16:
                fj4 fj4Var = (fj4) obj;
                if (i == -1) {
                    if (fj4Var.h0(true)) {
                        fj4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    fj4Var.p0();
                    return;
                } else {
                    return;
                }
            case 17:
                ik4 ik4Var = (ik4) obj;
                if (i == -1) {
                    if (ik4Var.s0(true)) {
                        ik4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ik4Var.E0();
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
                dz4 dz4Var = (dz4) obj;
                if (i == -1) {
                    Runnable runnable = dz4Var.c0;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                } else if (i >= 10) {
                    dz4Var.f((rv6) dz4Var.m0.get(i - 10), false);
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((a45) obj).dismiss();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((x45) obj).dismiss();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((z85) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                md5 md5Var = (md5) obj;
                if (i == -1) {
                    if (md5Var.onBackPressed(true)) {
                        md5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    md5Var.k0();
                    return;
                } else {
                    return;
                }
            case 24:
                lj5 lj5Var = (lj5) obj;
                if (i == -1) {
                    if (lj5Var.p0(true)) {
                        lj5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    lj5Var.A0();
                    return;
                } else {
                    return;
                }
            case 25:
                pj5 pj5Var = (pj5) obj;
                if (i == -1) {
                    pj5Var.finishFragment();
                    return;
                } else if (i == 1 && !pj5Var.O) {
                    if (pj5Var.c.a.length() == 0) {
                        Vibrator vibrator = (Vibrator) pj5Var.getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        nm.E3(pj5Var.c);
                        return;
                    }
                    pj5Var.O = true;
                    nm.x1(pj5Var.c);
                    pj5Var.c.setEnabled(false);
                    jva jvaVar = pj5Var.w;
                    if (jvaVar != null) {
                        jvaVar.b(true);
                    }
                    if (pj5Var.P.g()) {
                        pj5Var.N = true;
                        return;
                    } else {
                        pj5Var.X = pj5Var.getMessagesController().S(pj5Var.c.getText().toString(), pj5Var.M, null, pj5Var.R, pj5Var.U, pj5Var.W, pj5Var.V, pj5Var.Y, pj5Var);
                        return;
                    }
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((tj5) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((ek5) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                if (i == -1) {
                    ((kl5) obj).finishFragment();
                    return;
                }
                return;
            default:
                if (i == -1) {
                    ((ps5) obj).finishFragment();
                    return;
                }
                return;
        }
    }
}
