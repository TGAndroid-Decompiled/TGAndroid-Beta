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
public final class cyb implements Runnable {
    public final byte a;
    public final Object b;

    public cyb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        pk4 pk4Var = (pk4) this.b;
        Map map = null;
        ((AtomicReference) pk4Var.c).set(null);
        synchronized (pk4Var) {
            if (((AtomicMarkableReference) pk4Var.b).isMarked()) {
                map = ((q16) ((AtomicMarkableReference) pk4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) pk4Var.b;
                atomicMarkableReference.set((q16) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            ns2 ns2Var = (ns2) pk4Var.d;
            ((vj7) ns2Var.a).h((String) ns2Var.c, map, pk4Var.a);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2 = true;
        String str = null;
        switch (this.a) {
            case 0:
                ((fyb) this.b).c();
                return;
            case 1:
                j3c j3cVar = (j3c) this.b;
                ViewPropertyAnimator duration = j3cVar.animate().alpha(0.0f).setListener(new jfb(j3cVar, (byte) 5)).setDuration(300L);
                j3cVar.b = duration;
                duration.start();
                return;
            case 2:
                z3c z3cVar = (z3c) this.b;
                pic picVar = z3cVar.b;
                if (picVar != null) {
                    picVar.a(Long.valueOf(z3cVar.a.t));
                    return;
                }
                return;
            case 3:
                ((t4c) this.b).J.r.f();
                return;
            case 4:
                ((b5c) this.b).b.D0();
                return;
            case 5:
                i7c i7cVar = (i7c) ((s6a) this.b).c;
                if (i7cVar.i()) {
                    i7cVar.j();
                    return;
                }
                return;
            case 6:
                ((i8c) this.b).i();
                return;
            case 7:
                ((x9c) this.b).c.setVisibility(8);
                return;
            case 8:
                ((at1) this.b).c.presentFragment(new oj9());
                return;
            case 9:
                yac yacVar = (yac) this.b;
                yg7 yg7Var = yacVar.n;
                String string = yg7Var.Y3.getString("translating_dialog_languages2", null);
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
                                    yacVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!yacVar.v(str3)) {
                                        yacVar.a.put(parseLong, Boolean.valueOf(!z));
                                        yacVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        yacVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = yg7Var.Y3.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str5 : stringSet) {
                            try {
                                yacVar.h.add(Long.valueOf(Long.parseLong(str5)));
                            } catch (Exception e) {
                                ue4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ((lbc) this.b).requestLayout();
                return;
            case 11:
                ((zdc) this.b).f();
                return;
            case 12:
                zec zecVar = ((afc) this.b).a;
                if (zecVar != null) {
                    zecVar.i();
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
                ((egc) this.b).invalidateSelf();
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
                    ((vj7) ns2Var.a).i((String) ns2Var.c, str);
                    return;
                }
                return;
            case 16:
                a();
                return;
            case 17:
                li4 li4Var = ((kkc) this.b).b;
                if (li4Var != null) {
                    li4Var.b(false, true, false);
                    return;
                }
                return;
            case 18:
                VideoFileRenderer.b((VideoFileRenderer) this.b);
                return;
            case 19:
                ((zkc) this.b).c();
                return;
            case 20:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 21:
                llc llcVar = (llc) this.b;
                t84 t84Var = llcVar.d;
                if (t84Var != null) {
                    TextureView textureView = llcVar.n;
                    t84Var.y1();
                    if (textureView != null && textureView == t84Var.X) {
                        t84Var.y1();
                        t84Var.i1();
                        t84Var.q1(null);
                        t84Var.f1(0, 0);
                    }
                    llcVar.d.s1(llcVar.n);
                    ArrayList arrayList = llcVar.O;
                    if (arrayList != null) {
                        llcVar.j0(arrayList, llcVar.P);
                    } else {
                        boolean z3 = llcVar.W;
                        Uri uri = llcVar.S;
                        String str6 = llcVar.U;
                        if (z3) {
                            llcVar.k0(uri, str6, llcVar.T, llcVar.V);
                        } else {
                            llcVar.i0(uri, str6);
                        }
                    }
                    llcVar.g0();
                    return;
                }
                return;
            case 22:
                llc llcVar2 = (llc) ((ur9) this.b).f;
                llcVar2.c0.removeCallbacksAndMessages(null);
                llcVar2.L.t(false, null);
                return;
            case 23:
                ((tlc) this.b).g = false;
                return;
            case 24:
                ((zlc) this.b).a();
                return;
            case 25:
                dmc dmcVar = (dmc) this.b;
                dmcVar.h = 0.0f;
                sm smVar = dmcVar.b;
                if (smVar != null) {
                    smVar.u();
                    dmcVar.b = null;
                    return;
                }
                return;
            case 26:
                ((ipc) this.b).c();
                return;
            case 27:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 28:
                ((fqc) this.b).a.y();
                return;
            default:
                ((gqc) this.b).a.y();
                return;
        }
    }
}
