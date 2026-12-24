package defpackage;

import android.net.Uri;
import android.transition.TransitionManager;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.VoIPFeedbackActivity;
import org.webrtc.VideoFileRenderer;
public final class bpc implements Runnable {
    public final byte a;
    public final Object b;

    public bpc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        vq4 vq4Var = (vq4) this.b;
        Map map = null;
        ((AtomicReference) vq4Var.c).set(null);
        synchronized (vq4Var) {
            if (((AtomicMarkableReference) vq4Var.b).isMarked()) {
                map = ((wa6) ((AtomicMarkableReference) vq4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) vq4Var.b;
                atomicMarkableReference.set((wa6) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            am4 am4Var = (am4) vq4Var.d;
            ((mt7) am4Var.b).h((String) am4Var.a, map, vq4Var.a);
        }
    }

    @Override
    public final void run() {
        boolean z;
        float f;
        boolean z2 = true;
        String str = null;
        switch (this.a) {
            case 0:
                ((fpc) this.b).c.setVisibility(8);
                return;
            case 1:
                ((xu1) this.b).c.presentFragment(new rv9());
                return;
            case 2:
                hqc hqcVar = (hqc) this.b;
                pq7 pq7Var = hqcVar.n;
                String string = pq7Var.d4.getString("translating_dialog_languages2", null);
                if (string != null) {
                    for (String str2 : string.split(";")) {
                        String[] split = str2.split("=");
                        if (split.length >= 2) {
                            long parseLong = Long.parseLong(split[0]);
                            String[] split2 = split[1].split(">");
                            if (split2.length == 2) {
                                String str3 = split2[0];
                                String str4 = split2[1];
                                if (str4.length() > 0 && str4.charAt(str4.length() - 1) == '!') {
                                    str4 = ax2.n(1, 0, str4);
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if ("null".equals(str3)) {
                                    str3 = null;
                                }
                                if ("null".equals(str4)) {
                                    str4 = null;
                                }
                                if (str3 != null) {
                                    hqcVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!hqcVar.w(str3)) {
                                        hqcVar.a.put(parseLong, Boolean.valueOf(!z));
                                        hqcVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        hqcVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = pq7Var.d4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str5 : stringSet) {
                            try {
                                hqcVar.h.add(Long.valueOf(Long.parseLong(str5)));
                            } catch (Exception e) {
                                tk4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((uqc) this.b).requestLayout();
                return;
            case 4:
                ((ftc) this.b).f();
                return;
            case 5:
                guc gucVar = ((huc) this.b).a;
                if (gucVar != null) {
                    gucVar.g();
                    return;
                }
                return;
            case 6:
                UndoView undoView = (UndoView) this.b;
                int i = UndoView.m0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                int i2 = evc.W1;
                ((evc) this.b).U0();
                return;
            case 8:
                ((pvc) this.b).invalidateSelf();
                return;
            case 9:
                am4 am4Var = (am4) this.b;
                synchronized (((AtomicMarkableReference) am4Var.h)) {
                    if (((AtomicMarkableReference) am4Var.h).isMarked()) {
                        str = (String) ((AtomicMarkableReference) am4Var.h).getReference();
                        ((AtomicMarkableReference) am4Var.h).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((mt7) am4Var.b).i((String) am4Var.a, str);
                    return;
                }
                return;
            case 10:
                a();
                return;
            case 11:
                ko4 ko4Var = ((j0d) this.b).b;
                if (ko4Var != null) {
                    ko4Var.b(false, true, false);
                    return;
                }
                return;
            case 12:
                VideoFileRenderer.b((VideoFileRenderer) this.b);
                return;
            case 13:
                ((j1d) this.b).c();
                return;
            case 14:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 15:
                v1d v1dVar = (v1d) this.b;
                int i3 = v1d.k0;
                if (v1dVar.W != null) {
                    v1dVar.W = null;
                    v1dVar.b();
                    g36 g36Var = v1dVar.a0;
                    v1dVar.a0 = null;
                    if (g36Var != null) {
                        g36Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((z1d) this.b).setOpen(false);
                return;
            case 17:
                m2d m2dVar = (m2d) this.b;
                ae4 ae4Var = m2dVar.d;
                if (ae4Var != null) {
                    ae4Var.T0(m2dVar.n);
                    m2dVar.d.v1(m2dVar.n);
                    ArrayList arrayList = m2dVar.S;
                    if (arrayList != null) {
                        m2dVar.j0(arrayList, m2dVar.T);
                    } else {
                        boolean z3 = m2dVar.a0;
                        Uri uri = m2dVar.W;
                        String str6 = m2dVar.Y;
                        if (z3) {
                            m2dVar.k0(uri, str6, m2dVar.X, m2dVar.Z);
                        } else {
                            m2dVar.i0(uri, str6);
                        }
                    }
                    m2dVar.g0();
                    return;
                }
                return;
            case 18:
                m2d m2dVar2 = (m2d) ((x3a) this.b).f;
                m2dVar2.g0.removeCallbacksAndMessages(null);
                m2dVar2.O.M(false, null);
                return;
            case 19:
                ((u2d) this.b).g = false;
                return;
            case 20:
                ((c3d) this.b).b();
                return;
            case 21:
                g3d g3dVar = (g3d) this.b;
                g3dVar.h = 0.0f;
                ho hoVar = g3dVar.b;
                if (hoVar != null) {
                    hoVar.u();
                    g3dVar.b = null;
                    return;
                }
                return;
            case 22:
                r3d r3dVar = (r3d) this.b;
                zcc zccVar = r3dVar.O;
                if (r3dVar.r) {
                    int l = r3dVar.l(r3dVar.x);
                    if (l != -1) {
                        float f2 = r3dVar.s;
                        float f3 = r3dVar.H;
                        if (f2 != f3) {
                            r3dVar.s = f3;
                            q3d q3dVar = r3dVar.U;
                            if (q3dVar != null) {
                                ((s11) q3dVar).e(f3);
                            }
                        }
                        r3dVar.r = false;
                        q3d q3dVar2 = r3dVar.U;
                        if (q3dVar2 != null) {
                            ((s11) q3dVar2).b(l);
                        }
                        if (l == 0) {
                            r3dVar.h = true;
                            r3dVar.w = r3dVar.y - r3dVar.h(r3dVar.d);
                        } else {
                            r3dVar.n = true;
                            r3dVar.w = r3dVar.y - r3dVar.h(r3dVar.e);
                        }
                    } else {
                        return;
                    }
                }
                if (r3dVar.h) {
                    f = r3dVar.d;
                } else if (r3dVar.n) {
                    f = r3dVar.e;
                } else {
                    return;
                }
                r3dVar.P.c();
                zccVar.g(f, Math.round(Utilities.i(((float) r3dVar.a) / 2500.0f, 12.0f, 2.0f)));
                zccVar.f(r3dVar.y, r3d.j(), r3dVar.k());
                zccVar.d(r3dVar.e(), false);
                r3dVar.m();
                return;
            case 23:
                ((l6d) this.b).c();
                return;
            case 24:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 25:
                ((i7d) this.b).a.y();
                return;
            case 26:
                ((j7d) this.b).a.y();
                return;
            case 27:
                r7d r7dVar = ((h7d) this.b).b;
                r7dVar.O0.e();
                k8d.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                r7dVar.c0.setCornerRadius(-1.0f);
                r7dVar.g0.d.e();
                r7dVar.h0.d.e();
                r7dVar.f0.e();
                r7dVar.b();
                r7dVar.x0.d();
                k8d.W = false;
                r7dVar.H0 = false;
                r7d.p1 = null;
                l8d.d();
                return;
            case 28:
                p7d p7dVar = (p7d) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (p7dVar.a.q0 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().requestVideoCall(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                f8d f8dVar = (f8d) this.b;
                f8dVar.e = false;
                HashMap hashMap = f8dVar.a;
                ArrayList arrayList2 = f8dVar.c;
                ArrayList arrayList3 = f8dVar.b;
                if (!arrayList3.isEmpty() || !arrayList2.isEmpty()) {
                    if (f8dVar.getParent() != null) {
                        TransitionManager.beginDelayedTransition(f8dVar, f8dVar.d);
                    }
                    int i4 = 0;
                    while (i4 < arrayList3.size()) {
                        e8d e8dVar = (e8d) arrayList3.get(i4);
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList2.size()) {
                                break;
                            } else if (e8dVar.a.equals(((e8d) arrayList2.get(i5)).a)) {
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
                        f8dVar.addView((View) arrayList3.get(i6), mgf.t(-2, -2, 1, 4, 0, 0, 4));
                    }
                    for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                        f8dVar.removeView((View) arrayList2.get(i7));
                    }
                    hashMap.clear();
                    for (int i8 = 0; i8 < f8dVar.getChildCount(); i8++) {
                        e8d e8dVar2 = (e8d) f8dVar.getChildAt(i8);
                        hashMap.put(e8dVar2.a, e8dVar2);
                    }
                    arrayList3.clear();
                    arrayList2.clear();
                    f8dVar.e = true;
                    cn.h3(new bpc(f8dVar, (byte) 29), 700L);
                    Runnable runnable = f8dVar.h;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
