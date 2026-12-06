package defpackage;

import android.animation.ValueAnimator;
import android.content.ClipboardManager;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.utils.twidget.z;
public final class lqc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public lqc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void run() {
        vvc vvcVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((sqc) obj).w.C0(i2);
                return;
            case 1:
                msc mscVar = (msc) obj;
                mscVar.G.setSignalBarCount(i2);
                vuc vucVar = mscVar.w;
                if (i2 <= 1) {
                    if (vucVar.W != 3) {
                        vucVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(vucVar.I, 255);
                        vucVar.P = ofInt;
                        ofInt.addUpdateListener(new tuc(vucVar, (byte) 2));
                        vucVar.P.setDuration(500L);
                        vucVar.P.start();
                    }
                    mscVar.G.c(true);
                    return;
                }
                if (vucVar.W != 2) {
                    vucVar.W = 2;
                    vucVar.c();
                    ValueAnimator valueAnimator = vucVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        vucVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(vucVar.I, 0);
                    vucVar.P = ofInt2;
                    ofInt2.addUpdateListener(new tuc(vucVar, (byte) 0));
                    vucVar.P.setDuration(500L);
                    vucVar.P.start();
                }
                mscVar.G.c(false);
                return;
            case 2:
                vvc vvcVar2 = (vvc) obj;
                svc svcVar = vvcVar2.a;
                if (vvcVar2.s0) {
                    if (i2 == 0) {
                        String trim = svcVar.n.trim();
                        if (!trim.isEmpty()) {
                            if4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = svcVar.b;
                            svcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i3 = ChatActivityEnterView.W7;
                            chatActivityEnterView.K2(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = svcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            if4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = svcVar.b;
                            svcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i4 = ChatActivityEnterView.W7;
                            chatActivityEnterView2.K2(trim2, new tw1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (svcVar.c == 3 && svcVar.h != null && svcVar.H != null) {
                            if4.b("VoiceLive: review: back to the text before the style");
                            svcVar.n = svcVar.H;
                            svcVar.H = null;
                            svcVar.h.setStyleIcon(null);
                            svcVar.h.setStyleLabel(null);
                            svcVar.h.r(svcVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (svcVar.h != null && svcVar.c == 2) {
                            String[] P = DictationAsr.P();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(fg6.M0(2131744935, null));
                            boolean A = DictationAsr.A();
                            if (A) {
                                i = 0;
                            }
                            int i5 = i;
                            for (int i6 = 0; i6 < P.length; i6++) {
                                arrayList.add(ip3.t(P[i6]));
                                if (!A && i5 < 0 && DictationAsr.E(P[i6])) {
                                    i5 = i6 + 1;
                                }
                            }
                            nvc nvcVar = new nvc(svcVar, P, (byte) 1);
                            c cVar3 = svcVar.b;
                            vvc vvcVar3 = svcVar.h;
                            ArrayList w = svc.w(P, A, nvcVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(vvcVar3.T);
                                if (!rectF.isEmpty()) {
                                    tvc tvcVar = new tvc(vvcVar3, vvcVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + vvcVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + vvcVar3.getTop());
                                    tvcVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(tvcVar, layoutParams);
                                    tvcVar.post(new ju(cVar3, tvcVar, new bu9(vvcVar3, (byte) 13), arrayList, w, i5, nvcVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = svcVar.b;
                        if (svcVar.c == 2) {
                            cVar4.e();
                            gw1 gw1Var = cVar4.a.E3;
                            if (gw1Var != null) {
                                gw1Var.presentFragment(new jwa());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = vvcVar2.i1;
                        float f = rectF2.left;
                        float f2 = rectF2.top;
                        float f3 = vvcVar2.m1;
                        new RectF(f, f2 + f3, rectF2.right, rectF2.bottom + f3);
                        if (!svcVar.n.trim().isEmpty() && (vvcVar = svcVar.h) != null) {
                            c cVar5 = svcVar.b;
                            mvc mvcVar = new mvc(svcVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                vvcVar.l(rectF3);
                                tvc tvcVar2 = new tvc(vvcVar, vvcVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + vvcVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + vvcVar.getTop());
                                tvcVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(tvcVar2, layoutParams2);
                                tvcVar2.post(new cf7(cVar5, tvcVar2, new mhd(vvcVar), mvcVar, vvcVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 3:
                yyc yycVar = (yyc) obj;
                ul.e3(new fjc(yycVar, i2, yyc.k(yycVar.R, i2), (byte) 3));
                return;
            case 4:
                c0d c0dVar = (c0d) obj;
                if (c0dVar.r && !c0dVar.y && i2 == c0dVar.l0) {
                    c0dVar.postDelayed(c0dVar.m0, 500L);
                    return;
                }
                return;
            case 5:
                d1d d1dVar = (d1d) obj;
                ArrayList arrayList2 = d1dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) d1dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i7 = 0; i2 < arrayList2.size() && i7 < split.length; i7++) {
                            ((i3d) arrayList2.get(i2)).setText(split[i7]);
                            i2++;
                        }
                        d1dVar.d0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 6:
                m2d m2dVar = (m2d) obj;
                if (!m2dVar.r && i2 == m2dVar.K) {
                    m2dVar.M = false;
                    m2dVar.a.h3.O(true);
                    return;
                }
                return;
            case 7:
                v6d v6dVar = (v6d) obj;
                inc incVar = v6dVar.a;
                if (i2 == -1) {
                    if (incVar.c0()) {
                        incVar.f0();
                        v6dVar.n();
                    }
                    v6dVar.K = false;
                    return;
                } else if (i2 == 1) {
                    if (v6dVar.L) {
                        v6dVar.L = false;
                        incVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && incVar.c0()) {
                    v6dVar.L = true;
                    incVar.f0();
                    v6dVar.n();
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
}
