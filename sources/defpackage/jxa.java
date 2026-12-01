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
public final class jxa implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public jxa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        yc2[] cells;
        aac aacVar;
        long a;
        TLRPC.Chat chat;
        int i;
        tyc tycVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ixa) obj).run();
                return;
            case 1:
                ((ixa) obj).run();
                return;
            case 2:
                yya yyaVar = (yya) obj;
                new z3b(yyaVar.b, yyaVar.g).show();
                return;
            case 3:
                ((rza) obj).dismiss();
                return;
            case 4:
                ((m2b) obj).run();
                return;
            case 5:
                if (((x3b) ((or0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q.showAsSheet(new i4b(), obj2);
                    return;
                }
                return;
            case 6:
                ((c7b) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new kp8(Q2, 14, false));
                    return;
                }
                return;
            case 7:
                ((w7b) obj).b.getImageReceiver().w0(false);
                return;
            case 8:
                gl.e3((j0a) obj, 100L);
                return;
            case 9:
                n8b n8bVar = (n8b) obj;
                TextView textView = n8bVar.F;
                TextView textView2 = n8bVar.E;
                bp8 bp8Var = n8bVar.G;
                if (bp8Var.getVisibility() == 0 && bp8Var.w.isEnabled()) {
                    bp8Var.performClick();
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
            case 10:
                x9b x9bVar = (x9b) obj;
                LongSparseArray longSparseArray = x9bVar.n;
                na4 na4Var = (na4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = na4Var.getStickerSet();
                if (stickerSet != null && x9bVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (na4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        x9bVar.e.a.h(na4Var.getStickerSet());
                        return;
                    }
                    x9bVar.F(stickerSet, na4Var);
                    return;
                }
                return;
            case 11:
                ((idb) obj).onBackPressed();
                return;
            case 12:
                sdb sdbVar = (sdb) obj;
                sdbVar.onClick(sdbVar.b);
                return;
            case 13:
                geb gebVar = (geb) ((g38) obj).h;
                if (gebVar != null) {
                    gebVar.run();
                    return;
                }
                return;
            case 14:
                tgb tgbVar = (tgb) obj;
                tgbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new dhb(tgbVar, (byte) 0)).start();
                return;
            case 15:
                ((rmb) obj).dismiss();
                return;
            case 16:
                qtb qtbVar = (qtb) obj;
                sja.D0 = !sja.D0;
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putBoolean("compactMode", sja.D0);
                edit.apply();
                zsb.j(false, false);
                qtbVar.c.setChecked(sja.D0);
                svb svbVar = qtbVar.a;
                for (yc2 yc2Var : svbVar.getCells()) {
                    yc2Var.getMessageObject().S1 = false;
                    yc2Var.J1();
                    yc2Var.requestLayout();
                }
                svbVar.invalidate();
                kr7.e().k(280, new Object[0]);
                return;
            case 17:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                gl.F3(f0Var);
                return;
            case 18:
                ((lyb) obj).b(true);
                return;
            case 19:
                ((lyb) ((mn0) obj).c).b(true);
                return;
            case 20:
                c2c c2cVar = (c2c) obj;
                ArrayList arrayList = c2cVar.f;
                HashSet hashSet = c2cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = c2cVar.getMessagesController().X1(Long.valueOf(c2cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i2)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i2));
                        }
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i3);
                        c2cVar.getMessagesController().a4(chat2, false);
                        c2cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    c2cVar.finishFragment();
                    return;
                }
                return;
            case 21:
                ((r2c) obj).b.getImageReceiver().w0(false);
                return;
            case 22:
                ((r8c) obj).dismiss();
                return;
            case 23:
                ov1 ov1Var = ((ns1) obj).E;
                if (!ov1Var.getUserConfig().p() && ((chat = ov1Var.e) == null || !chat.autotranslation)) {
                    i = ((e) ov1Var).currentAccount;
                    fg7.s1(i).X3.edit().putInt("dialog_show_translate_count" + ov1Var.a(), 14).commit();
                    ov1Var.showDialog(new kp8((e) ov1Var, 13, false));
                } else {
                    ov1Var.getMessagesController().j4.K(ov1Var.a(), !aacVar.A(a));
                }
                ov1Var.xd(true);
                return;
            case 24:
                y01.w((Activity) obj, "https://fragment.com/", false);
                return;
            case 25:
                ((xuc) obj).dismiss();
                return;
            case 26:
                fxc fxcVar = (fxc) obj;
                if (!fxcVar.y && fxcVar.r && !fxcVar.h.b()) {
                    fxcVar.h.setProgress(0.0f);
                    fxcVar.h.d();
                    return;
                }
                return;
            case 27:
                ((tyc) obj).b(!tycVar.E);
                return;
            case 28:
                fzc fzcVar = ((jzc) obj).c;
                fzcVar.requestFocus();
                gl.F3(fzcVar);
                return;
            default:
                ((guc) obj).run();
                return;
        }
    }
}
