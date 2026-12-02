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
        c65 c65Var = (c65) this.b;
        synchronized (c65Var) {
            if (c65Var.a) {
                return;
            }
            c65Var.a = true;
            Runnable runnable = c65Var.b;
            if (runnable != null) {
                runnable.run();
                c65Var.b = null;
            }
        }
    }

    private final void b() {
        e65 e65Var = (e65) this.b;
        synchronized (e65Var) {
            if (e65Var.a) {
                return;
            }
            e65Var.a = true;
            Runnable runnable = e65Var.b;
            if (runnable != null) {
                runnable.run();
                e65Var.b = null;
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
                ((io4) this.b).invalidate();
                return;
            case 3:
                qo4 qo4Var = (qo4) ((l53) this.b).b;
                qo4Var.j.invalidate();
                qo4Var.k.requestLayout();
                return;
            case 4:
                ((no4) this.b).invalidate();
                return;
            case 5:
                cp4 cp4Var = (cp4) ((td) this.b).b;
                cp4Var.k();
                cp4Var.j();
                return;
            case 6:
                cp4 cp4Var2 = ((yo4) this.b).b;
                cp4Var2.c.dismiss();
                cp4Var2.f.removeAllViews();
                return;
            case 7:
                ((yo4) this.b).b.c.dismiss();
                return;
            case 8:
                oq4 oq4Var = (oq4) this.b;
                synchronized (oq4Var.c) {
                    if (oq4Var.h != null) {
                        try {
                            zq4 d = oq4Var.d();
                            int i = d.e;
                            if (i == 2) {
                                synchronized (oq4Var.c) {
                                }
                            }
                            if (i == 0) {
                                int i2 = l7c.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = oq4Var.a;
                                zq4[] zq4VarArr = {d};
                                p8f p8fVar = sdc.a;
                                d8f.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b = sdc.a.b(context, zq4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = s8f.d(oq4Var.a, d.a);
                                    if (d2 != null && b != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            hea heaVar = new hea(b, o0f.a(d2));
                                            Trace.endSection();
                                            synchronized (oq4Var.c) {
                                                wqe wqeVar = oq4Var.h;
                                                if (wqeVar != null) {
                                                    wqeVar.b(heaVar);
                                                }
                                            }
                                            oq4Var.a();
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
                            synchronized (oq4Var.c) {
                                wqe wqeVar2 = oq4Var.h;
                                if (wqeVar2 != null) {
                                    wqeVar2.a(th2);
                                }
                                oq4Var.a();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 9:
                Iterator it = ((ct4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw ny6.l(it);
            case 10:
                ((ow4) this.b).b(null);
                return;
            case 11:
                ((rw4) this.b).E();
                return;
            case 12:
                ix4 ix4Var = (ix4) this.b;
                pz0 pz0Var = ix4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                pz0Var.a = -1L;
                pz0Var.b = uptimeMillis;
                if (a.x) {
                    ix4Var.i = true;
                    return;
                } else {
                    ix4Var.d(1, 0);
                    return;
                }
            case 13:
                s63 s63Var = (s63) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                ix4 ix4Var2 = (ix4) s63Var.b;
                pz0 pz0Var2 = ix4Var2.l;
                if (!ix4Var2.m) {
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
                ol.r(((ix4) s63Var.b).k);
                ol.e3(((ix4) s63Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 14:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 15:
                cz4 cz4Var = ((bz4) this.b).r;
                qq8 qq8Var = new qq8(cz4Var.n1, cz4Var.a, null, null, null, cz4Var.H0);
                qq8Var.A2 = true;
                qq8Var.T1 = true;
                cz4Var.n1.showDialog(qq8Var);
                return;
            case 16:
                iz4 iz4Var = (iz4) this.b;
                Drawable drawable = iz4Var.Q;
                if (drawable != null && !iz4Var.b0) {
                    drawable.setAlpha(255);
                }
                iz4Var.a.setAlpha(1.0f);
                if (iz4Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) iz4Var.getParent()).removeView(iz4Var);
                }
                Runnable runnable = iz4Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 17:
                EditTextBoldCursor editTextBoldCursor = ((xz4) this.b).n1;
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                return;
            case 18:
                lfc lfcVar = ((h15) this.b).P1;
                if (lfcVar != null) {
                    lfcVar.O(false);
                    return;
                }
                return;
            case 19:
                ((y05) this.b).c();
                return;
            case 20:
                ((e15) this.b).invalidateSelf();
                return;
            case 21:
                g15 g15Var = (g15) this.b;
                q5b q5bVar = g15Var.e;
                if (q5bVar != null) {
                    q5bVar.d();
                    g15Var.invalidateSelf();
                    return;
                }
                return;
            case 22:
                ((k35) this.b).k();
                return;
            case 23:
                a();
                return;
            case 24:
                ((m65) this.b).close();
                return;
            case 25:
                b();
                return;
            case 26:
                i75 i75Var = (i75) this.b;
                i75Var.c("AUTH_CANCELED");
                i75Var.e();
                if (yue.b == i75Var) {
                    yue.b = null;
                    return;
                }
                return;
            case 27:
                ((vo7) this.b).dismiss();
                return;
            case 28:
                j95 j95Var = (j95) this.b;
                j95Var.b.g3.O(true);
                j95Var.Z(true);
                return;
            default:
                oc5 oc5Var = (oc5) this.b;
                ed5 ed5Var = oc5Var.f;
                bb5 bb5Var = ed5Var.h1;
                dr5 dr5Var = oc5Var.d;
                if (dr5Var != null) {
                    bb5Var.L0 = dr5Var;
                    bb5Var.r1 = null;
                    bb5Var.s1 = null;
                    oc5Var.d = null;
                }
                TLRPC.Chat M0 = zg7.s1(ed5Var.j1.a).M0(Long.valueOf(-oc5Var.e));
                dr5 a = dr5.a(0, M0);
                dr5 a2 = dr5.a(1, M0);
                if (dr5.e(oc5Var.b) == null) {
                    a2 = dr5.e(oc5Var.c);
                }
                bb5Var.setCreateThumbFromParent(false);
                bb5Var.H(null, a, a2, true);
                oc5Var.c = null;
                oc5Var.b = null;
                ol.W3(ed5Var.F1);
                oc5Var.a(1.0f);
                return;
        }
    }
}
