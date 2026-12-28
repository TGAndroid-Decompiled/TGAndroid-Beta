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
public final class dwe implements Runnable {
    public final byte a;
    public final Object b;

    public dwe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        sm4 sm4Var = (sm4) this.b;
        Map map = null;
        ((AtomicReference) sm4Var.d).set(null);
        synchronized (sm4Var) {
            if (((AtomicMarkableReference) sm4Var.c).isMarked()) {
                map = ((r46) ((AtomicMarkableReference) sm4Var.c).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) sm4Var.c;
                atomicMarkableReference.set((r46) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            ai4 ai4Var = (ai4) sm4Var.e;
            ((fm7) ai4Var.b).h((String) ai4Var.a, map, sm4Var.b);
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
                nwe nweVar = (nwe) ((bpa) this.b).c;
                if (nweVar.i()) {
                    nweVar.j();
                    return;
                }
                return;
            case 1:
                ((oxe) this.b).i();
                return;
            case 2:
                ((HandlerThread) this.b).quitSafely();
                return;
            case 3:
                ((hze) this.b).c.setVisibility(8);
                return;
            case 4:
                ((ct1) this.b).c.presentFragment(new gm9());
                return;
            case 5:
                i0f i0fVar = (i0f) this.b;
                gj7 gj7Var = i0fVar.n;
                String string = gj7Var.d4.getString("translating_dialog_languages2", null);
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
                                    str4 = du2.n(1, 0, str4);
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
                                    i0fVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!i0fVar.x(str3)) {
                                        i0fVar.a.put(parseLong, Boolean.valueOf(!z));
                                        i0fVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        i0fVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = gj7Var.d4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str5 : stringSet) {
                            try {
                                i0fVar.h.add(Long.valueOf(Long.parseLong(str5)));
                            } catch (Exception e) {
                                tg4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((v0f) this.b).requestLayout();
                return;
            case 7:
                ((b3f) this.b).f();
                return;
            case 8:
                c4f c4fVar = ((d4f) this.b).a;
                if (c4fVar != null) {
                    c4fVar.W();
                    return;
                }
                return;
            case 9:
                UndoView undoView = (UndoView) this.b;
                int i = UndoView.m0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 10:
                int i2 = a5f.W1;
                ((a5f) this.b).U0();
                return;
            case 11:
                ((l5f) this.b).invalidateSelf();
                return;
            case 12:
                ai4 ai4Var = (ai4) this.b;
                synchronized (((AtomicMarkableReference) ai4Var.h)) {
                    if (((AtomicMarkableReference) ai4Var.h).isMarked()) {
                        str = (String) ((AtomicMarkableReference) ai4Var.h).getReference();
                        ((AtomicMarkableReference) ai4Var.h).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((fm7) ai4Var.b).i((String) ai4Var.a, str);
                    return;
                }
                return;
            case 13:
                a();
                return;
            case 14:
                lk4 lk4Var = ((z9f) this.b).b;
                if (lk4Var != null) {
                    lk4Var.b(false, true, false);
                    return;
                }
                return;
            case 15:
                VideoFileRenderer.b((VideoFileRenderer) this.b);
                return;
            case 16:
                ((zaf) this.b).c();
                return;
            case 17:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 18:
                lbf lbfVar = (lbf) this.b;
                int i3 = lbf.k0;
                if (lbfVar.W != null) {
                    lbfVar.W = null;
                    lbfVar.b();
                    nx5 nx5Var = lbfVar.a0;
                    lbfVar.a0 = null;
                    if (nx5Var != null) {
                        nx5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ((mbf) this.b).invalidateSelf();
                return;
            case 20:
                ((pbf) this.b).setOpen(false);
                return;
            case 21:
                ccf ccfVar = (ccf) this.b;
                ea4 ea4Var = ccfVar.d;
                if (ea4Var != null) {
                    ea4Var.T0(ccfVar.n);
                    ccfVar.d.v1(ccfVar.n);
                    ArrayList arrayList = ccfVar.S;
                    if (arrayList != null) {
                        ccfVar.j0(arrayList, ccfVar.T);
                    } else {
                        boolean z3 = ccfVar.a0;
                        Uri uri = ccfVar.W;
                        String str6 = ccfVar.Y;
                        if (z3) {
                            ccfVar.k0(uri, str6, ccfVar.X, ccfVar.Z);
                        } else {
                            ccfVar.i0(uri, str6);
                        }
                    }
                    ccfVar.g0();
                    return;
                }
                return;
            case 22:
                ccf ccfVar2 = (ccf) ((iu9) this.b).f;
                ccfVar2.g0.removeCallbacksAndMessages(null);
                ccfVar2.O.M0(false, null);
                return;
            case 23:
                ((lcf) this.b).g = false;
                return;
            case 24:
                ((ucf) this.b).b();
                return;
            case 25:
                ycf ycfVar = (ycf) this.b;
                ycfVar.h = 0.0f;
                rn rnVar = ycfVar.b;
                if (rnVar != null) {
                    rnVar.u();
                    ycfVar.b = null;
                    return;
                }
                return;
            case 26:
                kdf kdfVar = (kdf) this.b;
                fne fneVar = kdfVar.O;
                if (kdfVar.r) {
                    int l = kdfVar.l(kdfVar.x);
                    if (l != -1) {
                        float f2 = kdfVar.s;
                        float f3 = kdfVar.H;
                        if (f2 != f3) {
                            kdfVar.s = f3;
                            jdf jdfVar = kdfVar.U;
                            if (jdfVar != null) {
                                ((l01) jdfVar).m(f3);
                            }
                        }
                        kdfVar.r = false;
                        jdf jdfVar2 = kdfVar.U;
                        if (jdfVar2 != null) {
                            ((l01) jdfVar2).c(l);
                        }
                        if (l == 0) {
                            kdfVar.h = true;
                            kdfVar.w = kdfVar.y - kdfVar.h(kdfVar.d);
                        } else {
                            kdfVar.n = true;
                            kdfVar.w = kdfVar.y - kdfVar.h(kdfVar.e);
                        }
                    } else {
                        return;
                    }
                }
                if (kdfVar.h) {
                    f = kdfVar.d;
                } else if (kdfVar.n) {
                    f = kdfVar.e;
                } else {
                    return;
                }
                kdfVar.P.c();
                fneVar.g(f, Math.round(Utilities.i(((float) kdfVar.a) / 2500.0f, 12.0f, 2.0f)));
                fneVar.f(kdfVar.y, kdf.j(), kdfVar.k());
                fneVar.d(kdfVar.e(), false);
                kdfVar.m();
                return;
            case 27:
                ((fgf) this.b).c();
                return;
            case 28:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            default:
                ((dhf) this.b).a.y();
                return;
        }
    }
}
