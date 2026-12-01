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
public final class ixb implements Runnable {
    public final byte a;
    public final Object b;

    public ixb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        wj4 wj4Var = (wj4) this.b;
        Map map = null;
        ((AtomicReference) wj4Var.c).set(null);
        synchronized (wj4Var) {
            if (((AtomicMarkableReference) wj4Var.b).isMarked()) {
                map = ((x06) ((AtomicMarkableReference) wj4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) wj4Var.b;
                atomicMarkableReference.set((x06) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            as2 as2Var = (as2) wj4Var.d;
            ((cj7) as2Var.a).h((String) as2Var.c, map, wj4Var.a);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2 = true;
        String str = null;
        switch (this.a) {
            case 0:
                ((lxb) this.b).c();
                return;
            case 1:
                p2c p2cVar = (p2c) this.b;
                ViewPropertyAnimator duration = p2cVar.animate().alpha(0.0f).setListener(new qeb(p2cVar, (byte) 5)).setDuration(300L);
                p2cVar.b = duration;
                duration.start();
                return;
            case 2:
                f3c f3cVar = (f3c) this.b;
                shc shcVar = f3cVar.b;
                if (shcVar != null) {
                    shcVar.a(Long.valueOf(f3cVar.a.t));
                    return;
                }
                return;
            case 3:
                ((z3c) this.b).J.r.f();
                return;
            case 4:
                ((h4c) this.b).b.C0();
                return;
            case 5:
                o6c o6cVar = (o6c) ((c6a) this.b).c;
                if (o6cVar.i()) {
                    o6cVar.j();
                    return;
                }
                return;
            case 6:
                ((o7c) this.b).i();
                return;
            case 7:
                ((d9c) this.b).c.setVisibility(8);
                return;
            case 8:
                ((ns1) this.b).c.presentFragment(new zi9());
                return;
            case 9:
                dac dacVar = (dac) this.b;
                fg7 fg7Var = dacVar.n;
                String string = fg7Var.Y3.getString("translating_dialog_languages2", null);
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
                                    str4 = et2.m(1, 0, str4);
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
                                    dacVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!dacVar.v(str3)) {
                                        dacVar.a.put(parseLong, Boolean.valueOf(!z));
                                        dacVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        dacVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = fg7Var.Y3.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str5 : stringSet) {
                            try {
                                dacVar.h.add(Long.valueOf(Long.parseLong(str5)));
                            } catch (Exception e) {
                                ae4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ((qac) this.b).requestLayout();
                return;
            case 11:
                ((ddc) this.b).f();
                return;
            case 12:
                dec decVar = ((eec) this.b).a;
                if (decVar != null) {
                    decVar.i();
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
                ((ifc) this.b).invalidateSelf();
                return;
            case 15:
                as2 as2Var = (as2) this.b;
                synchronized (((AtomicMarkableReference) as2Var.h)) {
                    if (((AtomicMarkableReference) as2Var.h).isMarked()) {
                        str = (String) ((AtomicMarkableReference) as2Var.h).getReference();
                        ((AtomicMarkableReference) as2Var.h).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((cj7) as2Var.a).i((String) as2Var.c, str);
                    return;
                }
                return;
            case 16:
                a();
                return;
            case 17:
                rh4 rh4Var = ((ojc) this.b).b;
                if (rh4Var != null) {
                    rh4Var.b(false, true, false);
                    return;
                }
                return;
            case 18:
                VideoFileRenderer.b((VideoFileRenderer) this.b);
                return;
            case 19:
                ((ckc) this.b).c();
                return;
            case 20:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 21:
                okc okcVar = (okc) this.b;
                z74 z74Var = okcVar.d;
                if (z74Var != null) {
                    TextureView textureView = okcVar.n;
                    z74Var.y1();
                    if (textureView != null && textureView == z74Var.X) {
                        z74Var.y1();
                        z74Var.i1();
                        z74Var.q1(null);
                        z74Var.f1(0, 0);
                    }
                    okcVar.d.s1(okcVar.n);
                    ArrayList arrayList = okcVar.O;
                    if (arrayList != null) {
                        okcVar.j0(arrayList, okcVar.P);
                    } else {
                        boolean z3 = okcVar.W;
                        Uri uri = okcVar.S;
                        String str6 = okcVar.U;
                        if (z3) {
                            okcVar.k0(uri, str6, okcVar.T, okcVar.V);
                        } else {
                            okcVar.i0(uri, str6);
                        }
                    }
                    okcVar.g0();
                    return;
                }
                return;
            case 22:
                okc okcVar2 = (okc) ((er9) this.b).f;
                okcVar2.c0.removeCallbacksAndMessages(null);
                okcVar2.L.s(false, null);
                return;
            case 23:
                ((wkc) this.b).g = false;
                return;
            case 24:
                ((clc) this.b).a();
                return;
            case 25:
                glc glcVar = (glc) this.b;
                glcVar.h = 0.0f;
                km kmVar = glcVar.b;
                if (kmVar != null) {
                    kmVar.u();
                    glcVar.b = null;
                    return;
                }
                return;
            case 26:
                ((koc) this.b).c();
                return;
            case 27:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 28:
                ((ipc) this.b).a.y();
                return;
            default:
                ((jpc) this.b).a.y();
                return;
        }
    }
}
