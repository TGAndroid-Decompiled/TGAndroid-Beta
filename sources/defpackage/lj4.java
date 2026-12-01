package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.CancellationSignal;
import android.os.SystemClock;
import android.os.Trace;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.FiltersSetupActivity;
public final class lj4 implements Runnable {
    public final byte a;
    public final Object b;

    public lj4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        h55 h55Var = (h55) this.b;
        synchronized (h55Var) {
            if (h55Var.a) {
                return;
            }
            h55Var.a = true;
            Runnable runnable = h55Var.b;
            if (runnable != null) {
                runnable.run();
                h55Var.b = null;
            }
        }
    }

    private final void b() {
        j55 j55Var = (j55) this.b;
        synchronized (j55Var) {
            if (j55Var.a) {
                return;
            }
            j55Var.a = true;
            Runnable runnable = j55Var.b;
            if (runnable != null) {
                runnable.run();
                j55Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((ei4) this.b).g;
                if (!yfc.h(yfc.t0).p()) {
                    ArrayList T0 = filtersSetupActivity.getMessagesController().T0();
                    int i = 0;
                    while (true) {
                        if (i < T0.size()) {
                            if (((lf7) T0.get(i)).d() && i != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().G0;
                                if (i >= 0 && i < arrayList.size()) {
                                    arrayList.add(0, (lf7) arrayList.remove(i));
                                    for (int i2 = 0; i2 <= i; i2++) {
                                        ((lf7) arrayList.get(i2)).f = i2;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.f0(true);
                                }
                                filtersSetupActivity.a.z0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                p31.b0(filtersSetupActivity).J(2131624018, gl.T2(ue6.a0("LimitReachedReorderFolder", null, 2131748690, ue6.M0(2131750764, null))), ue6.M0(2131746754, null), 5000, false, new cj4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                filtersSetupActivity.e0(null);
                return;
            case 1:
                ((CancellationSignal) this.b).cancel();
                return;
            case 2:
                rl4 rl4Var = (rl4) this.b;
                if (!rl4Var.c) {
                    rl4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 3:
                ((nn4) this.b).invalidate();
                return;
            case 4:
                wn4 wn4Var = (wn4) ((s43) this.b).b;
                wn4Var.j.invalidate();
                wn4Var.k.requestLayout();
                return;
            case 5:
                ((tn4) this.b).invalidate();
                return;
            case 6:
                io4 io4Var = (io4) ((ld) this.b).b;
                io4Var.k();
                io4Var.j();
                return;
            case 7:
                io4 io4Var2 = ((eo4) this.b).b;
                io4Var2.c.dismiss();
                io4Var2.f.removeAllViews();
                return;
            case 8:
                ((eo4) this.b).b.c.dismiss();
                return;
            case 9:
                up4 up4Var = (up4) this.b;
                synchronized (up4Var.c) {
                    if (up4Var.h != null) {
                        try {
                            fq4 d = up4Var.d();
                            int i3 = d.e;
                            if (i3 == 2) {
                                synchronized (up4Var.c) {
                                }
                            }
                            if (i3 == 0) {
                                int i4 = n6c.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = up4Var.a;
                                fq4[] fq4VarArr = {d};
                                l7f l7fVar = scc.a;
                                a7f.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b = scc.a.b(context, fq4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = o7f.d(up4Var.a, d.a);
                                    if (d2 != null && b != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            oda odaVar = new oda(b, mze.a(d2));
                                            Trace.endSection();
                                            synchronized (up4Var.c) {
                                                tpe tpeVar = up4Var.h;
                                                if (tpeVar != null) {
                                                    tpeVar.b(odaVar);
                                                }
                                            }
                                            up4Var.a();
                                            return;
                                        } catch (Throwable th) {
                                            int i5 = n6c.a;
                                            throw th;
                                        }
                                    }
                                    throw new RuntimeException("Unable to open file.");
                                } finally {
                                    Trace.endSection();
                                }
                            }
                            throw new RuntimeException("fetchFonts result is not OK. (" + i3 + ")");
                        } catch (Throwable th2) {
                            synchronized (up4Var.c) {
                                tpe tpeVar2 = up4Var.h;
                                if (tpeVar2 != null) {
                                    tpeVar2.a(th2);
                                }
                                up4Var.a();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 10:
                Iterator it = ((is4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw rw6.l(it);
            case 11:
                ((uv4) this.b).b(null);
                return;
            case 12:
                ((xv4) this.b).E();
                return;
            case 13:
                nw4 nw4Var = (nw4) this.b;
                dz0 dz0Var = nw4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                dz0Var.a = -1L;
                dz0Var.b = uptimeMillis;
                if (a.x) {
                    nw4Var.i = true;
                    return;
                } else {
                    nw4Var.d(1, 0);
                    return;
                }
            case 14:
                z53 z53Var = (z53) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                nw4 nw4Var2 = (nw4) z53Var.b;
                dz0 dz0Var2 = nw4Var2.l;
                if (!nw4Var2.m) {
                    dz0Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    dz0Var2.a = j;
                } else {
                    j = dz0Var2.a;
                    if (j < 0) {
                        j = Math.max(300 + uptimeMillis2, dz0Var2.b + 1000);
                        dz0Var2.a = j;
                    }
                }
                gl.r(((nw4) z53Var.b).k);
                gl.e3(((nw4) z53Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 15:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 16:
                hy4 hy4Var = ((gy4) this.b).r;
                xp8 xp8Var = new xp8(hy4Var.n1, hy4Var.a, null, null, null, hy4Var.H0);
                xp8Var.A2 = true;
                xp8Var.T1 = true;
                hy4Var.n1.showDialog(xp8Var);
                return;
            case 17:
                ny4 ny4Var = (ny4) this.b;
                Drawable drawable = ny4Var.Q;
                if (drawable != null && !ny4Var.b0) {
                    drawable.setAlpha(255);
                }
                ny4Var.a.setAlpha(1.0f);
                if (ny4Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ny4Var.getParent()).removeView(ny4Var);
                }
                Runnable runnable = ny4Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                EditTextBoldCursor editTextBoldCursor = ((cz4) this.b).n1;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                return;
            case 19:
                lec lecVar = ((m05) this.b).P1;
                if (lecVar != null) {
                    lecVar.O(false);
                    return;
                }
                return;
            case 20:
                ((d05) this.b).c();
                return;
            case 21:
                ((j05) this.b).invalidateSelf();
                return;
            case 22:
                l05 l05Var = (l05) this.b;
                t4b t4bVar = l05Var.e;
                if (t4bVar != null) {
                    t4bVar.d();
                    l05Var.invalidateSelf();
                    return;
                }
                return;
            case 23:
                ((p25) this.b).k();
                return;
            case 24:
                a();
                return;
            case 25:
                ((r55) this.b).close();
                return;
            case 26:
                b();
                return;
            case 27:
                n65 n65Var = (n65) this.b;
                n65Var.c("AUTH_CANCELED");
                n65Var.e();
                if (wte.b == n65Var) {
                    wte.b = null;
                    return;
                }
                return;
            case 28:
                ((eo7) this.b).dismiss();
                return;
            default:
                o85 o85Var = (o85) this.b;
                o85Var.b.g3.O(true);
                o85Var.Y(true);
                return;
        }
    }
}
