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
public final class cub implements Runnable {
    public final byte a;
    public final Object b;

    public cub(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cub.a():void");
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
            ((gm7) it2Var.a).i((String) it2Var.c, str);
        }
    }

    @Override
    public final void run() {
        boolean z;
        Map map = null;
        int i = 0;
        switch (this.a) {
            case 0:
                hub hubVar = (hub) this.b;
                v37 v37Var = hubVar.b;
                int i2 = dlc.t0;
                hubVar.c = i2;
                hubVar.d = bm.d1(lj7.s1(i2).Z3, "auto_lastSelectedDialog", 0L);
                hubVar.e = false;
                hubVar.f = false;
                hubVar.g.clear();
                hubVar.h.b();
                hubVar.i.b();
                hubVar.j.b();
                hubVar.k.b();
                hubVar.l.b();
                try {
                    v37Var.p0(null);
                    ((i37) v37Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 1:
                rv7.f(((gub) this.b).g.c).k(153, 0);
                return;
            case 2:
                bm.H3(((wvb) this.b).s0);
                return;
            case 3:
                rwb rwbVar = (rwb) this.b;
                rwbVar.C.invalidate();
                rwbVar.R();
                return;
            case 4:
                ((rwb) ((uw3) this.b).c).R();
                return;
            case 5:
                ((twb) this.b).a();
                return;
            case 6:
                exb exbVar = (exb) this.b;
                exbVar.P = true;
                exbVar.M.onFirstFrameRendered();
                return;
            case 7:
                ArrayList arrayList = ((ixb) this.b).a;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof yd2) {
                        ((yd2) arrayList.get(i3)).o3(false, false);
                        ((yd2) arrayList.get(i3)).q3(false, false, false);
                    }
                }
                return;
            case 8:
                Drawable drawable = (Drawable) this.b;
                cyb.d = null;
                cyb.L();
                if (!cyb.b) {
                    cyb.i(drawable);
                    cyb.g(drawable);
                }
                rv7.e().k(282, new Object[0]);
                return;
            case 9:
                b1c b1cVar = (b1c) this.b;
                b1cVar.E = -1;
                while (true) {
                    yd2[] yd2VarArr = b1cVar.r;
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
                h1c h1cVar = (h1c) this.b;
                h1cVar.K = null;
                h1cVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(f73.f).start();
                return;
            case 11:
                a();
                return;
            case 12:
                n2c n2cVar = (n2c) this.b;
                q2c q2cVar = n2cVar.c;
                if (q2cVar != null) {
                    long j = q2cVar.a;
                    if (j > 0) {
                        n2cVar.e = j;
                        n2cVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((q2c) this.b).c();
                return;
            case 14:
                t7c t7cVar = (t7c) this.b;
                ViewPropertyAnimator duration = t7cVar.animate().alpha(0.0f).setListener(new hcb(t7cVar, (byte) 13)).setDuration(300L);
                t7cVar.b = duration;
                duration.start();
                return;
            case 15:
                j8c j8cVar = (j8c) this.b;
                xmc xmcVar = j8cVar.b;
                if (xmcVar != null) {
                    xmcVar.a(Long.valueOf(j8cVar.a.u));
                    return;
                }
                return;
            case 16:
                ((d9c) this.b).J.r.f();
                return;
            case 17:
                ((l9c) this.b).b.E0();
                return;
            case 18:
                rbc rbcVar = (rbc) ((haa) this.b).c;
                if (rbcVar.i()) {
                    rbcVar.j();
                    return;
                }
                return;
            case 19:
                ((rcc) this.b).i();
                return;
            case 20:
                ((gec) this.b).c.setVisibility(8);
                return;
            case 21:
                ((it1) this.b).c.presentFragment(new ym9());
                return;
            case 22:
                hfc hfcVar = (hfc) this.b;
                lj7 lj7Var = hfcVar.n;
                String string = lj7Var.a4.getString("translating_dialog_languages2", null);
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
                                    hfcVar.e.put(Long.valueOf(parseLong), str2);
                                    if (!hfcVar.w(str2)) {
                                        hfcVar.a.put(parseLong, Boolean.valueOf(!z));
                                        hfcVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str3 != null) {
                                        hfcVar.d.put(Long.valueOf(parseLong), str3);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = lj7Var.a4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str4 : stringSet) {
                            try {
                                hfcVar.h.add(Long.valueOf(Long.parseLong(str4)));
                            } catch (Exception e) {
                                bg4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 23:
                ((vfc) this.b).requestLayout();
                return;
            case 24:
                ((eic) this.b).f();
                return;
            case 25:
                fjc fjcVar = ((gjc) this.b).a;
                if (fjcVar != null) {
                    fjcVar.i();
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
                ((lkc) this.b).invalidateSelf();
                return;
            case 28:
                b();
                return;
            default:
                vl4 vl4Var = (vl4) this.b;
                ((AtomicReference) vl4Var.c).set(null);
                synchronized (vl4Var) {
                    if (((AtomicMarkableReference) vl4Var.b).isMarked()) {
                        map = ((h46) ((AtomicMarkableReference) vl4Var.b).getReference()).a();
                        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) vl4Var.b;
                        atomicMarkableReference.set((h46) atomicMarkableReference.getReference(), false);
                    }
                }
                if (map != null) {
                    it2 it2Var = (it2) vl4Var.d;
                    ((gm7) it2Var.a).h((String) it2Var.c, map, vl4Var.a);
                    return;
                }
                return;
        }
    }
}
