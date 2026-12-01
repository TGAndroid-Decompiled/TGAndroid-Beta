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
public final class nxa implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public nxa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        yc2[] cells;
        gac gacVar;
        long a;
        TLRPC.Chat chat;
        int i;
        yyc yycVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((mxa) obj).run();
                return;
            case 1:
                ((mxa) obj).run();
                return;
            case 2:
                cza czaVar = (cza) obj;
                new d4b(czaVar.b, czaVar.g).show();
                return;
            case 3:
                ((vza) obj).dismiss();
                return;
            case 4:
                ((q2b) obj).run();
                return;
            case 5:
                if (((b4b) ((or0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q.showAsSheet(new m4b(), obj2);
                    return;
                }
                return;
            case 6:
                ((g7b) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new op8(Q2, 14, false));
                    return;
                }
                return;
            case 7:
                ((a8b) obj).b.getImageReceiver().w0(false);
                return;
            case 8:
                gl.e3((n0a) obj, 100L);
                return;
            case 9:
                r8b r8bVar = (r8b) obj;
                TextView textView = r8bVar.F;
                TextView textView2 = r8bVar.E;
                fp8 fp8Var = r8bVar.G;
                if (fp8Var.getVisibility() == 0 && fp8Var.w.isEnabled()) {
                    fp8Var.performClick();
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
                bab babVar = (bab) obj;
                LongSparseArray longSparseArray = babVar.n;
                na4 na4Var = (na4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = na4Var.getStickerSet();
                if (stickerSet != null && babVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (na4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        babVar.e.a.h(na4Var.getStickerSet());
                        return;
                    }
                    babVar.F(stickerSet, na4Var);
                    return;
                }
                return;
            case 11:
                ((mdb) obj).onBackPressed();
                return;
            case 12:
                wdb wdbVar = (wdb) obj;
                wdbVar.onClick(wdbVar.b);
                return;
            case 13:
                keb kebVar = (keb) ((j38) obj).h;
                if (kebVar != null) {
                    kebVar.run();
                    return;
                }
                return;
            case 14:
                xgb xgbVar = (xgb) obj;
                xgbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new hhb(xgbVar, (byte) 0)).start();
                return;
            case 15:
                ((vmb) obj).dismiss();
                return;
            case 16:
                vtb vtbVar = (vtb) obj;
                wja.D0 = !wja.D0;
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putBoolean("compactMode", wja.D0);
                edit.apply();
                etb.j(false, false);
                vtbVar.c.setChecked(wja.D0);
                xvb xvbVar = vtbVar.a;
                for (yc2 yc2Var : xvbVar.getCells()) {
                    yc2Var.getMessageObject().S1 = false;
                    yc2Var.J1();
                    yc2Var.requestLayout();
                }
                xvbVar.invalidate();
                or7.e().k(280, new Object[0]);
                return;
            case 17:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                gl.F3(f0Var);
                return;
            case 18:
                ((qyb) obj).b(true);
                return;
            case 19:
                ((qyb) ((mn0) obj).c).b(true);
                return;
            case 20:
                h2c h2cVar = (h2c) obj;
                ArrayList arrayList = h2cVar.f;
                HashSet hashSet = h2cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = h2cVar.getMessagesController().X1(Long.valueOf(h2cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i2)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i2));
                        }
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i3);
                        h2cVar.getMessagesController().a4(chat2, false);
                        h2cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    h2cVar.finishFragment();
                    return;
                }
                return;
            case 21:
                ((w2c) obj).b.getImageReceiver().w0(false);
                return;
            case 22:
                ((w8c) obj).dismiss();
                return;
            case 23:
                ov1 ov1Var = ((ns1) obj).E;
                if (!ov1Var.getUserConfig().p() && ((chat = ov1Var.e) == null || !chat.autotranslation)) {
                    i = ((e) ov1Var).currentAccount;
                    fg7.s1(i).X3.edit().putInt("dialog_show_translate_count" + ov1Var.a(), 14).commit();
                    ov1Var.showDialog(new op8((e) ov1Var, 13, false));
                } else {
                    ov1Var.getMessagesController().j4.K(ov1Var.a(), !gacVar.A(a));
                }
                ov1Var.yd(true);
                return;
            case 24:
                y01.w((Activity) obj, "https://fragment.com/", false);
                return;
            case 25:
                ((bvc) obj).dismiss();
                return;
            case 26:
                jxc jxcVar = (jxc) obj;
                if (!jxcVar.y && jxcVar.r && !jxcVar.h.b()) {
                    jxcVar.h.setProgress(0.0f);
                    jxcVar.h.d();
                    return;
                }
                return;
            case 27:
                ((yyc) obj).b(!yycVar.E);
                return;
            case 28:
                kzc kzcVar = ((ozc) obj).c;
                kzcVar.requestFocus();
                gl.F3(kzcVar);
                return;
            default:
                ((luc) obj).run();
                return;
        }
    }
}
