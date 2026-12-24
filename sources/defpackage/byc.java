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
public final class byc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public byc(int i, kyc[] kycVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = kycVarArr;
    }

    @Override
    public final void run() {
        hbd hbdVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i2 + 1, (kyc[]) obj);
                return;
            case 1:
                ((y5d) obj).w.E0(i2);
                return;
            case 2:
                r7d r7dVar = (r7d) obj;
                r7dVar.J.setSignalBarCount(i2);
                gad gadVar = r7dVar.w;
                if (i2 <= 1) {
                    if (gadVar.c0 != 3) {
                        gadVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(gadVar.L, 255);
                        gadVar.S = ofInt;
                        ofInt.addUpdateListener(new ead(gadVar, (byte) 2));
                        gadVar.S.setDuration(500L);
                        gadVar.S.start();
                    }
                    r7dVar.J.c(true);
                    return;
                }
                if (gadVar.c0 != 2) {
                    gadVar.c0 = 2;
                    gadVar.c();
                    ValueAnimator valueAnimator = gadVar.S;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        gadVar.S.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(gadVar.L, 0);
                    gadVar.S = ofInt2;
                    ofInt2.addUpdateListener(new ead(gadVar, (byte) 0));
                    gadVar.S.setDuration(500L);
                    gadVar.S.start();
                }
                r7dVar.J.c(false);
                return;
            case 3:
                hbd hbdVar2 = (hbd) obj;
                ebd ebdVar = hbdVar2.a;
                if (hbdVar2.v0) {
                    if (i2 == 0) {
                        String trim = ebdVar.n.trim();
                        if (!trim.isEmpty()) {
                            tk4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = ebdVar.b;
                            ebdVar.j("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            chatActivityEnterView.p3(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = ebdVar.n.trim();
                        if (!trim2.isEmpty()) {
                            tk4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = ebdVar.b;
                            ebdVar.j("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.s9;
                            chatActivityEnterView2.p3(trim2, new my1(chatActivityEnterView2, (byte) 24));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (ebdVar.c == 3 && ebdVar.h != null && ebdVar.N != null) {
                            tk4.b("VoiceLive: review: back to the text before the style");
                            ebdVar.n = ebdVar.N;
                            ebdVar.N = null;
                            ebdVar.h.setStyleIcon(null);
                            ebdVar.h.setStyleLabel(null);
                            ebdVar.h.r(ebdVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (ebdVar.h != null && ebdVar.c == 2) {
                            String[] c0 = DictationAsr.c0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(xo6.M0(2131744786, null));
                            boolean M = DictationAsr.M();
                            if (M) {
                                i = 0;
                            }
                            int i3 = i;
                            for (int i4 = 0; i4 < c0.length; i4++) {
                                arrayList.add(ut3.t(c0[i4]));
                                if (!M && i3 < 0 && DictationAsr.Q(c0[i4])) {
                                    i3 = i4 + 1;
                                }
                            }
                            yad yadVar = new yad(ebdVar, c0, (byte) 1);
                            c cVar3 = ebdVar.b;
                            hbd hbdVar3 = ebdVar.h;
                            ArrayList z = ebd.z(c0, M, yadVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.H3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(hbdVar3.W);
                                if (!rectF.isEmpty()) {
                                    fbd fbdVar = new fbd(hbdVar3, hbdVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + hbdVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + hbdVar3.getTop());
                                    fbdVar.setAlpha(0.0f);
                                    chatActivityEnterView3.e2.addView(fbdVar, layoutParams);
                                    fbdVar.post(new rv(cVar3, fbdVar, new qb5(hbdVar3), arrayList, z, i3, yadVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = ebdVar.b;
                        if (ebdVar.c == 2) {
                            cVar4.e();
                            yx1 yx1Var = cVar4.a.H3;
                            if (yx1Var != null) {
                                yx1Var.presentFragment(new g8b());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = hbdVar2.l1;
                        float f3 = rectF2.left;
                        float f4 = rectF2.top;
                        float f5 = hbdVar2.p1;
                        new RectF(f3, f4 + f5, rectF2.right, rectF2.bottom + f5);
                        if (!ebdVar.n.trim().isEmpty() && (hbdVar = ebdVar.h) != null) {
                            c cVar5 = ebdVar.b;
                            xad xadVar = new xad(ebdVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                hbdVar.l(rectF3);
                                fbd fbdVar2 = new fbd(hbdVar, hbdVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + hbdVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + hbdVar.getTop());
                                fbdVar2.setAlpha(0.0f);
                                chatActivityEnterView4.e2.addView(fbdVar2, layoutParams2);
                                fbdVar2.post(new fo7(cVar5, fbdVar2, new n4a(hbdVar, (byte) 20), xadVar, hbdVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                ked kedVar = (ked) obj;
                cn.g3(new fec(kedVar, i2, ked.k(kedVar.R, i2), (byte) 7));
                return;
            case 5:
                ofd ofdVar = (ofd) obj;
                if (ofdVar.r && !ofdVar.y && i2 == ofdVar.o0) {
                    ofdVar.postDelayed(ofdVar.p0, 500L);
                    return;
                }
                return;
            case 6:
                pgd pgdVar = (pgd) obj;
                ArrayList arrayList2 = pgdVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) pgdVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i5 = 0; i2 < arrayList2.size() && i5 < split.length; i5++) {
                            ((wid) arrayList2.get(i2)).setText(split[i5]);
                            i2++;
                        }
                        pgdVar.k0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                cid cidVar = (cid) obj;
                if (!cidVar.r && i2 == cidVar.N) {
                    cidVar.P = false;
                    cidVar.a.j3.O(true);
                    return;
                }
                return;
            case 8:
                kmd kmdVar = (kmd) obj;
                m2d m2dVar = kmdVar.a;
                if (i2 == -1) {
                    if (m2dVar.c0()) {
                        m2dVar.f0();
                        kmdVar.n();
                    }
                    kmdVar.N = false;
                    return;
                } else if (i2 == 1) {
                    if (kmdVar.O) {
                        kmdVar.O = false;
                        m2dVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && m2dVar.c0()) {
                    kmdVar.O = true;
                    m2dVar.f0();
                    kmdVar.n();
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

    public byc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
