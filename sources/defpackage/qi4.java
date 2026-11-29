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
public final class qi4 implements Runnable {
    public final byte a;
    public final Object b;

    public qi4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        l45 l45Var = (l45) this.b;
        synchronized (l45Var) {
            if (l45Var.a) {
                return;
            }
            l45Var.a = true;
            Runnable runnable = l45Var.b;
            if (runnable != null) {
                runnable.run();
                l45Var.b = null;
            }
        }
    }

    private final void b() {
        n45 n45Var = (n45) this.b;
        synchronized (n45Var) {
            if (n45Var.a) {
                return;
            }
            n45Var.a = true;
            Runnable runnable = n45Var.b;
            if (runnable != null) {
                runnable.run();
                n45Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((jh4) this.b).g;
                if (!aec.h(aec.t0).p()) {
                    ArrayList U0 = filtersSetupActivity.getMessagesController().U0();
                    int i = 0;
                    while (true) {
                        if (i < U0.size()) {
                            if (((ee7) U0.get(i)).d() && i != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().G0;
                                if (i >= 0 && i < arrayList.size()) {
                                    arrayList.add(0, (ee7) arrayList.remove(i));
                                    for (int i2 = 0; i2 <= i; i2++) {
                                        ((ee7) arrayList.get(i2)).f = i2;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.g0(true);
                                }
                                filtersSetupActivity.a.x0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                d41.b0(filtersSetupActivity).J(2131624018, hm.S2(nd6.a0("LimitReachedReorderFolder", null, 2131748666, nd6.M0(2131750740, null))), nd6.M0(2131746730, null), 5000, false, new hi4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                filtersSetupActivity.f0(null);
                return;
            case 1:
                ((CancellationSignal) this.b).cancel();
                return;
            case 2:
                xk4 xk4Var = (xk4) this.b;
                if (!xk4Var.c) {
                    xk4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 3:
                ((tm4) this.b).invalidate();
                return;
            case 4:
                an4 an4Var = (an4) ((t43) this.b).b;
                an4Var.j.invalidate();
                an4Var.k.requestLayout();
                return;
            case 5:
                ((ym4) this.b).invalidate();
                return;
            case 6:
                mn4 mn4Var = (mn4) ((me) this.b).b;
                mn4Var.k();
                mn4Var.j();
                return;
            case 7:
                mn4 mn4Var2 = ((in4) this.b).b;
                mn4Var2.c.dismiss();
                mn4Var2.f.removeAllViews();
                return;
            case 8:
                ((in4) this.b).b.c.dismiss();
                return;
            case 9:
                yo4 yo4Var = (yo4) this.b;
                synchronized (yo4Var.c) {
                    if (yo4Var.h != null) {
                        try {
                            jp4 d = yo4Var.d();
                            int i3 = d.e;
                            if (i3 == 2) {
                                synchronized (yo4Var.c) {
                                }
                            }
                            if (i3 == 0) {
                                int i4 = o4c.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = yo4Var.a;
                                jp4[] jp4VarArr = {d};
                                a5f a5fVar = uac.a;
                                a4f.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b = uac.a.b(context, jp4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = d5f.d(yo4Var.a, d.a);
                                    if (d2 != null && b != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            nba nbaVar = new nba(b, cxe.a(d2));
                                            Trace.endSection();
                                            synchronized (yo4Var.c) {
                                                ene eneVar = yo4Var.h;
                                                if (eneVar != null) {
                                                    eneVar.b(nbaVar);
                                                }
                                            }
                                            yo4Var.a();
                                            return;
                                        } catch (Throwable th) {
                                            int i5 = o4c.a;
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
                            synchronized (yo4Var.c) {
                                ene eneVar2 = yo4Var.h;
                                if (eneVar2 != null) {
                                    eneVar2.a(th2);
                                }
                                yo4Var.a();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 10:
                Iterator it = ((mr4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw ow6.l(it);
            case 11:
                ((yu4) this.b).b(null);
                return;
            case 12:
                ((bv4) this.b).E();
                return;
            case 13:
                rv4 rv4Var = (rv4) this.b;
                rz0 rz0Var = rv4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                rz0Var.a = -1L;
                rz0Var.b = uptimeMillis;
                if (a.x) {
                    rv4Var.i = true;
                    return;
                } else {
                    rv4Var.d(1, 0);
                    return;
                }
            case 14:
                a63 a63Var = (a63) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                rv4 rv4Var2 = (rv4) a63Var.b;
                rz0 rz0Var2 = rv4Var2.l;
                if (!rv4Var2.m) {
                    rz0Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    rz0Var2.a = j;
                } else {
                    j = rz0Var2.a;
                    if (j < 0) {
                        j = Math.max(300 + uptimeMillis2, rz0Var2.b + 1000);
                        rz0Var2.a = j;
                    }
                }
                hm.r(((rv4) a63Var.b).k);
                hm.d3(((rv4) a63Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 15:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 16:
                lx4 lx4Var = ((kx4) this.b).r;
                wn8 wn8Var = new wn8(lx4Var.r1, lx4Var.a, null, null, null, lx4Var.J0);
                wn8Var.E2 = true;
                wn8Var.X1 = true;
                lx4Var.r1.showDialog(wn8Var);
                return;
            case 17:
                rx4 rx4Var = (rx4) this.b;
                Drawable drawable = rx4Var.Q;
                if (drawable != null && !rx4Var.b0) {
                    drawable.setAlpha(255);
                }
                rx4Var.a.setAlpha(1.0f);
                if (rx4Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) rx4Var.getParent()).removeView(rx4Var);
                }
                Runnable runnable = rx4Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                EditTextBoldCursor editTextBoldCursor = ((hy4) this.b).r1;
                editTextBoldCursor.requestFocus();
                hm.E3(editTextBoldCursor);
                return;
            case 19:
                ncc nccVar = ((rz4) this.b).T1;
                if (nccVar != null) {
                    nccVar.O(false);
                    return;
                }
                return;
            case 20:
                ((iz4) this.b).c();
                return;
            case 21:
                ((oz4) this.b).invalidateSelf();
                return;
            case 22:
                qz4 qz4Var = (qz4) this.b;
                s2b s2bVar = qz4Var.e;
                if (s2bVar != null) {
                    s2bVar.d();
                    qz4Var.invalidateSelf();
                    return;
                }
                return;
            case 23:
                ((t15) this.b).k();
                return;
            case 24:
                a();
                return;
            case 25:
                ((v45) this.b).close();
                return;
            case 26:
                b();
                return;
            case 27:
                i55 i55Var = (i55) this.b;
                i55Var.c("AUTH_CANCELED");
                i55Var.e();
                if (hre.b == i55Var) {
                    hre.b = null;
                    return;
                }
                return;
            case 28:
                ((ym7) this.b).dismiss();
                return;
            default:
                j75 j75Var = (j75) this.b;
                j75Var.b.g3.O(true);
                j75Var.Z(true);
                return;
        }
    }
}
