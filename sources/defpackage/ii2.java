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
public final class ii2 extends d6 {
    public final byte a;
    public final Object b;

    public ii2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        qta qtaVar;
        hl3 hl3Var;
        int i3;
        long j;
        a aVar;
        a aVar2;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ki2 ki2Var = (ki2) obj;
                if (i == -1) {
                    if (ki2Var.onBackPressed(true)) {
                        ki2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ki2Var.g0();
                    return;
                } else {
                    return;
                }
            case 1:
                if (i == -1) {
                    ((pp2) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((wp2) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((hq2) obj).finishFragment();
                    return;
                }
                return;
            case 4:
                wq2 wq2Var = ((qq2) obj).n;
                if (i == -1) {
                    if (wq2Var.D1) {
                        wq2Var.dismiss();
                        return;
                    }
                    wq2Var.q1.d.h3.O(false);
                    wq2Var.j1.C(0);
                    return;
                } else if (i == 3) {
                    wq2Var.i1.a(true, true);
                    wq2Var.n0(false);
                    wq2Var.I1 = null;
                    wq2Var.w1.h3.O(true);
                    wq2Var.u1.r.getText().clear();
                    wq2Var.u1.r.requestFocus();
                    am.H3(wq2Var.u1.r);
                    return;
                } else {
                    return;
                }
            case 5:
                wq2 wq2Var2 = ((rq2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", wq2Var2.k1);
                    wq2Var2.p1.presentFragment(new wp2(bundle));
                    wq2Var2.dismiss();
                    return;
                } else if (i == 3) {
                    wq2Var2.h1.a(true, true);
                    wq2Var2.n0(false);
                    TextUtils.isEmpty(wq2Var2.H1);
                    wq2Var2.H1 = null;
                    wq2Var2.v1.h(0L, wq2Var2.k1, 0L, 0L, null, false, null, true);
                    wq2Var2.t1.r.getText().clear();
                    wq2Var2.t1.r.requestFocus();
                    am.H3(wq2Var2.t1.r);
                    return;
                } else {
                    return;
                }
            case 6:
                wq2 wq2Var3 = ((qq2) obj).n;
                if (i == -1) {
                    wq2Var3.q1.d.h3.O(false);
                    wq2Var3.j1.C(0);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    qtaVar = ((e) contactsActivity).simpleActionBar;
                    if (qtaVar.M()) {
                        contactsActivity.i0();
                        return;
                    } else {
                        contactsActivity.finishFragment();
                        return;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    vn6 vn6Var = contactsActivity.a0;
                    int m = vn6Var.m();
                    ce ceVar = alertDialog$Builder.a;
                    if (m == 1) {
                        ceVar.S = jh6.M0(2131751509, null);
                        ceVar.U = jh6.M0(2131751510, null);
                    } else {
                        ceVar.S = jh6.G(vn6Var.m(), "DeleteContactsTitle", new Object[0]);
                        ceVar.U = jh6.M0(2131751508, null);
                    }
                    alertDialog$Builder.j(jh6.M0(2131751557, null), new kw2(contactsActivity));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), new lw2((byte) 0));
                    ceVar.show();
                    ceVar.i();
                    return;
                } else if (i == 1) {
                    uma.G0 = !uma.G0;
                    SharedPreferences.Editor edit = li7.e1().edit();
                    edit.putBoolean("sortContactsByName", uma.G0);
                    edit.apply();
                    contactsActivity.r = uma.G0;
                    xta xtaVar = contactsActivity.n;
                    if (xtaVar != null) {
                        ca9 iconView = xtaVar.getIconView();
                        if (contactsActivity.r) {
                            i2 = 2131232112;
                        } else {
                            i2 = 2131232111;
                        }
                        am.O3(iconView, i2);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.f0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(r63.g).withEndAction(new iw2(contactsActivity, (byte) 1));
                    contactsActivity.f0 = withEndAction;
                    withEndAction.start();
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((o03) obj).finishFragment();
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
                    ((hb3) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((ki3) obj).finishFragment();
                    return;
                }
                return;
            case 13:
                am3 am3Var = (am3) obj;
                ArrayList arrayList = am3Var.K2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (hl3Var = am3Var.D0) != null) {
                    HashMap hashMap = hl3Var.C0;
                    am3 am3Var2 = hl3Var.M0;
                    if (i == 202) {
                        if (am3Var2 != null && am3Var2.getParentActivity() != null) {
                            ArrayList arrayList2 = new ArrayList(hashMap.values());
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(am3Var2.getParentActivity());
                            String G = jh6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                            ce ceVar2 = alertDialog$Builder2.a;
                            ceVar2.S = G;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) am.V2(jh6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) jh6.M0(2131745977, null));
                            ceVar2.U = spannableStringBuilder;
                            alertDialog$Builder2.g(jh6.M0(2131752564, null), new xw9((byte) 21));
                            alertDialog$Builder2.j(jh6.M0(2131751557, null), new n4a(hl3Var, arrayList2, (byte) 0));
                            TextView textView = (TextView) alertDialog$Builder2.o().d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i == 203) {
                        if (hl3Var.N()) {
                            am3Var2.showDialog(new os8((e) am3Var2, 2, true));
                            return;
                        }
                        return;
                    } else if (i == 200) {
                        if (hashMap.size() == 1) {
                            hl3Var.H((ca7) hashMap.values().iterator().next());
                            return;
                        }
                        return;
                    } else if (i == 201) {
                        am3 am3Var3 = new am3(ah4.j(3, "onlySelect", "dialogsType", true));
                        am3Var3.E2 = new hj9(hl3Var, (byte) 23);
                        am3Var2.presentFragment(am3Var3);
                        return;
                    } else {
                        return;
                    }
                } else if (i == -1) {
                    sk3 sk3Var = am3Var.H3;
                    if (sk3Var != null && sk3Var.c()) {
                        aVar2 = ((e) am3Var).actionBar;
                        if (aVar2.C()) {
                            hl3 hl3Var2 = am3Var.D0;
                            if (hl3Var2 != null && hl3Var2.getVisibility() == 0) {
                                hl3 hl3Var3 = am3Var.D0;
                                if (hl3Var3.B0) {
                                    hl3Var3.Q(false);
                                    return;
                                }
                            }
                            am3Var.A3(true);
                            return;
                        }
                        am3Var.H3.a();
                        hl3 hl3Var4 = am3Var.D0;
                        if (hl3Var4 != null) {
                            hl3Var4.R();
                            return;
                        }
                        return;
                    }
                    ol3 ol3Var = am3Var.A0;
                    if (ol3Var == null || !ol3Var.n) {
                        aVar = ((e) am3Var).actionBar;
                        if (aVar.C()) {
                            hl3 hl3Var5 = am3Var.D0;
                            if (hl3Var5 != null && hl3Var5.getVisibility() == 0) {
                                hl3 hl3Var6 = am3Var.D0;
                                if (hl3Var6.B0) {
                                    hl3Var6.Q(false);
                                    return;
                                }
                            }
                            am3Var.A3(true);
                            return;
                        } else if (am3Var.n2 || am3Var.Y2 != 0 || am3Var.a3 != 0) {
                            am3Var.finishFragment();
                            return;
                        } else {
                            return;
                        }
                    }
                    ol3Var.setIsEditing(false);
                    am3Var.e5(false);
                    return;
                } else if (i == 1) {
                    if (am3Var.getParentActivity() != null) {
                        uma.w = true;
                        uma.x();
                        int[] iArr = new int[2];
                        am3Var.g0.getLocationInWindow(iArr);
                        ((LaunchActivity) am3Var.getParentActivity()).K0(false, true, (am3Var.g0.getMeasuredWidth() / 2) + iArr[0], (am3Var.g0.getMeasuredHeight() / 2) + iArr[1], new kf3(this, (byte) 7));
                        am3Var.getNotificationsController().Y();
                        am3Var.U2();
                        return;
                    }
                    return;
                } else if (i == 3) {
                    am3Var.l5(true, true, true, false);
                    am3Var.Z.b(true);
                    return;
                } else if (i == 11) {
                    am3Var.F4(am3Var.F1);
                    return;
                } else if (i == 109) {
                    mk4 mk4Var = new mk4(am3Var, arrayList);
                    mk4Var.p1 = new lv2(this, (byte) 27);
                    am3Var.showDialog(mk4Var);
                    return;
                } else if (i == 110) {
                    qh7 qh7Var = (qh7) am3Var.getMessagesController().T0().get(am3Var.f0[0].h);
                    ArrayList y0 = mk4.y0(am3Var, qh7Var, arrayList, false, false);
                    if (qh7Var != null) {
                        i3 = qh7Var.i.size();
                    } else {
                        i3 = 0;
                    }
                    if (y0.size() + i3 > 100) {
                        am3Var.showDialog(ck.K(am3Var.getParentActivity(), jh6.M0(2131750769, null), jh6.M0(2131750770, null)).a);
                        return;
                    }
                    if (!y0.isEmpty()) {
                        ArrayList arrayList3 = qh7Var.i;
                        LongSparseIntArray longSparseIntArray = qh7Var.j;
                        arrayList3.addAll(y0);
                        for (int i5 = 0; i5 < y0.size(); i5++) {
                            Long l = (Long) y0.get(i5);
                            qh7Var.h.remove(l);
                            longSparseIntArray.delete(l.longValue());
                        }
                        if (qh7Var.c()) {
                            qh7Var.i.clear();
                        }
                        yi4.A0(qh7Var, qh7Var.g, qh7Var.b, qh7Var.c, qh7Var.n, qh7Var.m, qh7Var.h, qh7Var.i, longSparseIntArray, false, false, true, false, false, am3Var, null);
                    }
                    if (y0.size() == 1) {
                        j = ((Long) y0.get(0)).longValue();
                    } else {
                        j = 0;
                    }
                    UndoView w3 = am3Var.w3();
                    if (w3 != null) {
                        w3.k(j, 21, Integer.valueOf(y0.size()), qh7Var, null, null);
                    }
                    am3Var.A3(false);
                    return;
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    am3Var.L4(am3Var.K2, i, true, false, null);
                    return;
                } else {
                    return;
                }
            case 14:
                dx3 dx3Var = (dx3) obj;
                int i6 = dx3Var.x;
                ArrayList arrayList4 = dx3Var.e;
                int i7 = dx3Var.y;
                if (i == -1) {
                    if (dx3Var.E == null) {
                        dx3Var.d0();
                        return;
                    } else {
                        dx3Var.finishFragment();
                        return;
                    }
                } else if (i == 1 && dx3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        arrayList5.add(yk7.a(((Long) arrayList4.get(i8)).longValue(), 0L));
                    }
                    zk7 messagesStorage = dx3Var.getMessagesStorage();
                    messagesStorage.a.b(new vj7(messagesStorage, i7, arrayList5, (byte) 1));
                    SharedPreferences.Editor edit2 = dx3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String k = gp9.k(i7, "account");
                    i4 = ((e) dx3Var).currentAccount;
                    edit2.putInt(k, i4);
                    edit2.putInt("type" + i7, i6);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(dx3Var.getParentActivity());
                    if (i6 == 0) {
                        ChatsWidgetProvider.a(dx3Var.getParentActivity(), appWidgetManager, i7);
                    } else {
                        ContactsWidgetProvider.a(dx3Var.getParentActivity(), appWidgetManager, i7);
                    }
                    zw3 zw3Var = dx3Var.E;
                    if (zw3Var != null) {
                        zw3Var.l();
                        return;
                    } else {
                        dx3Var.d0();
                        return;
                    }
                } else {
                    return;
                }
            case 15:
                if (i == -1) {
                    ((r54) obj).finishFragment();
                    return;
                }
                return;
            case 16:
                uh4 uh4Var = (uh4) obj;
                if (i == -1) {
                    if (uh4Var.a0(true)) {
                        uh4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    uh4Var.i0();
                    return;
                } else {
                    return;
                }
            case 17:
                yi4 yi4Var = (yi4) obj;
                if (i == -1) {
                    if (yi4Var.l0(true)) {
                        yi4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    yi4Var.x0();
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
                kx4 kx4Var = (kx4) obj;
                if (i == -1) {
                    Runnable runnable = kx4Var.W;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                } else if (i >= 10) {
                    kx4Var.f((lt6) kx4Var.j0.get(i - 10), false);
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((d25) obj).dismiss();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((a35) obj).dismiss();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((p65) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                db5 db5Var = (db5) obj;
                if (i == -1) {
                    if (db5Var.onBackPressed(true)) {
                        db5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    db5Var.d0();
                    return;
                } else {
                    return;
                }
            case 24:
                ei5 ei5Var = (ei5) obj;
                if (i == -1) {
                    if (ei5Var.i0(true)) {
                        ei5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ei5Var.t0();
                    return;
                } else {
                    return;
                }
            case 25:
                ji5 ji5Var = (ji5) obj;
                if (i == -1) {
                    ji5Var.finishFragment();
                    return;
                } else if (i == 1 && !ji5Var.L) {
                    if (ji5Var.c.a.length() == 0) {
                        Vibrator vibrator = (Vibrator) ji5Var.getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        am.C3(ji5Var.c);
                        return;
                    }
                    ji5Var.L = true;
                    am.w1(ji5Var.c);
                    ji5Var.c.setEnabled(false);
                    tta ttaVar = ji5Var.w;
                    if (ttaVar != null) {
                        ttaVar.b(true);
                    }
                    if (ji5Var.M.g()) {
                        ji5Var.K = true;
                        return;
                    } else {
                        ji5Var.U = ji5Var.getMessagesController().S(ji5Var.c.getText().toString(), ji5Var.J, null, ji5Var.O, ji5Var.R, ji5Var.T, ji5Var.S, ji5Var.V, ji5Var);
                        return;
                    }
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((oi5) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((zi5) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                if (i == -1) {
                    ((gk5) obj).finishFragment();
                    return;
                }
                return;
            default:
                if (i == -1) {
                    ((mr5) obj).finishFragment();
                    return;
                }
                return;
        }
    }
}
