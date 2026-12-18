package defpackage;

import android.net.Uri;
import android.transition.TransitionManager;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.VoIPFeedbackActivity;
import org.telegram.ui.VoIPPermissionActivity;
import org.webrtc.VideoFileRenderer;
public final class noc implements Runnable {
    public final byte a;
    public final Object b;

    public noc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        pp4 pp4Var = (pp4) this.b;
        Map map = null;
        ((AtomicReference) pp4Var.c).set(null);
        synchronized (pp4Var) {
            if (((AtomicMarkableReference) pp4Var.b).isMarked()) {
                map = ((o96) ((AtomicMarkableReference) pp4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) pp4Var.b;
                atomicMarkableReference.set((o96) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            nu2 nu2Var = (nu2) pp4Var.d;
            ((as7) nu2Var.a).h((String) nu2Var.c, map, pp4Var.a);
        }
    }

    @Override
    public final void run() {
        boolean z = true;
        String str = null;
        switch (this.a) {
            case 0:
                ((poc) this.b).requestLayout();
                return;
            case 1:
                ((xqc) this.b).f();
                return;
            case 2:
                yrc yrcVar = ((zrc) this.b).a;
                if (yrcVar != null) {
                    yrcVar.a();
                    return;
                }
                return;
            case 3:
                UndoView undoView = (UndoView) this.b;
                int i = UndoView.m0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                int i2 = wsc.W1;
                ((wsc) this.b).T0();
                return;
            case 5:
                ((htc) this.b).invalidateSelf();
                return;
            case 6:
                nu2 nu2Var = (nu2) this.b;
                synchronized (((AtomicMarkableReference) nu2Var.h)) {
                    if (((AtomicMarkableReference) nu2Var.h).isMarked()) {
                        str = (String) ((AtomicMarkableReference) nu2Var.h).getReference();
                        ((AtomicMarkableReference) nu2Var.h).set(str, false);
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    ((as7) nu2Var.a).i((String) nu2Var.c, str);
                    return;
                }
                return;
            case 7:
                a();
                return;
            case 8:
                ((pd4) this.b).dismiss();
                return;
            case 9:
                ((zuc) this.b).finishFragment();
                return;
            case 10:
                gn4 gn4Var = ((xxc) this.b).b;
                if (gn4Var != null) {
                    gn4Var.b(false, true, false);
                    return;
                }
                return;
            case 11:
                VideoFileRenderer.b((VideoFileRenderer) this.b);
                return;
            case 12:
                ((yyc) this.b).c();
                return;
            case 13:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 14:
                kzc kzcVar = (kzc) this.b;
                int i3 = kzc.k0;
                if (kzcVar.W != null) {
                    kzcVar.W = null;
                    kzcVar.b();
                    z16 z16Var = kzcVar.a0;
                    kzcVar.a0 = null;
                    if (z16Var != null) {
                        z16Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((ozc) this.b).setOpen(false);
                return;
            case 16:
                b0d b0dVar = (b0d) this.b;
                vc4 vc4Var = b0dVar.d;
                if (vc4Var != null) {
                    vc4Var.T0(b0dVar.n);
                    b0dVar.d.v1(b0dVar.n);
                    ArrayList arrayList = b0dVar.R;
                    if (arrayList != null) {
                        b0dVar.j0(arrayList, b0dVar.S);
                    } else {
                        boolean z2 = b0dVar.Z;
                        Uri uri = b0dVar.V;
                        String str2 = b0dVar.X;
                        if (z2) {
                            b0dVar.k0(uri, str2, b0dVar.W, b0dVar.Y);
                        } else {
                            b0dVar.i0(uri, str2);
                        }
                    }
                    b0dVar.g0();
                    return;
                }
                return;
            case 17:
                b0d b0dVar2 = (b0d) ((h2a) this.b).f;
                b0dVar2.f0.removeCallbacksAndMessages(null);
                b0dVar2.O.B(false, null);
                return;
            case 18:
                ((k0d) this.b).g = false;
                return;
            case 19:
                ((s0d) this.b).a();
                return;
            case 20:
                w0d w0dVar = (w0d) this.b;
                w0dVar.h = 0.0f;
                gn gnVar = w0dVar.b;
                if (gnVar != null) {
                    gnVar.u();
                    w0dVar.b = null;
                    return;
                }
                return;
            case 21:
                ((b4d) this.b).c();
                return;
            case 22:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 23:
                ((z4d) this.b).a.y();
                return;
            case 24:
                ((a5d) this.b).a.y();
                return;
            case 25:
                i5d i5dVar = ((y4d) this.b).b;
                i5dVar.O0.e();
                a6d.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                i5dVar.c0.setCornerRadius(-1.0f);
                i5dVar.g0.d.e();
                i5dVar.h0.d.e();
                i5dVar.f0.e();
                i5dVar.b();
                i5dVar.x0.d();
                a6d.W = false;
                i5dVar.H0 = false;
                i5d.p1 = null;
                b6d.d();
                return;
            case 26:
                g5d g5dVar = (g5d) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (g5dVar.a.q0 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().requestVideoCall(false);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                w5d w5dVar = (w5d) this.b;
                w5dVar.e = false;
                HashMap hashMap = w5dVar.a;
                ArrayList arrayList2 = w5dVar.c;
                ArrayList arrayList3 = w5dVar.b;
                if (!arrayList3.isEmpty() || !arrayList2.isEmpty()) {
                    if (w5dVar.getParent() != null) {
                        TransitionManager.beginDelayedTransition(w5dVar, w5dVar.d);
                    }
                    int i4 = 0;
                    while (i4 < arrayList3.size()) {
                        v5d v5dVar = (v5d) arrayList3.get(i4);
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList2.size()) {
                                break;
                            } else if (v5dVar.a.equals(((v5d) arrayList2.get(i5)).a)) {
                                arrayList3.remove(i4);
                                arrayList2.remove(i5);
                                i4--;
                            } else {
                                i5++;
                            }
                        }
                        i4++;
                    }
                    for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                        w5dVar.addView((View) arrayList3.get(i6), zdf.t(-2, -2, 1, 4, 0, 0, 4));
                    }
                    for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                        w5dVar.removeView((View) arrayList2.get(i7));
                    }
                    hashMap.clear();
                    for (int i8 = 0; i8 < w5dVar.getChildCount(); i8++) {
                        v5d v5dVar2 = (v5d) w5dVar.getChildAt(i8);
                        hashMap.put(v5dVar2.a, v5dVar2);
                    }
                    arrayList3.clear();
                    arrayList2.clear();
                    w5dVar.e = true;
                    cm.g3(new noc(w5dVar, (byte) 27), 700L);
                    Runnable runnable = w5dVar.h;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 28:
                VoIPPendingCall.a((VoIPPendingCall) this.b);
                return;
            default:
                ((VoIPPermissionActivity) this.b).finish();
                return;
        }
    }
}
