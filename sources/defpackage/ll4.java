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
public final class ll4 implements Runnable {
    public final byte a;
    public final Object b;

    public ll4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        p85 p85Var = (p85) this.b;
        synchronized (p85Var) {
            if (p85Var.a) {
                return;
            }
            p85Var.a = true;
            Runnable runnable = p85Var.b;
            if (runnable != null) {
                runnable.run();
                p85Var.b = null;
            }
        }
    }

    private final void b() {
        r85 r85Var = (r85) this.b;
        synchronized (r85Var) {
            if (r85Var.a) {
                return;
            }
            r85Var.a = true;
            Runnable runnable = r85Var.b;
            if (runnable != null) {
                runnable.run();
                r85Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((fk4) this.b).g;
                if (!glc.h(glc.t0).p()) {
                    ArrayList T0 = filtersSetupActivity.getMessagesController().T0();
                    int i = 0;
                    while (true) {
                        if (i < T0.size()) {
                            if (((ri7) T0.get(i)).d() && i != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().I0;
                                if (i >= 0 && i < arrayList.size()) {
                                    arrayList.add(0, (ri7) arrayList.remove(i));
                                    for (int i2 = 0; i2 <= i; i2++) {
                                        ((ri7) arrayList.get(i2)).f = i2;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.h0(true);
                                }
                                filtersSetupActivity.a.A0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                m41.b0(filtersSetupActivity).J(2131624018, bm.V2(ii6.a0("LimitReachedReorderFolder", null, 2131748662, ii6.M0(2131750766, null))), ii6.M0(2131746677, null), 5000, false, new cl4(filtersSetupActivity, (byte) 2)).j();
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
                rn4 rn4Var = (rn4) this.b;
                if (!rn4Var.c) {
                    rn4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 3:
                ((np4) this.b).invalidate();
                return;
            case 4:
                up4 up4Var = (up4) ((h63) this.b).b;
                up4Var.j.invalidate();
                up4Var.k.requestLayout();
                return;
            case 5:
                ((sp4) this.b).invalidate();
                return;
            case 6:
                hq4 hq4Var = (hq4) ((he) this.b).b;
                hq4Var.k();
                hq4Var.j();
                return;
            case 7:
                hq4 hq4Var2 = ((dq4) this.b).b;
                hq4Var2.c.dismiss();
                hq4Var2.f.removeAllViews();
                return;
            case 8:
                ((dq4) this.b).b.c.dismiss();
                return;
            case 9:
                tr4 tr4Var = (tr4) this.b;
                synchronized (tr4Var.c) {
                    if (tr4Var.h != null) {
                        try {
                            es4 d = tr4Var.d();
                            int i3 = d.e;
                            if (i3 == 2) {
                                synchronized (tr4Var.c) {
                                }
                            }
                            if (i3 == 0) {
                                int i4 = vbc.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = tr4Var.a;
                                es4[] es4VarArr = {d};
                                idf idfVar = yhc.a;
                                ycf.a("TypefaceCompat.createFromFontInfo");
                                Typeface b = yhc.a.b(context, es4VarArr, 0);
                                Trace.endSection();
                                MappedByteBuffer d2 = jdf.d(tr4Var.a, d.a);
                                if (d2 != null && b != null) {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    q9d q9dVar = new q9d(b, e5f.a(d2));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (tr4Var.c) {
                                        hve hveVar = tr4Var.h;
                                        if (hveVar != null) {
                                            hveVar.b(q9dVar);
                                        }
                                    }
                                    tr4Var.a();
                                    return;
                                }
                                throw new RuntimeException("Unable to open file.");
                            }
                            throw new RuntimeException("fetchFonts result is not OK. (" + i3 + ")");
                        } catch (Throwable th) {
                            synchronized (tr4Var.c) {
                                hve hveVar2 = tr4Var.h;
                                if (hveVar2 != null) {
                                    hveVar2.a(th);
                                }
                                tr4Var.a();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 10:
                Iterator it = ((iu4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw e37.l(it);
            case 11:
                ((xx4) this.b).b(null);
                return;
            case 12:
                ((ay4) this.b).E();
                return;
            case 13:
                qy4 qy4Var = (qy4) this.b;
                a01 a01Var = qy4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                a01Var.a = -1L;
                a01Var.b = uptimeMillis;
                if (a.x) {
                    qy4Var.i = true;
                    return;
                } else {
                    qy4Var.d(1, 0);
                    return;
                }
            case 14:
                o73 o73Var = (o73) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                qy4 qy4Var2 = (qy4) o73Var.b;
                a01 a01Var2 = qy4Var2.l;
                if (!qy4Var2.m) {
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
                bm.r(((qy4) o73Var.b).k);
                bm.g3(((qy4) o73Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 15:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 16:
                m05 m05Var = ((l05) this.b).r;
                fu8 fu8Var = new fu8(m05Var.n1, m05Var.a, null, null, null, m05Var.H0);
                fu8Var.A2 = true;
                fu8Var.T1 = true;
                m05Var.n1.showDialog(fu8Var);
                return;
            case 17:
                ((jl9) this.b).a.z0();
                return;
            case 18:
                p15 p15Var = (p15) this.b;
                Drawable drawable = p15Var.Q;
                if (drawable != null && !p15Var.b0) {
                    drawable.setAlpha(255);
                }
                p15Var.a.setAlpha(1.0f);
                if (p15Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) p15Var.getParent()).removeView(p15Var);
                }
                Runnable runnable = p15Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 19:
                EditTextBoldCursor editTextBoldCursor = ((h25) this.b).n1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            case 20:
                tjc tjcVar = ((q35) this.b).P1;
                if (tjcVar != null) {
                    tjcVar.O(false);
                    return;
                }
                return;
            case 21:
                ((h35) this.b).d();
                return;
            case 22:
                ((n35) this.b).invalidateSelf();
                return;
            case 23:
                p35 p35Var = (p35) this.b;
                v9b v9bVar = p35Var.e;
                if (v9bVar != null) {
                    v9bVar.d();
                    p35Var.invalidateSelf();
                    return;
                }
                return;
            case 24:
                ((w55) this.b).k();
                return;
            case 25:
                a();
                return;
            case 26:
                ((z85) this.b).close();
                return;
            case 27:
                b();
                return;
            case 28:
                v95 v95Var = (v95) this.b;
                v95Var.c("AUTH_CANCELED");
                v95Var.e();
                if (kze.b == v95Var) {
                    kze.b = null;
                    return;
                }
                return;
            default:
                ((hr7) this.b).dismiss();
                return;
        }
    }
}
