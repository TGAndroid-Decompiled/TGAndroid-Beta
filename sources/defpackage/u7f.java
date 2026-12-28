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
public final class u7f implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public u7f(int i, d8f[] d8fVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = d8fVarArr;
    }

    @Override
    public final void run() {
        blf blfVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.v(i2 + 1, (d8f[]) obj);
                return;
            case 1:
                ((sff) obj).w.E0(i2);
                return;
            case 2:
                lhf lhfVar = (lhf) obj;
                lhfVar.J.setSignalBarCount(i2);
                yjf yjfVar = lhfVar.w;
                if (i2 <= 1) {
                    if (yjfVar.c0 != 3) {
                        yjfVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(yjfVar.L, 255);
                        yjfVar.S = ofInt;
                        ofInt.addUpdateListener(new wjf(yjfVar, (byte) 2));
                        yjfVar.S.setDuration(500L);
                        yjfVar.S.start();
                    }
                    lhfVar.J.c(true);
                    return;
                }
                if (yjfVar.c0 != 2) {
                    yjfVar.c0 = 2;
                    yjfVar.c();
                    ValueAnimator valueAnimator = yjfVar.S;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        yjfVar.S.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(yjfVar.L, 0);
                    yjfVar.S = ofInt2;
                    ofInt2.addUpdateListener(new wjf(yjfVar, (byte) 0));
                    yjfVar.S.setDuration(500L);
                    yjfVar.S.start();
                }
                lhfVar.J.c(false);
                return;
            case 3:
                blf blfVar2 = (blf) obj;
                ykf ykfVar = blfVar2.a;
                if (blfVar2.v0) {
                    if (i2 == 0) {
                        String trim = ykfVar.n.trim();
                        if (!trim.isEmpty()) {
                            tg4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = ykfVar.b;
                            ykfVar.f("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            chatActivityEnterView.p3(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = ykfVar.n.trim();
                        if (!trim2.isEmpty()) {
                            tg4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = ykfVar.b;
                            ykfVar.f("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.s9;
                            chatActivityEnterView2.p3(trim2, new lw1(chatActivityEnterView2, (byte) 24));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (ykfVar.c == 3 && ykfVar.h != null && ykfVar.N != null) {
                            tg4.b("VoiceLive: review: back to the text before the style");
                            ykfVar.n = ykfVar.N;
                            ykfVar.N = null;
                            ykfVar.h.setStyleIcon(null);
                            ykfVar.h.setStyleLabel(null);
                            ykfVar.h.r(ykfVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (ykfVar.h != null && ykfVar.c == 2) {
                            String[] c0 = DictationAsr.c0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(ki6.M0(2131744789, null));
                            boolean M = DictationAsr.M();
                            if (M) {
                                i = 0;
                            }
                            int i3 = i;
                            for (int i4 = 0; i4 < c0.length; i4++) {
                                arrayList.add(mq3.r(c0[i4]));
                                if (!M && i3 < 0 && DictationAsr.Q(c0[i4])) {
                                    i3 = i4 + 1;
                                }
                            }
                            rkf rkfVar = new rkf(ykfVar, c0, (byte) 1);
                            c cVar3 = ykfVar.b;
                            blf blfVar3 = ykfVar.h;
                            ArrayList x = ykf.x(c0, M, rkfVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.H3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(blfVar3.W);
                                if (!rectF.isEmpty()) {
                                    zkf zkfVar = new zkf(blfVar3, blfVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + blfVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + blfVar3.getTop());
                                    zkfVar.setAlpha(0.0f);
                                    chatActivityEnterView3.e2.addView(zkfVar, layoutParams);
                                    zkfVar.post(new bv(cVar3, zkfVar, new yu9(blfVar3, (byte) 19), arrayList, x, i3, rkfVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = ykfVar.b;
                        if (ykfVar.c == 2) {
                            cVar4.e();
                            yv1 yv1Var = cVar4.a.H3;
                            if (yv1Var != null) {
                                yv1Var.presentFragment(new xwa());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = blfVar2.l1;
                        float f3 = rectF2.left;
                        float f4 = rectF2.top;
                        float f5 = blfVar2.p1;
                        new RectF(f3, f4 + f5, rectF2.right, rectF2.bottom + f5);
                        if (!ykfVar.n.trim().isEmpty() && (blfVar = ykfVar.h) != null) {
                            c cVar5 = ykfVar.b;
                            pkf pkfVar = new pkf(ykfVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                blfVar.l(rectF3);
                                zkf zkfVar2 = new zkf(blfVar, blfVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + blfVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + blfVar.getTop());
                                zkfVar2.setAlpha(0.0f);
                                chatActivityEnterView4.e2.addView(zkfVar2, layoutParams2);
                                zkfVar2.post(new sg7(cVar5, zkfVar2, new u6g(blfVar), pkfVar, blfVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                eof eofVar = (eof) obj;
                nm.h3(new ame(eofVar, i2, eof.k(eofVar.R, i2), (byte) 9));
                return;
            case 5:
                hpf hpfVar = (hpf) obj;
                if (hpfVar.r && !hpfVar.y && i2 == hpfVar.o0) {
                    hpfVar.postDelayed(hpfVar.p0, 500L);
                    return;
                }
                return;
            case 6:
                lqf lqfVar = (lqf) obj;
                ArrayList arrayList2 = lqfVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) lqfVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i5 = 0; i2 < arrayList2.size() && i5 < split.length; i5++) {
                            ((psf) arrayList2.get(i2)).setText(split[i5]);
                            i2++;
                        }
                        lqfVar.l0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                wrf wrfVar = (wrf) obj;
                if (!wrfVar.r && i2 == wrfVar.N) {
                    wrfVar.P = false;
                    wrfVar.a.j3.O(true);
                    return;
                }
                return;
            case 8:
                awf awfVar = (awf) obj;
                ccf ccfVar = awfVar.a;
                if (i2 == -1) {
                    if (ccfVar.c0()) {
                        ccfVar.f0();
                        awfVar.n();
                    }
                    awfVar.N = false;
                    return;
                } else if (i2 == 1) {
                    if (awfVar.O) {
                        awfVar.O = false;
                        ccfVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && ccfVar.c0()) {
                    awfVar.O = true;
                    ccfVar.f0();
                    awfVar.n();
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

    public u7f(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
