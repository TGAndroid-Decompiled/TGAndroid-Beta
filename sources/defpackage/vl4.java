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
public final class vl4 implements Runnable {
    public final byte a;
    public final Object b;

    public vl4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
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

    private final void b() {
        f65 f65Var = (f65) this.b;
        synchronized (f65Var) {
            if (f65Var.a) {
                return;
            }
            f65Var.a = true;
            Runnable runnable = f65Var.b;
            if (runnable != null) {
                runnable.run();
                f65Var.b = null;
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
                mm4 mm4Var = (mm4) this.b;
                if (!mm4Var.c) {
                    mm4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 2:
                ((jo4) this.b).invalidate();
                return;
            case 3:
                ro4 ro4Var = (ro4) ((m53) this.b).b;
                ro4Var.j.invalidate();
                ro4Var.k.requestLayout();
                return;
            case 4:
                ((oo4) this.b).invalidate();
                return;
            case 5:
                dp4 dp4Var = (dp4) ((ud) this.b).b;
                dp4Var.k();
                dp4Var.j();
                return;
            case 6:
                dp4 dp4Var2 = ((zo4) this.b).b;
                dp4Var2.c.dismiss();
                dp4Var2.f.removeAllViews();
                return;
            case 7:
                ((zo4) this.b).b.c.dismiss();
                return;
            case 8:
                pq4 pq4Var = (pq4) this.b;
                synchronized (pq4Var.c) {
                    if (pq4Var.h != null) {
                        try {
                            ar4 d = pq4Var.d();
                            int i = d.e;
                            if (i == 2) {
                                synchronized (pq4Var.c) {
                                }
                            }
                            if (i == 0) {
                                int i2 = l7c.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = pq4Var.a;
                                ar4[] ar4VarArr = {d};
                                o8f o8fVar = sdc.a;
                                c8f.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b = sdc.a.b(context, ar4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = r8f.d(pq4Var.a, d.a);
                                    if (d2 != null && b != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            hea heaVar = new hea(b, n0f.a(d2));
                                            Trace.endSection();
                                            synchronized (pq4Var.c) {
                                                vqe vqeVar = pq4Var.h;
                                                if (vqeVar != null) {
                                                    vqeVar.b(heaVar);
                                                }
                                            }
                                            pq4Var.a();
                                            return;
                                        } catch (Throwable th) {
                                            int i3 = l7c.a;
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
                            synchronized (pq4Var.c) {
                                vqe vqeVar2 = pq4Var.h;
                                if (vqeVar2 != null) {
                                    vqeVar2.a(th2);
                                }
                                pq4Var.a();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 9:
                Iterator it = ((dt4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw x07.l(it);
            case 10:
                ((pw4) this.b).b(null);
                return;
            case 11:
                ((sw4) this.b).E();
                return;
            case 12:
                jx4 jx4Var = (jx4) this.b;
                qz0 qz0Var = jx4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                qz0Var.a = -1L;
                qz0Var.b = uptimeMillis;
                if (a.x) {
                    jx4Var.i = true;
                    return;
                } else {
                    jx4Var.d(1, 0);
                    return;
                }
            case 13:
                t63 t63Var = (t63) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                jx4 jx4Var2 = (jx4) t63Var.b;
                qz0 qz0Var2 = jx4Var2.l;
                if (!jx4Var2.m) {
                    qz0Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    qz0Var2.a = j;
                } else {
                    j = qz0Var2.a;
                    if (j < 0) {
                        j = Math.max(300 + uptimeMillis2, qz0Var2.b + 1000);
                        qz0Var2.a = j;
                    }
                }
                pl.r(((jx4) t63Var.b).k);
                pl.f3(((jx4) t63Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 14:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 15:
                dz4 dz4Var = ((cz4) this.b).r;
                qq8 qq8Var = new qq8(dz4Var.n1, dz4Var.a, null, null, null, dz4Var.H0);
                qq8Var.A2 = true;
                qq8Var.T1 = true;
                dz4Var.n1.showDialog(qq8Var);
                return;
            case 16:
                jz4 jz4Var = (jz4) this.b;
                Drawable drawable = jz4Var.Q;
                if (drawable != null && !jz4Var.b0) {
                    drawable.setAlpha(255);
                }
                jz4Var.a.setAlpha(1.0f);
                if (jz4Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) jz4Var.getParent()).removeView(jz4Var);
                }
                Runnable runnable = jz4Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 17:
                EditTextBoldCursor editTextBoldCursor = ((yz4) this.b).n1;
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                return;
            case 18:
                lfc lfcVar = ((i15) this.b).P1;
                if (lfcVar != null) {
                    lfcVar.O(false);
                    return;
                }
                return;
            case 19:
                ((z05) this.b).c();
                return;
            case 20:
                ((f15) this.b).invalidateSelf();
                return;
            case 21:
                h15 h15Var = (h15) this.b;
                q5b q5bVar = h15Var.e;
                if (q5bVar != null) {
                    q5bVar.d();
                    h15Var.invalidateSelf();
                    return;
                }
                return;
            case 22:
                ((l35) this.b).k();
                return;
            case 23:
                a();
                return;
            case 24:
                ((n65) this.b).close();
                return;
            case 25:
                b();
                return;
            case 26:
                j75 j75Var = (j75) this.b;
                j75Var.c("AUTH_CANCELED");
                j75Var.e();
                if (xue.b == j75Var) {
                    xue.b = null;
                    return;
                }
                return;
            case 27:
                ((vo7) this.b).dismiss();
                return;
            case 28:
                k95 k95Var = (k95) this.b;
                k95Var.b.g3.O(true);
                k95Var.Z(true);
                return;
            default:
                pc5 pc5Var = (pc5) this.b;
                fd5 fd5Var = pc5Var.f;
                cb5 cb5Var = fd5Var.h1;
                er5 er5Var = pc5Var.d;
                if (er5Var != null) {
                    cb5Var.L0 = er5Var;
                    cb5Var.r1 = null;
                    cb5Var.s1 = null;
                    pc5Var.d = null;
                }
                TLRPC.Chat M0 = ah7.s1(fd5Var.j1.a).M0(Long.valueOf(-pc5Var.e));
                er5 a = er5.a(0, M0);
                er5 a2 = er5.a(1, M0);
                if (er5.e(pc5Var.b) == null) {
                    a2 = er5.e(pc5Var.c);
                }
                cb5Var.setCreateThumbFromParent(false);
                cb5Var.H(null, a, a2, true);
                pc5Var.c = null;
                pc5Var.b = null;
                pl.X3(fd5Var.F1);
                pc5Var.a(1.0f);
                return;
        }
    }
}
