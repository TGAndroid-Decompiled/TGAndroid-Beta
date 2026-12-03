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
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ul4 implements Runnable {
    public final byte a;
    public final Object b;

    public ul4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        b65 b65Var = (b65) this.b;
        synchronized (b65Var) {
            if (b65Var.a) {
                return;
            }
            b65Var.a = true;
            Runnable runnable = b65Var.b;
            if (runnable != null) {
                runnable.run();
                b65Var.b = null;
            }
        }
    }

    private final void b() {
        d65 d65Var = (d65) this.b;
        synchronized (d65Var) {
            if (d65Var.a) {
                return;
            }
            d65Var.a = true;
            Runnable runnable = d65Var.b;
            if (runnable != null) {
                runnable.run();
                d65Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((CancellationSignal) this.b).cancel();
                return;
            case 1:
                lm4 lm4Var = (lm4) this.b;
                if (!lm4Var.c) {
                    lm4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 2:
                ((ho4) this.b).invalidate();
                return;
            case 3:
                po4 po4Var = (po4) ((l53) this.b).b;
                po4Var.j.invalidate();
                po4Var.k.requestLayout();
                return;
            case 4:
                ((mo4) this.b).invalidate();
                return;
            case 5:
                bp4 bp4Var = (bp4) ((td) this.b).b;
                bp4Var.k();
                bp4Var.j();
                return;
            case 6:
                bp4 bp4Var2 = ((xo4) this.b).b;
                bp4Var2.c.dismiss();
                bp4Var2.f.removeAllViews();
                return;
            case 7:
                ((xo4) this.b).b.c.dismiss();
                return;
            case 8:
                nq4 nq4Var = (nq4) this.b;
                synchronized (nq4Var.c) {
                    if (nq4Var.h != null) {
                        try {
                            yq4 d = nq4Var.d();
                            int i = d.e;
                            if (i == 2) {
                                synchronized (nq4Var.c) {
                                }
                            }
                            if (i == 0) {
                                int i2 = k7c.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = nq4Var.a;
                                yq4[] yq4VarArr = {d};
                                o8f o8fVar = rdc.a;
                                c8f.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b = rdc.a.b(context, yq4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = r8f.d(nq4Var.a, d.a);
                                    if (d2 != null && b != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            gea geaVar = new gea(b, n0f.a(d2));
                                            Trace.endSection();
                                            synchronized (nq4Var.c) {
                                                vqe vqeVar = nq4Var.h;
                                                if (vqeVar != null) {
                                                    vqeVar.b(geaVar);
                                                }
                                            }
                                            nq4Var.a();
                                            return;
                                        } catch (Throwable th) {
                                            int i3 = k7c.a;
                                            throw th;
                                        }
                                    }
                                    throw new RuntimeException("Unable to open file.");
                                } finally {
                                    Trace.endSection();
                                }
                            }
                            throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                        } catch (Throwable th2) {
                            synchronized (nq4Var.c) {
                                vqe vqeVar2 = nq4Var.h;
                                if (vqeVar2 != null) {
                                    vqeVar2.a(th2);
                                }
                                nq4Var.a();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 9:
                Iterator it = ((bt4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw my6.l(it);
            case 10:
                ((nw4) this.b).b(null);
                return;
            case 11:
                ((qw4) this.b).E();
                return;
            case 12:
                hx4 hx4Var = (hx4) this.b;
                pz0 pz0Var = hx4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                pz0Var.a = -1L;
                pz0Var.b = uptimeMillis;
                if (a.x) {
                    hx4Var.i = true;
                    return;
                } else {
                    hx4Var.d(1, 0);
                    return;
                }
            case 13:
                s63 s63Var = (s63) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                hx4 hx4Var2 = (hx4) s63Var.b;
                pz0 pz0Var2 = hx4Var2.l;
                if (!hx4Var2.m) {
                    pz0Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    pz0Var2.a = j;
                } else {
                    j = pz0Var2.a;
                    if (j < 0) {
                        j = Math.max(300 + uptimeMillis2, pz0Var2.b + 1000);
                        pz0Var2.a = j;
                    }
                }
                ol.r(((hx4) s63Var.b).k);
                ol.e3(((hx4) s63Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 14:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 15:
                bz4 bz4Var = ((az4) this.b).r;
                pq8 pq8Var = new pq8(bz4Var.n1, bz4Var.a, null, null, null, bz4Var.H0);
                pq8Var.A2 = true;
                pq8Var.T1 = true;
                bz4Var.n1.showDialog(pq8Var);
                return;
            case 16:
                hz4 hz4Var = (hz4) this.b;
                Drawable drawable = hz4Var.Q;
                if (drawable != null && !hz4Var.b0) {
                    drawable.setAlpha(255);
                }
                hz4Var.a.setAlpha(1.0f);
                if (hz4Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) hz4Var.getParent()).removeView(hz4Var);
                }
                Runnable runnable = hz4Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 17:
                EditTextBoldCursor editTextBoldCursor = ((wz4) this.b).n1;
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                return;
            case 18:
                kfc kfcVar = ((g15) this.b).P1;
                if (kfcVar != null) {
                    kfcVar.O(false);
                    return;
                }
                return;
            case 19:
                ((x05) this.b).c();
                return;
            case 20:
                ((d15) this.b).invalidateSelf();
                return;
            case 21:
                f15 f15Var = (f15) this.b;
                p5b p5bVar = f15Var.e;
                if (p5bVar != null) {
                    p5bVar.d();
                    f15Var.invalidateSelf();
                    return;
                }
                return;
            case 22:
                ((j35) this.b).k();
                return;
            case 23:
                a();
                return;
            case 24:
                ((l65) this.b).close();
                return;
            case 25:
                b();
                return;
            case 26:
                h75 h75Var = (h75) this.b;
                h75Var.c("AUTH_CANCELED");
                h75Var.e();
                if (xue.b == h75Var) {
                    xue.b = null;
                    return;
                }
                return;
            case 27:
                ((uo7) this.b).dismiss();
                return;
            case 28:
                i95 i95Var = (i95) this.b;
                i95Var.b.g3.O(true);
                i95Var.Z(true);
                return;
            default:
                nc5 nc5Var = (nc5) this.b;
                dd5 dd5Var = nc5Var.f;
                ab5 ab5Var = dd5Var.h1;
                cr5 cr5Var = nc5Var.d;
                if (cr5Var != null) {
                    ab5Var.L0 = cr5Var;
                    ab5Var.r1 = null;
                    ab5Var.s1 = null;
                    nc5Var.d = null;
                }
                TLRPC.Chat M0 = yg7.s1(dd5Var.j1.a).M0(Long.valueOf(-nc5Var.e));
                cr5 a = cr5.a(0, M0);
                cr5 a2 = cr5.a(1, M0);
                if (cr5.e(nc5Var.b) == null) {
                    a2 = cr5.e(nc5Var.c);
                }
                ab5Var.setCreateThumbFromParent(false);
                ab5Var.H(null, a, a2, true);
                nc5Var.c = null;
                nc5Var.b = null;
                ol.W3(dd5Var.F1);
                nc5Var.a(1.0f);
                return;
        }
    }
}
