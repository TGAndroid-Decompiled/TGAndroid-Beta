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
public final class o1f implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public o1f(int i, ubf[] ubfVarArr) {
        this.a = (byte) 3;
        this.b = i;
        this.c = ubfVarArr;
    }

    @Override
    public final void run() {
        vof vofVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                h2f h2fVar = (h2f) obj;
                if (i2 == h2fVar.R1) {
                    if (h2fVar.N1) {
                        h2fVar.dismiss();
                        return;
                    }
                    a2f a2fVar = h2fVar.v1.f;
                    String str = h2fVar.u1;
                    h2fVar.t1 = str;
                    a2fVar.setText(h2f.H0(str, null, null));
                    return;
                }
                return;
            case 1:
                r2f r2fVar = (r2f) obj;
                r2fVar.V0();
                r2fVar.a2 = i2;
                h2f.P0(r2fVar.Z1);
                r2fVar.W0();
                return;
            case 2:
                a4f a4fVar = (a4f) obj;
                xa xaVar = a4fVar.a;
                if (xaVar != null) {
                    xaVar.k1(new oi(a4fVar, i2, (byte) 24));
                    return;
                }
                return;
            case 3:
                Utilities.v(i2 + 1, (ubf[]) obj);
                return;
            case 4:
                ((pjf) obj).w.E0(i2);
                return;
            case 5:
                jlf jlfVar = (jlf) obj;
                jlfVar.J.setSignalBarCount(i2);
                tnf tnfVar = jlfVar.w;
                if (i2 <= 1) {
                    if (tnfVar.c0 != 3) {
                        tnfVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(tnfVar.L, 255);
                        tnfVar.S = ofInt;
                        ofInt.addUpdateListener(new rnf(tnfVar, (byte) 2));
                        tnfVar.S.setDuration(500L);
                        tnfVar.S.start();
                    }
                    jlfVar.J.c(true);
                    return;
                }
                if (tnfVar.c0 != 2) {
                    tnfVar.c0 = 2;
                    tnfVar.c();
                    ValueAnimator valueAnimator = tnfVar.S;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        tnfVar.S.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(tnfVar.L, 0);
                    tnfVar.S = ofInt2;
                    ofInt2.addUpdateListener(new rnf(tnfVar, (byte) 0));
                    tnfVar.S.setDuration(500L);
                    tnfVar.S.start();
                }
                jlfVar.J.c(false);
                return;
            case 6:
                vof vofVar2 = (vof) obj;
                sof sofVar = vofVar2.a;
                if (vofVar2.v0) {
                    if (i2 == 0) {
                        String trim = sofVar.n.trim();
                        if (!trim.isEmpty()) {
                            ug4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = sofVar.b;
                            sofVar.f("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            chatActivityEnterView.p3(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = sofVar.n.trim();
                        if (!trim2.isEmpty()) {
                            ug4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = sofVar.b;
                            sofVar.f("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.s9;
                            chatActivityEnterView2.p3(trim2, new lw1(chatActivityEnterView2, (byte) 24));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (sofVar.c == 3 && sofVar.h != null && sofVar.N != null) {
                            ug4.b("VoiceLive: review: back to the text before the style");
                            sofVar.n = sofVar.N;
                            sofVar.N = null;
                            sofVar.h.setStyleIcon(null);
                            sofVar.h.setStyleLabel(null);
                            sofVar.h.r(sofVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (sofVar.h != null && sofVar.c == 2) {
                            String[] c0 = DictationAsr.c0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(fj6.M0(2131744756, null));
                            boolean M = DictationAsr.M();
                            if (M) {
                                i = 0;
                            }
                            int i3 = i;
                            for (int i4 = 0; i4 < c0.length; i4++) {
                                arrayList.add(nq3.s(c0[i4]));
                                if (!M && i3 < 0 && DictationAsr.Q(c0[i4])) {
                                    i3 = i4 + 1;
                                }
                            }
                            lof lofVar = new lof(sofVar, c0, (byte) 1);
                            c cVar3 = sofVar.b;
                            vof vofVar3 = sofVar.h;
                            ArrayList x = sof.x(c0, M, lofVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.H3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(vofVar3.W);
                                if (!rectF.isEmpty()) {
                                    tof tofVar = new tof(vofVar3, vofVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + vofVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + vofVar3.getTop());
                                    tofVar.setAlpha(0.0f);
                                    chatActivityEnterView3.e2.addView(tofVar, layoutParams);
                                    tofVar.post(new bv(cVar3, tofVar, new sw9(vofVar3, (byte) 19), arrayList, x, i3, lofVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = sofVar.b;
                        if (sofVar.c == 2) {
                            cVar4.e();
                            yv1 yv1Var = cVar4.a.H3;
                            if (yv1Var != null) {
                                yv1Var.presentFragment(new sya());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = vofVar2.l1;
                        float f3 = rectF2.left;
                        float f4 = rectF2.top;
                        float f5 = vofVar2.p1;
                        new RectF(f3, f4 + f5, rectF2.right, rectF2.bottom + f5);
                        if (!sofVar.n.trim().isEmpty() && (vofVar = sofVar.h) != null) {
                            c cVar5 = sofVar.b;
                            kof kofVar = new kof(sofVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                vofVar.l(rectF3);
                                tof tofVar2 = new tof(vofVar, vofVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + vofVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + vofVar.getTop());
                                tofVar2.setAlpha(0.0f);
                                chatActivityEnterView4.e2.addView(tofVar2, layoutParams2);
                                tofVar2.post(new yh7(cVar5, tofVar2, new oag(vofVar), kofVar, vofVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 7:
                yrf yrfVar = (yrf) obj;
                nm.h3(new mre(yrfVar, i2, yrf.k(yrfVar.R, i2), (byte) 8));
                return;
            case 8:
                btf btfVar = (btf) obj;
                if (btfVar.r && !btfVar.y && i2 == btfVar.o0) {
                    btfVar.postDelayed(btfVar.p0, 500L);
                    return;
                }
                return;
            case 9:
                euf eufVar = (euf) obj;
                ArrayList arrayList2 = eufVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) eufVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i5 = 0; i2 < arrayList2.size() && i5 < split.length; i5++) {
                            ((jwf) arrayList2.get(i2)).setText(split[i5]);
                            i2++;
                        }
                        eufVar.l0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 10:
                pvf pvfVar = (pvf) obj;
                if (!pvfVar.r && i2 == pvfVar.N) {
                    pvfVar.P = false;
                    pvfVar.a.j3.O(true);
                    return;
                }
                return;
            case 11:
                vzf vzfVar = (vzf) obj;
                yff yffVar = vzfVar.a;
                if (i2 == -1) {
                    if (yffVar.c0()) {
                        yffVar.f0();
                        vzfVar.n();
                    }
                    vzfVar.N = false;
                    return;
                } else if (i2 == 1) {
                    if (vzfVar.O) {
                        vzfVar.O = false;
                        yffVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && yffVar.c0()) {
                    vzfVar.O = true;
                    yffVar.f0();
                    vzfVar.n();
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

    public o1f(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
