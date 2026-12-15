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
public final class qmc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public qmc(int i, zmc[] zmcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = zmcVarArr;
    }

    @Override
    public final void run() {
        kyc kycVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i2 + 1, (zmc[]) obj);
                return;
            case 1:
                ((etc) obj).w.D0(i2);
                return;
            case 2:
                yuc yucVar = (yuc) obj;
                yucVar.G.setSignalBarCount(i2);
                jxc jxcVar = yucVar.w;
                if (i2 <= 1) {
                    if (jxcVar.W != 3) {
                        jxcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(jxcVar.I, 255);
                        jxcVar.P = ofInt;
                        ofInt.addUpdateListener(new hxc(jxcVar, (byte) 2));
                        jxcVar.P.setDuration(500L);
                        jxcVar.P.start();
                    }
                    yucVar.G.c(true);
                    return;
                }
                if (jxcVar.W != 2) {
                    jxcVar.W = 2;
                    jxcVar.c();
                    ValueAnimator valueAnimator = jxcVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        jxcVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(jxcVar.I, 0);
                    jxcVar.P = ofInt2;
                    ofInt2.addUpdateListener(new hxc(jxcVar, (byte) 0));
                    jxcVar.P.setDuration(500L);
                    jxcVar.P.start();
                }
                yucVar.G.c(false);
                return;
            case 3:
                kyc kycVar2 = (kyc) obj;
                hyc hycVar = kycVar2.a;
                if (kycVar2.s0) {
                    if (i2 == 0) {
                        String trim = hycVar.n.trim();
                        if (!trim.isEmpty()) {
                            cg4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = hycVar.b;
                            hycVar.j("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i3 = ChatActivityEnterView.U7;
                            chatActivityEnterView.K2(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = hycVar.n.trim();
                        if (!trim2.isEmpty()) {
                            cg4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = hycVar.b;
                            hycVar.j("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i4 = ChatActivityEnterView.U7;
                            chatActivityEnterView2.K2(trim2, new vw1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (hycVar.c == 3 && hycVar.h != null && hycVar.K != null) {
                            cg4.b("VoiceLive: review: back to the text before the style");
                            hycVar.n = hycVar.K;
                            hycVar.K = null;
                            hycVar.h.setStyleIcon(null);
                            hycVar.h.setStyleLabel(null);
                            hycVar.h.r(hycVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (hycVar.h != null && hycVar.c == 2) {
                            String[] S = DictationAsr.S();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(ii6.M0(2131744896, null));
                            boolean C = DictationAsr.C();
                            if (C) {
                                i = 0;
                            }
                            int i5 = i;
                            for (int i6 = 0; i6 < S.length; i6++) {
                                arrayList.add(zp3.t(S[i6]));
                                if (!C && i5 < 0 && DictationAsr.G(S[i6])) {
                                    i5 = i6 + 1;
                                }
                            }
                            byc bycVar = new byc(hycVar, S, (byte) 1);
                            c cVar3 = hycVar.b;
                            kyc kycVar3 = hycVar.h;
                            ArrayList z = hyc.z(S, C, bycVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(kycVar3.T);
                                if (!rectF.isEmpty()) {
                                    iyc iycVar = new iyc(kycVar3, kycVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + kycVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + kycVar3.getTop());
                                    iycVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(iycVar, layoutParams);
                                    iycVar.post(new pu(cVar3, iycVar, new pv2(kycVar3), arrayList, z, i5, bycVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = hycVar.b;
                        if (hycVar.c == 2) {
                            cVar4.e();
                            gw1 gw1Var = cVar4.a.E3;
                            if (gw1Var != null) {
                                gw1Var.presentFragment(new mya());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = kycVar2.i1;
                        float f = rectF2.left;
                        float f2 = rectF2.top;
                        float f3 = kycVar2.m1;
                        new RectF(f, f2 + f3, rectF2.right, rectF2.bottom + f3);
                        if (!hycVar.n.trim().isEmpty() && (kycVar = hycVar.h) != null) {
                            c cVar5 = hycVar.b;
                            ayc aycVar = new ayc(hycVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                kycVar.l(rectF3);
                                iyc iycVar2 = new iyc(kycVar, kycVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + kycVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + kycVar.getTop());
                                iycVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(iycVar2, layoutParams2);
                                iycVar2.post(new wg7(cVar5, iycVar2, new zv9(kycVar, (byte) 20), aycVar, kycVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                m1d m1dVar = (m1d) obj;
                bm.f3(new m2c(m1dVar, i2, m1d.k(m1dVar.R, i2), (byte) 6));
                return;
            case 5:
                q2d q2dVar = (q2d) obj;
                if (q2dVar.r && !q2dVar.y && i2 == q2dVar.l0) {
                    q2dVar.postDelayed(q2dVar.m0, 500L);
                    return;
                }
                return;
            case 6:
                t3d t3dVar = (t3d) obj;
                ArrayList arrayList2 = t3dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) t3dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i7 = 0; i2 < arrayList2.size() && i7 < split.length; i7++) {
                            ((y5d) arrayList2.get(i2)).setText(split[i7]);
                            i2++;
                        }
                        t3dVar.e0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                d5d d5dVar = (d5d) obj;
                if (!d5dVar.r && i2 == d5dVar.K) {
                    d5dVar.M = false;
                    d5dVar.a.h3.O(true);
                    return;
                }
                return;
            case 8:
                m9d m9dVar = (m9d) obj;
                vpc vpcVar = m9dVar.a;
                if (i2 == -1) {
                    if (vpcVar.c0()) {
                        vpcVar.f0();
                        m9dVar.n();
                    }
                    m9dVar.K = false;
                    return;
                } else if (i2 == 1) {
                    if (m9dVar.L) {
                        m9dVar.L = false;
                        vpcVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && vpcVar.c0()) {
                    m9dVar.L = true;
                    vpcVar.f0();
                    m9dVar.n();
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

    public qmc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
