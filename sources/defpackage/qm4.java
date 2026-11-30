package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.os.Trace;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qm4 implements Runnable {
    public final byte a;
    public final Object b;

    public qm4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        k45 k45Var = (k45) this.b;
        synchronized (k45Var) {
            if (k45Var.a) {
                return;
            }
            k45Var.a = true;
            Runnable runnable = k45Var.b;
            if (runnable != null) {
                runnable.run();
                k45Var.b = null;
            }
        }
    }

    private final void b() {
        m45 m45Var = (m45) this.b;
        synchronized (m45Var) {
            if (m45Var.a) {
                return;
            }
            m45Var.a = true;
            Runnable runnable = m45Var.b;
            if (runnable != null) {
                runnable.run();
                m45Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((rm4) this.b).invalidate();
                return;
            case 1:
                zm4 zm4Var = (zm4) ((x33) this.b).b;
                zm4Var.j.invalidate();
                zm4Var.k.requestLayout();
                return;
            case 2:
                ((wm4) this.b).invalidate();
                return;
            case 3:
                ln4 ln4Var = (ln4) ((md) this.b).b;
                ln4Var.k();
                ln4Var.j();
                return;
            case 4:
                ln4 ln4Var2 = ((hn4) this.b).b;
                ln4Var2.c.dismiss();
                ln4Var2.f.removeAllViews();
                return;
            case 5:
                ((hn4) this.b).b.c.dismiss();
                return;
            case 6:
                yo4 yo4Var = (yo4) this.b;
                synchronized (yo4Var.c) {
                    if (yo4Var.h != null) {
                        try {
                            jp4 d = yo4Var.d();
                            int i = d.e;
                            if (i == 2) {
                                synchronized (yo4Var.c) {
                                }
                            }
                            if (i == 0) {
                                int i2 = l5c.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = yo4Var.a;
                                jp4[] jp4VarArr = {d};
                                j6f j6fVar = qbc.a;
                                h5f.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b = qbc.a.b(context, jp4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = m6f.d(yo4Var.a, d.a);
                                    if (d2 != null && b != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            nca ncaVar = new nca(b, kye.a(d2));
                                            Trace.endSection();
                                            synchronized (yo4Var.c) {
                                                qoe qoeVar = yo4Var.h;
                                                if (qoeVar != null) {
                                                    qoeVar.b(ncaVar);
                                                }
                                            }
                                            yo4Var.a();
                                            return;
                                        } catch (Throwable th) {
                                            int i3 = l5c.a;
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
                            synchronized (yo4Var.c) {
                                qoe qoeVar2 = yo4Var.h;
                                if (qoeVar2 != null) {
                                    qoeVar2.a(th2);
                                }
                                yo4Var.a();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 7:
                Iterator it = ((mr4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw uv6.l(it);
            case 8:
                ((yu4) this.b).b(null);
                return;
            case 9:
                ((bv4) this.b).E();
                return;
            case 10:
                rv4 rv4Var = (rv4) this.b;
                sy0 sy0Var = rv4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                sy0Var.a = -1L;
                sy0Var.b = uptimeMillis;
                if (a.x) {
                    rv4Var.i = true;
                    return;
                } else {
                    rv4Var.d(1, 0);
                    return;
                }
            case 11:
                e53 e53Var = (e53) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                rv4 rv4Var2 = (rv4) e53Var.b;
                sy0 sy0Var2 = rv4Var2.l;
                if (!rv4Var2.m) {
                    sy0Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    sy0Var2.a = j;
                } else {
                    j = sy0Var2.a;
                    if (j < 0) {
                        j = Math.max(300 + uptimeMillis2, sy0Var2.b + 1000);
                        sy0Var2.a = j;
                    }
                }
                hl.r(((rv4) e53Var.b).k);
                hl.e3(((rv4) e53Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 12:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 13:
                lx4 lx4Var = ((kx4) this.b).r;
                wo8 wo8Var = new wo8(lx4Var.r1, lx4Var.a, null, null, null, lx4Var.J0);
                wo8Var.E2 = true;
                wo8Var.X1 = true;
                lx4Var.r1.showDialog(wo8Var);
                return;
            case 14:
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
            case 15:
                EditTextBoldCursor editTextBoldCursor = ((gy4) this.b).r1;
                editTextBoldCursor.requestFocus();
                hl.F3(editTextBoldCursor);
                return;
            case 16:
                jdc jdcVar = ((qz4) this.b).T1;
                if (jdcVar != null) {
                    jdcVar.O(false);
                    return;
                }
                return;
            case 17:
                ((hz4) this.b).c();
                return;
            case 18:
                ((nz4) this.b).invalidateSelf();
                return;
            case 19:
                pz4 pz4Var = (pz4) this.b;
                s3b s3bVar = pz4Var.e;
                if (s3bVar != null) {
                    s3bVar.d();
                    pz4Var.invalidateSelf();
                    return;
                }
                return;
            case 20:
                ((s15) this.b).k();
                return;
            case 21:
                a();
                return;
            case 22:
                ((u45) this.b).close();
                return;
            case 23:
                b();
                return;
            case 24:
                q55 q55Var = (q55) this.b;
                q55Var.c("AUTH_CANCELED");
                q55Var.e();
                if (qse.b == q55Var) {
                    qse.b = null;
                    return;
                }
                return;
            case 25:
                ((fn7) this.b).dismiss();
                return;
            case 26:
                r75 r75Var = (r75) this.b;
                r75Var.b.g3.O(true);
                r75Var.Y(true);
                return;
            case 27:
                wa5 wa5Var = (wa5) this.b;
                lb5 lb5Var = wa5Var.f;
                j95 j95Var = lb5Var.l1;
                mp5 mp5Var = wa5Var.d;
                if (mp5Var != null) {
                    j95Var.L0 = mp5Var;
                    j95Var.r1 = null;
                    j95Var.s1 = null;
                    wa5Var.d = null;
                }
                TLRPC.Chat M0 = ef7.s1(lb5Var.n1.a).M0(Long.valueOf(-wa5Var.e));
                mp5 a = mp5.a(0, M0);
                mp5 a2 = mp5.a(1, M0);
                if (mp5.e(wa5Var.b) == null) {
                    a2 = mp5.e(wa5Var.c);
                }
                j95Var.setCreateThumbFromParent(false);
                j95Var.H(null, a, a2, true);
                wa5Var.c = null;
                wa5Var.b = null;
                hl.W3(lb5Var.J1);
                wa5Var.a(1.0f);
                return;
            case 28:
                tb tbVar = ((za5) this.b).g;
                if (tbVar != null) {
                    tbVar.invalidate();
                    return;
                }
                return;
            default:
                ((nb5) this.b).invalidate();
                return;
        }
    }
}
