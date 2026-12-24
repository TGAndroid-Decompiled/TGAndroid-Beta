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
public final class tpc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public tpc(int i, cqc[] cqcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = cqcVarArr;
    }

    @Override
    public final void run() {
        t1d t1dVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i2 + 1, (cqc[]) obj);
                return;
            case 1:
                ((nwc) obj).w.E0(i2);
                return;
            case 2:
                hyc hycVar = (hyc) obj;
                hycVar.G.setSignalBarCount(i2);
                s0d s0dVar = hycVar.w;
                if (i2 <= 1) {
                    if (s0dVar.W != 3) {
                        s0dVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(s0dVar.I, 255);
                        s0dVar.P = ofInt;
                        ofInt.addUpdateListener(new q0d(s0dVar, (byte) 2));
                        s0dVar.P.setDuration(500L);
                        s0dVar.P.start();
                    }
                    hycVar.G.c(true);
                    return;
                }
                if (s0dVar.W != 2) {
                    s0dVar.W = 2;
                    s0dVar.c();
                    ValueAnimator valueAnimator = s0dVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        s0dVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(s0dVar.I, 0);
                    s0dVar.P = ofInt2;
                    ofInt2.addUpdateListener(new q0d(s0dVar, (byte) 0));
                    s0dVar.P.setDuration(500L);
                    s0dVar.P.start();
                }
                hycVar.G.c(false);
                return;
            case 3:
                t1d t1dVar2 = (t1d) obj;
                q1d q1dVar = t1dVar2.a;
                if (t1dVar2.s0) {
                    if (i2 == 0) {
                        String trim = q1dVar.n.trim();
                        if (!trim.isEmpty()) {
                            zf4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = q1dVar.b;
                            q1dVar.l("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i3 = ChatActivityEnterView.V7;
                            chatActivityEnterView.L2(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = q1dVar.n.trim();
                        if (!trim2.isEmpty()) {
                            zf4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = q1dVar.b;
                            q1dVar.l("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i4 = ChatActivityEnterView.V7;
                            chatActivityEnterView2.L2(trim2, new ow1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (q1dVar.c == 3 && q1dVar.h != null && q1dVar.K != null) {
                            zf4.b("VoiceLive: review: back to the text before the style");
                            q1dVar.n = q1dVar.K;
                            q1dVar.K = null;
                            q1dVar.h.setStyleIcon(null);
                            q1dVar.h.setStyleLabel(null);
                            q1dVar.h.r(q1dVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (q1dVar.h != null && q1dVar.c == 2) {
                            String[] c0 = DictationAsr.c0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(wi6.M0(2131744817, null));
                            boolean M = DictationAsr.M();
                            if (M) {
                                i = 0;
                            }
                            int i5 = i;
                            for (int i6 = 0; i6 < c0.length; i6++) {
                                arrayList.add(cq3.t(c0[i6]));
                                if (!M && i5 < 0 && DictationAsr.Q(c0[i6])) {
                                    i5 = i6 + 1;
                                }
                            }
                            k1d k1dVar = new k1d(q1dVar, c0, (byte) 1);
                            c cVar3 = q1dVar.b;
                            t1d t1dVar3 = q1dVar.h;
                            ArrayList z = q1d.z(c0, M, k1dVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(t1dVar3.T);
                                if (!rectF.isEmpty()) {
                                    r1d r1dVar = new r1d(t1dVar3, t1dVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + t1dVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + t1dVar3.getTop());
                                    r1dVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(r1dVar, layoutParams);
                                    r1dVar.post(new pu(cVar3, r1dVar, new d65(t1dVar3), arrayList, z, i5, k1dVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = q1dVar.b;
                        if (q1dVar.c == 2) {
                            cVar4.e();
                            zv1 zv1Var = cVar4.a.E3;
                            if (zv1Var != null) {
                                zv1Var.presentFragment(new m0b());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = t1dVar2.i1;
                        float f = rectF2.left;
                        float f2 = rectF2.top;
                        float f3 = t1dVar2.m1;
                        new RectF(f, f2 + f3, rectF2.right, rectF2.bottom + f3);
                        if (!q1dVar.n.trim().isEmpty() && (t1dVar = q1dVar.h) != null) {
                            c cVar5 = q1dVar.b;
                            j1d j1dVar = new j1d(q1dVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                t1dVar.l(rectF3);
                                r1d r1dVar2 = new r1d(t1dVar, t1dVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + t1dVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + t1dVar.getTop());
                                r1dVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(r1dVar2, layoutParams2);
                                r1dVar2.post(new di7(cVar5, r1dVar2, new vx9(t1dVar, (byte) 21), j1dVar, t1dVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                u4d u4dVar = (u4d) obj;
                bm.g3(new h6c(u4dVar, i2, u4d.k(u4dVar.R, i2), (byte) 6));
                return;
            case 5:
                y5d y5dVar = (y5d) obj;
                if (y5dVar.r && !y5dVar.y && i2 == y5dVar.l0) {
                    y5dVar.postDelayed(y5dVar.m0, 500L);
                    return;
                }
                return;
            case 6:
                b7d b7dVar = (b7d) obj;
                ArrayList arrayList2 = b7dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) b7dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i7 = 0; i2 < arrayList2.size() && i7 < split.length; i7++) {
                            ((h9d) arrayList2.get(i2)).setText(split[i7]);
                            i2++;
                        }
                        b7dVar.d0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                m8d m8dVar = (m8d) obj;
                if (!m8dVar.r && i2 == m8dVar.K) {
                    m8dVar.M = false;
                    m8dVar.a.g3.O(true);
                    return;
                }
                return;
            case 8:
                tcd tcdVar = (tcd) obj;
                ctc ctcVar = tcdVar.a;
                if (i2 == -1) {
                    if (ctcVar.c0()) {
                        ctcVar.f0();
                        tcdVar.n();
                    }
                    tcdVar.K = false;
                    return;
                } else if (i2 == 1) {
                    if (tcdVar.L) {
                        tcdVar.L = false;
                        ctcVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && ctcVar.c0()) {
                    tcdVar.L = true;
                    ctcVar.f0();
                    tcdVar.n();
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

    public tpc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
