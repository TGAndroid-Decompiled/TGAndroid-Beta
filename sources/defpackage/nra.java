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
public final class nra implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public nra(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        jfc jfcVar;
        long a;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((afa) obj).run();
                return;
            case 1:
                vsa vsaVar = (vsa) obj;
                if (vsaVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    tsa tsaVar = vsaVar.d;
                    int i2 = vsaVar.c[intValue];
                    bb7 bb7Var = vsaVar.b[intValue];
                    zk4 zk4Var = ((xk4) ((pd3) tsaVar).b).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = zk4.t0;
                    zk4Var.e(i2, vsaVar, bb7Var, intValue);
                    return;
                }
                return;
            case 2:
                fva fvaVar = (fva) obj;
                if (!fvaVar.y.f && fvaVar.E.f) {
                    if (fvaVar.x.f) {
                        cva cvaVar = fvaVar.a;
                        int i3 = fvaVar.b;
                        d6 d6Var = cvaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            return;
                        }
                        return;
                    } else if (fvaVar.c == eva.b) {
                        bm.D3(4.0f, fvaVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 3:
                ((y0b) obj).dismiss();
                return;
            case 4:
                ((TableRow) obj).performClick();
                return;
            case 5:
                ((c2b) obj).run();
                return;
            case 6:
                ((c2b) obj).run();
                return;
            case 7:
                x3b x3bVar = (x3b) obj;
                new a9b(x3bVar.b, x3bVar.g).show();
                return;
            case 8:
                ((r4b) obj).dismiss();
                return;
            case 9:
                ((l7b) obj).run();
                return;
            case 10:
                if (((x8b) ((ms0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q.showAsSheet(new k9b(), obj2);
                    return;
                }
                return;
            case 11:
                ((ccb) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new st8(Q2, 14, false));
                    return;
                }
                return;
            case 12:
                ((xcb) obj).b.getImageReceiver().w0(false);
                return;
            case 13:
                bm.g3((jv9) obj, 100L);
                return;
            case 14:
                odb odbVar = (odb) obj;
                TextView textView = odbVar.F;
                TextView textView2 = odbVar.E;
                jt8 jt8Var = odbVar.G;
                if (jt8Var.getVisibility() == 0 && jt8Var.w.isEnabled()) {
                    jt8Var.performClick();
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
                yeb yebVar = (yeb) obj;
                LongSparseArray longSparseArray = yebVar.n;
                fc4 fc4Var = (fc4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = fc4Var.getStickerSet();
                if (stickerSet != null && yebVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (fc4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        yebVar.e.a.h(fc4Var.getStickerSet());
                        return;
                    }
                    yebVar.F(stickerSet, fc4Var);
                    return;
                }
                return;
            case 16:
                ((pib) obj).onBackPressed();
                return;
            case 17:
                yib yibVar = (yib) obj;
                yibVar.onClick(yibVar.b);
                return;
            case 18:
                mjb mjbVar = (mjb) ((p78) obj).h;
                if (mjbVar != null) {
                    mjbVar.run();
                    return;
                }
                return;
            case 19:
                zlb zlbVar = (zlb) obj;
                zlbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new jmb(zlbVar, (byte) 0)).start();
                return;
            case 20:
                ((xrb) obj).dismiss();
                return;
            case 21:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                bm.H3(f0Var);
                return;
            case 22:
                ((u3c) obj).b(true);
                return;
            case 23:
                ((u3c) ((ko0) obj).c).b(true);
                return;
            case 24:
                l7c l7cVar = (l7c) obj;
                ArrayList arrayList = l7cVar.f;
                HashSet hashSet = l7cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = l7cVar.getMessagesController().X1(Long.valueOf(l7cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i4)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i4));
                        }
                    }
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i5);
                        l7cVar.getMessagesController().b4(chat2, false);
                        l7cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    l7cVar.finishFragment();
                    return;
                }
                return;
            case 25:
                ((a8c) obj).b.getImageReceiver().w0(false);
                return;
            case 26:
                ((zdc) obj).dismiss();
                return;
            case 27:
                gw1 gw1Var = ((it1) obj).E;
                if (!gw1Var.getUserConfig().p() && ((chat = gw1Var.e) == null || !chat.autotranslation)) {
                    i = ((e) gw1Var).currentAccount;
                    mj7.s1(i).Z3.edit().putInt("dialog_show_translate_count" + gw1Var.a(), 14).commit();
                    gw1Var.showDialog(new st8((e) gw1Var, 13, false));
                } else {
                    gw1Var.getMessagesController().l4.L(gw1Var.a(), !jfcVar.B(a));
                }
                gw1Var.Ad(true);
                return;
            case 28:
                v11.w((Activity) obj, "https://fragment.com/", false);
                return;
            default:
                ((i0d) obj).dismiss();
                return;
        }
    }
}
