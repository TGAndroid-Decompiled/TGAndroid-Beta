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
public final class pvc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public pvc(int i, yvc[] yvcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = yvcVarArr;
    }

    @Override
    public final void run() {
        v8d v8dVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i2 + 1, (yvc[]) obj);
                return;
            case 1:
                ((o3d) obj).w.E0(i2);
                return;
            case 2:
                i5d i5dVar = (i5d) obj;
                i5dVar.J.setSignalBarCount(i2);
                u7d u7dVar = i5dVar.w;
                if (i2 <= 1) {
                    if (u7dVar.c0 != 3) {
                        u7dVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(u7dVar.L, 255);
                        u7dVar.S = ofInt;
                        ofInt.addUpdateListener(new s7d(u7dVar, (byte) 2));
                        u7dVar.S.setDuration(500L);
                        u7dVar.S.start();
                    }
                    i5dVar.J.c(true);
                    return;
                }
                if (u7dVar.c0 != 2) {
                    u7dVar.c0 = 2;
                    u7dVar.c();
                    ValueAnimator valueAnimator = u7dVar.S;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        u7dVar.S.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(u7dVar.L, 0);
                    u7dVar.S = ofInt2;
                    ofInt2.addUpdateListener(new s7d(u7dVar, (byte) 0));
                    u7dVar.S.setDuration(500L);
                    u7dVar.S.start();
                }
                i5dVar.J.c(false);
                return;
            case 3:
                v8d v8dVar2 = (v8d) obj;
                s8d s8dVar = v8dVar2.a;
                if (v8dVar2.v0) {
                    if (i2 == 0) {
                        String trim = s8dVar.n.trim();
                        if (!trim.isEmpty()) {
                            pj4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = s8dVar.b;
                            s8dVar.j("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.j9;
                            chatActivityEnterView.j3(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = s8dVar.n.trim();
                        if (!trim2.isEmpty()) {
                            pj4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = s8dVar.b;
                            s8dVar.j("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.j9;
                            chatActivityEnterView2.j3(trim2, new ox1(chatActivityEnterView2, (byte) 22));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (s8dVar.c == 3 && s8dVar.h != null && s8dVar.N != null) {
                            pj4.b("VoiceLive: review: back to the text before the style");
                            s8dVar.n = s8dVar.N;
                            s8dVar.N = null;
                            s8dVar.h.setStyleIcon(null);
                            s8dVar.h.setStyleLabel(null);
                            s8dVar.h.r(s8dVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (s8dVar.h != null && s8dVar.c == 2) {
                            String[] S = DictationAsr.S();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(on6.M0(2131744860, null));
                            boolean C = DictationAsr.C();
                            if (C) {
                                i = 0;
                            }
                            int i3 = i;
                            for (int i4 = 0; i4 < S.length; i4++) {
                                arrayList.add(ns3.t(S[i4]));
                                if (!C && i3 < 0 && DictationAsr.G(S[i4])) {
                                    i3 = i4 + 1;
                                }
                            }
                            m8d m8dVar = new m8d(s8dVar, S, (byte) 1);
                            c cVar3 = s8dVar.b;
                            v8d v8dVar3 = s8dVar.h;
                            ArrayList z = s8d.z(S, C, m8dVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.H3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(v8dVar3.W);
                                if (!rectF.isEmpty()) {
                                    t8d t8dVar = new t8d(v8dVar3, v8dVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + v8dVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + v8dVar3.getTop());
                                    t8dVar.setAlpha(0.0f);
                                    chatActivityEnterView3.e2.addView(t8dVar, layoutParams);
                                    t8dVar.post(new ru(cVar3, t8dVar, new ha5(v8dVar3), arrayList, z, i3, m8dVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = s8dVar.b;
                        if (s8dVar.c == 2) {
                            cVar4.e();
                            zw1 zw1Var = cVar4.a.H3;
                            if (zw1Var != null) {
                                zw1Var.presentFragment(new k6b());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = v8dVar2.l1;
                        float f3 = rectF2.left;
                        float f4 = rectF2.top;
                        float f5 = v8dVar2.p1;
                        new RectF(f3, f4 + f5, rectF2.right, rectF2.bottom + f5);
                        if (!s8dVar.n.trim().isEmpty() && (v8dVar = s8dVar.h) != null) {
                            c cVar5 = s8dVar.b;
                            l8d l8dVar = new l8d(s8dVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                v8dVar.l(rectF3);
                                t8d t8dVar2 = new t8d(v8dVar, v8dVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + v8dVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + v8dVar.getTop());
                                t8dVar2.setAlpha(0.0f);
                                chatActivityEnterView4.e2.addView(t8dVar2, layoutParams2);
                                t8dVar2.post(new nm7(cVar5, t8dVar2, new y2a(v8dVar, (byte) 20), l8dVar, v8dVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                xbd xbdVar = (xbd) obj;
                cm.f3(new xac(xbdVar, i2, xbd.k(xbdVar.R, i2), (byte) 7));
                return;
            case 5:
                add addVar = (add) obj;
                if (addVar.r && !addVar.y && i2 == addVar.o0) {
                    addVar.postDelayed(addVar.p0, 500L);
                    return;
                }
                return;
            case 6:
                ced cedVar = (ced) obj;
                ArrayList arrayList2 = cedVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) cedVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i5 = 0; i2 < arrayList2.size() && i5 < split.length; i5++) {
                            ((igd) arrayList2.get(i2)).setText(split[i5]);
                            i2++;
                        }
                        cedVar.k0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                nfd nfdVar = (nfd) obj;
                if (!nfdVar.r && i2 == nfdVar.N) {
                    nfdVar.P = false;
                    nfdVar.a.k3.O(true);
                    return;
                }
                return;
            case 8:
                vjd vjdVar = (vjd) obj;
                b0d b0dVar = vjdVar.a;
                if (i2 == -1) {
                    if (b0dVar.c0()) {
                        b0dVar.f0();
                        vjdVar.n();
                    }
                    vjdVar.N = false;
                    return;
                } else if (i2 == 1) {
                    if (vjdVar.O) {
                        vjdVar.O = false;
                        b0dVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && b0dVar.c0()) {
                    vjdVar.O = true;
                    b0dVar.f0();
                    vjdVar.n();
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

    public pvc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
