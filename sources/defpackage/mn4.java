package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.os.Trace;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class mn4 implements Runnable {
    public final byte a;
    public final Object b;

    public mn4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        z85 z85Var = (z85) this.b;
        synchronized (z85Var) {
            if (z85Var.a) {
                return;
            }
            z85Var.a = true;
            Runnable runnable = z85Var.b;
            if (runnable != null) {
                runnable.run();
                z85Var.b = null;
            }
        }
    }

    private final void b() {
        b95 b95Var = (b95) this.b;
        synchronized (b95Var) {
            if (b95Var.a) {
                return;
            }
            b95Var.a = true;
            Runnable runnable = b95Var.b;
            if (runnable != null) {
                runnable.run();
                b95Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        int i;
        long j;
        int i2 = 0;
        switch (this.a) {
            case 0:
                on4 on4Var = (on4) this.b;
                if (!on4Var.c) {
                    on4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 1:
                ((lp4) this.b).invalidate();
                return;
            case 2:
                tp4 tp4Var = (tp4) ((c63) this.b).b;
                tp4Var.j.invalidate();
                tp4Var.k.requestLayout();
                return;
            case 3:
                ((rp4) this.b).invalidate();
                return;
            case 4:
                gq4 gq4Var = (gq4) ((he) this.b).b;
                gq4Var.k();
                gq4Var.j();
                return;
            case 5:
                gq4 gq4Var2 = ((cq4) this.b).b;
                gq4Var2.c.dismiss();
                gq4Var2.f.removeAllViews();
                return;
            case 6:
                ((cq4) this.b).b.c.dismiss();
                return;
            case 7:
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
                                int i4 = mec.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = tr4Var.a;
                                es4[] es4VarArr = {d};
                                ogf ogfVar = okc.a;
                                cgf.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b = okc.a.b(context, es4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = pgf.d(tr4Var.a, d.a);
                                    if (d2 != null && b != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            xcd xcdVar = new xcd(b, i8f.a(d2));
                                            Trace.endSection();
                                            synchronized (tr4Var.c) {
                                                mye myeVar = tr4Var.h;
                                                if (myeVar != null) {
                                                    myeVar.b(xcdVar);
                                                }
                                            }
                                            tr4Var.a();
                                            return;
                                        } catch (Throwable th) {
                                            int i5 = mec.a;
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
                            synchronized (tr4Var.c) {
                                mye myeVar2 = tr4Var.h;
                                if (myeVar2 != null) {
                                    myeVar2.a(th2);
                                }
                                tr4Var.a();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 8:
                Iterator it = ((hu4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw j47.l(it);
            case 9:
                e T = LaunchActivity.T();
                ((cv4) this.b).dismiss();
                if (T != null && !(T instanceof s4d)) {
                    T.presentFragment(new s4d());
                    return;
                }
                return;
            case 10:
                gv4 gv4Var = (gv4) this.b;
                int i6 = gv4Var.L + 1;
                gv4Var.L = i6;
                int[] c = hv4.c(i6);
                gv4Var.N = c;
                gv4Var.c(c, 1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                gv4Var.Q = ofFloat;
                ofFloat.addUpdateListener(new dv4(gv4Var, (byte) 0));
                gv4Var.Q.addListener(new fv4(gv4Var, (byte) 0));
                gv4Var.Q.setDuration(320L);
                gv4Var.Q.setInterpolator(a73.h);
                gv4Var.Q.start();
                int[] iArr = {2, 3, 4};
                do {
                    i = iArr[Utilities.c.nextInt(3)];
                } while (i == gv4Var.U);
                gv4Var.U = i;
                while (true) {
                    int[] iArr2 = gv4Var.S;
                    if (i2 < iArr2.length) {
                        gv4Var.T[i2] = iArr2[i2];
                        if (iArr2[i2] != 0) {
                            iArr2[i2] = i;
                        }
                        i2++;
                    } else {
                        ValueAnimator valueAnimator = gv4Var.a0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        gv4Var.a0 = ofFloat2;
                        ofFloat2.addUpdateListener(new dv4(gv4Var, (byte) 2));
                        gv4Var.a0.setDuration(300L);
                        ValueAnimator valueAnimator2 = gv4Var.a0;
                        a73 a73Var = a73.g;
                        valueAnimator2.setInterpolator(a73Var);
                        gv4Var.a0.start();
                        ValueAnimator valueAnimator3 = gv4Var.b0;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        gv4Var.b0 = ofFloat3;
                        ofFloat3.addUpdateListener(new dv4(gv4Var, (byte) 3));
                        gv4Var.b0.addListener(new fv4(gv4Var, (byte) 1));
                        gv4Var.b0.setDuration(320L);
                        gv4Var.b0.setInterpolator(a73Var);
                        gv4Var.b0.start();
                        return;
                    }
                }
            case 11:
                ((dy4) this.b).b(null);
                return;
            case 12:
                ((gy4) this.b).E();
                return;
            case 13:
                wy4 wy4Var = (wy4) this.b;
                wz0 wz0Var = wy4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                wz0Var.a = -1L;
                wz0Var.b = uptimeMillis;
                if (a.x) {
                    wy4Var.i = true;
                    return;
                } else {
                    wy4Var.d(1, 0);
                    return;
                }
            case 14:
                j73 j73Var = (j73) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                wy4 wy4Var2 = (wy4) j73Var.b;
                wz0 wz0Var2 = wy4Var2.l;
                if (!wy4Var2.m) {
                    wz0Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    wz0Var2.a = j;
                } else {
                    long j2 = wz0Var2.a;
                    if (j2 < 0) {
                        j = Math.max(300 + uptimeMillis2, wz0Var2.b + 1000);
                        wz0Var2.a = j;
                    } else {
                        j = j2;
                    }
                }
                bm.r(((wy4) j73Var.b).k);
                bm.h3(((wy4) j73Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 15:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 16:
                u05 u05Var = ((t05) this.b).r;
                yv8 yv8Var = new yv8(u05Var.n1, u05Var.a, null, null, null, u05Var.H0);
                yv8Var.A2 = true;
                yv8Var.T1 = true;
                u05Var.n1.showDialog(yv8Var);
                return;
            case 17:
                ((fn9) this.b).a.C0();
                return;
            case 18:
                y15 y15Var = (y15) this.b;
                Drawable drawable = y15Var.Q;
                if (drawable != null && !y15Var.b0) {
                    drawable.setAlpha(255);
                }
                y15Var.a.setAlpha(1.0f);
                if (y15Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) y15Var.getParent()).removeView(y15Var);
                }
                Runnable runnable = y15Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 19:
                EditTextBoldCursor editTextBoldCursor = ((s25) this.b).n1;
                editTextBoldCursor.requestFocus();
                bm.I3(editTextBoldCursor);
                return;
            case 20:
                jmc jmcVar = ((a45) this.b).P1;
                if (jmcVar != null) {
                    jmcVar.O(false);
                    return;
                }
                return;
            case 21:
                ((r35) this.b).c();
                return;
            case 22:
                ((x35) this.b).invalidateSelf();
                return;
            case 23:
                z35 z35Var = (z35) this.b;
                qbb qbbVar = z35Var.e;
                if (qbbVar != null) {
                    qbbVar.d();
                    z35Var.invalidateSelf();
                    return;
                }
                return;
            case 24:
                ((h65) this.b).k();
                return;
            case 25:
                a();
                return;
            case 26:
                ((j95) this.b).close();
                return;
            case 27:
                b();
                return;
            case 28:
                a95 a95Var = (a95) this.b;
                a95Var.c = true;
                a95Var.a();
                return;
            default:
                da5 da5Var = (da5) this.b;
                da5Var.c("AUTH_CANCELED");
                da5Var.e();
                if (s2f.b == da5Var) {
                    s2f.b = null;
                    return;
                }
                return;
        }
    }
}
