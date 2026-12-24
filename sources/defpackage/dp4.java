package defpackage;

import android.animation.ValueAnimator;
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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
public final class dp4 implements Runnable {
    public final byte a;
    public final Object b;

    public dp4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        int i;
        long j;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                xp4 xp4Var = (xp4) obj;
                cn.r(xp4Var.r0);
                xp4Var.a.a(false, true);
                return;
            case 1:
                xp4 xp4Var2 = ((kp4) obj).a;
                xp4Var2.h(xp4Var2.I, xp4Var2.J, xp4Var2.L, xp4Var2.K, xp4Var2.H, xp4Var2.N, xp4Var2.x, false);
                return;
            case 2:
                ((FiltersSetupActivity) ((ew) obj).j3).getMessagesController().u3();
                return;
            case 3:
                cq4 cq4Var = (cq4) obj;
                cq4Var.s.a();
                cq4Var.n.invalidate();
                cq4Var.L.n0(true);
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((ap4) obj).g;
                if (!hwc.h(hwc.w0).p()) {
                    ArrayList U0 = filtersSetupActivity.getMessagesController().U0();
                    int i3 = 0;
                    while (true) {
                        if (i3 < U0.size()) {
                            if (((vp7) U0.get(i3)).d() && i3 != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().L0;
                                if (i3 >= 0 && i3 < arrayList.size()) {
                                    arrayList.add(0, (vp7) arrayList.remove(i3));
                                    for (int i4 = 0; i4 <= i3; i4++) {
                                        ((vp7) arrayList.get(i4)).f = i4;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.n0(true);
                                }
                                filtersSetupActivity.a.B0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                d61.b0(filtersSetupActivity).J(2131624018, cn.W2(xo6.a0("LimitReachedReorderFolder", null, 2131748580, xo6.M0(2131750730, null))), xo6.M0(2131746596, null), 5000, false, new aq4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                filtersSetupActivity.m0(null);
                return;
            case 5:
                ((CancellationSignal) obj).cancel();
                return;
            case 6:
                ps4 ps4Var = (ps4) obj;
                if (!ps4Var.c) {
                    ps4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 7:
                ((lu4) obj).invalidate();
                return;
            case 8:
                su4 su4Var = (su4) ((o83) obj).b;
                su4Var.k.invalidate();
                su4Var.l.requestLayout();
                return;
            case 9:
                ((qu4) obj).invalidate();
                return;
            case 10:
                fv4 fv4Var = (fv4) ((jf) obj).b;
                fv4Var.k();
                fv4Var.j();
                return;
            case 11:
                fv4 fv4Var2 = ((bv4) obj).b;
                fv4Var2.c.dismiss();
                fv4Var2.f.removeAllViews();
                return;
            case 12:
                ((bv4) obj).b.c.dismiss();
                return;
            case 13:
                tw4 tw4Var = (tw4) obj;
                synchronized (tw4Var.c) {
                    if (tw4Var.g != null) {
                        try {
                            ex4 d = tw4Var.d();
                            int i5 = d.e;
                            if (i5 == 2) {
                                synchronized (tw4Var.c) {
                                }
                            }
                            if (i5 == 0) {
                                int i6 = kmc.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = tw4Var.a;
                                ex4[] ex4VarArr = {d};
                                rqf rqfVar = xsc.a;
                                iqf.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b2 = xsc.a.b(context, ex4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = sqf.d(tw4Var.a, d.a);
                                    if (d2 != null && b2 != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            qra qraVar = new qra(b2, gif.a(d2));
                                            Trace.endSection();
                                            synchronized (tw4Var.c) {
                                                n8f n8fVar = tw4Var.g;
                                                if (n8fVar != null) {
                                                    n8fVar.b(qraVar);
                                                }
                                            }
                                            tw4Var.b();
                                            return;
                                        } catch (Throwable th) {
                                            int i7 = kmc.a;
                                            throw th;
                                        }
                                    }
                                    throw new RuntimeException("Unable to open file.");
                                } finally {
                                    Trace.endSection();
                                }
                            }
                            throw new RuntimeException("fetchFonts result is not OK. (" + i5 + ")");
                        } catch (Throwable th2) {
                            synchronized (tw4Var.c) {
                                n8f n8fVar2 = tw4Var.g;
                                if (n8fVar2 != null) {
                                    n8fVar2.a(th2);
                                }
                                tw4Var.b();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 14:
                Iterator it = ((hz4) obj).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw yz6.j(it);
            case 15:
                e T = LaunchActivity.T();
                ((c05) obj).dismiss();
                if (T != null && !(T instanceof ied)) {
                    T.presentFragment(new ied());
                    return;
                }
                return;
            case 16:
                g05 g05Var = (g05) obj;
                int i8 = g05Var.O + 1;
                g05Var.O = i8;
                int[] c = h05.c(i8);
                g05Var.Q = c;
                g05Var.c(c, 1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                g05Var.T = ofFloat;
                ofFloat.addUpdateListener(new d05(g05Var, (byte) 0));
                g05Var.T.addListener(new f05(g05Var, (byte) 0));
                g05Var.T.setDuration(320L);
                g05Var.T.setInterpolator(m93.h);
                g05Var.T.start();
                int[] iArr = {2, 3, 4};
                do {
                    i = iArr[Utilities.c.nextInt(3)];
                } while (i == g05Var.a0);
                g05Var.a0 = i;
                while (true) {
                    int[] iArr2 = g05Var.V;
                    if (i2 < iArr2.length) {
                        g05Var.W[i2] = iArr2[i2];
                        if (iArr2[i2] != 0) {
                            iArr2[i2] = i;
                        }
                        i2++;
                    } else {
                        ValueAnimator valueAnimator = g05Var.d0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        g05Var.d0 = ofFloat2;
                        ofFloat2.addUpdateListener(new d05(g05Var, (byte) 2));
                        g05Var.d0.setDuration(300L);
                        ValueAnimator valueAnimator2 = g05Var.d0;
                        m93 m93Var = m93.g;
                        valueAnimator2.setInterpolator(m93Var);
                        g05Var.d0.start();
                        ValueAnimator valueAnimator3 = g05Var.e0;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        g05Var.e0 = ofFloat3;
                        ofFloat3.addUpdateListener(new d05(g05Var, (byte) 3));
                        g05Var.e0.addListener(new f05(g05Var, (byte) 1));
                        g05Var.e0.setDuration(320L);
                        g05Var.e0.setInterpolator(m93Var);
                        g05Var.e0.start();
                        return;
                    }
                }
            case 17:
                ((e35) obj).b(null);
                return;
            case 18:
                ((h35) obj).E();
                return;
            case 19:
                x35 x35Var = (x35) obj;
                o11 o11Var = x35Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                o11Var.a = -1L;
                o11Var.b = uptimeMillis;
                if (a.x) {
                    x35Var.i = true;
                    return;
                } else {
                    x35Var.d(1, 0);
                    return;
                }
            case 20:
                v93 v93Var = (v93) obj;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                x35 x35Var2 = (x35) v93Var.b;
                o11 o11Var2 = x35Var2.l;
                if (!x35Var2.m) {
                    o11Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    o11Var2.a = j;
                } else {
                    long j2 = o11Var2.a;
                    if (j2 < 0) {
                        j = Math.max(300 + uptimeMillis2, o11Var2.b + 1000);
                        o11Var2.a = j;
                    } else {
                        j = j2;
                    }
                }
                cn.r(((x35) v93Var.b).k);
                cn.h3(((x35) v93Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 21:
                RecyclerView recyclerView = (RecyclerView) obj;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 22:
                v55 v55Var = ((u55) obj).r;
                n29 n29Var = new n29(v55Var.q1, v55Var.a, null, null, null, v55Var.K0);
                n29Var.D2 = true;
                n29Var.W1 = true;
                v55Var.q1.showDialog(n29Var);
                return;
            case 23:
                ((zt9) obj).a.J0();
                return;
            case 24:
                z65 z65Var = (z65) obj;
                Drawable drawable = z65Var.T;
                if (drawable != null && !z65Var.e0) {
                    drawable.setAlpha(255);
                }
                z65Var.a.setAlpha(1.0f);
                if (z65Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) z65Var.getParent()).removeView(z65Var);
                }
                Runnable runnable = z65Var.U;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 25:
                EditTextBoldCursor editTextBoldCursor = ((u75) obj).q1;
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                return;
            case 26:
                suc sucVar = ((c95) obj).S1;
                if (sucVar != null) {
                    sucVar.O(false);
                    return;
                }
                return;
            case 27:
                ((t85) obj).c();
                return;
            case 28:
                ((z85) obj).invalidateSelf();
                return;
            default:
                b95 b95Var = (b95) obj;
                ojb ojbVar = b95Var.e;
                if (ojbVar != null) {
                    ojbVar.d();
                    b95Var.invalidateSelf();
                    return;
                }
                return;
        }
    }
}
