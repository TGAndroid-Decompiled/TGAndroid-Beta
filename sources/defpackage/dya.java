package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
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
public final class dya implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public dya(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        ld2[] cells;
        ncc nccVar;
        long a;
        TLRPC.Chat chat;
        int i;
        h1d h1dVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((mya) obj).dismiss();
                return;
            case 1:
                ((vza) obj).run();
                return;
            case 2:
                ((vza) obj).run();
                return;
            case 3:
                i1b i1bVar = (i1b) obj;
                new i6b(i1bVar.b, i1bVar.g).show();
                return;
            case 4:
                ((b2b) obj).dismiss();
                return;
            case 5:
                ((v4b) obj).run();
                return;
            case 6:
                if (((g6b) ((bs0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q.showAsSheet(new t6b(), obj2);
                    return;
                }
                return;
            case 7:
                ((m9b) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new mr8(Q2, 14, false));
                    return;
                }
                return;
            case 8:
                ((gab) obj).b.getImageReceiver().w0(false);
                return;
            case 9:
                pl.f3((ax9) obj, 100L);
                return;
            case 10:
                xab xabVar = (xab) obj;
                TextView textView = xabVar.F;
                TextView textView2 = xabVar.E;
                dr8 dr8Var = xabVar.G;
                if (dr8Var.getVisibility() == 0 && dr8Var.w.isEnabled()) {
                    dr8Var.performClick();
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
            case 11:
                gcb gcbVar = (gcb) obj;
                LongSparseArray longSparseArray = gcbVar.n;
                hb4 hb4Var = (hb4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = hb4Var.getStickerSet();
                if (stickerSet != null && gcbVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (hb4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        gcbVar.e.a.h(hb4Var.getStickerSet());
                        return;
                    }
                    gcbVar.F(stickerSet, hb4Var);
                    return;
                }
                return;
            case 12:
                ((ufb) obj).onBackPressed();
                return;
            case 13:
                dgb dgbVar = (dgb) obj;
                dgbVar.onClick(dgbVar.b);
                return;
            case 14:
                rgb rgbVar = (rgb) ((i58) obj).h;
                if (rgbVar != null) {
                    rgbVar.run();
                    return;
                }
                return;
            case 15:
                djb djbVar = (djb) obj;
                djbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new njb(djbVar, (byte) 0)).start();
                return;
            case 16:
                ((bpb) obj).dismiss();
                return;
            case 17:
                cwb cwbVar = (cwb) obj;
                tla.C0 = !tla.C0;
                SharedPreferences.Editor edit = kh7.e1().edit();
                edit.putBoolean("compactMode", tla.C0);
                edit.apply();
                lvb.j(false, false);
                cwbVar.c.setChecked(tla.C0);
                fyb fybVar = cwbVar.a;
                for (ld2 ld2Var : fybVar.getCells()) {
                    ld2Var.getMessageObject().S1 = false;
                    ld2Var.J1();
                    ld2Var.requestLayout();
                }
                fybVar.invalidate();
                rt7.e().k(282, new Object[0]);
                return;
            case 18:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                pl.G3(f0Var);
                return;
            case 19:
                ((y0c) obj).b(true);
                return;
            case 20:
                ((y0c) ((zn0) obj).c).b(true);
                return;
            case 21:
                o4c o4cVar = (o4c) obj;
                ArrayList arrayList = o4cVar.f;
                HashSet hashSet = o4cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = o4cVar.getMessagesController().X1(Long.valueOf(o4cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i2)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i2));
                        }
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i3);
                        o4cVar.getMessagesController().b4(chat2, false);
                        o4cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    o4cVar.finishFragment();
                    return;
                }
                return;
            case 22:
                ((d5c) obj).b.getImageReceiver().w0(false);
                return;
            case 23:
                ((dbc) obj).dismiss();
                return;
            case 24:
                bw1 bw1Var = ((at1) obj).E;
                if (!bw1Var.getUserConfig().p() && ((chat = bw1Var.e) == null || !chat.autotranslation)) {
                    i = ((e) bw1Var).currentAccount;
                    kh7.s1(i).Z3.edit().putInt("dialog_show_translate_count" + bw1Var.a(), 14).commit();
                    bw1Var.showDialog(new mr8((e) bw1Var, 13, false));
                } else {
                    bw1Var.getMessagesController().l4.L(bw1Var.a(), !nccVar.B(a));
                }
                bw1Var.Ad(true);
                return;
            case 25:
                l11.w((Activity) obj, "https://fragment.com/", false);
                return;
            case 26:
                ((nxc) obj).dismiss();
                return;
            case 27:
                vzc vzcVar = (vzc) obj;
                if (!vzcVar.y && vzcVar.r && !vzcVar.h.b()) {
                    vzcVar.h.setProgress(0.0f);
                    vzcVar.h.d();
                    return;
                }
                return;
            case 28:
                ((h1d) obj).b(!h1dVar.E);
                return;
            default:
                s1d s1dVar = ((w1d) obj).c;
                s1dVar.requestFocus();
                pl.G3(s1dVar);
                return;
        }
    }
}
