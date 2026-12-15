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
public final class hmc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public hmc(int i, qmc[] qmcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = qmcVarArr;
    }

    @Override
    public final void run() {
        zxc zxcVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i2 + 1, (qmc[]) obj);
                return;
            case 1:
                ((usc) obj).w.D0(i2);
                return;
            case 2:
                ouc oucVar = (ouc) obj;
                oucVar.G.setSignalBarCount(i2);
                ywc ywcVar = oucVar.w;
                if (i2 <= 1) {
                    if (ywcVar.W != 3) {
                        ywcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(ywcVar.I, 255);
                        ywcVar.P = ofInt;
                        ofInt.addUpdateListener(new wwc(ywcVar, (byte) 2));
                        ywcVar.P.setDuration(500L);
                        ywcVar.P.start();
                    }
                    oucVar.G.c(true);
                    return;
                }
                if (ywcVar.W != 2) {
                    ywcVar.W = 2;
                    ywcVar.c();
                    ValueAnimator valueAnimator = ywcVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        ywcVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(ywcVar.I, 0);
                    ywcVar.P = ofInt2;
                    ofInt2.addUpdateListener(new wwc(ywcVar, (byte) 0));
                    ywcVar.P.setDuration(500L);
                    ywcVar.P.start();
                }
                oucVar.G.c(false);
                return;
            case 3:
                zxc zxcVar2 = (zxc) obj;
                wxc wxcVar = zxcVar2.a;
                if (zxcVar2.s0) {
                    if (i2 == 0) {
                        String trim = wxcVar.n.trim();
                        if (!trim.isEmpty()) {
                            zf4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = wxcVar.b;
                            wxcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i3 = ChatActivityEnterView.U7;
                            chatActivityEnterView.K2(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = wxcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            zf4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = wxcVar.b;
                            wxcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i4 = ChatActivityEnterView.U7;
                            chatActivityEnterView2.K2(trim2, new uw1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (wxcVar.c == 3 && wxcVar.h != null && wxcVar.H != null) {
                            zf4.b("VoiceLive: review: back to the text before the style");
                            wxcVar.n = wxcVar.H;
                            wxcVar.H = null;
                            wxcVar.h.setStyleIcon(null);
                            wxcVar.h.setStyleLabel(null);
                            wxcVar.h.r(wxcVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (wxcVar.h != null && wxcVar.c == 2) {
                            String[] Q = DictationAsr.Q();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(fi6.M0(2131744896, null));
                            boolean A = DictationAsr.A();
                            if (A) {
                                i = 0;
                            }
                            int i5 = i;
                            for (int i6 = 0; i6 < Q.length; i6++) {
                                arrayList.add(xp3.t(Q[i6]));
                                if (!A && i5 < 0 && DictationAsr.E(Q[i6])) {
                                    i5 = i6 + 1;
                                }
                            }
                            rxc rxcVar = new rxc(wxcVar, Q, (byte) 1);
                            c cVar3 = wxcVar.b;
                            zxc zxcVar3 = wxcVar.h;
                            ArrayList x = wxc.x(Q, A, rxcVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(zxcVar3.T);
                                if (!rectF.isEmpty()) {
                                    xxc xxcVar = new xxc(zxcVar3, zxcVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + zxcVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + zxcVar3.getTop());
                                    xxcVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(xxcVar, layoutParams);
                                    xxcVar.post(new pu(cVar3, xxcVar, new pv2(zxcVar3), arrayList, x, i5, rxcVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = wxcVar.b;
                        if (wxcVar.c == 2) {
                            cVar4.e();
                            gw1 gw1Var = cVar4.a.E3;
                            if (gw1Var != null) {
                                gw1Var.presentFragment(new iya());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = zxcVar2.i1;
                        float f = rectF2.left;
                        float f2 = rectF2.top;
                        float f3 = zxcVar2.m1;
                        new RectF(f, f2 + f3, rectF2.right, rectF2.bottom + f3);
                        if (!wxcVar.n.trim().isEmpty() && (zxcVar = wxcVar.h) != null) {
                            c cVar5 = wxcVar.b;
                            pxc pxcVar = new pxc(wxcVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                zxcVar.l(rectF3);
                                xxc xxcVar2 = new xxc(zxcVar, zxcVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + zxcVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + zxcVar.getTop());
                                xxcVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(xxcVar2, layoutParams2);
                                xxcVar2.post(new sg7(cVar5, xxcVar2, new vv9(zxcVar, (byte) 20), pxcVar, zxcVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                b1d b1dVar = (b1d) obj;
                bm.f3(new g3c(b1dVar, i2, b1d.k(b1dVar.R, i2), (byte) 5));
                return;
            case 5:
                f2d f2dVar = (f2d) obj;
                if (f2dVar.r && !f2dVar.y && i2 == f2dVar.l0) {
                    f2dVar.postDelayed(f2dVar.m0, 500L);
                    return;
                }
                return;
            case 6:
                h3d h3dVar = (h3d) obj;
                ArrayList arrayList2 = h3dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) h3dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i7 = 0; i2 < arrayList2.size() && i7 < split.length; i7++) {
                            ((m5d) arrayList2.get(i2)).setText(split[i7]);
                            i2++;
                        }
                        h3dVar.e0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                r4d r4dVar = (r4d) obj;
                if (!r4dVar.r && i2 == r4dVar.K) {
                    r4dVar.M = false;
                    r4dVar.a.h3.O(true);
                    return;
                }
                return;
            case 8:
                b9d b9dVar = (b9d) obj;
                mpc mpcVar = b9dVar.a;
                if (i2 == -1) {
                    if (mpcVar.c0()) {
                        mpcVar.f0();
                        b9dVar.n();
                    }
                    b9dVar.K = false;
                    return;
                } else if (i2 == 1) {
                    if (b9dVar.L) {
                        b9dVar.L = false;
                        mpcVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && mpcVar.c0()) {
                    b9dVar.L = true;
                    mpcVar.f0();
                    b9dVar.n();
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

    public hmc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
