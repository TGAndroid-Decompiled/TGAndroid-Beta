package defpackage;

import android.net.Uri;
import android.view.TextureView;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.VoIPFeedbackActivity;
import org.webrtc.VideoFileRenderer;
public final class dyb implements Runnable {
    public final byte a;
    public final Object b;

    public dyb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        qk4 qk4Var = (qk4) this.b;
        Map map = null;
        ((AtomicReference) qk4Var.c).set(null);
        synchronized (qk4Var) {
            if (((AtomicMarkableReference) qk4Var.b).isMarked()) {
                map = ((r16) ((AtomicMarkableReference) qk4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) qk4Var.b;
                atomicMarkableReference.set((r16) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            ns2 ns2Var = (ns2) qk4Var.d;
            ((wj7) ns2Var.a).h((String) ns2Var.c, map, qk4Var.a);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2 = true;
        String str = null;
        switch (this.a) {
            case 0:
                ((gyb) this.b).c();
                return;
            case 1:
                k3c k3cVar = (k3c) this.b;
                ViewPropertyAnimator duration = k3cVar.animate().alpha(0.0f).setListener(new kfb(k3cVar, (byte) 5)).setDuration(300L);
                k3cVar.b = duration;
                duration.start();
                return;
            case 2:
                a4c a4cVar = (a4c) this.b;
                qic qicVar = a4cVar.b;
                if (qicVar != null) {
                    qicVar.a(Long.valueOf(a4cVar.a.t));
                    return;
                }
                return;
            case 3:
                ((u4c) this.b).J.r.f();
                return;
            case 4:
                ((c5c) this.b).b.D0();
                return;
            case 5:
                j7c j7cVar = (j7c) ((t6a) this.b).c;
                if (j7cVar.i()) {
                    j7cVar.j();
                    return;
                }
                return;
            case 6:
                ((j8c) this.b).i();
                return;
            case 7:
                ((y9c) this.b).c.setVisibility(8);
                return;
            case 8:
                ((at1) this.b).c.presentFragment(new pj9());
                return;
            case 9:
                zac zacVar = (zac) this.b;
                zg7 zg7Var = zacVar.n;
                String string = zg7Var.Y3.getString("translating_dialog_languages2", null);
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
                                    str4 = wt2.n(1, 0, str4);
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
                                    zacVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!zacVar.v(str3)) {
                                        zacVar.a.put(parseLong, Boolean.valueOf(!z));
                                        zacVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        zacVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = zg7Var.Y3.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str5 : stringSet) {
                            try {
                                zacVar.h.add(Long.valueOf(Long.parseLong(str5)));
                            } catch (Exception e) {
                                ve4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ((mbc) this.b).requestLayout();
                return;
            case 11:
                ((aec) this.b).f();
                return;
            case 12:
                afc afcVar = ((bfc) this.b).a;
                if (afcVar != null) {
                    afcVar.i();
                    return;
                }
                return;
            case 13:
                UndoView undoView = (UndoView) this.b;
                int i = UndoView.j0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 14:
                ((fgc) this.b).invalidateSelf();
                return;
            case 15:
                ns2 ns2Var = (ns2) this.b;
                synchronized (((AtomicMarkableReference) ns2Var.h)) {
                    if (((AtomicMarkableReference) ns2Var.h).isMarked()) {
                        str = (String) ((AtomicMarkableReference) ns2Var.h).getReference();
                        ((AtomicMarkableReference) ns2Var.h).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((wj7) ns2Var.a).i((String) ns2Var.c, str);
                    return;
                }
                return;
            case 16:
                a();
                return;
            case 17:
                mi4 mi4Var = ((lkc) this.b).b;
                if (mi4Var != null) {
                    mi4Var.b(false, true, false);
                    return;
                }
                return;
            case 18:
                VideoFileRenderer.b((VideoFileRenderer) this.b);
                return;
            case 19:
                ((alc) this.b).c();
                return;
            case 20:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 21:
                mlc mlcVar = (mlc) this.b;
                t84 t84Var = mlcVar.d;
                if (t84Var != null) {
                    TextureView textureView = mlcVar.n;
                    t84Var.y1();
                    if (textureView != null && textureView == t84Var.X) {
                        t84Var.y1();
                        t84Var.i1();
                        t84Var.q1(null);
                        t84Var.f1(0, 0);
                    }
                    mlcVar.d.s1(mlcVar.n);
                    ArrayList arrayList = mlcVar.O;
                    if (arrayList != null) {
                        mlcVar.j0(arrayList, mlcVar.P);
                    } else {
                        boolean z3 = mlcVar.W;
                        Uri uri = mlcVar.S;
                        String str6 = mlcVar.U;
                        if (z3) {
                            mlcVar.k0(uri, str6, mlcVar.T, mlcVar.V);
                        } else {
                            mlcVar.i0(uri, str6);
                        }
                    }
                    mlcVar.g0();
                    return;
                }
                return;
            case 22:
                mlc mlcVar2 = (mlc) ((vr9) this.b).f;
                mlcVar2.c0.removeCallbacksAndMessages(null);
                mlcVar2.L.t(false, null);
                return;
            case 23:
                ((ulc) this.b).g = false;
                return;
            case 24:
                ((amc) this.b).a();
                return;
            case 25:
                emc emcVar = (emc) this.b;
                emcVar.h = 0.0f;
                sm smVar = emcVar.b;
                if (smVar != null) {
                    smVar.u();
                    emcVar.b = null;
                    return;
                }
                return;
            case 26:
                ((jpc) this.b).c();
                return;
            case 27:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 28:
                ((gqc) this.b).a.y();
                return;
            default:
                ((hqc) this.b).a.y();
                return;
        }
    }
}
