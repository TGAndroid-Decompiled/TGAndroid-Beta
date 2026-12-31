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
public final class tg2 extends e6 {
    public final byte a;
    public final Object b;

    public tg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        poa poaVar;
        sk3 sk3Var;
        int i3;
        long j;
        a aVar;
        a aVar2;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vg2 vg2Var = (vg2) obj;
                if (i == -1) {
                    if (vg2Var.onBackPressed(true)) {
                        vg2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    vg2Var.m0();
                    return;
                } else {
                    return;
                }
            case 1:
                if (i == -1) {
                    ((zn2) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((go2) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((ro2) obj).finishFragment();
                    return;
                }
                return;
            case 4:
                fp2 fp2Var = ((zo2) obj).n;
                if (i == -1) {
                    if (fp2Var.G1) {
                        fp2Var.dismiss();
                        return;
                    }
                    fp2Var.t1.d.j3.O(false);
                    fp2Var.m1.C(0);
                    return;
                } else if (i == 3) {
                    fp2Var.l1.a(true, true);
                    fp2Var.n0(false);
                    fp2Var.L1 = null;
                    fp2Var.z1.j3.O(true);
                    fp2Var.x1.r.getText().clear();
                    fp2Var.x1.r.requestFocus();
                    pm.J3(fp2Var.x1.r);
                    return;
                } else {
                    return;
                }
            case 5:
                fp2 fp2Var2 = ((ap2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", fp2Var2.n1);
                    fp2Var2.s1.presentFragment(new go2(bundle));
                    fp2Var2.dismiss();
                    return;
                } else if (i == 3) {
                    fp2Var2.k1.a(true, true);
                    fp2Var2.n0(false);
                    TextUtils.isEmpty(fp2Var2.K1);
                    fp2Var2.K1 = null;
                    fp2Var2.y1.h(0L, fp2Var2.n1, 0L, 0L, null, false, null, true);
                    fp2Var2.w1.r.getText().clear();
                    fp2Var2.w1.r.requestFocus();
                    pm.J3(fp2Var2.w1.r);
                    return;
                } else {
                    return;
                }
            case 6:
                fp2 fp2Var3 = ((zo2) obj).n;
                if (i == -1) {
                    fp2Var3.t1.d.j3.O(false);
                    fp2Var3.m1.C(0);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    poaVar = ((e) contactsActivity).simpleActionBar;
                    if (poaVar.M()) {
                        contactsActivity.o0();
                        return;
                    } else {
                        contactsActivity.finishFragment();
                        return;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    bm6 bm6Var = contactsActivity.d0;
                    int m = bm6Var.m();
                    bf bfVar = alertDialog$Builder.a;
                    if (m == 1) {
                        bfVar.V = rf6.M0(2131751473, null);
                        bfVar.X = rf6.M0(2131751474, null);
                    } else {
                        bfVar.V = rf6.G(bm6Var.m(), "DeleteContactsTitle", new Object[0]);
                        bfVar.X = rf6.M0(2131751472, null);
                    }
                    alertDialog$Builder.j(rf6.M0(2131751521, null), new ru2(contactsActivity));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), new wn2((byte) 3));
                    bfVar.show();
                    bfVar.i();
                    return;
                } else if (i == 1) {
                    oia.H0 = !oia.H0;
                    SharedPreferences.Editor edit = gg7.g1().edit();
                    edit.putBoolean("sortContactsByName", oia.H0);
                    edit.apply();
                    contactsActivity.r = oia.H0;
                    woa woaVar = contactsActivity.n;
                    if (woaVar != null) {
                        d79 iconView = woaVar.getIconView();
                        if (contactsActivity.r) {
                            i2 = 2131232117;
                        } else {
                            i2 = 2131232116;
                        }
                        pm.Q3(iconView, i2);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.i0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(t43.g).withEndAction(new pu2(contactsActivity, (byte) 1));
                    contactsActivity.i0 = withEndAction;
                    withEndAction.start();
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((sy2) obj).finishFragment();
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
                    ((n93) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((uh3) obj).finishFragment();
                    return;
                }
                return;
            case 13:
                jl3 jl3Var = (jl3) obj;
                ArrayList arrayList = jl3Var.N2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (sk3Var = jl3Var.G0) != null) {
                    HashMap hashMap = sk3Var.F0;
                    jl3 jl3Var2 = sk3Var.P0;
                    if (i == 202) {
                        if (jl3Var2 != null && jl3Var2.getParentActivity() != null) {
                            ArrayList arrayList2 = new ArrayList(hashMap.values());
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(jl3Var2.getParentActivity());
                            String G = rf6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                            bf bfVar2 = alertDialog$Builder2.a;
                            bfVar2.V = G;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) pm.X2(rf6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) rf6.M0(2131745850, null));
                            bfVar2.X = spannableStringBuilder;
                            alertDialog$Builder2.g(rf6.M0(2131752532, null), new gp9((byte) 26));
                            alertDialog$Builder2.j(rf6.M0(2131751521, null), new zs9(sk3Var, arrayList2, (byte) 4));
                            TextView textView = (TextView) alertDialog$Builder2.o().d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i == 203) {
                        if (sk3Var.N()) {
                            jl3Var2.showDialog(new gq8((e) jl3Var2, 2, true));
                            return;
                        }
                        return;
                    } else if (i == 200) {
                        if (hashMap.size() == 1) {
                            sk3Var.H((z77) hashMap.values().iterator().next());
                            return;
                        }
                        return;
                    } else if (i == 201) {
                        jl3 jl3Var3 = new jl3(of4.l(3, "onlySelect", "dialogsType", true));
                        jl3Var3.H2 = new uv9(sk3Var, (byte) 2);
                        jl3Var2.presentFragment(jl3Var3);
                        return;
                    } else {
                        return;
                    }
                } else if (i == -1) {
                    ek3 ek3Var = jl3Var.K3;
                    if (ek3Var != null && ek3Var.c()) {
                        aVar2 = ((e) jl3Var).actionBar;
                        if (aVar2.D()) {
                            sk3 sk3Var2 = jl3Var.G0;
                            if (sk3Var2 != null && sk3Var2.getVisibility() == 0) {
                                sk3 sk3Var3 = jl3Var.G0;
                                if (sk3Var3.E0) {
                                    sk3Var3.Q(false);
                                    return;
                                }
                            }
                            jl3Var.H3(true);
                            return;
                        }
                        jl3Var.K3.a();
                        sk3 sk3Var4 = jl3Var.G0;
                        if (sk3Var4 != null) {
                            sk3Var4.S();
                            return;
                        }
                        return;
                    }
                    yk3 yk3Var = jl3Var.D0;
                    if (yk3Var == null || !yk3Var.n) {
                        aVar = ((e) jl3Var).actionBar;
                        if (aVar.D()) {
                            sk3 sk3Var5 = jl3Var.G0;
                            if (sk3Var5 != null && sk3Var5.getVisibility() == 0) {
                                sk3 sk3Var6 = jl3Var.G0;
                                if (sk3Var6.E0) {
                                    sk3Var6.Q(false);
                                    return;
                                }
                            }
                            jl3Var.H3(true);
                            return;
                        } else if (jl3Var.q2 || jl3Var.b3 != 0 || jl3Var.d3 != 0) {
                            jl3Var.finishFragment();
                            return;
                        } else {
                            return;
                        }
                    }
                    yk3Var.setIsEditing(false);
                    jl3Var.m5(false);
                    return;
                } else if (i == 1) {
                    if (jl3Var.getParentActivity() != null) {
                        oia.v = true;
                        oia.z();
                        int[] iArr = new int[2];
                        jl3Var.j0.getLocationInWindow(iArr);
                        ((LaunchActivity) jl3Var.getParentActivity()).L0(false, true, (jl3Var.j0.getMeasuredWidth() / 2) + iArr[0], (jl3Var.j0.getMeasuredHeight() / 2) + iArr[1], new qb3(this, (byte) 11));
                        jl3Var.getNotificationsController().b0();
                        jl3Var.b3();
                        return;
                    }
                    return;
                } else if (i == 3) {
                    jl3Var.u5(true, true, true, false);
                    jl3Var.c0.b(true);
                    return;
                } else if (i == 11) {
                    jl3Var.M4(jl3Var.I1);
                    return;
                } else if (i == 109) {
                    jj4 jj4Var = new jj4(jl3Var, arrayList);
                    jj4Var.s1 = new mm2(this, (byte) 28);
                    jl3Var.showDialog(jj4Var);
                    return;
                } else if (i == 110) {
                    mf7 mf7Var = (mf7) jl3Var.getMessagesController().V0().get(jl3Var.i0[0].h);
                    ArrayList y0 = jj4.y0(jl3Var, mf7Var, arrayList, false, false);
                    if (mf7Var != null) {
                        i3 = mf7Var.i.size();
                    } else {
                        i3 = 0;
                    }
                    if (y0.size() + i3 > 100) {
                        jl3Var.showDialog(sk.K(jl3Var.getParentActivity(), rf6.M0(2131750733, null), rf6.M0(2131750734, null)).a);
                        return;
                    }
                    if (!y0.isEmpty()) {
                        ArrayList arrayList3 = mf7Var.i;
                        LongSparseIntArray longSparseIntArray = mf7Var.j;
                        arrayList3.addAll(y0);
                        for (int i5 = 0; i5 < y0.size(); i5++) {
                            Long l = (Long) y0.get(i5);
                            mf7Var.h.remove(l);
                            longSparseIntArray.delete(l.longValue());
                        }
                        if (mf7Var.c()) {
                            mf7Var.i.clear();
                        }
                        yh4.H0(mf7Var, mf7Var.g, mf7Var.b, mf7Var.c, mf7Var.n, mf7Var.m, mf7Var.h, mf7Var.i, longSparseIntArray, false, false, true, false, false, jl3Var, null);
                    }
                    if (y0.size() == 1) {
                        j = ((Long) y0.get(0)).longValue();
                    } else {
                        j = 0;
                    }
                    UndoView D3 = jl3Var.D3();
                    if (D3 != null) {
                        D3.k(j, 21, Integer.valueOf(y0.size()), mf7Var, null, null);
                    }
                    jl3Var.H3(false);
                    return;
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    jl3Var.S4(jl3Var.N2, i, true, false, null);
                    return;
                } else {
                    return;
                }
            case 14:
                rw3 rw3Var = (rw3) obj;
                int i6 = rw3Var.x;
                ArrayList arrayList4 = rw3Var.e;
                int i7 = rw3Var.y;
                if (i == -1) {
                    if (rw3Var.H == null) {
                        rw3Var.j0();
                        return;
                    } else {
                        rw3Var.finishFragment();
                        return;
                    }
                } else if (i == 1 && rw3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        arrayList5.add(vi7.a(((Long) arrayList4.get(i8)).longValue(), 0L));
                    }
                    wi7 messagesStorage = rw3Var.getMessagesStorage();
                    messagesStorage.a.b(new fh7(messagesStorage, i7, arrayList5, (byte) 1));
                    SharedPreferences.Editor edit2 = rw3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String k = loa.k(i7, "account");
                    i4 = ((e) rw3Var).currentAccount;
                    edit2.putInt(k, i4);
                    edit2.putInt("type" + i7, i6);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(rw3Var.getParentActivity());
                    if (i6 == 0) {
                        ChatsWidgetProvider.a(rw3Var.getParentActivity(), appWidgetManager, i7);
                    } else {
                        ContactsWidgetProvider.a(rw3Var.getParentActivity(), appWidgetManager, i7);
                    }
                    ow3 ow3Var = rw3Var.H;
                    if (ow3Var != null) {
                        ow3Var.k();
                        return;
                    } else {
                        rw3Var.j0();
                        return;
                    }
                } else {
                    return;
                }
            case 15:
                if (i == -1) {
                    ((p44) obj).finishFragment();
                    return;
                }
                return;
            case 16:
                zg4 zg4Var = (zg4) obj;
                if (i == -1) {
                    if (zg4Var.e0(true)) {
                        zg4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    zg4Var.o0();
                    return;
                } else {
                    return;
                }
            case 17:
                yh4 yh4Var = (yh4) obj;
                if (i == -1) {
                    if (yh4Var.r0(true)) {
                        yh4Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    yh4Var.D0();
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
                nw4 nw4Var = (nw4) obj;
                if (i == -1) {
                    Runnable runnable = nw4Var.c0;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                } else if (i >= 10) {
                    nw4Var.f((ur6) nw4Var.m0.get(i - 10), false);
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((i15) obj).dismiss();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((d25) obj).dismiss();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((e65) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                sa5 sa5Var = (sa5) obj;
                if (i == -1) {
                    if (sa5Var.onBackPressed(true)) {
                        sa5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    sa5Var.j0();
                    return;
                } else {
                    return;
                }
            case 24:
                mg5 mg5Var = (mg5) obj;
                if (i == -1) {
                    if (mg5Var.o0(true)) {
                        mg5Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    mg5Var.z0();
                    return;
                } else {
                    return;
                }
            case 25:
                qg5 qg5Var = (qg5) obj;
                if (i == -1) {
                    qg5Var.finishFragment();
                    return;
                } else if (i == 1 && !qg5Var.O) {
                    if (qg5Var.c.a.length() == 0) {
                        Vibrator vibrator = (Vibrator) qg5Var.getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        pm.E3(qg5Var.c);
                        return;
                    }
                    qg5Var.O = true;
                    pm.x1(qg5Var.c);
                    qg5Var.c.setEnabled(false);
                    soa soaVar = qg5Var.w;
                    if (soaVar != null) {
                        soaVar.b(true);
                    }
                    if (qg5Var.P.g()) {
                        qg5Var.N = true;
                        return;
                    } else {
                        qg5Var.X = qg5Var.getMessagesController().S(qg5Var.c.getText().toString(), qg5Var.M, null, qg5Var.R, qg5Var.U, qg5Var.W, qg5Var.V, qg5Var.Y, qg5Var);
                        return;
                    }
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((ug5) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((ch5) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                if (i == -1) {
                    ((hi5) obj).finishFragment();
                    return;
                }
                return;
            default:
                if (i == -1) {
                    ((ip5) obj).finishFragment();
                    return;
                }
                return;
        }
    }
}
