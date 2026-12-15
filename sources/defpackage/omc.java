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
public final class omc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public omc(int i, xmc[] xmcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = xmcVarArr;
    }

    @Override
    public final void run() {
        iyc iycVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i2 + 1, (xmc[]) obj);
                return;
            case 1:
                ((ctc) obj).w.D0(i2);
                return;
            case 2:
                wuc wucVar = (wuc) obj;
                wucVar.G.setSignalBarCount(i2);
                gxc gxcVar = wucVar.w;
                if (i2 <= 1) {
                    if (gxcVar.W != 3) {
                        gxcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(gxcVar.I, 255);
                        gxcVar.P = ofInt;
                        ofInt.addUpdateListener(new exc(gxcVar, (byte) 2));
                        gxcVar.P.setDuration(500L);
                        gxcVar.P.start();
                    }
                    wucVar.G.c(true);
                    return;
                }
                if (gxcVar.W != 2) {
                    gxcVar.W = 2;
                    gxcVar.c();
                    ValueAnimator valueAnimator = gxcVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        gxcVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(gxcVar.I, 0);
                    gxcVar.P = ofInt2;
                    ofInt2.addUpdateListener(new exc(gxcVar, (byte) 0));
                    gxcVar.P.setDuration(500L);
                    gxcVar.P.start();
                }
                wucVar.G.c(false);
                return;
            case 3:
                iyc iycVar2 = (iyc) obj;
                fyc fycVar = iycVar2.a;
                if (iycVar2.s0) {
                    if (i2 == 0) {
                        String trim = fycVar.n.trim();
                        if (!trim.isEmpty()) {
                            bg4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = fycVar.b;
                            fycVar.j("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i3 = ChatActivityEnterView.U7;
                            chatActivityEnterView.K2(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = fycVar.n.trim();
                        if (!trim2.isEmpty()) {
                            bg4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = fycVar.b;
                            fycVar.j("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i4 = ChatActivityEnterView.U7;
                            chatActivityEnterView2.K2(trim2, new vw1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (fycVar.c == 3 && fycVar.h != null && fycVar.K != null) {
                            bg4.b("VoiceLive: review: back to the text before the style");
                            fycVar.n = fycVar.K;
                            fycVar.K = null;
                            fycVar.h.setStyleIcon(null);
                            fycVar.h.setStyleLabel(null);
                            fycVar.h.r(fycVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (fycVar.h != null && fycVar.c == 2) {
                            String[] R = DictationAsr.R();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(hi6.M0(2131744896, null));
                            boolean B = DictationAsr.B();
                            if (B) {
                                i = 0;
                            }
                            int i5 = i;
                            for (int i6 = 0; i6 < R.length; i6++) {
                                arrayList.add(zp3.t(R[i6]));
                                if (!B && i5 < 0 && DictationAsr.F(R[i6])) {
                                    i5 = i6 + 1;
                                }
                            }
                            zxc zxcVar = new zxc(fycVar, R, (byte) 1);
                            c cVar3 = fycVar.b;
                            iyc iycVar3 = fycVar.h;
                            ArrayList z = fyc.z(R, B, zxcVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(iycVar3.T);
                                if (!rectF.isEmpty()) {
                                    gyc gycVar = new gyc(iycVar3, iycVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + iycVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + iycVar3.getTop());
                                    gycVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(gycVar, layoutParams);
                                    gycVar.post(new pu(cVar3, gycVar, new pv2(iycVar3), arrayList, z, i5, zxcVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = fycVar.b;
                        if (fycVar.c == 2) {
                            cVar4.e();
                            gw1 gw1Var = cVar4.a.E3;
                            if (gw1Var != null) {
                                gw1Var.presentFragment(new lya());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = iycVar2.i1;
                        float f = rectF2.left;
                        float f2 = rectF2.top;
                        float f3 = iycVar2.m1;
                        new RectF(f, f2 + f3, rectF2.right, rectF2.bottom + f3);
                        if (!fycVar.n.trim().isEmpty() && (iycVar = fycVar.h) != null) {
                            c cVar5 = fycVar.b;
                            yxc yxcVar = new yxc(fycVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                iycVar.l(rectF3);
                                gyc gycVar2 = new gyc(iycVar, iycVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + iycVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + iycVar.getTop());
                                gycVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(gycVar2, layoutParams2);
                                gycVar2.post(new vg7(cVar5, gycVar2, new yv9(iycVar, (byte) 20), yxcVar, iycVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                k1d k1dVar = (k1d) obj;
                bm.f3(new k2c(k1dVar, i2, k1d.k(k1dVar.R, i2), (byte) 6));
                return;
            case 5:
                o2d o2dVar = (o2d) obj;
                if (o2dVar.r && !o2dVar.y && i2 == o2dVar.l0) {
                    o2dVar.postDelayed(o2dVar.m0, 500L);
                    return;
                }
                return;
            case 6:
                r3d r3dVar = (r3d) obj;
                ArrayList arrayList2 = r3dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) r3dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i7 = 0; i2 < arrayList2.size() && i7 < split.length; i7++) {
                            ((w5d) arrayList2.get(i2)).setText(split[i7]);
                            i2++;
                        }
                        r3dVar.e0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                b5d b5dVar = (b5d) obj;
                if (!b5dVar.r && i2 == b5dVar.K) {
                    b5dVar.M = false;
                    b5dVar.a.h3.O(true);
                    return;
                }
                return;
            case 8:
                k9d k9dVar = (k9d) obj;
                tpc tpcVar = k9dVar.a;
                if (i2 == -1) {
                    if (tpcVar.c0()) {
                        tpcVar.f0();
                        k9dVar.n();
                    }
                    k9dVar.K = false;
                    return;
                } else if (i2 == 1) {
                    if (k9dVar.L) {
                        k9dVar.L = false;
                        tpcVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && tpcVar.c0()) {
                    k9dVar.L = true;
                    tpcVar.f0();
                    k9dVar.n();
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

    public omc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
