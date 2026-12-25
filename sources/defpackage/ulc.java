package defpackage;

import android.net.Uri;
import android.os.HandlerThread;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.VoIPFeedbackActivity;
import org.webrtc.VideoFileRenderer;
public final class ulc implements Runnable {
    public final byte a;
    public final Object b;

    public ulc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        tq4 tq4Var = (tq4) this.b;
        Map map = null;
        ((AtomicReference) tq4Var.c).set(null);
        synchronized (tq4Var) {
            if (((AtomicMarkableReference) tq4Var.b).isMarked()) {
                map = ((ta6) ((AtomicMarkableReference) tq4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) tq4Var.b;
                atomicMarkableReference.set((ta6) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            yl4 yl4Var = (yl4) tq4Var.d;
            ((ys7) yl4Var.b).h((String) yl4Var.a, map, tq4Var.a);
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
                ((amc) this.b).i();
                return;
            case 1:
                ((HandlerThread) this.b).quitSafely();
                return;
            case 2:
                ((xnc) this.b).c.setVisibility(8);
                return;
            case 3:
                ((vu1) this.b).c.presentFragment(new ru9());
                return;
            case 4:
                yoc yocVar = (yoc) this.b;
                cq7 cq7Var = yocVar.n;
                String string = cq7Var.d4.getString("translating_dialog_languages2", null);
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
                                    str4 = yw2.n(1, 0, str4);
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
                                    yocVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!yocVar.w(str3)) {
                                        yocVar.a.put(parseLong, Boolean.valueOf(!z));
                                        yocVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        yocVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = cq7Var.d4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str5 : stringSet) {
                            try {
                                yocVar.h.add(Long.valueOf(Long.parseLong(str5)));
                            } catch (Exception e) {
                                rk4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((lpc) this.b).requestLayout();
                return;
            case 6:
                ((wrc) this.b).f();
                return;
            case 7:
                xsc xscVar = ((ysc) this.b).a;
                if (xscVar != null) {
                    xscVar.a();
                    return;
                }
                return;
            case 8:
                UndoView undoView = (UndoView) this.b;
                int i = UndoView.m0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 9:
                int i2 = vtc.W1;
                ((vtc) this.b).U0();
                return;
            case 10:
                ((guc) this.b).invalidateSelf();
                return;
            case 11:
                yl4 yl4Var = (yl4) this.b;
                synchronized (((AtomicMarkableReference) yl4Var.h)) {
                    if (((AtomicMarkableReference) yl4Var.h).isMarked()) {
                        str = (String) ((AtomicMarkableReference) yl4Var.h).getReference();
                        ((AtomicMarkableReference) yl4Var.h).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((ys7) yl4Var.b).i((String) yl4Var.a, str);
                    return;
                }
                return;
            case 12:
                a();
                return;
            case 13:
                io4 io4Var = ((xyc) this.b).b;
                if (io4Var != null) {
                    io4Var.b(false, true, false);
                    return;
                }
                return;
            case 14:
                VideoFileRenderer.b((VideoFileRenderer) this.b);
                return;
            case 15:
                ((xzc) this.b).c();
                return;
            case 16:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 17:
                j0d j0dVar = (j0d) this.b;
                int i3 = j0d.k0;
                if (j0dVar.W != null) {
                    j0dVar.W = null;
                    j0dVar.b();
                    h36 h36Var = j0dVar.a0;
                    j0dVar.a0 = null;
                    if (h36Var != null) {
                        h36Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ((k0d) this.b).invalidateSelf();
                return;
            case 19:
                ((n0d) this.b).setOpen(false);
                return;
            case 20:
                a1d a1dVar = (a1d) this.b;
                yd4 yd4Var = a1dVar.d;
                if (yd4Var != null) {
                    yd4Var.T0(a1dVar.n);
                    a1dVar.d.v1(a1dVar.n);
                    ArrayList arrayList = a1dVar.S;
                    if (arrayList != null) {
                        a1dVar.j0(arrayList, a1dVar.T);
                    } else {
                        boolean z3 = a1dVar.a0;
                        Uri uri = a1dVar.W;
                        String str6 = a1dVar.Y;
                        if (z3) {
                            a1dVar.k0(uri, str6, a1dVar.X, a1dVar.Z);
                        } else {
                            a1dVar.i0(uri, str6);
                        }
                    }
                    a1dVar.g0();
                    return;
                }
                return;
            case 21:
                a1d a1dVar2 = (a1d) ((w2a) this.b).f;
                a1dVar2.g0.removeCallbacksAndMessages(null);
                a1dVar2.O.M(false, null);
                return;
            case 22:
                ((i1d) this.b).g = false;
                return;
            case 23:
                ((r1d) this.b).b();
                return;
            case 24:
                v1d v1dVar = (v1d) this.b;
                v1dVar.h = 0.0f;
                ho hoVar = v1dVar.b;
                if (hoVar != null) {
                    hoVar.u();
                    v1dVar.b = null;
                    return;
                }
                return;
            case 25:
                g2d g2dVar = (g2d) this.b;
                obc obcVar = g2dVar.O;
                if (g2dVar.r) {
                    int l = g2dVar.l(g2dVar.x);
                    if (l != -1) {
                        float f2 = g2dVar.s;
                        float f3 = g2dVar.H;
                        if (f2 != f3) {
                            g2dVar.s = f3;
                            f2d f2dVar = g2dVar.U;
                            if (f2dVar != null) {
                                ((r11) f2dVar).e(f3);
                            }
                        }
                        g2dVar.r = false;
                        f2d f2dVar2 = g2dVar.U;
                        if (f2dVar2 != null) {
                            ((r11) f2dVar2).b(l);
                        }
                        if (l == 0) {
                            g2dVar.h = true;
                            g2dVar.w = g2dVar.y - g2dVar.h(g2dVar.d);
                        } else {
                            g2dVar.n = true;
                            g2dVar.w = g2dVar.y - g2dVar.h(g2dVar.e);
                        }
                    } else {
                        return;
                    }
                }
                if (g2dVar.h) {
                    f = g2dVar.d;
                } else if (g2dVar.n) {
                    f = g2dVar.e;
                } else {
                    return;
                }
                g2dVar.P.c();
                obcVar.g(f, Math.round(Utilities.i(((float) g2dVar.a) / 2500.0f, 12.0f, 2.0f)));
                obcVar.f(g2dVar.y, g2d.j(), g2dVar.k());
                obcVar.d(g2dVar.e(), false);
                g2dVar.m();
                return;
            case 26:
                ((a5d) this.b).c();
                return;
            case 27:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 28:
                ((x5d) this.b).a.y();
                return;
            default:
                ((y5d) this.b).a.y();
                return;
        }
    }
}
