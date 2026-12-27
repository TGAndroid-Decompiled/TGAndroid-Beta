package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.g0;
import org.telegram.ui.Components.i0;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SessionsActivity;
public final class nta implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public nta(Object obj, byte b) {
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
                SessionsActivity sessionsActivity = ((ota) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        jd1.r0(sessionsActivity.getParentActivity(), 2, new lta(sessionsActivity));
                        return;
                    }
                }
                return;
            case 1:
                kxa kxaVar = (kxa) ((y24) obj).w;
                ArrayList arrayList = kxaVar.s;
                if (!arrayList.isEmpty()) {
                    kxaVar.r = TextUtils.join(" ", arrayList).toString();
                    kxaVar.n = false;
                    kxaVar.d();
                    kxaVar.x = null;
                    if (kxaVar.b != 0) {
                        kxaVar.b = (byte) 0;
                        jxa jxaVar = kxaVar.L;
                        if (jxaVar != null) {
                            ((fn3) jxaVar).h(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                e eVar = ((f0b) obj).f.k1;
                if (eVar != null && eVar.getParentLayout() != null) {
                    ((ActionBarLayout) eVar.getParentLayout()).p();
                    return;
                }
                return;
            case 3:
                ((yja) obj).run();
                return;
            case 4:
                w1b w1bVar = (w1b) obj;
                if (w1bVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    u1b u1bVar = w1bVar.d;
                    int i = w1bVar.c[intValue];
                    vh7 vh7Var = w1bVar.b[intValue];
                    op4 op4Var = ((mp4) ((xv6) u1bVar).a).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = op4.w0;
                    op4Var.e(i, w1bVar, vh7Var, intValue);
                    return;
                }
                return;
            case 5:
                ((w3b) obj).i0();
                return;
            case 6:
                q4b q4bVar = (q4b) obj;
                if (!q4bVar.y.f && q4bVar.H.f) {
                    if (q4bVar.x.f) {
                        n4b n4bVar = q4bVar.a;
                        int i2 = q4bVar.b;
                        d6 d6Var = n4bVar.n0;
                        if (d6Var != null) {
                            d6Var.b(i2);
                            return;
                        }
                        return;
                    } else if (q4bVar.c == p4b.b) {
                        an.F3(4.0f, q4bVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                ((iab) obj).dismiss();
                return;
            case 8:
                ((TableRow) obj).performClick();
                return;
            case 9:
                ((sbb) obj).run();
                return;
            case 10:
                ((sbb) obj).run();
                return;
            case 11:
                ldb ldbVar = (ldb) obj;
                new mib(ldbVar.b, ldbVar.g).show();
                return;
            case 12:
                ((eeb) obj).dismiss();
                return;
            case 13:
                ((zgb) obj).run();
                return;
            case 14:
                if (((kib) ((vt0) obj).d).e > 0 && (R = LaunchActivity.R()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    R.showAsSheet(new wib(), obj2);
                    return;
                }
                return;
            case 15:
                ((olb) obj).dismiss();
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.showDialog(new w19(R2, 14, false));
                    return;
                }
                return;
            case 16:
                ((hmb) obj).b.getImageReceiver().v0(false);
                return;
            case 17:
                an.i3((yja) obj, 100L);
                return;
            case 18:
                zmb zmbVar = (zmb) obj;
                TextView textView = zmbVar.I;
                TextView textView2 = zmbVar.H;
                n19 n19Var = zmbVar.J;
                if (n19Var.getVisibility() == 0 && n19Var.y.isEnabled()) {
                    n19Var.performClick();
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
                iob iobVar = (iob) obj;
                LongSparseArray longSparseArray = iobVar.n;
                pg4 pg4Var = (pg4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = pg4Var.getStickerSet();
                if (stickerSet != null && iobVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (pg4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        iobVar.e.a.h(pg4Var.getStickerSet());
                        return;
                    }
                    iobVar.F(stickerSet, pg4Var);
                    return;
                }
                return;
            case 20:
                ((esb) obj).onBackPressed();
                return;
            case 21:
                nsb nsbVar = (nsb) obj;
                nsbVar.onClick(nsbVar.b);
                return;
            case 22:
                btb btbVar = (btb) ((qf8) obj).h;
                if (btbVar != null) {
                    btbVar.run();
                    return;
                }
                return;
            case 23:
                nvb nvbVar = (nvb) obj;
                nvbVar.b.x1.animate().alpha(0.0f).setDuration(150L).setListener(new xvb(nvbVar, (byte) 0)).start();
                return;
            case 24:
                ((hld) obj).dismiss();
                return;
            case 25:
                g0 g0Var = ((i0) obj).b;
                g0Var.setText("");
                an.J3(g0Var);
                return;
            case 26:
                ((nxd) obj).b(true);
                return;
            case 27:
                ((nxd) ((wp0) obj).c).b(true);
                return;
            case 28:
                d1e d1eVar = (d1e) obj;
                ArrayList arrayList2 = d1eVar.f;
                HashSet hashSet = d1eVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User b2 = d1eVar.getMessagesController().b2(Long.valueOf(d1eVar.getUserConfig().e()));
                    ArrayList arrayList3 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList2.get(i3)).id))) {
                            arrayList3.add((TLRPC.Chat) arrayList2.get(i3));
                        }
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i4);
                        d1eVar.getMessagesController().h4(chat, false);
                        d1eVar.getMessagesController().e0(chat.id, b2);
                    }
                    d1eVar.finishFragment();
                    return;
                }
                return;
            default:
                ((s1e) obj).b.getImageReceiver().v0(false);
                return;
        }
    }
}
