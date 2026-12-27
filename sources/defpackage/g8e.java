package defpackage;

import android.net.Uri;
import java.util.ArrayList;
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
public final class g8e implements Runnable {
    public final byte a;
    public final Object b;

    public g8e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        mq4 mq4Var = (mq4) this.b;
        Map map = null;
        ((AtomicReference) mq4Var.c).set(null);
        synchronized (mq4Var) {
            if (((AtomicMarkableReference) mq4Var.b).isMarked()) {
                map = ((oa6) ((AtomicMarkableReference) mq4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) mq4Var.b;
                atomicMarkableReference.set((oa6) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            tl4 tl4Var = (tl4) mq4Var.d;
            ((it7) tl4Var.b).h((String) tl4Var.a, map, mq4Var.a);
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
                ((k8e) this.b).c.setVisibility(8);
                return;
            case 1:
                ((qu1) this.b).c.presentFragment(new mv9());
                return;
            case 2:
                l9e l9eVar = (l9e) this.b;
                kq7 kq7Var = l9eVar.n;
                String string = kq7Var.d4.getString("translating_dialog_languages2", null);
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
                                    str4 = sw2.n(1, 0, str4);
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
                                    l9eVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!l9eVar.x(str3)) {
                                        l9eVar.a.put(parseLong, Boolean.valueOf(!z));
                                        l9eVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        l9eVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = kq7Var.d4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str5 : stringSet) {
                            try {
                                l9eVar.h.add(Long.valueOf(Long.parseLong(str5)));
                            } catch (Exception e) {
                                mk4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((y9e) this.b).requestLayout();
                return;
            case 4:
                ((jce) this.b).f();
                return;
            case 5:
                kde kdeVar = ((lde) this.b).a;
                if (kdeVar != null) {
                    kdeVar.g();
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
                int i2 = iee.W1;
                ((iee) this.b).U0();
                return;
            case 8:
                ((uee) this.b).invalidateSelf();
                return;
            case 9:
                tl4 tl4Var = (tl4) this.b;
                synchronized (((AtomicMarkableReference) tl4Var.h)) {
                    if (((AtomicMarkableReference) tl4Var.h).isMarked()) {
                        str = (String) ((AtomicMarkableReference) tl4Var.h).getReference();
                        ((AtomicMarkableReference) tl4Var.h).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((it7) tl4Var.b).i((String) tl4Var.a, str);
                    return;
                }
                return;
            case 10:
                a();
                return;
            case 11:
                do4 do4Var = ((oje) this.b).b;
                if (do4Var != null) {
                    do4Var.b(false, true, false);
                    return;
                }
                return;
            case 12:
                VideoFileRenderer.b((VideoFileRenderer) this.b);
                return;
            case 13:
                ((oke) this.b).c();
                return;
            case 14:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 15:
                ale aleVar = (ale) this.b;
                int i3 = ale.k0;
                if (aleVar.W != null) {
                    aleVar.W = null;
                    aleVar.b();
                    c36 c36Var = aleVar.a0;
                    aleVar.a0 = null;
                    if (c36Var != null) {
                        c36Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((ble) this.b).invalidateSelf();
                return;
            case 17:
                ((ele) this.b).setOpen(false);
                return;
            case 18:
                rle rleVar = (rle) this.b;
                td4 td4Var = rleVar.d;
                if (td4Var != null) {
                    td4Var.T0(rleVar.n);
                    rleVar.d.v1(rleVar.n);
                    ArrayList arrayList = rleVar.S;
                    if (arrayList != null) {
                        rleVar.j0(arrayList, rleVar.T);
                    } else {
                        boolean z3 = rleVar.a0;
                        Uri uri = rleVar.W;
                        String str6 = rleVar.Y;
                        if (z3) {
                            rleVar.k0(uri, str6, rleVar.X, rleVar.Z);
                        } else {
                            rleVar.i0(uri, str6);
                        }
                    }
                    rleVar.g0();
                    return;
                }
                return;
            case 19:
                rle rleVar2 = (rle) ((q3a) this.b).f;
                rleVar2.g0.removeCallbacksAndMessages(null);
                rleVar2.O.m(false, null);
                return;
            case 20:
                ((ame) this.b).g = false;
                return;
            case 21:
                ((ime) this.b).b();
                return;
            case 22:
                mme mmeVar = (mme) this.b;
                mmeVar.h = 0.0f;
                fo foVar = mmeVar.b;
                if (foVar != null) {
                    foVar.u();
                    mmeVar.b = null;
                    return;
                }
                return;
            case 23:
                xme xmeVar = (xme) this.b;
                dwd dwdVar = xmeVar.O;
                if (xmeVar.r) {
                    int l = xmeVar.l(xmeVar.x);
                    if (l != -1) {
                        float f2 = xmeVar.s;
                        float f3 = xmeVar.H;
                        if (f2 != f3) {
                            xmeVar.s = f3;
                            wme wmeVar = xmeVar.U;
                            if (wmeVar != null) {
                                ((m11) wmeVar).e(f3);
                            }
                        }
                        xmeVar.r = false;
                        wme wmeVar2 = xmeVar.U;
                        if (wmeVar2 != null) {
                            ((m11) wmeVar2).b(l);
                        }
                        if (l == 0) {
                            xmeVar.h = true;
                            xmeVar.w = xmeVar.y - xmeVar.h(xmeVar.d);
                        } else {
                            xmeVar.n = true;
                            xmeVar.w = xmeVar.y - xmeVar.h(xmeVar.e);
                        }
                    } else {
                        return;
                    }
                }
                if (xmeVar.h) {
                    f = xmeVar.d;
                } else if (xmeVar.n) {
                    f = xmeVar.e;
                } else {
                    return;
                }
                xmeVar.P.c();
                dwdVar.g(f, Math.round(Utilities.i(((float) xmeVar.a) / 2500.0f, 12.0f, 2.0f)));
                dwdVar.f(xmeVar.y, xme.j(), xmeVar.k());
                dwdVar.d(xmeVar.e(), false);
                xmeVar.m();
                return;
            case 24:
                ((rpe) this.b).c();
                return;
            case 25:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 26:
                ((pqe) this.b).a.y();
                return;
            case 27:
                ((qqe) this.b).a.y();
                return;
            case 28:
                yqe yqeVar = ((oqe) this.b).b;
                yqeVar.O0.e();
                sre.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                yqeVar.c0.setCornerRadius(-1.0f);
                yqeVar.g0.d.e();
                yqeVar.h0.d.e();
                yqeVar.f0.e();
                yqeVar.b();
                yqeVar.x0.d();
                sre.W = false;
                yqeVar.H0 = false;
                yqe.p1 = null;
                tre.d();
                return;
            default:
                wqe wqeVar = (wqe) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (wqeVar.a.q0 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().requestVideoCall(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
