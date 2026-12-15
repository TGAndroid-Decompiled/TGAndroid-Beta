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
public final class kl4 implements Runnable {
    public final byte a;
    public final Object b;

    public kl4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        o85 o85Var = (o85) this.b;
        synchronized (o85Var) {
            if (o85Var.a) {
                return;
            }
            o85Var.a = true;
            Runnable runnable = o85Var.b;
            if (runnable != null) {
                runnable.run();
                o85Var.b = null;
            }
        }
    }

    private final void b() {
        q85 q85Var = (q85) this.b;
        synchronized (q85Var) {
            if (q85Var.a) {
                return;
            }
            q85Var.a = true;
            Runnable runnable = q85Var.b;
            if (runnable != null) {
                runnable.run();
                q85Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((ek4) this.b).g;
                if (!dlc.h(dlc.t0).p()) {
                    ArrayList T0 = filtersSetupActivity.getMessagesController().T0();
                    int i = 0;
                    while (true) {
                        if (i < T0.size()) {
                            if (((qi7) T0.get(i)).d() && i != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().I0;
                                if (i >= 0 && i < arrayList.size()) {
                                    arrayList.add(0, (qi7) arrayList.remove(i));
                                    for (int i2 = 0; i2 <= i; i2++) {
                                        ((qi7) arrayList.get(i2)).f = i2;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.h0(true);
                                }
                                filtersSetupActivity.a.A0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                m41.b0(filtersSetupActivity).J(2131624018, bm.V2(hi6.a0("LimitReachedReorderFolder", null, 2131748662, hi6.M0(2131750766, null))), hi6.M0(2131746677, null), 5000, false, new bl4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                filtersSetupActivity.g0(null);
                return;
            case 1:
                ((CancellationSignal) this.b).cancel();
                return;
            case 2:
                qn4 qn4Var = (qn4) this.b;
                if (!qn4Var.c) {
                    qn4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 3:
                ((mp4) this.b).invalidate();
                return;
            case 4:
                tp4 tp4Var = (tp4) ((h63) this.b).b;
                tp4Var.j.invalidate();
                tp4Var.k.requestLayout();
                return;
            case 5:
                ((rp4) this.b).invalidate();
                return;
            case 6:
                gq4 gq4Var = (gq4) ((he) this.b).b;
                gq4Var.k();
                gq4Var.j();
                return;
            case 7:
                gq4 gq4Var2 = ((cq4) this.b).b;
                gq4Var2.c.dismiss();
                gq4Var2.f.removeAllViews();
                return;
            case 8:
                ((cq4) this.b).b.c.dismiss();
                return;
            case 9:
                sr4 sr4Var = (sr4) this.b;
                synchronized (sr4Var.c) {
                    if (sr4Var.h != null) {
                        try {
                            ds4 d = sr4Var.d();
                            int i3 = d.e;
                            if (i3 == 2) {
                                synchronized (sr4Var.c) {
                                }
                            }
                            if (i3 == 0) {
                                int i4 = tbc.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = sr4Var.a;
                                ds4[] ds4VarArr = {d};
                                gdf gdfVar = whc.a;
                                wcf.a("TypefaceCompat.createFromFontInfo");
                                Typeface b = whc.a.b(context, ds4VarArr, 0);
                                Trace.endSection();
                                MappedByteBuffer d2 = hdf.d(sr4Var.a, d.a);
                                if (d2 != null && b != null) {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    o9d o9dVar = new o9d(b, c5f.a(d2));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (sr4Var.c) {
                                        fve fveVar = sr4Var.h;
                                        if (fveVar != null) {
                                            fveVar.b(o9dVar);
                                        }
                                    }
                                    sr4Var.a();
                                    return;
                                }
                                throw new RuntimeException("Unable to open file.");
                            }
                            throw new RuntimeException("fetchFonts result is not OK. (" + i3 + ")");
                        } catch (Throwable th) {
                            synchronized (sr4Var.c) {
                                fve fveVar2 = sr4Var.h;
                                if (fveVar2 != null) {
                                    fveVar2.a(th);
                                }
                                sr4Var.a();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 10:
                Iterator it = ((hu4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw d37.l(it);
            case 11:
                ((wx4) this.b).b(null);
                return;
            case 12:
                ((zx4) this.b).E();
                return;
            case 13:
                py4 py4Var = (py4) this.b;
                a01 a01Var = py4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                a01Var.a = -1L;
                a01Var.b = uptimeMillis;
                if (a.x) {
                    py4Var.i = true;
                    return;
                } else {
                    py4Var.d(1, 0);
                    return;
                }
            case 14:
                o73 o73Var = (o73) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                py4 py4Var2 = (py4) o73Var.b;
                a01 a01Var2 = py4Var2.l;
                if (!py4Var2.m) {
                    a01Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    a01Var2.a = j;
                } else {
                    j = a01Var2.a;
                    if (j < 0) {
                        j = Math.max(300 + uptimeMillis2, a01Var2.b + 1000);
                        a01Var2.a = j;
                    }
                }
                bm.r(((py4) o73Var.b).k);
                bm.g3(((py4) o73Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 15:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 16:
                l05 l05Var = ((k05) this.b).r;
                eu8 eu8Var = new eu8(l05Var.n1, l05Var.a, null, null, null, l05Var.H0);
                eu8Var.A2 = true;
                eu8Var.T1 = true;
                l05Var.n1.showDialog(eu8Var);
                return;
            case 17:
                ((il9) this.b).a.z0();
                return;
            case 18:
                o15 o15Var = (o15) this.b;
                Drawable drawable = o15Var.Q;
                if (drawable != null && !o15Var.b0) {
                    drawable.setAlpha(255);
                }
                o15Var.a.setAlpha(1.0f);
                if (o15Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) o15Var.getParent()).removeView(o15Var);
                }
                Runnable runnable = o15Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 19:
                EditTextBoldCursor editTextBoldCursor = ((g25) this.b).n1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            case 20:
                rjc rjcVar = ((p35) this.b).P1;
                if (rjcVar != null) {
                    rjcVar.O(false);
                    return;
                }
                return;
            case 21:
                ((g35) this.b).d();
                return;
            case 22:
                ((m35) this.b).invalidateSelf();
                return;
            case 23:
                o35 o35Var = (o35) this.b;
                u9b u9bVar = o35Var.e;
                if (u9bVar != null) {
                    u9bVar.d();
                    o35Var.invalidateSelf();
                    return;
                }
                return;
            case 24:
                ((v55) this.b).k();
                return;
            case 25:
                a();
                return;
            case 26:
                ((y85) this.b).close();
                return;
            case 27:
                b();
                return;
            case 28:
                u95 u95Var = (u95) this.b;
                u95Var.c("AUTH_CANCELED");
                u95Var.e();
                if (ize.b == u95Var) {
                    ize.b = null;
                    return;
                }
                return;
            default:
                ((gr7) this.b).dismiss();
                return;
        }
    }
}
