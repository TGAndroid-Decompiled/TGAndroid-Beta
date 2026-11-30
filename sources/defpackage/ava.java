package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.f0;
import org.telegram.ui.Components.h0;
import org.telegram.ui.LaunchActivity;
public final class ava implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public ava(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        ec2[] cells;
        r7c r7cVar;
        long a;
        TLRPC.Chat chat;
        int i;
        hwc hwcVar;
        bh2 bh2Var;
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((zua) obj).run();
                return;
            case 1:
                ((zua) obj).run();
                return;
            case 2:
                pwa pwaVar = (pwa) obj;
                new s1b(pwaVar.b, pwaVar.g).show();
                return;
            case 3:
                ((ixa) obj).dismiss();
                return;
            case 4:
                ((d0b) obj).run();
                return;
            case 5:
                if (((q1b) ((dr0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q.showAsSheet(new b2b(), obj2);
                    return;
                }
                return;
            case 6:
                ((u4b) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new an8(Q2, 14, false));
                    return;
                }
                return;
            case 7:
                ((o5b) obj).b.getImageReceiver().w0(false);
                return;
            case 8:
                gl.e3((jz9) obj, 100L);
                return;
            case 9:
                f6b f6bVar = (f6b) obj;
                TextView textView = f6bVar.F;
                TextView textView2 = f6bVar.E;
                rm8 rm8Var = f6bVar.G;
                if (rm8Var.getVisibility() == 0 && rm8Var.w.isEnabled()) {
                    rm8Var.performClick();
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
                p7b p7bVar = (p7b) obj;
                LongSparseArray longSparseArray = p7bVar.n;
                q94 q94Var = (q94) view.getParent();
                TLRPC.StickerSetCovered stickerSet = q94Var.getStickerSet();
                if (stickerSet != null && p7bVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (q94Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        p7bVar.e.a.h(q94Var.getStickerSet());
                        return;
                    }
                    p7bVar.F(stickerSet, q94Var);
                    return;
                }
                return;
            case 11:
                ((abb) obj).onBackPressed();
                return;
            case 12:
                lbb lbbVar = (lbb) obj;
                lbbVar.onClick(lbbVar.b);
                return;
            case 13:
                acb acbVar = (acb) ((z08) obj).h;
                if (acbVar != null) {
                    acbVar.run();
                    return;
                }
                return;
            case 14:
                leb lebVar = (leb) obj;
                lebVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new veb(lebVar, (byte) 0)).start();
                return;
            case 15:
                ((hkb) obj).dismiss();
                return;
            case 16:
                grb grbVar = (grb) obj;
                kha.D0 = !kha.D0;
                SharedPreferences.Editor edit = ce7.e1().edit();
                edit.putBoolean("compactMode", kha.D0);
                edit.apply();
                pqb.j(false, false);
                grbVar.c.setChecked(kha.D0);
                itb itbVar = grbVar.a;
                for (ec2 ec2Var : itbVar.getCells()) {
                    ec2Var.getMessageObject().S1 = false;
                    ec2Var.J1();
                    ec2Var.requestLayout();
                }
                itbVar.invalidate();
                ep7.e().k(280, new Object[0]);
                return;
            case 17:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                gl.F3(f0Var);
                return;
            case 18:
                ((bwb) obj).b(true);
                return;
            case 19:
                ((bwb) ((bn0) obj).c).b(true);
                return;
            case 20:
                rzb rzbVar = (rzb) obj;
                ArrayList arrayList = rzbVar.f;
                HashSet hashSet = rzbVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = rzbVar.getMessagesController().X1(Long.valueOf(rzbVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i2)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i2));
                        }
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i3);
                        rzbVar.getMessagesController().a4(chat2, false);
                        rzbVar.getMessagesController().d0(chat2.id, X1);
                    }
                    rzbVar.finishFragment();
                    return;
                }
                return;
            case 21:
                ((g0c) obj).b.getImageReceiver().w0(false);
                return;
            case 22:
                ((i6c) obj).dismiss();
                return;
            case 23:
                cv1 cv1Var = ((cs1) obj).E;
                if (!cv1Var.getUserConfig().p() && ((chat = cv1Var.e) == null || !chat.autotranslation)) {
                    i = ((e) cv1Var).currentAccount;
                    ce7.s1(i).X3.edit().putInt("dialog_show_translate_count" + cv1Var.a(), 14).commit();
                    cv1Var.showDialog(new an8((e) cv1Var, 13, false));
                } else {
                    cv1Var.getMessagesController().j4.K(cv1Var.a(), !r7cVar.A(a));
                }
                cv1Var.yd(true);
                return;
            case 24:
                n01.w((Activity) obj, "https://fragment.com/", false);
                return;
            case 25:
                ((nsc) obj).dismiss();
                return;
            case 26:
                uuc uucVar = (uuc) obj;
                if (!uucVar.y && uucVar.r && !uucVar.h.b()) {
                    uucVar.h.setProgress(0.0f);
                    uucVar.h.d();
                    return;
                }
                return;
            case 27:
                ((hwc) obj).b(!hwcVar.E);
                return;
            case 28:
                twc twcVar = ((ywc) obj).c;
                twcVar.requestFocus();
                gl.F3(twcVar);
                return;
            default:
                b0d b0dVar = (b0d) obj;
                b0dVar.a.c(!bh2Var.b(), true);
                b0dVar.c.setEnabled(b0dVar.a.b());
                ViewPropertyAnimator animate = b0dVar.c.animate();
                if (b0dVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
