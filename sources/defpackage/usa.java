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
import org.telegram.ui.SessionsActivity;
public final class usa implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public usa(Object obj, byte b) {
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
                SessionsActivity sessionsActivity = ((vsa) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        nd1.q0(sessionsActivity.getParentActivity(), 2, new ssa(sessionsActivity));
                        return;
                    }
                }
                return;
            case 1:
                swa swaVar = (swa) ((b34) obj).w;
                ArrayList arrayList = swaVar.s;
                if (!arrayList.isEmpty()) {
                    swaVar.r = TextUtils.join(" ", arrayList).toString();
                    swaVar.n = false;
                    swaVar.d();
                    swaVar.x = null;
                    if (swaVar.b != 0) {
                        swaVar.b = (byte) 0;
                        rwa rwaVar = swaVar.L;
                        if (rwaVar != null) {
                            ((kn3) rwaVar).g(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                e eVar = ((nza) obj).f.k1;
                if (eVar != null && eVar.getParentLayout() != null) {
                    ((ActionBarLayout) eVar.getParentLayout()).p();
                    return;
                }
                return;
            case 3:
                ((kia) obj).run();
                return;
            case 4:
                e1b e1bVar = (e1b) obj;
                if (e1bVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    c1b c1bVar = e1bVar.d;
                    int i = e1bVar.c[intValue];
                    qh7 qh7Var = e1bVar.b[intValue];
                    vp4 vp4Var = ((tp4) ((sp4) c1bVar).b).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = vp4.w0;
                    vp4Var.e(i, e1bVar, qh7Var, intValue);
                    return;
                }
                return;
            case 5:
                ((e3b) obj).h0();
                return;
            case 6:
                y3b y3bVar = (y3b) obj;
                if (!y3bVar.y.f && y3bVar.H.f) {
                    if (y3bVar.x.f) {
                        v3b v3bVar = y3bVar.a;
                        int i2 = y3bVar.b;
                        d6 d6Var = v3bVar.n0;
                        if (d6Var != null) {
                            d6Var.b(i2);
                            return;
                        }
                        return;
                    } else if (y3bVar.c == x3b.b) {
                        cn.E3(4.0f, y3bVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                ((q9b) obj).dismiss();
                return;
            case 8:
                ((TableRow) obj).performClick();
                return;
            case 9:
                ((bbb) obj).run();
                return;
            case 10:
                ((bbb) obj).run();
                return;
            case 11:
                scb scbVar = (scb) obj;
                new uhb(scbVar.b, scbVar.g).show();
                return;
            case 12:
                ((ldb) obj).dismiss();
                return;
            case 13:
                ((ggb) obj).run();
                return;
            case 14:
                if (((shb) ((zt0) obj).d).e > 0 && (R = LaunchActivity.R()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    R.showAsSheet(new eib(), obj2);
                    return;
                }
                return;
            case 15:
                ((wkb) obj).dismiss();
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.showDialog(new a19(R2, 14, false));
                    return;
                }
                return;
            case 16:
                ((plb) obj).b.getImageReceiver().v0(false);
                return;
            case 17:
                cn.h3((kia) obj, 100L);
                return;
            case 18:
                hmb hmbVar = (hmb) obj;
                TextView textView = hmbVar.I;
                TextView textView2 = hmbVar.H;
                r09 r09Var = hmbVar.J;
                if (r09Var.getVisibility() == 0 && r09Var.y.isEnabled()) {
                    r09Var.performClick();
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
            case 19:
                qnb qnbVar = (qnb) obj;
                LongSparseArray longSparseArray = qnbVar.n;
                ug4 ug4Var = (ug4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = ug4Var.getStickerSet();
                if (stickerSet != null && qnbVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (ug4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        qnbVar.e.a.h(ug4Var.getStickerSet());
                        return;
                    }
                    qnbVar.F(stickerSet, ug4Var);
                    return;
                }
                return;
            case 20:
                ((mrb) obj).onBackPressed();
                return;
            case 21:
                vrb vrbVar = (vrb) obj;
                vrbVar.onClick(vrbVar.b);
                return;
            case 22:
                jsb jsbVar = (jsb) ((ve8) obj).h;
                if (jsbVar != null) {
                    jsbVar.run();
                    return;
                }
                return;
            case 23:
                wub wubVar = (wub) obj;
                wubVar.b.x1.animate().alpha(0.0f).setDuration(150L).setListener(new gvb(wubVar, (byte) 0)).start();
                return;
            case 24:
                ((w0c) obj).dismiss();
                return;
            case 25:
                g0 g0Var = ((i0) obj).b;
                g0Var.setText("");
                cn.I3(g0Var);
                return;
            case 26:
                ((adc) obj).b(true);
                return;
            case 27:
                ((adc) ((zp0) obj).c).b(true);
                return;
            case 28:
                qgc qgcVar = (qgc) obj;
                ArrayList arrayList2 = qgcVar.f;
                HashSet hashSet = qgcVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User b2 = qgcVar.getMessagesController().b2(Long.valueOf(qgcVar.getUserConfig().e()));
                    ArrayList arrayList3 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList2.get(i3)).id))) {
                            arrayList3.add((TLRPC.Chat) arrayList2.get(i3));
                        }
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i4);
                        qgcVar.getMessagesController().g4(chat, false);
                        qgcVar.getMessagesController().e0(chat.id, b2);
                    }
                    qgcVar.finishFragment();
                    return;
                }
                return;
            default:
                ((fhc) obj).b.getImageReceiver().v0(false);
                return;
        }
    }
}
