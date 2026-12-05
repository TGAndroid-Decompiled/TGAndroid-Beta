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
public final class eqc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public eqc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void run() {
        ovc ovcVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((lqc) obj).w.C0(i2);
                return;
            case 1:
                esc escVar = (esc) obj;
                escVar.G.setSignalBarCount(i2);
                ouc oucVar = escVar.w;
                if (i2 <= 1) {
                    if (oucVar.W != 3) {
                        oucVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(oucVar.I, 255);
                        oucVar.P = ofInt;
                        ofInt.addUpdateListener(new muc(oucVar, (byte) 2));
                        oucVar.P.setDuration(500L);
                        oucVar.P.start();
                    }
                    escVar.G.c(true);
                    return;
                }
                if (oucVar.W != 2) {
                    oucVar.W = 2;
                    oucVar.c();
                    ValueAnimator valueAnimator = oucVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        oucVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(oucVar.I, 0);
                    oucVar.P = ofInt2;
                    ofInt2.addUpdateListener(new muc(oucVar, (byte) 0));
                    oucVar.P.setDuration(500L);
                    oucVar.P.start();
                }
                escVar.G.c(false);
                return;
            case 2:
                ovc ovcVar2 = (ovc) obj;
                lvc lvcVar = ovcVar2.a;
                if (ovcVar2.s0) {
                    if (i2 == 0) {
                        String trim = lvcVar.n.trim();
                        if (!trim.isEmpty()) {
                            ef4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = lvcVar.b;
                            lvcVar.i("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i3 = ChatActivityEnterView.Y7;
                            chatActivityEnterView.K2(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = lvcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            ef4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = lvcVar.b;
                            lvcVar.i("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i4 = ChatActivityEnterView.Y7;
                            chatActivityEnterView2.K2(trim2, new ow1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (lvcVar.c == 3 && lvcVar.h != null && lvcVar.H != null) {
                            ef4.b("VoiceLive: review: back to the text before the style");
                            lvcVar.n = lvcVar.H;
                            lvcVar.H = null;
                            lvcVar.h.setStyleIcon(null);
                            lvcVar.h.setStyleLabel(null);
                            lvcVar.h.r(lvcVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (lvcVar.h != null && lvcVar.c == 2) {
                            String[] P = DictationAsr.P();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(ag6.M0(2131744934, null));
                            boolean A = DictationAsr.A();
                            if (A) {
                                i = 0;
                            }
                            int i5 = i;
                            for (int i6 = 0; i6 < P.length; i6++) {
                                arrayList.add(dp3.t(P[i6]));
                                if (!A && i5 < 0 && DictationAsr.E(P[i6])) {
                                    i5 = i6 + 1;
                                }
                            }
                            gvc gvcVar = new gvc(lvcVar, P, (byte) 1);
                            c cVar3 = lvcVar.b;
                            ovc ovcVar3 = lvcVar.h;
                            ArrayList w = lvc.w(P, A, gvcVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(ovcVar3.T);
                                if (!rectF.isEmpty()) {
                                    mvc mvcVar = new mvc(ovcVar3, ovcVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + ovcVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + ovcVar3.getTop());
                                    mvcVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(mvcVar, layoutParams);
                                    mvcVar.post(new eu(cVar3, mvcVar, new p35(ovcVar3), arrayList, w, i5, gvcVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = lvcVar.b;
                        if (lvcVar.c == 2) {
                            cVar4.e();
                            bw1 bw1Var = cVar4.a.E3;
                            if (bw1Var != null) {
                                bw1Var.presentFragment(new bwa());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = ovcVar2.i1;
                        float f = rectF2.left;
                        float f2 = rectF2.top;
                        float f3 = ovcVar2.m1;
                        new RectF(f, f2 + f3, rectF2.right, rectF2.bottom + f3);
                        if (!lvcVar.n.trim().isEmpty() && (ovcVar = lvcVar.h) != null) {
                            c cVar5 = lvcVar.b;
                            fvc fvcVar = new fvc(lvcVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                ovcVar.l(rectF3);
                                mvc mvcVar2 = new mvc(ovcVar, ovcVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + ovcVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + ovcVar.getTop());
                                mvcVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(mvcVar2, layoutParams2);
                                mvcVar2.post(new ze7(cVar5, mvcVar2, new qt9(ovcVar, (byte) 18), fvcVar, ovcVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 3:
                ryc rycVar = (ryc) obj;
                pl.e3(new yic(rycVar, i2, ryc.k(rycVar.R, i2), (byte) 3));
                return;
            case 4:
                vzc vzcVar = (vzc) obj;
                if (vzcVar.r && !vzcVar.y && i2 == vzcVar.l0) {
                    vzcVar.postDelayed(vzcVar.m0, 500L);
                    return;
                }
                return;
            case 5:
                w0d w0dVar = (w0d) obj;
                ArrayList arrayList2 = w0dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) w0dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i7 = 0; i2 < arrayList2.size() && i7 < split.length; i7++) {
                            ((b3d) arrayList2.get(i2)).setText(split[i7]);
                            i2++;
                        }
                        w0dVar.d0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 6:
                f2d f2dVar = (f2d) obj;
                if (!f2dVar.r && i2 == f2dVar.K) {
                    f2dVar.M = false;
                    f2dVar.a.g3.O(true);
                    return;
                }
                return;
            case 7:
                o6d o6dVar = (o6d) obj;
                bnc bncVar = o6dVar.a;
                if (i2 == -1) {
                    if (bncVar.c0()) {
                        bncVar.f0();
                        o6dVar.n();
                    }
                    o6dVar.K = false;
                    return;
                } else if (i2 == 1) {
                    if (o6dVar.L) {
                        o6dVar.L = false;
                        bncVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && bncVar.c0()) {
                    o6dVar.L = true;
                    bncVar.f0();
                    o6dVar.n();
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
