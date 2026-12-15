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
public final class il4 implements Runnable {
    public final byte a;
    public final Object b;

    public il4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        m85 m85Var = (m85) this.b;
        synchronized (m85Var) {
            if (m85Var.a) {
                return;
            }
            m85Var.a = true;
            Runnable runnable = m85Var.b;
            if (runnable != null) {
                runnable.run();
                m85Var.b = null;
            }
        }
    }

    private final void b() {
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

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((ck4) this.b).g;
                if (!wkc.h(wkc.t0).p()) {
                    ArrayList T0 = filtersSetupActivity.getMessagesController().T0();
                    int i = 0;
                    while (true) {
                        if (i < T0.size()) {
                            if (((ni7) T0.get(i)).d() && i != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().I0;
                                if (i >= 0 && i < arrayList.size()) {
                                    arrayList.add(0, (ni7) arrayList.remove(i));
                                    for (int i2 = 0; i2 <= i; i2++) {
                                        ((ni7) arrayList.get(i2)).f = i2;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.h0(true);
                                }
                                filtersSetupActivity.a.A0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                m41.b0(filtersSetupActivity).J(2131624018, bm.V2(fi6.a0("LimitReachedReorderFolder", null, 2131748662, fi6.M0(2131750766, null))), fi6.M0(2131746677, null), 5000, false, new zk4(filtersSetupActivity, (byte) 2)).j();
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
                on4 on4Var = (on4) this.b;
                if (!on4Var.c) {
                    on4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 3:
                ((kp4) this.b).invalidate();
                return;
            case 4:
                rp4 rp4Var = (rp4) ((h63) this.b).b;
                rp4Var.j.invalidate();
                rp4Var.k.requestLayout();
                return;
            case 5:
                ((pp4) this.b).invalidate();
                return;
            case 6:
                eq4 eq4Var = (eq4) ((he) this.b).b;
                eq4Var.k();
                eq4Var.j();
                return;
            case 7:
                eq4 eq4Var2 = ((aq4) this.b).b;
                eq4Var2.c.dismiss();
                eq4Var2.f.removeAllViews();
                return;
            case 8:
                ((aq4) this.b).b.c.dismiss();
                return;
            case 9:
                qr4 qr4Var = (qr4) this.b;
                synchronized (qr4Var.c) {
                    if (qr4Var.h != null) {
                        try {
                            bs4 d = qr4Var.d();
                            int i3 = d.e;
                            if (i3 == 2) {
                                synchronized (qr4Var.c) {
                                }
                            }
                            if (i3 == 0) {
                                int i4 = mbc.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = qr4Var.a;
                                bs4[] bs4VarArr = {d};
                                wcf wcfVar = phc.a;
                                mcf.a("TypefaceCompat.createFromFontInfo");
                                Typeface b = phc.a.b(context, bs4VarArr, 0);
                                Trace.endSection();
                                MappedByteBuffer d2 = xcf.d(qr4Var.a, d.a);
                                if (d2 != null && b != null) {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    f9d f9dVar = new f9d(b, s4f.a(d2));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (qr4Var.c) {
                                        vue vueVar = qr4Var.h;
                                        if (vueVar != null) {
                                            vueVar.b(f9dVar);
                                        }
                                    }
                                    qr4Var.a();
                                    return;
                                }
                                throw new RuntimeException("Unable to open file.");
                            }
                            throw new RuntimeException("fetchFonts result is not OK. (" + i3 + ")");
                        } catch (Throwable th) {
                            synchronized (qr4Var.c) {
                                vue vueVar2 = qr4Var.h;
                                if (vueVar2 != null) {
                                    vueVar2.a(th);
                                }
                                qr4Var.a();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 10:
                Iterator it = ((fu4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw a37.l(it);
            case 11:
                ((ux4) this.b).b(null);
                return;
            case 12:
                ((xx4) this.b).E();
                return;
            case 13:
                ny4 ny4Var = (ny4) this.b;
                a01 a01Var = ny4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                a01Var.a = -1L;
                a01Var.b = uptimeMillis;
                if (a.x) {
                    ny4Var.i = true;
                    return;
                } else {
                    ny4Var.d(1, 0);
                    return;
                }
            case 14:
                o73 o73Var = (o73) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                ny4 ny4Var2 = (ny4) o73Var.b;
                a01 a01Var2 = ny4Var2.l;
                if (!ny4Var2.m) {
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
                bm.r(((ny4) o73Var.b).k);
                bm.g3(((ny4) o73Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 15:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 16:
                j05 j05Var = ((i05) this.b).r;
                bu8 bu8Var = new bu8(j05Var.n1, j05Var.a, null, null, null, j05Var.H0);
                bu8Var.A2 = true;
                bu8Var.T1 = true;
                j05Var.n1.showDialog(bu8Var);
                return;
            case 17:
                ((fl9) this.b).a.z0();
                return;
            case 18:
                m15 m15Var = (m15) this.b;
                Drawable drawable = m15Var.Q;
                if (drawable != null && !m15Var.b0) {
                    drawable.setAlpha(255);
                }
                m15Var.a.setAlpha(1.0f);
                if (m15Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m15Var.getParent()).removeView(m15Var);
                }
                Runnable runnable = m15Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 19:
                EditTextBoldCursor editTextBoldCursor = ((e25) this.b).n1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            case 20:
                kjc kjcVar = ((n35) this.b).P1;
                if (kjcVar != null) {
                    kjcVar.O(false);
                    return;
                }
                return;
            case 21:
                ((e35) this.b).d();
                return;
            case 22:
                ((k35) this.b).invalidateSelf();
                return;
            case 23:
                m35 m35Var = (m35) this.b;
                r9b r9bVar = m35Var.e;
                if (r9bVar != null) {
                    r9bVar.d();
                    m35Var.invalidateSelf();
                    return;
                }
                return;
            case 24:
                ((t55) this.b).k();
                return;
            case 25:
                a();
                return;
            case 26:
                ((w85) this.b).close();
                return;
            case 27:
                b();
                return;
            case 28:
                s95 s95Var = (s95) this.b;
                s95Var.c("AUTH_CANCELED");
                s95Var.e();
                if (yye.b == s95Var) {
                    yye.b = null;
                    return;
                }
                return;
            default:
                ((dr7) this.b).dismiss();
                return;
        }
    }
}
