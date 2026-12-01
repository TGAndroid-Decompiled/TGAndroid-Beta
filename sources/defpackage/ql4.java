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
public final class ql4 implements Runnable {
    public final byte a;
    public final Object b;

    public ql4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        i55 i55Var = (i55) this.b;
        synchronized (i55Var) {
            if (i55Var.a) {
                return;
            }
            i55Var.a = true;
            Runnable runnable = i55Var.b;
            if (runnable != null) {
                runnable.run();
                i55Var.b = null;
            }
        }
    }

    private final void b() {
        k55 k55Var = (k55) this.b;
        synchronized (k55Var) {
            if (k55Var.a) {
                return;
            }
            k55Var.a = true;
            Runnable runnable = k55Var.b;
            if (runnable != null) {
                runnable.run();
                k55Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                sl4 sl4Var = (sl4) this.b;
                if (!sl4Var.c) {
                    sl4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 1:
                ((on4) this.b).invalidate();
                return;
            case 2:
                xn4 xn4Var = (xn4) ((s43) this.b).b;
                xn4Var.j.invalidate();
                xn4Var.k.requestLayout();
                return;
            case 3:
                ((un4) this.b).invalidate();
                return;
            case 4:
                jo4 jo4Var = (jo4) ((ld) this.b).b;
                jo4Var.k();
                jo4Var.j();
                return;
            case 5:
                jo4 jo4Var2 = ((fo4) this.b).b;
                jo4Var2.c.dismiss();
                jo4Var2.f.removeAllViews();
                return;
            case 6:
                ((fo4) this.b).b.c.dismiss();
                return;
            case 7:
                vp4 vp4Var = (vp4) this.b;
                synchronized (vp4Var.c) {
                    if (vp4Var.h != null) {
                        try {
                            gq4 d = vp4Var.d();
                            int i = d.e;
                            if (i == 2) {
                                synchronized (vp4Var.c) {
                                }
                            }
                            if (i == 0) {
                                int i2 = q6c.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = vp4Var.a;
                                gq4[] gq4VarArr = {d};
                                o7f o7fVar = vcc.a;
                                d7f.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b = vcc.a.b(context, gq4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = r7f.d(vp4Var.a, d.a);
                                    if (d2 != null && b != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            rda rdaVar = new rda(b, pze.a(d2));
                                            Trace.endSection();
                                            synchronized (vp4Var.c) {
                                                wpe wpeVar = vp4Var.h;
                                                if (wpeVar != null) {
                                                    wpeVar.b(rdaVar);
                                                }
                                            }
                                            vp4Var.a();
                                            return;
                                        } catch (Throwable th) {
                                            int i3 = q6c.a;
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
                            synchronized (vp4Var.c) {
                                wpe wpeVar2 = vp4Var.h;
                                if (wpeVar2 != null) {
                                    wpeVar2.a(th2);
                                }
                                vp4Var.a();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 8:
                Iterator it = ((js4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw sw6.l(it);
            case 9:
                ((vv4) this.b).b(null);
                return;
            case 10:
                ((yv4) this.b).E();
                return;
            case 11:
                ow4 ow4Var = (ow4) this.b;
                dz0 dz0Var = ow4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                dz0Var.a = -1L;
                dz0Var.b = uptimeMillis;
                if (a.x) {
                    ow4Var.i = true;
                    return;
                } else {
                    ow4Var.d(1, 0);
                    return;
                }
            case 12:
                z53 z53Var = (z53) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                ow4 ow4Var2 = (ow4) z53Var.b;
                dz0 dz0Var2 = ow4Var2.l;
                if (!ow4Var2.m) {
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
                gl.r(((ow4) z53Var.b).k);
                gl.e3(((ow4) z53Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 13:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 14:
                iy4 iy4Var = ((hy4) this.b).r;
                aq8 aq8Var = new aq8(iy4Var.n1, iy4Var.a, null, null, null, iy4Var.H0);
                aq8Var.A2 = true;
                aq8Var.T1 = true;
                iy4Var.n1.showDialog(aq8Var);
                return;
            case 15:
                oy4 oy4Var = (oy4) this.b;
                Drawable drawable = oy4Var.Q;
                if (drawable != null && !oy4Var.b0) {
                    drawable.setAlpha(255);
                }
                oy4Var.a.setAlpha(1.0f);
                if (oy4Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) oy4Var.getParent()).removeView(oy4Var);
                }
                Runnable runnable = oy4Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 16:
                EditTextBoldCursor editTextBoldCursor = ((dz4) this.b).n1;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                return;
            case 17:
                oec oecVar = ((n05) this.b).P1;
                if (oecVar != null) {
                    oecVar.O(false);
                    return;
                }
                return;
            case 18:
                ((e05) this.b).c();
                return;
            case 19:
                ((k05) this.b).invalidateSelf();
                return;
            case 20:
                m05 m05Var = (m05) this.b;
                w4b w4bVar = m05Var.e;
                if (w4bVar != null) {
                    w4bVar.d();
                    m05Var.invalidateSelf();
                    return;
                }
                return;
            case 21:
                ((q25) this.b).k();
                return;
            case 22:
                a();
                return;
            case 23:
                ((s55) this.b).close();
                return;
            case 24:
                b();
                return;
            case 25:
                o65 o65Var = (o65) this.b;
                o65Var.c("AUTH_CANCELED");
                o65Var.e();
                if (zte.b == o65Var) {
                    zte.b = null;
                    return;
                }
                return;
            case 26:
                ((fo7) this.b).dismiss();
                return;
            case 27:
                p85 p85Var = (p85) this.b;
                p85Var.b.g3.O(true);
                p85Var.Y(true);
                return;
            case 28:
                ub5 ub5Var = (ub5) this.b;
                jc5 jc5Var = ub5Var.f;
                ha5 ha5Var = jc5Var.h1;
                jq5 jq5Var = ub5Var.d;
                if (jq5Var != null) {
                    ha5Var.L0 = jq5Var;
                    ha5Var.r1 = null;
                    ha5Var.s1 = null;
                    ub5Var.d = null;
                }
                TLRPC.Chat M0 = fg7.s1(jc5Var.j1.a).M0(Long.valueOf(-ub5Var.e));
                jq5 a = jq5.a(0, M0);
                jq5 a2 = jq5.a(1, M0);
                if (jq5.e(ub5Var.b) == null) {
                    a2 = jq5.e(ub5Var.c);
                }
                ha5Var.setCreateThumbFromParent(false);
                ha5Var.H(null, a, a2, true);
                ub5Var.c = null;
                ub5Var.b = null;
                gl.W3(jc5Var.F1);
                ub5Var.a(1.0f);
                return;
            default:
                sb sbVar = ((xb5) this.b).g;
                if (sbVar != null) {
                    sbVar.invalidate();
                    return;
                }
                return;
        }
    }
}
