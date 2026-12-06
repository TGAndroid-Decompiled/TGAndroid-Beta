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
public final class mya implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public mya(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        qd2[] cells;
        tcc tccVar;
        long a;
        TLRPC.Chat chat;
        int i;
        o1d o1dVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vya) obj).dismiss();
                return;
            case 1:
                ((e0b) obj).run();
                return;
            case 2:
                ((e0b) obj).run();
                return;
            case 3:
                r1b r1bVar = (r1b) obj;
                new r6b(r1bVar.b, r1bVar.g).show();
                return;
            case 4:
                ((k2b) obj).dismiss();
                return;
            case 5:
                ((e5b) obj).run();
                return;
            case 6:
                if (((p6b) ((gs0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q.showAsSheet(new c7b(), obj2);
                    return;
                }
                return;
            case 7:
                ((v9b) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new tr8(Q2, 14, false));
                    return;
                }
                return;
            case 8:
                ((pab) obj).b.getImageReceiver().w0(false);
                return;
            case 9:
                ul.f3((lx9) obj, 100L);
                return;
            case 10:
                gbb gbbVar = (gbb) obj;
                TextView textView = gbbVar.F;
                TextView textView2 = gbbVar.E;
                kr8 kr8Var = gbbVar.G;
                if (kr8Var.getVisibility() == 0 && kr8Var.w.isEnabled()) {
                    kr8Var.performClick();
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
                pcb pcbVar = (pcb) obj;
                LongSparseArray longSparseArray = pcbVar.n;
                lb4 lb4Var = (lb4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = lb4Var.getStickerSet();
                if (stickerSet != null && pcbVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (lb4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        pcbVar.e.a.h(lb4Var.getStickerSet());
                        return;
                    }
                    pcbVar.F(stickerSet, lb4Var);
                    return;
                }
                return;
            case 12:
                ((dgb) obj).onBackPressed();
                return;
            case 13:
                mgb mgbVar = (mgb) obj;
                mgbVar.onClick(mgbVar.b);
                return;
            case 14:
                ahb ahbVar = (ahb) ((q58) obj).h;
                if (ahbVar != null) {
                    ahbVar.run();
                    return;
                }
                return;
            case 15:
                mjb mjbVar = (mjb) obj;
                mjbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new wjb(mjbVar, (byte) 0)).start();
                return;
            case 16:
                ((jpb) obj).dismiss();
                return;
            case 17:
                jwb jwbVar = (jwb) obj;
                fma.C0 = !fma.C0;
                SharedPreferences.Editor edit = qh7.e1().edit();
                edit.putBoolean("compactMode", fma.C0);
                edit.apply();
                svb.j(false, false);
                jwbVar.c.setChecked(fma.C0);
                myb mybVar = jwbVar.a;
                for (qd2 qd2Var : mybVar.getCells()) {
                    qd2Var.getMessageObject().S1 = false;
                    qd2Var.I1();
                    qd2Var.requestLayout();
                }
                mybVar.invalidate();
                yt7.e().k(282, new Object[0]);
                return;
            case 18:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                ul.G3(f0Var);
                return;
            case 19:
                ((f1c) obj).b(true);
                return;
            case 20:
                ((f1c) ((eo0) obj).c).b(true);
                return;
            case 21:
                v4c v4cVar = (v4c) obj;
                ArrayList arrayList = v4cVar.f;
                HashSet hashSet = v4cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = v4cVar.getMessagesController().X1(Long.valueOf(v4cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i2)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i2));
                        }
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i3);
                        v4cVar.getMessagesController().b4(chat2, false);
                        v4cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    v4cVar.finishFragment();
                    return;
                }
                return;
            case 22:
                ((k5c) obj).b.getImageReceiver().w0(false);
                return;
            case 23:
                ((jbc) obj).dismiss();
                return;
            case 24:
                gw1 gw1Var = ((gt1) obj).E;
                if (!gw1Var.getUserConfig().p() && ((chat = gw1Var.e) == null || !chat.autotranslation)) {
                    i = ((e) gw1Var).currentAccount;
                    qh7.s1(i).Z3.edit().putInt("dialog_show_translate_count" + gw1Var.a(), 14).commit();
                    gw1Var.showDialog(new tr8((e) gw1Var, 13, false));
                } else {
                    gw1Var.getMessagesController().l4.L(gw1Var.a(), !tccVar.B(a));
                }
                gw1Var.Bd(true);
                return;
            case 25:
                q11.w((Activity) obj, "https://fragment.com/", false);
                return;
            case 26:
                ((uxc) obj).dismiss();
                return;
            case 27:
                c0d c0dVar = (c0d) obj;
                if (!c0dVar.y && c0dVar.r && !c0dVar.h.b()) {
                    c0dVar.h.setProgress(0.0f);
                    c0dVar.h.d();
                    return;
                }
                return;
            case 28:
                ((o1d) obj).b(!o1dVar.E);
                return;
            default:
                z1d z1dVar = ((d2d) obj).c;
                z1dVar.requestFocus();
                ul.G3(z1dVar);
                return;
        }
    }
}
