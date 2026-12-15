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
public final class tmc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public tmc(int i, cnc[] cncVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = cncVarArr;
    }

    @Override
    public final void run() {
        myc mycVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i2 + 1, (cnc[]) obj);
                return;
            case 1:
                ((gtc) obj).w.D0(i2);
                return;
            case 2:
                avc avcVar = (avc) obj;
                avcVar.G.setSignalBarCount(i2);
                lxc lxcVar = avcVar.w;
                if (i2 <= 1) {
                    if (lxcVar.W != 3) {
                        lxcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(lxcVar.I, 255);
                        lxcVar.P = ofInt;
                        ofInt.addUpdateListener(new jxc(lxcVar, (byte) 2));
                        lxcVar.P.setDuration(500L);
                        lxcVar.P.start();
                    }
                    avcVar.G.c(true);
                    return;
                }
                if (lxcVar.W != 2) {
                    lxcVar.W = 2;
                    lxcVar.c();
                    ValueAnimator valueAnimator = lxcVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        lxcVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(lxcVar.I, 0);
                    lxcVar.P = ofInt2;
                    ofInt2.addUpdateListener(new jxc(lxcVar, (byte) 0));
                    lxcVar.P.setDuration(500L);
                    lxcVar.P.start();
                }
                avcVar.G.c(false);
                return;
            case 3:
                myc mycVar2 = (myc) obj;
                jyc jycVar = mycVar2.a;
                if (mycVar2.s0) {
                    if (i2 == 0) {
                        String trim = jycVar.n.trim();
                        if (!trim.isEmpty()) {
                            cg4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = jycVar.b;
                            jycVar.j("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i3 = ChatActivityEnterView.U7;
                            chatActivityEnterView.K2(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = jycVar.n.trim();
                        if (!trim2.isEmpty()) {
                            cg4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = jycVar.b;
                            jycVar.j("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i4 = ChatActivityEnterView.U7;
                            chatActivityEnterView2.K2(trim2, new vw1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (jycVar.c == 3 && jycVar.h != null && jycVar.K != null) {
                            cg4.b("VoiceLive: review: back to the text before the style");
                            jycVar.n = jycVar.K;
                            jycVar.K = null;
                            jycVar.h.setStyleIcon(null);
                            jycVar.h.setStyleLabel(null);
                            jycVar.h.r(jycVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (jycVar.h != null && jycVar.c == 2) {
                            String[] S = DictationAsr.S();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(ki6.M0(2131744896, null));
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
                            dyc dycVar = new dyc(jycVar, S, (byte) 1);
                            c cVar3 = jycVar.b;
                            myc mycVar3 = jycVar.h;
                            ArrayList z = jyc.z(S, C, dycVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(mycVar3.T);
                                if (!rectF.isEmpty()) {
                                    kyc kycVar = new kyc(mycVar3, mycVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + mycVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + mycVar3.getTop());
                                    kycVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(kycVar, layoutParams);
                                    kycVar.post(new pu(cVar3, kycVar, new pv2(mycVar3), arrayList, z, i5, dycVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = jycVar.b;
                        if (jycVar.c == 2) {
                            cVar4.e();
                            gw1 gw1Var = cVar4.a.E3;
                            if (gw1Var != null) {
                                gw1Var.presentFragment(new oya());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = mycVar2.i1;
                        float f = rectF2.left;
                        float f2 = rectF2.top;
                        float f3 = mycVar2.m1;
                        new RectF(f, f2 + f3, rectF2.right, rectF2.bottom + f3);
                        if (!jycVar.n.trim().isEmpty() && (mycVar = jycVar.h) != null) {
                            c cVar5 = jycVar.b;
                            cyc cycVar = new cyc(jycVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                mycVar.l(rectF3);
                                kyc kycVar2 = new kyc(mycVar, mycVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + mycVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + mycVar.getTop());
                                kycVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(kycVar2, layoutParams2);
                                kycVar2.post(new yg7(cVar5, kycVar2, new bw9(mycVar, (byte) 20), cycVar, mycVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                o1d o1dVar = (o1d) obj;
                bm.f3(new o2c(o1dVar, i2, o1d.k(o1dVar.R, i2), (byte) 6));
                return;
            case 5:
                t2d t2dVar = (t2d) obj;
                if (t2dVar.r && !t2dVar.y && i2 == t2dVar.l0) {
                    t2dVar.postDelayed(t2dVar.m0, 500L);
                    return;
                }
                return;
            case 6:
                v3d v3dVar = (v3d) obj;
                ArrayList arrayList2 = v3dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) v3dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i7 = 0; i2 < arrayList2.size() && i7 < split.length; i7++) {
                            ((a6d) arrayList2.get(i2)).setText(split[i7]);
                            i2++;
                        }
                        v3dVar.e0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                f5d f5dVar = (f5d) obj;
                if (!f5dVar.r && i2 == f5dVar.K) {
                    f5dVar.M = false;
                    f5dVar.a.h3.O(true);
                    return;
                }
                return;
            case 8:
                o9d o9dVar = (o9d) obj;
                xpc xpcVar = o9dVar.a;
                if (i2 == -1) {
                    if (xpcVar.c0()) {
                        xpcVar.f0();
                        o9dVar.n();
                    }
                    o9dVar.K = false;
                    return;
                } else if (i2 == 1) {
                    if (o9dVar.L) {
                        o9dVar.L = false;
                        xpcVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && xpcVar.c0()) {
                    o9dVar.L = true;
                    xpcVar.f0();
                    o9dVar.n();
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

    public tmc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
