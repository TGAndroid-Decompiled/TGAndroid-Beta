package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.text.SpannableStringBuilder;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.f0;
import org.telegram.ui.Components.h0;
import org.telegram.ui.LaunchActivity;
public final class ama implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public ama(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        bd2[] cells;
        b8c b8cVar;
        long a;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ema emaVar = (ema) obj;
                if (emaVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    cma cmaVar = emaVar.d;
                    int i2 = emaVar.c[intValue];
                    s67 s67Var = emaVar.b[intValue];
                    fi4 fi4Var = ((di4) ((ci4) cmaVar).b).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = fi4.t0;
                    fi4Var.e(i2, emaVar, s67Var, intValue);
                    return;
                }
                return;
            case 1:
                hoa hoaVar = (hoa) obj;
                if (!hoaVar.y.f) {
                    if (hoaVar.x.f) {
                        eoa eoaVar = hoaVar.a;
                        boolean z = hoaVar.b;
                        d6 d6Var = eoaVar.f0;
                        if (d6Var != null) {
                            d6Var.b(z ? 1 : 0);
                            return;
                        }
                        return;
                    } else if (hoaVar.c == goa.b) {
                        hm.A3(4.0f, hoaVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                ((bua) obj).dismiss();
                return;
            case 3:
                ((iva) obj).run();
                return;
            case 4:
                ((iva) obj).run();
                return;
            case 5:
                xwa xwaVar = (xwa) obj;
                new y1b(xwaVar.b, xwaVar.g).show();
                return;
            case 6:
                ((qxa) obj).dismiss();
                return;
            case 7:
                ((l0b) obj).run();
                return;
            case 8:
                if (((w1b) ((ds0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q.showAsSheet(new h2b(), obj2);
                    return;
                }
                return;
            case 9:
                ((a5b) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new jn8(Q2, 14, false));
                    return;
                }
                return;
            case 10:
                ((v5b) obj).b.getImageReceiver().w0(false);
                return;
            case 11:
                hm.d3((xy9) obj, 100L);
                return;
            case 12:
                m6b m6bVar = (m6b) obj;
                TextView textView = m6bVar.F;
                TextView textView2 = m6bVar.E;
                an8 an8Var = m6bVar.G;
                if (an8Var.getVisibility() == 0 && an8Var.w.isEnabled()) {
                    an8Var.performClick();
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
            case 13:
                w7b w7bVar = (w7b) obj;
                LongSparseArray longSparseArray = w7bVar.n;
                ka4 ka4Var = (ka4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = ka4Var.getStickerSet();
                if (stickerSet != null && w7bVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (ka4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        w7bVar.e.a.h(ka4Var.getStickerSet());
                        return;
                    }
                    w7bVar.F(stickerSet, ka4Var);
                    return;
                }
                return;
            case 14:
                ((ibb) obj).onBackPressed();
                return;
            case 15:
                sbb sbbVar = (sbb) obj;
                sbbVar.onClick(sbbVar.b);
                return;
            case 16:
                hcb hcbVar = (hcb) ((j18) obj).h;
                if (hcbVar != null) {
                    hcbVar.run();
                    return;
                }
                return;
            case 17:
                ueb uebVar = (ueb) obj;
                uebVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new efb(uebVar, (byte) 0)).start();
                return;
            case 18:
                ((skb) obj).dismiss();
                return;
            case 19:
                trb trbVar = (trb) obj;
                rha.D0 = !rha.D0;
                SharedPreferences.Editor edit = ye7.f1().edit();
                edit.putBoolean("compactMode", rha.D0);
                edit.apply();
                brb.j(false, false);
                trbVar.c.setChecked(rha.D0);
                vtb vtbVar = trbVar.a;
                for (bd2 bd2Var : vtbVar.getCells()) {
                    bd2Var.getMessageObject().S1 = false;
                    bd2Var.J1();
                    bd2Var.requestLayout();
                }
                vtbVar.invalidate();
                op7.e().k(280, new Object[0]);
                return;
            case 20:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                hm.E3(f0Var);
                return;
            case 21:
                ((lwb) obj).b(true);
                return;
            case 22:
                ((lwb) ((bo0) obj).c).b(true);
                return;
            case 23:
                b0c b0cVar = (b0c) obj;
                ArrayList arrayList = b0cVar.f;
                HashSet hashSet = b0cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User Y1 = b0cVar.getMessagesController().Y1(Long.valueOf(b0cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i3)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i3));
                        }
                    }
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i4);
                        b0cVar.getMessagesController().b4(chat2, false);
                        b0cVar.getMessagesController().d0(chat2.id, Y1);
                    }
                    b0cVar.finishFragment();
                    return;
                }
                return;
            case 24:
                ((r0c) obj).b.getImageReceiver().w0(false);
                return;
            case 25:
                ((s6c) obj).dismiss();
                return;
            case 26:
                zv1 zv1Var = ((at1) obj).E;
                if (!zv1Var.getUserConfig().p() && ((chat = zv1Var.e) == null || !chat.autotranslation)) {
                    i = ((e) zv1Var).currentAccount;
                    ye7.t1(i).X3.edit().putInt("dialog_show_translate_count" + zv1Var.a(), 14).commit();
                    zv1Var.showDialog(new jn8((e) zv1Var, 13, false));
                } else {
                    zv1Var.getMessagesController().j4.K(zv1Var.a(), !b8cVar.A(a));
                }
                zv1Var.Ad(true);
                return;
            case 27:
                m11.w((Activity) obj, "https://fragment.com/", false);
                return;
            case 28:
                ((xsc) obj).dismiss();
                return;
            default:
                evc evcVar = (evc) obj;
                if (!evcVar.y && evcVar.r && !evcVar.h.b()) {
                    evcVar.h.setProgress(0.0f);
                    evcVar.h.d();
                    return;
                }
                return;
        }
    }
}
