package defpackage;

import android.net.Uri;
import android.transition.TransitionManager;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.VoIPFeedbackActivity;
import org.webrtc.VideoFileRenderer;
public final class l1c implements Runnable {
    public final byte a;
    public final Object b;

    public l1c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        si4 si4Var = (si4) this.b;
        Map map = null;
        ((AtomicReference) si4Var.c).set(null);
        synchronized (si4Var) {
            if (((AtomicMarkableReference) si4Var.b).isMarked()) {
                map = ((wy5) ((AtomicMarkableReference) si4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) si4Var.b;
                atomicMarkableReference.set((wy5) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            ce4 ce4Var = (ce4) si4Var.d;
            ((yg7) ce4Var.b).h((String) ce4Var.a, map, si4Var.a);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2 = true;
        String str = null;
        switch (this.a) {
            case 0:
                ((m1c) this.b).J.r.f();
                return;
            case 1:
                ((u1c) this.b).b.C0();
                return;
            case 2:
                c4c c4cVar = (c4c) ((t3a) this.b).c;
                if (c4cVar.i()) {
                    c4cVar.j();
                    return;
                }
                return;
            case 3:
                ((r6c) this.b).c.setVisibility(8);
                return;
            case 4:
                ((cs1) this.b).c.presentFragment(new og9());
                return;
            case 5:
                r7c r7cVar = (r7c) this.b;
                ce7 ce7Var = r7cVar.n;
                String string = ce7Var.Y3.getString("translating_dialog_languages2", null);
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
                                    str4 = ks2.n(1, 0, str4);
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
                                    r7cVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!r7cVar.v(str3)) {
                                        r7cVar.a.put(parseLong, Boolean.valueOf(!z));
                                        r7cVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        r7cVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = ce7Var.Y3.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str5 : stringSet) {
                            try {
                                r7cVar.h.add(Long.valueOf(Long.parseLong(str5)));
                            } catch (Exception e) {
                                yc4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((e8c) this.b).requestLayout();
                return;
            case 7:
                ((rac) this.b).f();
                return;
            case 8:
                rbc rbcVar = ((sbc) this.b).a;
                if (rbcVar != null) {
                    rbcVar.f();
                    return;
                }
                return;
            case 9:
                UndoView undoView = (UndoView) this.b;
                int i = UndoView.j0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 10:
                ((wcc) this.b).invalidateSelf();
                return;
            case 11:
                ce4 ce4Var = (ce4) this.b;
                synchronized (((AtomicMarkableReference) ce4Var.g)) {
                    if (((AtomicMarkableReference) ce4Var.g).isMarked()) {
                        str = (String) ((AtomicMarkableReference) ce4Var.g).getReference();
                        ((AtomicMarkableReference) ce4Var.g).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((yg7) ce4Var.b).i((String) ce4Var.a, str);
                    return;
                }
                return;
            case 12:
                a();
                return;
            case 13:
                og4 og4Var = ((bhc) this.b).b;
                if (og4Var != null) {
                    og4Var.b(false, true, false);
                    return;
                }
                return;
            case 14:
                VideoFileRenderer.b((VideoFileRenderer) this.b);
                return;
            case 15:
                ((phc) this.b).c();
                return;
            case 16:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 17:
                bic bicVar = (bic) this.b;
                b74 b74Var = bicVar.d;
                if (b74Var != null) {
                    TextureView textureView = bicVar.n;
                    b74Var.y1();
                    if (textureView != null && textureView == b74Var.X) {
                        b74Var.y1();
                        b74Var.i1();
                        b74Var.q1(null);
                        b74Var.f1(0, 0);
                    }
                    bicVar.d.s1(bicVar.n);
                    ArrayList arrayList = bicVar.O;
                    if (arrayList != null) {
                        bicVar.j0(arrayList, bicVar.P);
                    } else {
                        boolean z3 = bicVar.V;
                        Uri uri = bicVar.R;
                        String str6 = bicVar.T;
                        if (z3) {
                            bicVar.k0(uri, str6, bicVar.S, bicVar.U);
                        } else {
                            bicVar.i0(uri, str6);
                        }
                    }
                    bicVar.g0();
                    return;
                }
                return;
            case 18:
                bic bicVar2 = (bic) ((to9) this.b).f;
                bicVar2.b0.removeCallbacksAndMessages(null);
                bicVar2.L.t(false, null);
                return;
            case 19:
                ((jic) this.b).g = false;
                return;
            case 20:
                ((pic) this.b).a();
                return;
            case 21:
                tic ticVar = (tic) this.b;
                ticVar.h = 0.0f;
                km kmVar = ticVar.b;
                if (kmVar != null) {
                    kmVar.u();
                    ticVar.b = null;
                    return;
                }
                return;
            case 22:
                ((ylc) this.b).c();
                return;
            case 23:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 24:
                ((vmc) this.b).a.y();
                return;
            case 25:
                ((wmc) this.b).a.y();
                return;
            case 26:
                enc encVar = ((umc) this.b).b;
                encVar.L0.e();
                wnc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                encVar.Z.setCornerRadius(-1.0f);
                encVar.d0.d.e();
                encVar.e0.d.e();
                encVar.c0.e();
                encVar.b();
                encVar.u0.d();
                wnc.T = false;
                encVar.E0 = false;
                enc.m1 = null;
                xnc.c();
                return;
            case 27:
                cnc cncVar = (cnc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (cncVar.a.n0 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().requestVideoCall(false);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                rnc rncVar = (rnc) this.b;
                rncVar.e = false;
                HashMap hashMap = rncVar.a;
                ArrayList arrayList2 = rncVar.c;
                ArrayList arrayList3 = rncVar.b;
                if (!arrayList3.isEmpty() || !arrayList2.isEmpty()) {
                    if (rncVar.getParent() != null) {
                        TransitionManager.beginDelayedTransition(rncVar, rncVar.d);
                    }
                    int i2 = 0;
                    while (i2 < arrayList3.size()) {
                        qnc qncVar = (qnc) arrayList3.get(i2);
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            } else if (qncVar.a.equals(((qnc) arrayList2.get(i3)).a)) {
                                arrayList3.remove(i2);
                                arrayList2.remove(i3);
                                i2--;
                            } else {
                                i3++;
                            }
                        }
                        i2++;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        rncVar.addView((View) arrayList3.get(i4), que.t(-2, -2, 1, 4, 0, 0, 4));
                    }
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        rncVar.removeView((View) arrayList2.get(i5));
                    }
                    hashMap.clear();
                    for (int i6 = 0; i6 < rncVar.getChildCount(); i6++) {
                        qnc qncVar2 = (qnc) rncVar.getChildAt(i6);
                        hashMap.put(qncVar2.a, qncVar2);
                    }
                    arrayList3.clear();
                    arrayList2.clear();
                    rncVar.e = true;
                    gl.e3(new l1c(rncVar, (byte) 28), 700L);
                    Runnable runnable = rncVar.h;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                ((VoIPPendingCall) this.b).lambda$new$1();
                return;
        }
    }
}
