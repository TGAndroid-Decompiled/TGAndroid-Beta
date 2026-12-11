package defpackage;

import android.content.SharedPreferences;
import android.text.SpannableStringBuilder;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.f0;
import org.telegram.ui.Components.h0;
import org.telegram.ui.LaunchActivity;
public final class opa implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public opa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        td2[] cells;
        hdc hdcVar;
        long a;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                e eVar = ((ppa) obj).f.y1;
                if (eVar != null && eVar.getParentLayout() != null) {
                    ((ActionBarLayout) eVar.getParentLayout()).o();
                    return;
                }
                return;
            case 1:
                ((jia) obj).run();
                return;
            case 2:
                ira iraVar = (ira) obj;
                if (iraVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    gra graVar = iraVar.d;
                    int i2 = iraVar.c[intValue];
                    ca7 ca7Var = iraVar.b[intValue];
                    kk4 kk4Var = ((ik4) ((w64) graVar).b).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = kk4.t0;
                    kk4Var.e(i2, iraVar, ca7Var, intValue);
                    return;
                }
                return;
            case 3:
                tta ttaVar = (tta) obj;
                if (!ttaVar.y.f && ttaVar.E.f) {
                    if (ttaVar.x.f) {
                        qta qtaVar = ttaVar.a;
                        int i3 = ttaVar.b;
                        d6 d6Var = qtaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            return;
                        }
                        return;
                    } else if (ttaVar.c == sta.b) {
                        am.D3(4.0f, ttaVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                ((kza) obj).dismiss();
                return;
            case 5:
                ((TableRow) obj).performClick();
                return;
            case 6:
                ((t0b) obj).run();
                return;
            case 7:
                ((t0b) obj).run();
                return;
            case 8:
                h2b h2bVar = (h2b) obj;
                new j7b(h2bVar.b, h2bVar.g).show();
                return;
            case 9:
                ((b3b) obj).dismiss();
                return;
            case 10:
                ((v5b) obj).run();
                return;
            case 11:
                if (((h7b) ((ms0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q.showAsSheet(new t7b(), obj2);
                    return;
                }
                return;
            case 12:
                ((mab) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new os8(Q2, 14, false));
                    return;
                }
                return;
            case 13:
                ((gbb) obj).b.getImageReceiver().w0(false);
                return;
            case 14:
                am.g3((mw9) obj, 100L);
                return;
            case 15:
                xbb xbbVar = (xbb) obj;
                TextView textView = xbbVar.F;
                TextView textView2 = xbbVar.E;
                fs8 fs8Var = xbbVar.G;
                if (fs8Var.getVisibility() == 0 && fs8Var.w.isEnabled()) {
                    fs8Var.performClick();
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
            case 16:
                hdb hdbVar = (hdb) obj;
                LongSparseArray longSparseArray = hdbVar.n;
                ob4 ob4Var = (ob4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = ob4Var.getStickerSet();
                if (stickerSet != null && hdbVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (ob4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        hdbVar.e.a.h(ob4Var.getStickerSet());
                        return;
                    }
                    hdbVar.F(stickerSet, ob4Var);
                    return;
                }
                return;
            case 17:
                ((tgb) obj).onBackPressed();
                return;
            case 18:
                chb chbVar = (chb) obj;
                chbVar.onClick(chbVar.b);
                return;
            case 19:
                qhb qhbVar = (qhb) ((l68) obj).h;
                if (qhbVar != null) {
                    qhbVar.run();
                    return;
                }
                return;
            case 20:
                dkb dkbVar = (dkb) obj;
                dkbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new nkb(dkbVar, (byte) 0)).start();
                return;
            case 21:
                ((bqb) obj).dismiss();
                return;
            case 22:
                axb axbVar = (axb) obj;
                uma.C0 = !uma.C0;
                SharedPreferences.Editor edit = li7.e1().edit();
                edit.putBoolean("compactMode", uma.C0);
                edit.apply();
                jwb.j(false, false);
                axbVar.c.setChecked(uma.C0);
                czb czbVar = axbVar.a;
                for (td2 td2Var : czbVar.getCells()) {
                    td2Var.getMessageObject().S1 = false;
                    td2Var.L1();
                    td2Var.requestLayout();
                }
                czbVar.invalidate();
                ru7.e().k(282, new Object[0]);
                return;
            case 23:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                am.H3(f0Var);
                return;
            case 24:
                ((t1c) obj).b(true);
                return;
            case 25:
                ((t1c) ((ko0) obj).c).b(true);
                return;
            case 26:
                j5c j5cVar = (j5c) obj;
                ArrayList arrayList = j5cVar.f;
                HashSet hashSet = j5cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = j5cVar.getMessagesController().X1(Long.valueOf(j5cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i4)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i4));
                        }
                    }
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i5);
                        j5cVar.getMessagesController().b4(chat2, false);
                        j5cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    j5cVar.finishFragment();
                    return;
                }
                return;
            case 27:
                ((y5c) obj).b.getImageReceiver().w0(false);
                return;
            case 28:
                ((xbc) obj).dismiss();
                return;
            default:
                hw1 hw1Var = ((it1) obj).E;
                if (!hw1Var.getUserConfig().p() && ((chat = hw1Var.e) == null || !chat.autotranslation)) {
                    i = ((e) hw1Var).currentAccount;
                    li7.s1(i).Z3.edit().putInt("dialog_show_translate_count" + hw1Var.a(), 14).commit();
                    hw1Var.showDialog(new os8((e) hw1Var, 13, false));
                } else {
                    hw1Var.getMessagesController().l4.L(hw1Var.a(), !hdcVar.B(a));
                }
                hw1Var.Cd(true);
                return;
        }
    }
}
