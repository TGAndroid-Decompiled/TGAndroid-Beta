package defpackage;

import android.net.Uri;
import android.os.HandlerThread;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.ui.Components.UndoView;
import org.webrtc.VideoFileRenderer;
public final class u8f implements Runnable {
    public final byte a;
    public final Object b;

    public u8f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        gk4 gk4Var = (gk4) this.b;
        Map map = null;
        ((AtomicReference) gk4Var.d).set(null);
        synchronized (gk4Var) {
            if (((AtomicMarkableReference) gk4Var.c).isMarked()) {
                map = ((h16) ((AtomicMarkableReference) gk4Var.c).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) gk4Var.c;
                atomicMarkableReference.set((h16) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            xf4 xf4Var = (xf4) gk4Var.e;
            ((ej7) xf4Var.b).h((String) xf4Var.a, map, gk4Var.b);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2 = true;
        String str = null;
        switch (this.a) {
            case 0:
                ((b9f) this.b).i();
                return;
            case 1:
                ((HandlerThread) this.b).quitSafely();
                return;
            case 2:
                paf pafVar = (paf) this.b;
                pafVar.S1 = true;
                x9f x9fVar = pafVar.T1;
                pafVar.T1 = null;
                if (x9fVar != null) {
                    x9fVar.run();
                    return;
                }
                return;
            case 3:
                oaf oafVar = (oaf) this.b;
                oafVar.n = false;
                View view = oafVar.h;
                if (view != null) {
                    oafVar.D(view);
                    return;
                }
                return;
            case 4:
                ((yaf) this.b).c.setVisibility(8);
                return;
            case 5:
                ((hs1) this.b).c.presentFragment(new mi9());
                return;
            case 6:
                ecf ecfVar = (ecf) this.b;
                gg7 gg7Var = ecfVar.n;
                String string = gg7Var.d4.getString("translating_dialog_languages2", null);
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
                                    str4 = os2.n(1, 0, str4);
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
                                    ecfVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!ecfVar.A(str3)) {
                                        ecfVar.a.put(parseLong, Boolean.valueOf(!z));
                                        ecfVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        ecfVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = gg7Var.d4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str5 : stringSet) {
                            try {
                                ecfVar.h.add(Long.valueOf(Long.parseLong(str5)));
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((fcf) this.b).e();
                return;
            case 8:
                for (fcf fcfVar : ((hcf) this.b).n) {
                    fcfVar.e();
                }
                return;
            case 9:
                ((ucf) this.b).requestLayout();
                return;
            case 10:
                ((yef) this.b).f();
                return;
            case 11:
                yff yffVar = ((zff) this.b).a;
                if (yffVar != null) {
                    yffVar.p();
                    return;
                }
                return;
            case 12:
                UndoView undoView = (UndoView) this.b;
                int i = UndoView.m0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 13:
                int i2 = ugf.W1;
                ((ugf) this.b).U0();
                return;
            case 14:
                ((ghf) this.b).invalidateSelf();
                return;
            case 15:
                xf4 xf4Var = (xf4) this.b;
                synchronized (((AtomicMarkableReference) xf4Var.h)) {
                    if (((AtomicMarkableReference) xf4Var.h).isMarked()) {
                        str = (String) ((AtomicMarkableReference) xf4Var.h).getReference();
                        ((AtomicMarkableReference) xf4Var.h).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((ej7) xf4Var.b).i((String) xf4Var.a, str);
                    return;
                }
                return;
            case 16:
                a();
                return;
            case 17:
                ((rlf) this.b).c();
                return;
            case 18:
                ci4 ci4Var = ((xlf) this.b).b;
                if (ci4Var != null) {
                    ci4Var.b(false, true, false);
                    return;
                }
                return;
            case 19:
                VideoFileRenderer.b((VideoFileRenderer) this.b);
                return;
            case 20:
                ((ymf) this.b).c();
                return;
            case 21:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 22:
                knf knfVar = (knf) this.b;
                int i3 = knf.k0;
                if (knfVar.W != null) {
                    knfVar.W = null;
                    knfVar.b();
                    eu5 eu5Var = knfVar.a0;
                    knfVar.a0 = null;
                    if (eu5Var != null) {
                        eu5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                ((lnf) this.b).invalidateSelf();
                return;
            case 24:
                ((onf) this.b).setOpen(false);
                return;
            case 25:
                bof bofVar = (bof) this.b;
                e84 e84Var = bofVar.d;
                if (e84Var != null) {
                    e84Var.T0(bofVar.n);
                    bofVar.d.v1(bofVar.n);
                    ArrayList arrayList = bofVar.S;
                    if (arrayList != null) {
                        bofVar.j0(arrayList, bofVar.T);
                    } else {
                        boolean z3 = bofVar.a0;
                        Uri uri = bofVar.W;
                        String str6 = bofVar.Y;
                        if (z3) {
                            bofVar.k0(uri, str6, bofVar.X, bofVar.Z);
                        } else {
                            bofVar.i0(uri, str6);
                        }
                    }
                    bofVar.g0();
                    return;
                }
                return;
            case 26:
                bof bofVar2 = (bof) ((dq9) this.b).f;
                bofVar2.g0.removeCallbacksAndMessages(null);
                bofVar2.O.t0(false, null);
                return;
            case 27:
                dof dofVar = (dof) this.b;
                dofVar.j = null;
                dofVar.c();
                return;
            case 28:
                ((kof) this.b).g = false;
                return;
            default:
                ((sof) this.b).b();
                return;
        }
    }
}
