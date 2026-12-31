package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.g0;
import org.telegram.ui.Components.i0;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SessionsActivity;
public final class nea implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public nea(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        e R;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                SessionsActivity sessionsActivity = ((oea) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        nb1.q0(sessionsActivity.getParentActivity(), 2, new c27(sessionsActivity));
                        return;
                    }
                }
                return;
            case 1:
                jia jiaVar = (jia) ((gy3) obj).w;
                ArrayList arrayList = jiaVar.s;
                if (!arrayList.isEmpty()) {
                    jiaVar.r = TextUtils.join(" ", arrayList).toString();
                    jiaVar.n = false;
                    jiaVar.d();
                    jiaVar.x = null;
                    if (jiaVar.b != 0) {
                        jiaVar.b = (byte) 0;
                        iia iiaVar = jiaVar.L;
                        if (iiaVar != null) {
                            ((ri3) iiaVar).g(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                e eVar = ((mka) obj).f.k1;
                if (eVar != null && eVar.getParentLayout() != null) {
                    ((ActionBarLayout) eVar.getParentLayout()).p();
                    return;
                }
                return;
            case 3:
                ((d5a) obj).run();
                return;
            case 4:
                xla xlaVar = (xla) obj;
                if (xlaVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    vla vlaVar = xlaVar.d;
                    int i = xlaVar.c[intValue];
                    z77 z77Var = xlaVar.b[intValue];
                    SpannableStringBuilder[] spannableStringBuilderArr = hj4.w0;
                    ((hj4) ((st) ((bn3) vlaVar).b).e).e(i, xlaVar, z77Var, intValue);
                    return;
                }
                return;
            case 5:
                ((aoa) obj).f0();
                return;
            case 6:
                soa soaVar = (soa) obj;
                if (!soaVar.y.f && soaVar.H.f) {
                    if (soaVar.x.f) {
                        poa poaVar = soaVar.a;
                        int i2 = soaVar.b;
                        e6 e6Var = poaVar.n0;
                        if (e6Var != null) {
                            e6Var.b(i2);
                            return;
                        }
                        return;
                    } else if (soaVar.c == roa.b) {
                        pm.F3(4.0f, soaVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                ((iua) obj).dismiss();
                return;
            case 8:
                ((TableRow) obj).performClick();
                return;
            case 9:
                ((tva) obj).run();
                return;
            case 10:
                ((tva) obj).run();
                return;
            case 11:
                exa exaVar = (exa) obj;
                new d2b(exaVar.b, exaVar.g).show();
                return;
            case 12:
                ((xxa) obj).dismiss();
                return;
            case 13:
                ((s0b) obj).run();
                return;
            case 14:
                if (((b2b) ((os0) obj).d).e > 0 && (R = LaunchActivity.R()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    R.showAsSheet(new n2b(), obj2);
                    return;
                }
                return;
            case 15:
                ((z4b) obj).dismiss();
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.showDialog(new gq8(R2, 14, false));
                    return;
                }
                return;
            case 16:
                ((r5b) obj).b.getImageReceiver().u0(false);
                return;
            case 17:
                pm.i3((d5a) obj, 100L);
                return;
            case 18:
                j6b j6bVar = (j6b) obj;
                TextView textView = j6bVar.I;
                TextView textView2 = j6bVar.H;
                xp8 xp8Var = j6bVar.J;
                if (xp8Var.getVisibility() == 0 && xp8Var.y.isEnabled()) {
                    xp8Var.performClick();
                    return;
                } else if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else {
                    return;
                }
            case 19:
                p7b p7bVar = (p7b) obj;
                LongSparseArray longSparseArray = p7bVar.n;
                xa4 xa4Var = (xa4) view.getParent();
                szc stickerSet = xa4Var.getStickerSet();
                if (stickerSet != null && p7bVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (xa4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        ((bdf) p7bVar.e.b).h(xa4Var.getStickerSet());
                        return;
                    }
                    p7bVar.F(stickerSet, xa4Var);
                    return;
                }
                return;
            case 20:
                ((kbb) obj).onBackPressed();
                return;
            case 21:
                tbb tbbVar = (tbb) obj;
                tbbVar.onClick(tbbVar.b);
                return;
            case 22:
                ecb ecbVar = (ecb) ((b58) obj).h;
                if (ecbVar != null) {
                    ecbVar.run();
                    return;
                }
                return;
            case 23:
                peb pebVar = (peb) obj;
                pebVar.b.x1.animate().alpha(0.0f).setDuration(150L).setListener(new xeb(pebVar, (byte) 0)).start();
                return;
            case 24:
                ((yoe) obj).dismiss();
                return;
            case 25:
                fcf fcfVar = (fcf) obj;
                if (!fcfVar.b0) {
                    fcfVar.f0.run();
                }
                fcfVar.e();
                return;
            case 26:
                g0 g0Var = ((i0) obj).b;
                g0Var.setText("");
                pm.J3(g0Var);
                return;
            case 27:
                ((l0f) obj).b(true);
                return;
            case 28:
                ((l0f) ((to0) obj).c).b(true);
                return;
            default:
                a4f a4fVar = (a4f) obj;
                ArrayList arrayList2 = a4fVar.f;
                HashSet hashSet = a4fVar.x;
                if (!hashSet.isEmpty()) {
                    s8d b2 = a4fVar.getMessagesController().b2(Long.valueOf(a4fVar.getUserConfig().e()));
                    ArrayList arrayList3 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        if (hashSet.contains(Long.valueOf(((iqb) arrayList2.get(i3)).id))) {
                            arrayList3.add((iqb) arrayList2.get(i3));
                        }
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        iqb iqbVar = (iqb) arrayList3.get(i4);
                        a4fVar.getMessagesController().f4(false, iqbVar);
                        a4fVar.getMessagesController().e0(iqbVar.id, b2);
                    }
                    a4fVar.finishFragment();
                    return;
                }
                return;
        }
    }
}
