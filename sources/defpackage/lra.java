package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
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
public final class lra implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public lra(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        vd2[] cells;
        ndc ndcVar;
        long a;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pra praVar = (pra) obj;
                if (praVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    nra nraVar = praVar.d;
                    int i2 = praVar.c[intValue];
                    pa7 pa7Var = praVar.b[intValue];
                    kk4 kk4Var = ((ik4) ((oo6) nraVar).a).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = kk4.t0;
                    kk4Var.e(i2, praVar, pa7Var, intValue);
                    return;
                }
                return;
            case 1:
                aua auaVar = (aua) obj;
                if (!auaVar.y.f && auaVar.E.f) {
                    if (auaVar.x.f) {
                        xta xtaVar = auaVar.a;
                        int i3 = auaVar.b;
                        d6 d6Var = xtaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            return;
                        }
                        return;
                    } else if (auaVar.c == zta.b) {
                        bm.D3(4.0f, auaVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                ((qza) obj).dismiss();
                return;
            case 3:
                ((TableRow) obj).performClick();
                return;
            case 4:
                ((a1b) obj).run();
                return;
            case 5:
                ((a1b) obj).run();
                return;
            case 6:
                m2b m2bVar = (m2b) obj;
                new o7b(m2bVar.b, m2bVar.g).show();
                return;
            case 7:
                ((f3b) obj).dismiss();
                return;
            case 8:
                ((z5b) obj).run();
                return;
            case 9:
                if (((l7b) ((ls0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q.showAsSheet(new y7b(), obj2);
                    return;
                }
                return;
            case 10:
                ((qab) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new ys8(Q2, 14, false));
                    return;
                }
                return;
            case 11:
                ((kbb) obj).b.getImageReceiver().w0(false);
                return;
            case 12:
                bm.g3((ku9) obj, 100L);
                return;
            case 13:
                bcb bcbVar = (bcb) obj;
                TextView textView = bcbVar.F;
                TextView textView2 = bcbVar.E;
                ps8 ps8Var = bcbVar.G;
                if (ps8Var.getVisibility() == 0 && ps8Var.w.isEnabled()) {
                    ps8Var.performClick();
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
            case 14:
                mdb mdbVar = (mdb) obj;
                LongSparseArray longSparseArray = mdbVar.n;
                pb4 pb4Var = (pb4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = pb4Var.getStickerSet();
                if (stickerSet != null && mdbVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (pb4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        mdbVar.e.a.h(pb4Var.getStickerSet());
                        return;
                    }
                    mdbVar.F(stickerSet, pb4Var);
                    return;
                }
                return;
            case 15:
                ((xgb) obj).onBackPressed();
                return;
            case 16:
                hhb hhbVar = (hhb) obj;
                hhbVar.onClick(hhbVar.b);
                return;
            case 17:
                vhb vhbVar = (vhb) ((w68) obj).h;
                if (vhbVar != null) {
                    vhbVar.run();
                    return;
                }
                return;
            case 18:
                ikb ikbVar = (ikb) obj;
                ikbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new skb(ikbVar, (byte) 0)).start();
                return;
            case 19:
                ((fqb) obj).dismiss();
                return;
            case 20:
                exb exbVar = (exb) obj;
                bna.C0 = !bna.C0;
                SharedPreferences.Editor edit = xi7.e1().edit();
                edit.putBoolean("compactMode", bna.C0);
                edit.apply();
                nwb.j(false, false);
                exbVar.c.setChecked(bna.C0);
                gzb gzbVar = exbVar.a;
                for (vd2 vd2Var : gzbVar.getCells()) {
                    vd2Var.getMessageObject().S1 = false;
                    vd2Var.I1();
                    vd2Var.requestLayout();
                }
                gzbVar.invalidate();
                dv7.e().k(282, new Object[0]);
                return;
            case 21:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                bm.H3(f0Var);
                return;
            case 22:
                ((z1c) obj).b(true);
                return;
            case 23:
                ((z1c) ((jo0) obj).c).b(true);
                return;
            case 24:
                p5c p5cVar = (p5c) obj;
                ArrayList arrayList = p5cVar.f;
                HashSet hashSet = p5cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = p5cVar.getMessagesController().X1(Long.valueOf(p5cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i4)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i4));
                        }
                    }
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i5);
                        p5cVar.getMessagesController().b4(chat2, false);
                        p5cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    p5cVar.finishFragment();
                    return;
                }
                return;
            case 25:
                ((e6c) obj).b.getImageReceiver().w0(false);
                return;
            case 26:
                ((dcc) obj).dismiss();
                return;
            case 27:
                kw1 kw1Var = ((lt1) obj).E;
                if (!kw1Var.getUserConfig().p() && ((chat = kw1Var.e) == null || !chat.autotranslation)) {
                    i = ((e) kw1Var).currentAccount;
                    xi7.s1(i).Z3.edit().putInt("dialog_show_translate_count" + kw1Var.a(), 14).commit();
                    kw1Var.showDialog(new ys8((e) kw1Var, 13, false));
                } else {
                    kw1Var.getMessagesController().l4.L(kw1Var.a(), !ndcVar.B(a));
                }
                kw1Var.Bd(true);
                return;
            case 28:
                v11.w((Activity) obj, "https://fragment.com/", false);
                return;
            default:
                ((myc) obj).dismiss();
                return;
        }
    }
}
