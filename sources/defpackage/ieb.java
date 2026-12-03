package defpackage;

import android.content.ClipboardManager;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
public final class ieb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ieb(j7c j7cVar, ArrayList arrayList, sc scVar) {
        this.a = (byte) 24;
        this.b = j7cVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        float f;
        float f2;
        ta8 ta8Var;
        a40 a40Var;
        wb9 wb9Var;
        long j;
        byte b = this.a;
        int i = 2;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                meb mebVar = (meb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) mebVar.getContext().getSystemService("clipboard");
                bw3 bw3Var = mebVar.P1.d;
                if ((TextUtils.isEmpty(bw3Var.getText()) || TextUtils.equals(bw3Var.getText(), "https://") || TextUtils.isEmpty(bw3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    z = true;
                }
                ViewPropertyAnimator animate = textView.animate();
                float f3 = 1.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.7f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                if (!z) {
                    f3 = 0.7f;
                }
                op8.t(scaleX.scaleY(f3), k63.h, 300L);
                return;
            case 1:
                peb pebVar = (peb) obj2;
                gk5 gk5Var = (gk5) obj;
                pebVar.d.removeView(gk5Var);
                if (gk5Var == pebVar.c) {
                    pebVar.b = null;
                    pebVar.invalidate();
                    pebVar.b(false);
                    return;
                }
                return;
            case 2:
                sfb sfbVar = (sfb) obj2;
                HashMap h0 = ((pj7) obj).h0();
                if (!h0.isEmpty()) {
                    pl.e3(new ieb(sfbVar, h0, (byte) 3));
                    return;
                }
                return;
            case 3:
                sfb sfbVar2 = (sfb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = sfbVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    sfbVar2.F1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                return;
            case 4:
                b61 b61Var = (b61) obj2;
                Runnable runnable = (Runnable) obj;
                if (b61Var != null) {
                    b61Var.setLoading(false);
                }
                runnable.run();
                return;
            case 5:
                ohb ohbVar = (ohb) obj2;
                ohbVar.d(false);
                pl.r(ohbVar.h2);
                ohbVar.h2 = null;
                ohbVar.T1 = false;
                ((Runnable) obj).run();
                return;
            case 6:
                ((ieb) obj).run();
                ((ohb) obj2).p0();
                return;
            case 7:
                gib gibVar = (gib) obj;
                hib hibVar = ((yhb) obj2).d;
                ob8 currentPeerView = hibVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (ta8Var = currentPeerView.W0) != null && (a40Var = hibVar.G0) != null && ((gib) a40Var.c) == gibVar) {
                    ta8Var.invalidate();
                    return;
                }
                return;
            case 8:
                ah7.s1(((skb) obj2).a.a).w5((TLRPC.EmojiStatus) obj, null);
                return;
            case 9:
                ((xl3) obj2).a((TLRPC.Chat) obj);
                return;
            case 10:
                vtb vtbVar = (vtb) obj2;
                vtbVar.b((File) obj, vtbVar.i0);
                pl.e3(new yn4(vtbVar, (byte) 1));
                return;
            case 11:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                wtb.w = str;
                if (str == null) {
                    wtb.w = String.format("(%.06f, %.06f)", Double.valueOf(wtb.x), Double.valueOf(wtb.y));
                }
                wtb.u1();
                mc9 mc9Var = themeActivity.b;
                if (mc9Var != null && (wb9Var = (wb9) mc9Var.L(themeActivity.Z)) != null) {
                    View view = wb9Var.a;
                    if (view instanceof osb) {
                        ((osb) view).c(qf6.M0(2131753766, "AutoNightUpdateLocation"), wtb.w, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().T4(true);
                if (view2 instanceof uqb) {
                    ((uqb) view2).setChecked(themeActivity2.getMessagesController().h5());
                    return;
                }
                return;
            case 13:
                mwb mwbVar = (mwb) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (mwbVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    mwbVar.C0.c(mwbVar.M0[0]);
                    return;
                }
                return;
            case 14:
                ((uwb) obj2).b0((TLRPC.TL_theme) obj);
                return;
            case 15:
                ((uwb) obj2).a0((String) obj);
                return;
            case 16:
                ((f) obj2).G1((vtb) obj);
                return;
            case 17:
                fyb fybVar = (fyb) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (fybVar.k && !fybVar.i) {
                    fybVar.d.add(new eyb(fybVar, bitmap));
                    fybVar.k = false;
                    fybVar.n.invalidate();
                    return;
                }
                return;
            case 18:
                pl.g((String) obj);
                ((izb) obj2).b(true);
                return;
            case 19:
                pl.g(u87.h0(((TLRPC.TodoItem) obj).title, false));
                ((izb) obj2).b(true);
                return;
            case 20:
                q4c q4cVar = (q4c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    oj7 oj7Var = (oj7) arrayList.get(i2);
                    long j2 = -oj7Var.a;
                    bm6 bm6Var = (bm6) q4cVar.b.f(j2);
                    if (bm6Var != null) {
                        bm6Var.l(oj7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) q4cVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if (q4cVar.getMessagesController().B2(oj7Var.a)) {
                                j = vh3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id;
                            }
                            if (j == oj7Var.b) {
                                arrayList2.remove(i3);
                                q4cVar.getNotificationCenter().k(114, Long.valueOf(-j2), Long.valueOf(oj7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    q4cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 21:
                Bundle bundle = new Bundle();
                r5c r5cVar = ((y4c) obj2).b;
                bundle.putLong("dialog_id", -r5cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                r5cVar.presentFragment(new k09(bundle, null));
                return;
            case 22:
                n5c n5cVar = (n5c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = n5cVar.f0;
                r5c r5cVar2 = n5cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = r5cVar2.b;
                    if (i4 < arrayList5.size()) {
                        if (((j5c) arrayList5.get(i4)).c != null && ((j5c) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((j5c) arrayList5.get(i4)).c);
                            ((j5c) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        n5cVar.M();
                        if (!arrayList3.isEmpty()) {
                            n5cVar.o0 = false;
                            n5cVar.r0.b(0);
                        }
                        n5cVar.K(str2);
                        return;
                    }
                }
                break;
            case 23:
                x5c x5cVar = ((t5c) obj2).b.a;
                x5cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                x5cVar.a0();
                return;
            case 24:
                j7c j7cVar = (j7c) obj2;
                ah7.s1(j7cVar.e).j4.d((ArrayList) obj, -j7cVar.f);
                return;
            case 25:
                ah7.s1(((j7c) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                return;
            case 26:
                gd2 gd2Var = (gd2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (gd2Var != null) {
                    if (tL_messages_transcribedAudio.trial_remains_num > 0) {
                        i = 1;
                    }
                    gd2Var.Y(i);
                    return;
                }
                return;
            case 27:
                es7 es7Var = (es7) obj2;
                p8c p8cVar = (p8c) obj;
                es7Var.n(p8cVar, 143);
                es7Var.n(p8cVar, 144);
                return;
            case 28:
                p9c p9cVar = (p9c) obj2;
                TLObject tLObject = (TLObject) obj;
                jp9 jp9Var = p9cVar.o1;
                p9cVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        p9cVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (jp9Var != null) {
                            jp9Var.set(richMessage);
                            p9cVar.D1.D(jp9Var);
                            return;
                        }
                        return;
                    }
                }
                if (p9cVar.K1) {
                    p9cVar.dismiss();
                    es7.e().k(296, 1, qf6.M0(2131743585, null));
                    return;
                }
                zzb.x(null, 2131743585, new c41((FrameLayout) p9cVar.b, p9cVar.H0), null);
                k9c k9cVar = p9cVar.s1.e;
                String str3 = p9cVar.r1;
                p9cVar.q1 = str3;
                k9cVar.setText(p9c.E0(str3, null, null));
                return;
            default:
                bt1 bt1Var = (bt1) obj2;
                ((m8) obj).d(true);
                eac.a(bt1Var.getContext(), bt1Var.d);
                return;
        }
    }

    public ieb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
