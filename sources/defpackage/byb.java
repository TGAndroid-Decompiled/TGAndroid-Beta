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
public final class byb implements Runnable {
    public final byte a;
    public final Object b;

    public byb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        qk4 qk4Var = (qk4) this.b;
        Map map = null;
        ((AtomicReference) qk4Var.c).set(null);
        synchronized (qk4Var) {
            if (((AtomicMarkableReference) qk4Var.b).isMarked()) {
                map = ((s16) ((AtomicMarkableReference) qk4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) qk4Var.b;
                atomicMarkableReference.set((s16) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            os2 os2Var = (os2) qk4Var.d;
            ((wj7) os2Var.a).h((String) os2Var.c, map, qk4Var.a);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2 = true;
        String str = null;
        switch (this.a) {
            case 0:
                cyb cybVar = (cyb) this.b;
                fyb fybVar = cybVar.c;
                if (fybVar != null) {
                    long j = fybVar.a;
                    if (j > 0) {
                        cybVar.e = j;
                        cybVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ((fyb) this.b).c();
                return;
            case 2:
                k3c k3cVar = (k3c) this.b;
                ViewPropertyAnimator duration = k3cVar.animate().alpha(0.0f).setListener(new kfb(k3cVar, (byte) 5)).setDuration(300L);
                k3cVar.b = duration;
                duration.start();
                return;
            case 3:
                a4c a4cVar = (a4c) this.b;
                qic qicVar = a4cVar.b;
                if (qicVar != null) {
                    qicVar.a(Long.valueOf(a4cVar.a.t));
                    return;
                }
                return;
            case 4:
                ((u4c) this.b).J.r.f();
                return;
            case 5:
                ((c5c) this.b).b.D0();
                return;
            case 6:
                j7c j7cVar = (j7c) ((t6a) this.b).c;
                if (j7cVar.i()) {
                    j7cVar.j();
                    return;
                }
                return;
            case 7:
                ((j8c) this.b).i();
                return;
            case 8:
                ((y9c) this.b).c.setVisibility(8);
                return;
            case 9:
                ((bt1) this.b).c.presentFragment(new pj9());
                return;
            case 10:
                zac zacVar = (zac) this.b;
                ah7 ah7Var = zacVar.n;
                String string = ah7Var.a4.getString("translating_dialog_languages2", null);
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
                                    str4 = zt2.m(1, 0, str4);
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
                    Set<String> stringSet = ah7Var.a4.getStringSet("hidden_translation_at", null);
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
            case 11:
                ((mbc) this.b).requestLayout();
                return;
            case 12:
                ((aec) this.b).f();
                return;
            case 13:
                afc afcVar = ((bfc) this.b).a;
                if (afcVar != null) {
                    afcVar.i();
                    return;
                }
                return;
            case 14:
                UndoView undoView = (UndoView) this.b;
                int i = UndoView.j0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 15:
                ((fgc) this.b).invalidateSelf();
                return;
            case 16:
                os2 os2Var = (os2) this.b;
                synchronized (((AtomicMarkableReference) os2Var.h)) {
                    if (((AtomicMarkableReference) os2Var.h).isMarked()) {
                        str = (String) ((AtomicMarkableReference) os2Var.h).getReference();
                        ((AtomicMarkableReference) os2Var.h).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((wj7) os2Var.a).i((String) os2Var.c, str);
                    return;
                }
                return;
            case 17:
                a();
                return;
            case 18:
                mi4 mi4Var = ((lkc) this.b).b;
                if (mi4Var != null) {
                    mi4Var.b(false, true, false);
                    return;
                }
                return;
            case 19:
                VideoFileRenderer.b((VideoFileRenderer) this.b);
                return;
            case 20:
                ((alc) this.b).c();
                return;
            case 21:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 22:
                mlc mlcVar = (mlc) this.b;
                u84 u84Var = mlcVar.d;
                if (u84Var != null) {
                    TextureView textureView = mlcVar.n;
                    u84Var.y1();
                    if (textureView != null && textureView == u84Var.X) {
                        u84Var.y1();
                        u84Var.i1();
                        u84Var.q1(null);
                        u84Var.f1(0, 0);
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
            case 23:
                mlc mlcVar2 = (mlc) ((vr9) this.b).f;
                mlcVar2.c0.removeCallbacksAndMessages(null);
                mlcVar2.L.t(false, null);
                return;
            case 24:
                ((ulc) this.b).g = false;
                return;
            case 25:
                ((amc) this.b).a();
                return;
            case 26:
                emc emcVar = (emc) this.b;
                emcVar.h = 0.0f;
                tm tmVar = emcVar.b;
                if (tmVar != null) {
                    tmVar.u();
                    emcVar.b = null;
                    return;
                }
                return;
            case 27:
                ((jpc) this.b).c();
                return;
            case 28:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            default:
                ((gqc) this.b).a.y();
                return;
        }
    }
}
