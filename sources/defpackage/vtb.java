package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.Components.UndoView;
public final class vtb implements Runnable {
    public final byte a;
    public final Object b;

    public vtb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vtb.a():void");
    }

    private final void b() {
        boolean z;
        String str;
        it2 it2Var = (it2) this.b;
        synchronized (((AtomicMarkableReference) it2Var.h)) {
            z = false;
            if (((AtomicMarkableReference) it2Var.h).isMarked()) {
                str = (String) ((AtomicMarkableReference) it2Var.h).getReference();
                ((AtomicMarkableReference) it2Var.h).set(str, false);
                z = true;
            } else {
                str = null;
            }
        }
        if (z) {
            ((dm7) it2Var.a).i((String) it2Var.c, str);
        }
    }

    @Override
    public final void run() {
        boolean z;
        Map map = null;
        int i = 0;
        switch (this.a) {
            case 0:
                aub aubVar = (aub) this.b;
                s37 s37Var = aubVar.b;
                int i2 = wkc.t0;
                aubVar.c = i2;
                aubVar.d = bm.d1(ij7.s1(i2).Z3, "auto_lastSelectedDialog", 0L);
                aubVar.e = false;
                aubVar.f = false;
                aubVar.g.clear();
                aubVar.h.b();
                aubVar.i.b();
                aubVar.j.b();
                aubVar.k.b();
                aubVar.l.b();
                try {
                    s37Var.p0(null);
                    ((f37) s37Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 1:
                ov7.f(((ztb) this.b).g.c).k(153, 0);
                return;
            case 2:
                bm.H3(((pvb) this.b).s0);
                return;
            case 3:
                kwb kwbVar = (kwb) this.b;
                kwbVar.C.invalidate();
                kwbVar.R();
                return;
            case 4:
                ((kwb) ((sw3) this.b).c).R();
                return;
            case 5:
                ((mwb) this.b).a();
                return;
            case 6:
                xwb xwbVar = (xwb) this.b;
                xwbVar.P = true;
                xwbVar.M.onFirstFrameRendered();
                return;
            case 7:
                ArrayList arrayList = ((bxb) this.b).a;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof yd2) {
                        ((yd2) arrayList.get(i3)).n3(false, false);
                        ((yd2) arrayList.get(i3)).p3(false, false, false);
                    }
                }
                return;
            case 8:
                Drawable drawable = (Drawable) this.b;
                vxb.d = null;
                vxb.L();
                if (!vxb.b) {
                    vxb.i(drawable);
                    vxb.g(drawable);
                }
                ov7.e().k(282, new Object[0]);
                return;
            case 9:
                u0c u0cVar = (u0c) this.b;
                u0cVar.E = -1;
                while (true) {
                    yd2[] yd2VarArr = u0cVar.r;
                    if (i < yd2VarArr.length) {
                        yd2 yd2Var = yd2VarArr[i];
                        if (yd2Var != null) {
                            yd2Var.invalidate();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 10:
                a1c a1cVar = (a1c) this.b;
                a1cVar.K = null;
                a1cVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(f73.f).start();
                return;
            case 11:
                a();
                return;
            case 12:
                f2c f2cVar = (f2c) this.b;
                i2c i2cVar = f2cVar.c;
                if (i2cVar != null) {
                    long j = i2cVar.a;
                    if (j > 0) {
                        f2cVar.e = j;
                        f2cVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((i2c) this.b).c();
                return;
            case 14:
                m7c m7cVar = (m7c) this.b;
                ViewPropertyAnimator duration = m7cVar.animate().alpha(0.0f).setListener(new ecb(m7cVar, (byte) 13)).setDuration(300L);
                m7cVar.b = duration;
                duration.start();
                return;
            case 15:
                c8c c8cVar = (c8c) this.b;
                qmc qmcVar = c8cVar.b;
                if (qmcVar != null) {
                    qmcVar.a(Long.valueOf(c8cVar.a.u));
                    return;
                }
                return;
            case 16:
                ((w8c) this.b).J.r.f();
                return;
            case 17:
                ((e9c) this.b).b.E0();
                return;
            case 18:
                kbc kbcVar = (kbc) ((eaa) this.b).c;
                if (kbcVar.i()) {
                    kbcVar.j();
                    return;
                }
                return;
            case 19:
                ((kcc) this.b).i();
                return;
            case 20:
                ((zdc) this.b).c.setVisibility(8);
                return;
            case 21:
                ((it1) this.b).c.presentFragment(new vm9());
                return;
            case 22:
                afc afcVar = (afc) this.b;
                ij7 ij7Var = afcVar.n;
                String string = ij7Var.a4.getString("translating_dialog_languages2", null);
                if (string != null) {
                    for (String str : string.split(";")) {
                        String[] split = str.split("=");
                        if (split.length >= 2) {
                            long parseLong = Long.parseLong(split[0]);
                            String[] split2 = split[1].split(">");
                            if (split2.length == 2) {
                                String str2 = split2[0];
                                String str3 = split2[1];
                                if (str3.length() > 0 && str3.charAt(str3.length() - 1) == '!') {
                                    str3 = zu2.l(1, 0, str3);
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if ("null".equals(str2)) {
                                    str2 = null;
                                }
                                if ("null".equals(str3)) {
                                    str3 = null;
                                }
                                if (str2 != null) {
                                    afcVar.e.put(Long.valueOf(parseLong), str2);
                                    if (!afcVar.w(str2)) {
                                        afcVar.a.put(parseLong, Boolean.valueOf(!z));
                                        afcVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str3 != null) {
                                        afcVar.d.put(Long.valueOf(parseLong), str3);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = ij7Var.a4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str4 : stringSet) {
                            try {
                                afcVar.h.add(Long.valueOf(Long.parseLong(str4)));
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 23:
                ((ofc) this.b).requestLayout();
                return;
            case 24:
                ((xhc) this.b).f();
                return;
            case 25:
                yic yicVar = ((zic) this.b).a;
                if (yicVar != null) {
                    yicVar.i();
                    return;
                }
                return;
            case 26:
                UndoView undoView = (UndoView) this.b;
                int i4 = UndoView.j0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            case 27:
                ((ekc) this.b).invalidateSelf();
                return;
            case 28:
                b();
                return;
            default:
                tl4 tl4Var = (tl4) this.b;
                ((AtomicReference) tl4Var.c).set(null);
                synchronized (tl4Var) {
                    if (((AtomicMarkableReference) tl4Var.b).isMarked()) {
                        map = ((f46) ((AtomicMarkableReference) tl4Var.b).getReference()).a();
                        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) tl4Var.b;
                        atomicMarkableReference.set((f46) atomicMarkableReference.getReference(), false);
                    }
                }
                if (map != null) {
                    it2 it2Var = (it2) tl4Var.d;
                    ((dm7) it2Var.a).h((String) it2Var.c, map, tl4Var.a);
                    return;
                }
                return;
        }
    }
}
