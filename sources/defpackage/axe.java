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
public final class axe implements Runnable {
    public final byte a;
    public final Object b;

    public axe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        tm4 tm4Var = (tm4) this.b;
        Map map = null;
        ((AtomicReference) tm4Var.d).set(null);
        synchronized (tm4Var) {
            if (((AtomicMarkableReference) tm4Var.c).isMarked()) {
                map = ((s46) ((AtomicMarkableReference) tm4Var.c).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) tm4Var.c;
                atomicMarkableReference.set((s46) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            bi4 bi4Var = (bi4) tm4Var.e;
            ((kn7) bi4Var.b).h((String) bi4Var.a, map, tm4Var.b);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2 = true;
        String str = null;
        switch (this.a) {
            case 0:
                ((bxe) this.b).J.r.f();
                return;
            case 1:
                ((jxe) this.b).b.L0();
                return;
            case 2:
                rze rzeVar = (rze) ((uqa) this.b).c;
                if (rzeVar.i()) {
                    rzeVar.j();
                    return;
                }
                return;
            case 3:
                ((r0f) this.b).i();
                return;
            case 4:
                ((HandlerThread) this.b).quitSafely();
                return;
            case 5:
                h2f h2fVar = (h2f) this.b;
                h2fVar.S1 = true;
                n1f n1fVar = h2fVar.T1;
                h2fVar.T1 = null;
                if (n1fVar != null) {
                    n1fVar.run();
                    return;
                }
                return;
            case 6:
                g2f g2fVar = (g2f) this.b;
                g2fVar.n = false;
                View view = g2fVar.h;
                if (view != null) {
                    g2fVar.D(view);
                    return;
                }
                return;
            case 7:
                ((q2f) this.b).c.setVisibility(8);
                return;
            case 8:
                ((et1) this.b).c.presentFragment(new zn9());
                return;
            case 9:
                x3f x3fVar = (x3f) this.b;
                mk7 mk7Var = x3fVar.n;
                String string = mk7Var.d4.getString("translating_dialog_languages2", null);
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
                                    str4 = eu2.n(1, 0, str4);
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
                                    x3fVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!x3fVar.A(str3)) {
                                        x3fVar.a.put(parseLong, Boolean.valueOf(!z));
                                        x3fVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        x3fVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = mk7Var.d4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str5 : stringSet) {
                            try {
                                x3fVar.h.add(Long.valueOf(Long.parseLong(str5)));
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ((y3f) this.b).e();
                return;
            case 11:
                for (y3f y3fVar : ((a4f) this.b).n) {
                    y3fVar.e();
                }
                return;
            case 12:
                ((n4f) this.b).requestLayout();
                return;
            case 13:
                ((t6f) this.b).f();
                return;
            case 14:
                t7f t7fVar = ((u7f) this.b).a;
                if (t7fVar != null) {
                    t7fVar.Z();
                    return;
                }
                return;
            case 15:
                UndoView undoView = (UndoView) this.b;
                int i = UndoView.m0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 16:
                int i2 = r8f.W1;
                ((r8f) this.b).U0();
                return;
            case 17:
                ((c9f) this.b).invalidateSelf();
                return;
            case 18:
                bi4 bi4Var = (bi4) this.b;
                synchronized (((AtomicMarkableReference) bi4Var.h)) {
                    if (((AtomicMarkableReference) bi4Var.h).isMarked()) {
                        str = (String) ((AtomicMarkableReference) bi4Var.h).getReference();
                        ((AtomicMarkableReference) bi4Var.h).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((kn7) bi4Var.b).i((String) bi4Var.a, str);
                    return;
                }
                return;
            case 19:
                a();
                return;
            case 20:
                ((odf) this.b).c();
                return;
            case 21:
                mk4 mk4Var = ((udf) this.b).b;
                if (mk4Var != null) {
                    mk4Var.b(false, true, false);
                    return;
                }
                return;
            case 22:
                VideoFileRenderer.b((VideoFileRenderer) this.b);
                return;
            case 23:
                ((vef) this.b).c();
                return;
            case 24:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 25:
                hff hffVar = (hff) this.b;
                int i3 = hff.k0;
                if (hffVar.W != null) {
                    hffVar.W = null;
                    hffVar.b();
                    ox5 ox5Var = hffVar.a0;
                    hffVar.a0 = null;
                    if (ox5Var != null) {
                        ox5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                ((iff) this.b).invalidateSelf();
                return;
            case 27:
                ((lff) this.b).setOpen(false);
                return;
            case 28:
                yff yffVar = (yff) this.b;
                fa4 fa4Var = yffVar.d;
                if (fa4Var != null) {
                    fa4Var.T0(yffVar.n);
                    yffVar.d.v1(yffVar.n);
                    ArrayList arrayList = yffVar.S;
                    if (arrayList != null) {
                        yffVar.j0(arrayList, yffVar.T);
                    } else {
                        boolean z3 = yffVar.a0;
                        Uri uri = yffVar.W;
                        String str6 = yffVar.Y;
                        if (z3) {
                            yffVar.k0(uri, str6, yffVar.X, yffVar.Z);
                        } else {
                            yffVar.i0(uri, str6);
                        }
                    }
                    yffVar.g0();
                    return;
                }
                return;
            default:
                yff yffVar2 = (yff) ((cw9) this.b).f;
                yffVar2.g0.removeCallbacksAndMessages(null);
                yffVar2.O.M0(false, null);
                return;
        }
    }
}
