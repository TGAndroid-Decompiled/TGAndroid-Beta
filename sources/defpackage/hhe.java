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
public final class hhe implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public hhe(int i, qhe[] qheVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = qheVarArr;
    }

    @Override
    public final void run() {
        oue oueVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i2 + 1, (qhe[]) obj);
                return;
            case 1:
                ((epe) obj).w.E0(i2);
                return;
            case 2:
                yqe yqeVar = (yqe) obj;
                yqeVar.J.setSignalBarCount(i2);
                mte mteVar = yqeVar.w;
                if (i2 <= 1) {
                    if (mteVar.c0 != 3) {
                        mteVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(mteVar.L, 255);
                        mteVar.S = ofInt;
                        ofInt.addUpdateListener(new kte(mteVar, (byte) 2));
                        mteVar.S.setDuration(500L);
                        mteVar.S.start();
                    }
                    yqeVar.J.c(true);
                    return;
                }
                if (mteVar.c0 != 2) {
                    mteVar.c0 = 2;
                    mteVar.c();
                    ValueAnimator valueAnimator = mteVar.S;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        mteVar.S.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(mteVar.L, 0);
                    mteVar.S = ofInt2;
                    ofInt2.addUpdateListener(new kte(mteVar, (byte) 0));
                    mteVar.S.setDuration(500L);
                    mteVar.S.start();
                }
                yqeVar.J.c(false);
                return;
            case 3:
                oue oueVar2 = (oue) obj;
                lue lueVar = oueVar2.a;
                if (oueVar2.v0) {
                    if (i2 == 0) {
                        String trim = lueVar.n.trim();
                        if (!trim.isEmpty()) {
                            mk4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = lueVar.b;
                            lueVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            chatActivityEnterView.p3(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = lueVar.n.trim();
                        if (!trim2.isEmpty()) {
                            mk4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = lueVar.b;
                            lueVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.s9;
                            chatActivityEnterView2.p3(trim2, new fy1(chatActivityEnterView2, (byte) 24));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (lueVar.c == 3 && lueVar.h != null && lueVar.N != null) {
                            mk4.b("VoiceLive: review: back to the text before the style");
                            lueVar.n = lueVar.N;
                            lueVar.N = null;
                            lueVar.h.setStyleIcon(null);
                            lueVar.h.setStyleLabel(null);
                            lueVar.h.r(lueVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (lueVar.h != null && lueVar.c == 2) {
                            String[] c0 = DictationAsr.c0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(qo6.M0(2131744789, null));
                            boolean M = DictationAsr.M();
                            if (M) {
                                i = 0;
                            }
                            int i3 = i;
                            for (int i4 = 0; i4 < c0.length; i4++) {
                                arrayList.add(nt3.t(c0[i4]));
                                if (!M && i3 < 0 && DictationAsr.Q(c0[i4])) {
                                    i3 = i4 + 1;
                                }
                            }
                            eue eueVar = new eue(lueVar, c0, (byte) 1);
                            c cVar3 = lueVar.b;
                            oue oueVar3 = lueVar.h;
                            ArrayList z = lue.z(c0, M, eueVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.H3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(oueVar3.W);
                                if (!rectF.isEmpty()) {
                                    mue mueVar = new mue(oueVar3, oueVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + oueVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + oueVar3.getTop());
                                    mueVar.setAlpha(0.0f);
                                    chatActivityEnterView3.e2.addView(mueVar, layoutParams);
                                    mueVar.post(new pv(cVar3, mueVar, new kb5(oueVar3), arrayList, z, i3, eueVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = lueVar.b;
                        if (lueVar.c == 2) {
                            cVar4.e();
                            rx1 rx1Var = cVar4.a.H3;
                            if (rx1Var != null) {
                                rx1Var.presentFragment(new z7b());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = oueVar2.l1;
                        float f3 = rectF2.left;
                        float f4 = rectF2.top;
                        float f5 = oueVar2.p1;
                        new RectF(f3, f4 + f5, rectF2.right, rectF2.bottom + f5);
                        if (!lueVar.n.trim().isEmpty() && (oueVar = lueVar.h) != null) {
                            c cVar5 = lueVar.b;
                            due dueVar = new due(lueVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                oueVar.l(rectF3);
                                mue mueVar2 = new mue(oueVar, oueVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + oueVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + oueVar.getTop());
                                mueVar2.setAlpha(0.0f);
                                chatActivityEnterView4.e2.addView(mueVar2, layoutParams2);
                                mueVar2.post(new yn7(cVar5, mueVar2, new g4a(oueVar, (byte) 20), dueVar, oueVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                rxe rxeVar = (rxe) obj;
                an.h3(new uud(rxeVar, i2, rxe.k(rxeVar.R, i2), (byte) 9));
                return;
            case 5:
                vye vyeVar = (vye) obj;
                if (vyeVar.r && !vyeVar.y && i2 == vyeVar.o0) {
                    vyeVar.postDelayed(vyeVar.p0, 500L);
                    return;
                }
                return;
            case 6:
                yze yzeVar = (yze) obj;
                ArrayList arrayList2 = yzeVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) yzeVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i5 = 0; i2 < arrayList2.size() && i5 < split.length; i5++) {
                            ((e2f) arrayList2.get(i2)).setText(split[i5]);
                            i2++;
                        }
                        yzeVar.l0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                k1f k1fVar = (k1f) obj;
                if (!k1fVar.r && i2 == k1fVar.N) {
                    k1fVar.P = false;
                    k1fVar.a.j3.O(true);
                    return;
                }
                return;
            case 8:
                p5f p5fVar = (p5f) obj;
                rle rleVar = p5fVar.a;
                if (i2 == -1) {
                    if (rleVar.c0()) {
                        rleVar.f0();
                        p5fVar.n();
                    }
                    p5fVar.N = false;
                    return;
                } else if (i2 == 1) {
                    if (p5fVar.O) {
                        p5fVar.O = false;
                        rleVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && rleVar.c0()) {
                    p5fVar.O = true;
                    rleVar.f0();
                    p5fVar.n();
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

    public hhe(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
