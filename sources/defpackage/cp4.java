package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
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
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.FiltersSetupActivity;
public final class cp4 implements Runnable {
    public final byte a;
    public final Object b;

    public cp4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        fd5 fd5Var = (fd5) this.b;
        synchronized (fd5Var) {
            if (fd5Var.a) {
                return;
            }
            fd5Var.a = true;
            Runnable runnable = fd5Var.b;
            if (runnable != null) {
                runnable.run();
                fd5Var.b = null;
            }
        }
    }

    private final void b() {
        hd5 hd5Var = (hd5) this.b;
        synchronized (hd5Var) {
            if (hd5Var.a) {
                return;
            }
            hd5Var.a = true;
            Runnable runnable = hd5Var.b;
            if (runnable != null) {
                runnable.run();
                hd5Var.b = null;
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
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((vn4) this.b).g;
                if (!ztc.h(ztc.w0).p()) {
                    ArrayList T0 = filtersSetupActivity.getMessagesController().T0();
                    int i3 = 0;
                    while (true) {
                        if (i3 < T0.size()) {
                            if (((ko7) T0.get(i3)).d() && i3 != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().L0;
                                if (i3 >= 0 && i3 < arrayList.size()) {
                                    arrayList.add(0, (ko7) arrayList.remove(i3));
                                    for (int i4 = 0; i4 <= i3; i4++) {
                                        ((ko7) arrayList.get(i4)).f = i4;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.n0(true);
                                }
                                filtersSetupActivity.a.B0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                d51.b0(filtersSetupActivity).J(2131624018, cm.V2(on6.a0("LimitReachedReorderFolder", null, 2131748626, on6.M0(2131750766, null))), on6.M0(2131746641, null), 5000, false, new to4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                filtersSetupActivity.m0(null);
                return;
            case 1:
                ((CancellationSignal) this.b).cancel();
                return;
            case 2:
                jr4 jr4Var = (jr4) this.b;
                if (!jr4Var.c) {
                    jr4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 3:
                ((ft4) this.b).invalidate();
                return;
            case 4:
                nt4 nt4Var = (nt4) ((k73) this.b).b;
                nt4Var.k.invalidate();
                nt4Var.l.requestLayout();
                return;
            case 5:
                ((lt4) this.b).invalidate();
                return;
            case 6:
                au4 au4Var = (au4) ((ie) this.b).b;
                au4Var.k();
                au4Var.j();
                return;
            case 7:
                au4 au4Var2 = ((wt4) this.b).b;
                au4Var2.c.dismiss();
                au4Var2.f.removeAllViews();
                return;
            case 8:
                ((wt4) this.b).b.c.dismiss();
                return;
            case 9:
                pv4 pv4Var = (pv4) this.b;
                synchronized (pv4Var.c) {
                    if (pv4Var.g != null) {
                        try {
                            aw4 d = pv4Var.d();
                            int i5 = d.e;
                            if (i5 == 2) {
                                synchronized (pv4Var.c) {
                                }
                            }
                            if (i5 == 0) {
                                int i6 = gkc.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = pv4Var.a;
                                aw4[] aw4VarArr = {d};
                                eof eofVar = pqc.a;
                                vnf.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b = pqc.a.b(context, aw4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = fof.d(pv4Var.a, d.a);
                                    if (d2 != null && b != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            zpa zpaVar = new zpa(b, tff.a(d2));
                                            Trace.endSection();
                                            synchronized (pv4Var.c) {
                                                a6f a6fVar = pv4Var.g;
                                                if (a6fVar != null) {
                                                    a6fVar.b(zpaVar);
                                                }
                                            }
                                            pv4Var.b();
                                            return;
                                        } catch (Throwable th) {
                                            int i7 = gkc.a;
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
                            synchronized (pv4Var.c) {
                                a6f a6fVar2 = pv4Var.g;
                                if (a6fVar2 != null) {
                                    a6fVar2.a(th2);
                                }
                                pv4Var.b();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 10:
                Iterator it = ((dy4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw ny6.j(it);
            case 11:
                final bz4 bz4Var = (bz4) this.b;
                int i8 = bz4Var.K + 1;
                bz4Var.K = i8;
                int[] c = cz4.c(i8);
                bz4Var.M = c;
                bz4Var.c(c, 1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                bz4Var.P = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue;
                        byte b2 = r2;
                        bz4 bz4Var2 = bz4Var;
                        switch (b2) {
                            case 0:
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bz4Var2.N = floatValue2;
                                bz4Var2.d(lq2.f(floatValue2, bz4Var2.L[2], bz4Var2.M[2]));
                                bz4Var2.n.setTextColor(lq2.f(bz4Var2.N, bz4Var2.L[3], bz4Var2.M[3]));
                                int[] iArr = bz4Var2.L;
                                int f = lq2.f(0.25f, iArr[1], iArr[2]);
                                int[] iArr2 = bz4Var2.M;
                                int f2 = lq2.f(bz4Var2.N, f, lq2.f(0.25f, iArr2[1], iArr2[2]));
                                GradientDrawable gradientDrawable = bz4Var2.r;
                                if (gradientDrawable != null) {
                                    gradientDrawable.setColor(f2);
                                }
                                je9[] je9VarArr = bz4Var2.w;
                                if (je9VarArr != null) {
                                    for (je9 je9Var : je9VarArr) {
                                        j6c.F1(je9Var.getBackground(), f2, false);
                                    }
                                }
                                bz4Var2.invalidate();
                                return;
                            case 1:
                                bz4Var2.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bz4Var2.invalidate();
                                return;
                            default:
                                bz4Var2.V = y40.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                                bz4Var2.invalidate();
                                return;
                        }
                    }
                });
                bz4Var.P.addListener(new az4(bz4Var, (byte) 0));
                bz4Var.P.setDuration(320L);
                bz4Var.P.setInterpolator(i83.h);
                bz4Var.P.start();
                int[] iArr = {2, 3, 4};
                do {
                    i = iArr[Utilities.c.nextInt(3)];
                } while (i == bz4Var.T);
                bz4Var.T = i;
                while (true) {
                    int[] iArr2 = bz4Var.R;
                    if (i2 < iArr2.length) {
                        bz4Var.S[i2] = iArr2[i2];
                        if (iArr2[i2] != 0) {
                            iArr2[i2] = i;
                        }
                        i2++;
                    } else {
                        ValueAnimator valueAnimator = bz4Var.W;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bz4Var.W = ofFloat2;
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                float floatValue;
                                byte b2 = r2;
                                bz4 bz4Var2 = bz4Var;
                                switch (b2) {
                                    case 0:
                                        float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                        bz4Var2.N = floatValue2;
                                        bz4Var2.d(lq2.f(floatValue2, bz4Var2.L[2], bz4Var2.M[2]));
                                        bz4Var2.n.setTextColor(lq2.f(bz4Var2.N, bz4Var2.L[3], bz4Var2.M[3]));
                                        int[] iArr3 = bz4Var2.L;
                                        int f = lq2.f(0.25f, iArr3[1], iArr3[2]);
                                        int[] iArr22 = bz4Var2.M;
                                        int f2 = lq2.f(bz4Var2.N, f, lq2.f(0.25f, iArr22[1], iArr22[2]));
                                        GradientDrawable gradientDrawable = bz4Var2.r;
                                        if (gradientDrawable != null) {
                                            gradientDrawable.setColor(f2);
                                        }
                                        je9[] je9VarArr = bz4Var2.w;
                                        if (je9VarArr != null) {
                                            for (je9 je9Var : je9VarArr) {
                                                j6c.F1(je9Var.getBackground(), f2, false);
                                            }
                                        }
                                        bz4Var2.invalidate();
                                        return;
                                    case 1:
                                        bz4Var2.U = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                        bz4Var2.invalidate();
                                        return;
                                    default:
                                        bz4Var2.V = y40.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator2.getAnimatedValue()).floatValue(), 1.0f);
                                        bz4Var2.invalidate();
                                        return;
                                }
                            }
                        });
                        bz4Var.W.setDuration(300L);
                        ValueAnimator valueAnimator2 = bz4Var.W;
                        i83 i83Var = i83.g;
                        valueAnimator2.setInterpolator(i83Var);
                        bz4Var.W.start();
                        ValueAnimator valueAnimator3 = bz4Var.a0;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bz4Var.a0 = ofFloat3;
                        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                float floatValue;
                                byte b2 = r2;
                                bz4 bz4Var2 = bz4Var;
                                switch (b2) {
                                    case 0:
                                        float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                        bz4Var2.N = floatValue2;
                                        bz4Var2.d(lq2.f(floatValue2, bz4Var2.L[2], bz4Var2.M[2]));
                                        bz4Var2.n.setTextColor(lq2.f(bz4Var2.N, bz4Var2.L[3], bz4Var2.M[3]));
                                        int[] iArr3 = bz4Var2.L;
                                        int f = lq2.f(0.25f, iArr3[1], iArr3[2]);
                                        int[] iArr22 = bz4Var2.M;
                                        int f2 = lq2.f(bz4Var2.N, f, lq2.f(0.25f, iArr22[1], iArr22[2]));
                                        GradientDrawable gradientDrawable = bz4Var2.r;
                                        if (gradientDrawable != null) {
                                            gradientDrawable.setColor(f2);
                                        }
                                        je9[] je9VarArr = bz4Var2.w;
                                        if (je9VarArr != null) {
                                            for (je9 je9Var : je9VarArr) {
                                                j6c.F1(je9Var.getBackground(), f2, false);
                                            }
                                        }
                                        bz4Var2.invalidate();
                                        return;
                                    case 1:
                                        bz4Var2.U = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                        bz4Var2.invalidate();
                                        return;
                                    default:
                                        bz4Var2.V = y40.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator22.getAnimatedValue()).floatValue(), 1.0f);
                                        bz4Var2.invalidate();
                                        return;
                                }
                            }
                        });
                        bz4Var.a0.addListener(new az4(bz4Var, (byte) 1));
                        bz4Var.a0.setDuration(320L);
                        bz4Var.a0.setInterpolator(i83Var);
                        bz4Var.a0.start();
                        return;
                    }
                }
            case 12:
                ((a25) this.b).b(null);
                return;
            case 13:
                ((d25) this.b).E();
                return;
            case 14:
                t25 t25Var = (t25) this.b;
                o01 o01Var = t25Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                o01Var.a = -1L;
                o01Var.b = uptimeMillis;
                if (a.x) {
                    t25Var.i = true;
                    return;
                } else {
                    t25Var.d(1, 0);
                    return;
                }
            case 15:
                r83 r83Var = (r83) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                t25 t25Var2 = (t25) r83Var.b;
                o01 o01Var2 = t25Var2.l;
                if (!t25Var2.m) {
                    o01Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    o01Var2.a = j;
                } else {
                    long j2 = o01Var2.a;
                    if (j2 < 0) {
                        j = Math.max(300 + uptimeMillis2, o01Var2.b + 1000);
                        o01Var2.a = j;
                    } else {
                        j = j2;
                    }
                }
                cm.r(((t25) r83Var.b).k);
                cm.g3(((t25) r83Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 16:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 17:
                p45 p45Var = ((o45) this.b).r;
                z09 z09Var = new z09(p45Var.q1, p45Var.a, null, null, null, p45Var.K0);
                z09Var.D2 = true;
                z09Var.W1 = true;
                p45Var.q1.showDialog(z09Var);
                return;
            case 18:
                ((is9) this.b).a.J0();
                return;
            case 19:
                s55 s55Var = (s55) this.b;
                Drawable drawable = s55Var.T;
                if (drawable != null && !s55Var.e0) {
                    drawable.setAlpha(255);
                }
                s55Var.a.setAlpha(1.0f);
                if (s55Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) s55Var.getParent()).removeView(s55Var);
                }
                Runnable runnable = s55Var.U;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 20:
                EditTextBoldCursor editTextBoldCursor = ((l65) this.b).q1;
                editTextBoldCursor.requestFocus();
                cm.H3(editTextBoldCursor);
                return;
            case 21:
                ksc kscVar = ((u75) this.b).S1;
                if (kscVar != null) {
                    kscVar.O(false);
                    return;
                }
                return;
            case 22:
                ((l75) this.b).d();
                return;
            case 23:
                ((r75) this.b).invalidateSelf();
                return;
            case 24:
                t75 t75Var = (t75) this.b;
                qhb qhbVar = t75Var.e;
                if (qhbVar != null) {
                    qhbVar.d();
                    t75Var.invalidateSelf();
                    return;
                }
                return;
            case 25:
                ((la5) this.b).k();
                return;
            case 26:
                a();
                return;
            case 27:
                ((pd5) this.b).close();
                return;
            case 28:
                b();
                return;
            default:
                le5 le5Var = (le5) this.b;
                le5Var.c("AUTH_CANCELED");
                le5Var.e();
                if (faf.b == le5Var) {
                    faf.b = null;
                    return;
                }
                return;
        }
    }
}
