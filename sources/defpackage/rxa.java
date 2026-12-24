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
public final class rxa implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public rxa(Object obj, byte b) {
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
                txa txaVar = (txa) ((d34) obj).w;
                ArrayList arrayList = txaVar.s;
                if (!arrayList.isEmpty()) {
                    txaVar.r = TextUtils.join(" ", arrayList).toString();
                    txaVar.n = false;
                    txaVar.d();
                    txaVar.x = null;
                    if (txaVar.b != 0) {
                        txaVar.b = (byte) 0;
                        sxa sxaVar = txaVar.L;
                        if (sxaVar != null) {
                            ((mn3) sxaVar).g(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                e eVar = ((n0b) obj).f.k1;
                if (eVar != null && eVar.getParentLayout() != null) {
                    ((ActionBarLayout) eVar.getParentLayout()).p();
                    return;
                }
                return;
            case 2:
                ((fka) obj).run();
                return;
            case 3:
                e2b e2bVar = (e2b) obj;
                if (e2bVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    c2b c2bVar = e2bVar.d;
                    int i = e2bVar.c[intValue];
                    fi7 fi7Var = e2bVar.b[intValue];
                    xp4 xp4Var = ((vp4) ((up4) c2bVar).b).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = xp4.w0;
                    xp4Var.e(i, e2bVar, fi7Var, intValue);
                    return;
                }
                return;
            case 4:
                ((e4b) obj).h0();
                return;
            case 5:
                y4b y4bVar = (y4b) obj;
                if (!y4bVar.y.f && y4bVar.H.f) {
                    if (y4bVar.x.f) {
                        v4b v4bVar = y4bVar.a;
                        int i2 = y4bVar.b;
                        d6 d6Var = v4bVar.n0;
                        if (d6Var != null) {
                            d6Var.b(i2);
                            return;
                        }
                        return;
                    } else if (y4bVar.c == x4b.b) {
                        cn.E3(4.0f, y4bVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 6:
                ((pab) obj).dismiss();
                return;
            case 7:
                ((TableRow) obj).performClick();
                return;
            case 8:
                ((zbb) obj).run();
                return;
            case 9:
                ((zbb) obj).run();
                return;
            case 10:
                rdb rdbVar = (rdb) obj;
                new tib(rdbVar.b, rdbVar.g).show();
                return;
            case 11:
                ((keb) obj).dismiss();
                return;
            case 12:
                ((fhb) obj).run();
                return;
            case 13:
                if (((rib) ((au0) obj).d).e > 0 && (R = LaunchActivity.R()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    R.showAsSheet(new djb(), obj2);
                    return;
                }
                return;
            case 14:
                ((vlb) obj).dismiss();
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.showDialog(new z19(R2, 14, false));
                    return;
                }
                return;
            case 15:
                ((omb) obj).b.getImageReceiver().v0(false);
                return;
            case 16:
                cn.h3((fka) obj, 100L);
                return;
            case 17:
                gnb gnbVar = (gnb) obj;
                TextView textView = gnbVar.I;
                TextView textView2 = gnbVar.H;
                q19 q19Var = gnbVar.J;
                if (q19Var.getVisibility() == 0 && q19Var.y.isEnabled()) {
                    q19Var.performClick();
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
            case 18:
                pob pobVar = (pob) obj;
                LongSparseArray longSparseArray = pobVar.n;
                wg4 wg4Var = (wg4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = wg4Var.getStickerSet();
                if (stickerSet != null && pobVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (wg4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        pobVar.e.a.h(wg4Var.getStickerSet());
                        return;
                    }
                    pobVar.F(stickerSet, wg4Var);
                    return;
                }
                return;
            case 19:
                ((ksb) obj).onBackPressed();
                return;
            case 20:
                tsb tsbVar = (tsb) obj;
                tsbVar.onClick(tsbVar.b);
                return;
            case 21:
                itb itbVar = (itb) ((vf8) obj).h;
                if (itbVar != null) {
                    itbVar.run();
                    return;
                }
                return;
            case 22:
                uvb uvbVar = (uvb) obj;
                uvbVar.b.x1.animate().alpha(0.0f).setDuration(150L).setListener(new ewb(uvbVar, (byte) 0)).start();
                return;
            case 23:
                ((c2c) obj).dismiss();
                return;
            case 24:
                g0 g0Var = ((i0) obj).b;
                g0Var.setText("");
                cn.I3(g0Var);
                return;
            case 25:
                ((kec) obj).b(true);
                return;
            case 26:
                ((kec) ((aq0) obj).c).b(true);
                return;
            case 27:
                aic aicVar = (aic) obj;
                ArrayList arrayList2 = aicVar.f;
                HashSet hashSet = aicVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User a2 = aicVar.getMessagesController().a2(Long.valueOf(aicVar.getUserConfig().e()));
                    ArrayList arrayList3 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList2.get(i3)).id))) {
                            arrayList3.add((TLRPC.Chat) arrayList2.get(i3));
                        }
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i4);
                        aicVar.getMessagesController().f4(chat, false);
                        aicVar.getMessagesController().d0(chat.id, a2);
                    }
                    aicVar.finishFragment();
                    return;
                }
                return;
            case 28:
                ((pic) obj).b.getImageReceiver().v0(false);
                return;
            default:
                ((voc) obj).dismiss();
                return;
        }
    }
}
