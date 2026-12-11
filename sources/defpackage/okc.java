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
public final class okc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public okc(int i, xkc[] xkcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = xkcVarArr;
    }

    @Override
    public final void run() {
        gwc gwcVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i2 + 1, (xkc[]) obj);
                return;
            case 1:
                ((brc) obj).w.C0(i2);
                return;
            case 2:
                vsc vscVar = (vsc) obj;
                vscVar.G.setSignalBarCount(i2);
                evc evcVar = vscVar.w;
                if (i2 <= 1) {
                    if (evcVar.W != 3) {
                        evcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(evcVar.I, 255);
                        evcVar.P = ofInt;
                        ofInt.addUpdateListener(new cvc(evcVar, (byte) 2));
                        evcVar.P.setDuration(500L);
                        evcVar.P.start();
                    }
                    vscVar.G.c(true);
                    return;
                }
                if (evcVar.W != 2) {
                    evcVar.W = 2;
                    evcVar.c();
                    ValueAnimator valueAnimator = evcVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        evcVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(evcVar.I, 0);
                    evcVar.P = ofInt2;
                    ofInt2.addUpdateListener(new cvc(evcVar, (byte) 0));
                    evcVar.P.setDuration(500L);
                    evcVar.P.start();
                }
                vscVar.G.c(false);
                return;
            case 3:
                gwc gwcVar2 = (gwc) obj;
                dwc dwcVar = gwcVar2.a;
                if (gwcVar2.s0) {
                    if (i2 == 0) {
                        String trim = dwcVar.n.trim();
                        if (!trim.isEmpty()) {
                            lf4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = dwcVar.b;
                            dwcVar.i("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i3 = ChatActivityEnterView.W7;
                            chatActivityEnterView.L2(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = dwcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            lf4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = dwcVar.b;
                            dwcVar.i("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i4 = ChatActivityEnterView.W7;
                            chatActivityEnterView2.L2(trim2, new uw1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (dwcVar.c == 3 && dwcVar.h != null && dwcVar.H != null) {
                            lf4.b("VoiceLive: review: back to the text before the style");
                            dwcVar.n = dwcVar.H;
                            dwcVar.H = null;
                            dwcVar.h.setStyleIcon(null);
                            dwcVar.h.setStyleLabel(null);
                            dwcVar.h.r(dwcVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (dwcVar.h != null && dwcVar.c == 2) {
                            String[] P = DictationAsr.P();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(jh6.M0(2131744912, null));
                            boolean A = DictationAsr.A();
                            if (A) {
                                i = 0;
                            }
                            int i5 = i;
                            for (int i6 = 0; i6 < P.length; i6++) {
                                arrayList.add(kp3.t(P[i6]));
                                if (!A && i5 < 0 && DictationAsr.E(P[i6])) {
                                    i5 = i6 + 1;
                                }
                            }
                            yvc yvcVar = new yvc(dwcVar, P, (byte) 1);
                            c cVar3 = dwcVar.b;
                            gwc gwcVar3 = dwcVar.h;
                            ArrayList w = dwc.w(P, A, yvcVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(gwcVar3.T);
                                if (!rectF.isEmpty()) {
                                    ewc ewcVar = new ewc(gwcVar3, gwcVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + gwcVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + gwcVar3.getTop());
                                    ewcVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(ewcVar, layoutParams);
                                    ewcVar.post(new ou(cVar3, ewcVar, new a55(gwcVar3), arrayList, w, i5, yvcVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = dwcVar.b;
                        if (dwcVar.c == 2) {
                            cVar4.e();
                            hw1 hw1Var = cVar4.a.E3;
                            if (hw1Var != null) {
                                hw1Var.presentFragment(new zwa());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = gwcVar2.i1;
                        float f = rectF2.left;
                        float f2 = rectF2.top;
                        float f3 = gwcVar2.m1;
                        new RectF(f, f2 + f3, rectF2.right, rectF2.bottom + f3);
                        if (!dwcVar.n.trim().isEmpty() && (gwcVar = dwcVar.h) != null) {
                            c cVar5 = dwcVar.b;
                            wvc wvcVar = new wvc(dwcVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                gwcVar.l(rectF3);
                                ewc ewcVar2 = new ewc(gwcVar, gwcVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + gwcVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + gwcVar.getTop());
                                ewcVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(ewcVar2, layoutParams2);
                                ewcVar2.post(new vf7(cVar5, ewcVar2, new ou9(gwcVar, (byte) 21), wvcVar, gwcVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                jzc jzcVar = (jzc) obj;
                am.f3(new o1c(jzcVar, i2, jzc.k(jzcVar.R, i2), (byte) 5));
                return;
            case 5:
                m0d m0dVar = (m0d) obj;
                if (m0dVar.r && !m0dVar.y && i2 == m0dVar.l0) {
                    m0dVar.postDelayed(m0dVar.m0, 500L);
                    return;
                }
                return;
            case 6:
                n1d n1dVar = (n1d) obj;
                ArrayList arrayList2 = n1dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) n1dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i7 = 0; i2 < arrayList2.size() && i7 < split.length; i7++) {
                            ((t3d) arrayList2.get(i2)).setText(split[i7]);
                            i2++;
                        }
                        n1dVar.e0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                x2d x2dVar = (x2d) obj;
                if (!x2dVar.r && i2 == x2dVar.K) {
                    x2dVar.M = false;
                    x2dVar.a.h3.O(true);
                    return;
                }
                return;
            case 8:
                g7d g7dVar = (g7d) obj;
                tnc tncVar = g7dVar.a;
                if (i2 == -1) {
                    if (tncVar.c0()) {
                        tncVar.f0();
                        g7dVar.n();
                    }
                    g7dVar.K = false;
                    return;
                } else if (i2 == 1) {
                    if (g7dVar.L) {
                        g7dVar.L = false;
                        tncVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && tncVar.c0()) {
                    g7dVar.L = true;
                    tncVar.f0();
                    g7dVar.n();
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

    public okc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
