package defpackage;

import android.animation.ValueAnimator;
import android.content.ClipboardManager;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.utils.twidget.z;
public final class twc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public twc(int i, cxc[] cxcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = cxcVarArr;
    }

    @Override
    public final void run() {
        x9d x9dVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i2 + 1, (cxc[]) obj);
                return;
            case 1:
                ((n4d) obj).w.E0(i2);
                return;
            case 2:
                h6d h6dVar = (h6d) obj;
                h6dVar.J.setSignalBarCount(i2);
                u8d u8dVar = h6dVar.w;
                if (i2 <= 1) {
                    if (u8dVar.c0 != 3) {
                        u8dVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(u8dVar.L, 255);
                        u8dVar.S = ofInt;
                        ofInt.addUpdateListener(new s8d(u8dVar, (byte) 2));
                        u8dVar.S.setDuration(500L);
                        u8dVar.S.start();
                    }
                    h6dVar.J.c(true);
                    return;
                }
                if (u8dVar.c0 != 2) {
                    u8dVar.c0 = 2;
                    u8dVar.c();
                    ValueAnimator valueAnimator = u8dVar.S;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        u8dVar.S.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(u8dVar.L, 0);
                    u8dVar.S = ofInt2;
                    ofInt2.addUpdateListener(new s8d(u8dVar, (byte) 0));
                    u8dVar.S.setDuration(500L);
                    u8dVar.S.start();
                }
                h6dVar.J.c(false);
                return;
            case 3:
                x9d x9dVar2 = (x9d) obj;
                u9d u9dVar = x9dVar2.a;
                if (x9dVar2.v0) {
                    if (i2 == 0) {
                        String trim = u9dVar.n.trim();
                        if (!trim.isEmpty()) {
                            rk4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = u9dVar.b;
                            u9dVar.j("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            chatActivityEnterView.q3(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = u9dVar.n.trim();
                        if (!trim2.isEmpty()) {
                            rk4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = u9dVar.b;
                            u9dVar.j("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.s9;
                            chatActivityEnterView2.q3(trim2, new ky1(chatActivityEnterView2, (byte) 24));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (u9dVar.c == 3 && u9dVar.h != null && u9dVar.N != null) {
                            rk4.b("VoiceLive: review: back to the text before the style");
                            u9dVar.n = u9dVar.N;
                            u9dVar.N = null;
                            u9dVar.h.setStyleIcon(null);
                            u9dVar.h.setStyleLabel(null);
                            u9dVar.h.r(u9dVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (u9dVar.h != null && u9dVar.c == 2) {
                            String[] c0 = DictationAsr.c0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(uo6.M0(2131744789, null));
                            boolean M = DictationAsr.M();
                            if (M) {
                                i = 0;
                            }
                            int i3 = i;
                            for (int i4 = 0; i4 < c0.length; i4++) {
                                arrayList.add(st3.t(c0[i4]));
                                if (!M && i3 < 0 && DictationAsr.Q(c0[i4])) {
                                    i3 = i4 + 1;
                                }
                            }
                            n9d n9dVar = new n9d(u9dVar, c0, (byte) 1);
                            c cVar3 = u9dVar.b;
                            x9d x9dVar3 = u9dVar.h;
                            ArrayList z = u9d.z(c0, M, n9dVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.H3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(x9dVar3.W);
                                if (!rectF.isEmpty()) {
                                    v9d v9dVar = new v9d(x9dVar3, x9dVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + x9dVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + x9dVar3.getTop());
                                    v9dVar.setAlpha(0.0f);
                                    chatActivityEnterView3.e2.addView(v9dVar, layoutParams);
                                    v9dVar.post(new rv(cVar3, v9dVar, new ob5(x9dVar3), arrayList, z, i3, n9dVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = u9dVar.b;
                        if (u9dVar.c == 2) {
                            cVar4.e();
                            wx1 wx1Var = cVar4.a.H3;
                            if (wx1Var != null) {
                                wx1Var.presentFragment(new h7b());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = x9dVar2.l1;
                        float f3 = rectF2.left;
                        float f4 = rectF2.top;
                        float f5 = x9dVar2.p1;
                        new RectF(f3, f4 + f5, rectF2.right, rectF2.bottom + f5);
                        if (!u9dVar.n.trim().isEmpty() && (x9dVar = u9dVar.h) != null) {
                            c cVar5 = u9dVar.b;
                            m9d m9dVar = new m9d(u9dVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                x9dVar.l(rectF3);
                                v9d v9dVar2 = new v9d(x9dVar, x9dVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + x9dVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + x9dVar.getTop());
                                v9dVar2.setAlpha(0.0f);
                                chatActivityEnterView4.e2.addView(v9dVar2, layoutParams2);
                                v9dVar2.post(new rn7(cVar5, v9dVar2, new m3a(x9dVar, (byte) 20), m9dVar, x9dVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                add addVar = (add) obj;
                cn.g3(new vcc(addVar, i2, add.k(addVar.R, i2), (byte) 7));
                return;
            case 5:
                ded dedVar = (ded) obj;
                if (dedVar.r && !dedVar.y && i2 == dedVar.o0) {
                    dedVar.postDelayed(dedVar.p0, 500L);
                    return;
                }
                return;
            case 6:
                hfd hfdVar = (hfd) obj;
                ArrayList arrayList2 = hfdVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) hfdVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i5 = 0; i2 < arrayList2.size() && i5 < split.length; i5++) {
                            ((nhd) arrayList2.get(i2)).setText(split[i5]);
                            i2++;
                        }
                        hfdVar.k0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                tgd tgdVar = (tgd) obj;
                if (!tgdVar.r && i2 == tgdVar.N) {
                    tgdVar.P = false;
                    tgdVar.a.j3.O(true);
                    return;
                }
                return;
            case 8:
                bld bldVar = (bld) obj;
                a1d a1dVar = bldVar.a;
                if (i2 == -1) {
                    if (a1dVar.c0()) {
                        a1dVar.f0();
                        bldVar.n();
                    }
                    bldVar.N = false;
                    return;
                } else if (i2 == 1) {
                    if (bldVar.O) {
                        bldVar.O = false;
                        a1dVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && a1dVar.c0()) {
                    bldVar.O = true;
                    a1dVar.f0();
                    bldVar.n();
                    return;
                } else {
                    return;
                }
            default:
                try {
                    ((z) obj).h(i2);
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }

    public twc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
