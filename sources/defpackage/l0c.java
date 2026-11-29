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
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.VoIPFeedbackActivity;
import org.webrtc.VideoFileRenderer;
public final class l0c implements Runnable {
    public final byte a;
    public final Object b;

    public l0c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        bj4 bj4Var = (bj4) this.b;
        Map map = null;
        ((AtomicReference) bj4Var.c).set(null);
        synchronized (bj4Var) {
            if (((AtomicMarkableReference) bj4Var.b).isMarked()) {
                map = ((rz5) ((AtomicMarkableReference) bj4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) bj4Var.b;
                atomicMarkableReference.set((rz5) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            je4 je4Var = (je4) bj4Var.d;
            ((uh7) je4Var.b).h((String) je4Var.a, map, bj4Var.a);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2 = true;
        String str = null;
        switch (this.a) {
            case 0:
                m0c m0cVar = (m0c) this.b;
                ViewPropertyAnimator duration = m0cVar.animate().alpha(0.0f).setListener(new ocb(m0cVar, (byte) 5)).setDuration(300L);
                m0cVar.b = duration;
                duration.start();
                return;
            case 1:
                c1c c1cVar = (c1c) this.b;
                rfc rfcVar = c1cVar.b;
                if (rfcVar != null) {
                    rfcVar.a(Long.valueOf(c1cVar.a.t));
                    return;
                }
                return;
            case 2:
                ((x1c) this.b).J.r.f();
                return;
            case 3:
                ((f2c) this.b).b.D0();
                return;
            case 4:
                m4c m4cVar = (m4c) ((b4a) this.b).c;
                if (m4cVar.i()) {
                    m4cVar.j();
                    return;
                }
                return;
            case 5:
                ((b7c) this.b).c.setVisibility(8);
                return;
            case 6:
                ((at1) this.b).c.presentFragment(new yg9());
                return;
            case 7:
                b8c b8cVar = (b8c) this.b;
                ye7 ye7Var = b8cVar.n;
                String string = ye7Var.Y3.getString("translating_dialog_languages2", null);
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
                                    str4 = ht2.n(1, 0, str4);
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
                                    b8cVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!b8cVar.v(str3)) {
                                        b8cVar.a.put(parseLong, Boolean.valueOf(!z));
                                        b8cVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        b8cVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = ye7Var.Y3.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str5 : stringSet) {
                            try {
                                b8cVar.h.add(Long.valueOf(Long.parseLong(str5)));
                            } catch (Exception e) {
                                fd4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((o8c) this.b).requestLayout();
                return;
            case 9:
                ((cbc) this.b).f();
                return;
            case 10:
                ccc cccVar = ((dcc) this.b).a;
                if (cccVar != null) {
                    cccVar.a();
                    return;
                }
                return;
            case 11:
                UndoView undoView = (UndoView) this.b;
                int i = UndoView.j0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 12:
                ((hdc) this.b).invalidateSelf();
                return;
            case 13:
                je4 je4Var = (je4) this.b;
                synchronized (((AtomicMarkableReference) je4Var.g)) {
                    if (((AtomicMarkableReference) je4Var.g).isMarked()) {
                        str = (String) ((AtomicMarkableReference) je4Var.g).getReference();
                        ((AtomicMarkableReference) je4Var.g).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((uh7) je4Var.b).i((String) je4Var.a, str);
                    return;
                }
                return;
            case 14:
                a();
                return;
            case 15:
                vg4 vg4Var = ((mhc) this.b).b;
                if (vg4Var != null) {
                    vg4Var.b(false, true, false);
                    return;
                }
                return;
            case 16:
                VideoFileRenderer.b((VideoFileRenderer) this.b);
                return;
            case 17:
                ((aic) this.b).c();
                return;
            case 18:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 19:
                mic micVar = (mic) this.b;
                v74 v74Var = micVar.d;
                if (v74Var != null) {
                    TextureView textureView = micVar.n;
                    v74Var.y1();
                    if (textureView != null && textureView == v74Var.X) {
                        v74Var.y1();
                        v74Var.i1();
                        v74Var.q1(null);
                        v74Var.f1(0, 0);
                    }
                    micVar.d.s1(micVar.n);
                    ArrayList arrayList = micVar.O;
                    if (arrayList != null) {
                        micVar.j0(arrayList, micVar.P);
                    } else {
                        boolean z3 = micVar.V;
                        Uri uri = micVar.R;
                        String str6 = micVar.T;
                        if (z3) {
                            micVar.k0(uri, str6, micVar.S, micVar.U);
                        } else {
                            micVar.i0(uri, str6);
                        }
                    }
                    micVar.g0();
                    return;
                }
                return;
            case 20:
                mic micVar2 = (mic) ((dp9) this.b).f;
                micVar2.b0.removeCallbacksAndMessages(null);
                micVar2.L.s(false, null);
                return;
            case 21:
                ((uic) this.b).g = false;
                return;
            case 22:
                ((ajc) this.b).a();
                return;
            case 23:
                ejc ejcVar = (ejc) this.b;
                ejcVar.h = 0.0f;
                ln lnVar = ejcVar.b;
                if (lnVar != null) {
                    lnVar.u();
                    ejcVar.b = null;
                    return;
                }
                return;
            case 24:
                ((jmc) this.b).c();
                return;
            case 25:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 26:
                ((gnc) this.b).a.y();
                return;
            case 27:
                ((hnc) this.b).a.y();
                return;
            case 28:
                pnc pncVar = ((fnc) this.b).b;
                pncVar.L0.e();
                hoc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                pncVar.Z.setCornerRadius(-1.0f);
                pncVar.d0.d.e();
                pncVar.e0.d.e();
                pncVar.c0.e();
                pncVar.b();
                pncVar.u0.d();
                hoc.T = false;
                pncVar.E0 = false;
                pnc.m1 = null;
                ioc.c();
                return;
            default:
                nnc nncVar = (nnc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (nncVar.a.n0 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().requestVideoCall(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
