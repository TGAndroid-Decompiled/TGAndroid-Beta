package defpackage;

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.f0;
import org.telegram.ui.Components.h0;
import org.telegram.ui.LaunchActivity;
public final class jra implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public jra(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        afc afcVar;
        long a;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wea) obj).run();
                return;
            case 1:
                rsa rsaVar = (rsa) obj;
                if (rsaVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    psa psaVar = rsaVar.d;
                    int i2 = rsaVar.c[intValue];
                    xa7 xa7Var = rsaVar.b[intValue];
                    wk4 wk4Var = ((uk4) ((pd3) psaVar).b).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = wk4.t0;
                    wk4Var.e(i2, rsaVar, xa7Var, intValue);
                    return;
                }
                return;
            case 2:
                bva bvaVar = (bva) obj;
                if (!bvaVar.y.f && bvaVar.E.f) {
                    if (bvaVar.x.f) {
                        yua yuaVar = bvaVar.a;
                        int i3 = bvaVar.b;
                        d6 d6Var = yuaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            return;
                        }
                        return;
                    } else if (bvaVar.c == ava.b) {
                        bm.D3(4.0f, bvaVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 3:
                ((u0b) obj).dismiss();
                return;
            case 4:
                ((TableRow) obj).performClick();
                return;
            case 5:
                ((y1b) obj).run();
                return;
            case 6:
                ((y1b) obj).run();
                return;
            case 7:
                t3b t3bVar = (t3b) obj;
                new w8b(t3bVar.b, t3bVar.g).show();
                return;
            case 8:
                ((n4b) obj).dismiss();
                return;
            case 9:
                ((h7b) obj).run();
                return;
            case 10:
                if (((t8b) ((ms0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q.showAsSheet(new g9b(), obj2);
                    return;
                }
                return;
            case 11:
                ((ybb) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new ot8(Q2, 14, false));
                    return;
                }
                return;
            case 12:
                ((tcb) obj).b.getImageReceiver().w0(false);
                return;
            case 13:
                bm.g3((fv9) obj, 100L);
                return;
            case 14:
                kdb kdbVar = (kdb) obj;
                TextView textView = kdbVar.F;
                TextView textView2 = kdbVar.E;
                ft8 ft8Var = kdbVar.G;
                if (ft8Var.getVisibility() == 0 && ft8Var.w.isEnabled()) {
                    ft8Var.performClick();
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
            case 15:
                teb tebVar = (teb) obj;
                LongSparseArray longSparseArray = tebVar.n;
                cc4 cc4Var = (cc4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = cc4Var.getStickerSet();
                if (stickerSet != null && tebVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (cc4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        tebVar.e.a.h(cc4Var.getStickerSet());
                        return;
                    }
                    tebVar.F(stickerSet, cc4Var);
                    return;
                }
                return;
            case 16:
                ((fib) obj).onBackPressed();
                return;
            case 17:
                oib oibVar = (oib) obj;
                oibVar.onClick(oibVar.b);
                return;
            case 18:
                cjb cjbVar = (cjb) ((l78) obj).h;
                if (cjbVar != null) {
                    cjbVar.run();
                    return;
                }
                return;
            case 19:
                plb plbVar = (plb) obj;
                plbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new zlb(plbVar, (byte) 0)).start();
                return;
            case 20:
                ((mrb) obj).dismiss();
                return;
            case 21:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                bm.H3(f0Var);
                return;
            case 22:
                ((l3c) obj).b(true);
                return;
            case 23:
                ((l3c) ((ko0) obj).c).b(true);
                return;
            case 24:
                c7c c7cVar = (c7c) obj;
                ArrayList arrayList = c7cVar.f;
                HashSet hashSet = c7cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = c7cVar.getMessagesController().X1(Long.valueOf(c7cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i4)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i4));
                        }
                    }
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i5);
                        c7cVar.getMessagesController().b4(chat2, false);
                        c7cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    c7cVar.finishFragment();
                    return;
                }
                return;
            case 25:
                ((r7c) obj).b.getImageReceiver().w0(false);
                return;
            case 26:
                ((qdc) obj).dismiss();
                return;
            case 27:
                gw1 gw1Var = ((it1) obj).E;
                if (!gw1Var.getUserConfig().p() && ((chat = gw1Var.e) == null || !chat.autotranslation)) {
                    i = ((e) gw1Var).currentAccount;
                    ij7.s1(i).Z3.edit().putInt("dialog_show_translate_count" + gw1Var.a(), 14).commit();
                    gw1Var.showDialog(new ot8((e) gw1Var, 13, false));
                } else {
                    gw1Var.getMessagesController().l4.L(gw1Var.a(), !afcVar.B(a));
                }
                gw1Var.Ad(true);
                return;
            case 28:
                v11.w((Activity) obj, "https://fragment.com/", false);
                return;
            default:
                ((xzc) obj).dismiss();
                return;
        }
    }
}
