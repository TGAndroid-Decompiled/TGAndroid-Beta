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
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.FiltersSetupActivity;
public final class ll4 implements Runnable {
    public final byte a;
    public final Object b;

    public ll4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        r85 r85Var = (r85) this.b;
        synchronized (r85Var) {
            if (r85Var.a) {
                return;
            }
            r85Var.a = true;
            Runnable runnable = r85Var.b;
            if (runnable != null) {
                runnable.run();
                r85Var.b = null;
            }
        }
    }

    private final void b() {
        t85 t85Var = (t85) this.b;
        synchronized (t85Var) {
            if (t85Var.a) {
                return;
            }
            t85Var.a = true;
            Runnable runnable = t85Var.b;
            if (runnable != null) {
                runnable.run();
                t85Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        int i;
        long j;
        switch (this.a) {
            case 0:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((fk4) this.b).g;
                if (!ilc.h(ilc.t0).p()) {
                    ArrayList T0 = filtersSetupActivity.getMessagesController().T0();
                    int i2 = 0;
                    while (true) {
                        if (i2 < T0.size()) {
                            if (((ti7) T0.get(i2)).d() && i2 != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().I0;
                                if (i2 >= 0 && i2 < arrayList.size()) {
                                    arrayList.add(0, (ti7) arrayList.remove(i2));
                                    for (int i3 = 0; i3 <= i2; i3++) {
                                        ((ti7) arrayList.get(i3)).f = i3;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.h0(true);
                                }
                                filtersSetupActivity.a.A0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                m41.b0(filtersSetupActivity).J(2131624018, bm.V2(ki6.a0("LimitReachedReorderFolder", null, 2131748662, ki6.M0(2131750766, null))), ki6.M0(2131746677, null), 5000, false, new cl4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i2++;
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
                rn4 rn4Var = (rn4) this.b;
                if (!rn4Var.c) {
                    rn4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 3:
                ((np4) this.b).invalidate();
                return;
            case 4:
                up4 up4Var = (up4) ((h63) this.b).b;
                up4Var.j.invalidate();
                up4Var.k.requestLayout();
                return;
            case 5:
                ((sp4) this.b).invalidate();
                return;
            case 6:
                hq4 hq4Var = (hq4) ((he) this.b).b;
                hq4Var.k();
                hq4Var.j();
                return;
            case 7:
                hq4 hq4Var2 = ((dq4) this.b).b;
                hq4Var2.c.dismiss();
                hq4Var2.f.removeAllViews();
                return;
            case 8:
                ((dq4) this.b).b.c.dismiss();
                return;
            case 9:
                tr4 tr4Var = (tr4) this.b;
                synchronized (tr4Var.c) {
                    if (tr4Var.h != null) {
                        try {
                            es4 d = tr4Var.d();
                            int i4 = d.e;
                            if (i4 == 2) {
                                synchronized (tr4Var.c) {
                                }
                            }
                            if (i4 == 0) {
                                int i5 = xbc.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = tr4Var.a;
                                es4[] es4VarArr = {d};
                                kdf kdfVar = aic.a;
                                adf.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b = aic.a.b(context, es4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = ldf.d(tr4Var.a, d.a);
                                    if (d2 != null && b != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            s9d s9dVar = new s9d(b, g5f.a(d2));
                                            Trace.endSection();
                                            synchronized (tr4Var.c) {
                                                jve jveVar = tr4Var.h;
                                                if (jveVar != null) {
                                                    jveVar.b(s9dVar);
                                                }
                                            }
                                            tr4Var.a();
                                            return;
                                        } catch (Throwable th) {
                                            int i6 = xbc.a;
                                            throw th;
                                        }
                                    }
                                    throw new RuntimeException("Unable to open file.");
                                } finally {
                                    Trace.endSection();
                                }
                            }
                            throw new RuntimeException("fetchFonts result is not OK. (" + i4 + ")");
                        } catch (Throwable th2) {
                            synchronized (tr4Var.c) {
                                jve jveVar2 = tr4Var.h;
                                if (jveVar2 != null) {
                                    jveVar2.a(th2);
                                }
                                tr4Var.a();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 10:
                Iterator it = ((iu4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw g37.l(it);
            case 11:
                final bv4 bv4Var = (bv4) this.b;
                int i7 = bv4Var.x + 1;
                bv4Var.x = i7;
                int[] b2 = cv4.b(i7);
                bv4Var.E = b2;
                bv4Var.b(b2, 1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                bv4Var.H = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b3 = r2;
                        bv4 bv4Var2 = bv4Var;
                        switch (b3) {
                            case 0:
                                bv4Var2.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bv4Var2.invalidate();
                                return;
                            case 1:
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bv4Var2.N = o40.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                                bv4Var2.invalidate();
                                return;
                            default:
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bv4Var2.F = floatValue2;
                                bv4Var2.c(hp2.f(floatValue2, bv4Var2.y[2], bv4Var2.E[2]));
                                bv4Var2.n.setTextColor(hp2.f(bv4Var2.F, bv4Var2.y[3], bv4Var2.E[3]));
                                bv4Var2.invalidate();
                                return;
                        }
                    }
                });
                bv4Var.H.addListener(new av4(bv4Var, (byte) 0));
                bv4Var.H.setDuration(320L);
                bv4Var.H.setInterpolator(f73.h);
                bv4Var.H.start();
                int[] iArr = {2, 3, 4};
                do {
                    i = iArr[Utilities.c.nextInt(3)];
                } while (i == bv4Var.L);
                bv4Var.L = i;
                int i8 = 0;
                while (true) {
                    int[] iArr2 = bv4Var.J;
                    if (i8 < iArr2.length) {
                        bv4Var.K[i8] = iArr2[i8];
                        if (iArr2[i8] != 0) {
                            iArr2[i8] = i;
                        }
                        i8++;
                    } else {
                        ValueAnimator valueAnimator = bv4Var.O;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bv4Var.O = ofFloat2;
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                byte b3 = r2;
                                bv4 bv4Var2 = bv4Var;
                                switch (b3) {
                                    case 0:
                                        bv4Var2.M = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                        bv4Var2.invalidate();
                                        return;
                                    case 1:
                                        float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                        bv4Var2.N = o40.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                                        bv4Var2.invalidate();
                                        return;
                                    default:
                                        float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                        bv4Var2.F = floatValue2;
                                        bv4Var2.c(hp2.f(floatValue2, bv4Var2.y[2], bv4Var2.E[2]));
                                        bv4Var2.n.setTextColor(hp2.f(bv4Var2.F, bv4Var2.y[3], bv4Var2.E[3]));
                                        bv4Var2.invalidate();
                                        return;
                                }
                            }
                        });
                        bv4Var.O.setDuration(300L);
                        ValueAnimator valueAnimator2 = bv4Var.O;
                        f73 f73Var = f73.g;
                        valueAnimator2.setInterpolator(f73Var);
                        bv4Var.O.start();
                        ValueAnimator valueAnimator3 = bv4Var.P;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bv4Var.P = ofFloat3;
                        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                byte b3 = r2;
                                bv4 bv4Var2 = bv4Var;
                                switch (b3) {
                                    case 0:
                                        bv4Var2.M = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                        bv4Var2.invalidate();
                                        return;
                                    case 1:
                                        float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                        bv4Var2.N = o40.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                                        bv4Var2.invalidate();
                                        return;
                                    default:
                                        float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                        bv4Var2.F = floatValue2;
                                        bv4Var2.c(hp2.f(floatValue2, bv4Var2.y[2], bv4Var2.E[2]));
                                        bv4Var2.n.setTextColor(hp2.f(bv4Var2.F, bv4Var2.y[3], bv4Var2.E[3]));
                                        bv4Var2.invalidate();
                                        return;
                                }
                            }
                        });
                        bv4Var.P.addListener(new av4(bv4Var, (byte) 1));
                        bv4Var.P.setDuration(320L);
                        bv4Var.P.setInterpolator(f73Var);
                        bv4Var.P.start();
                        return;
                    }
                }
            case 12:
                ((zx4) this.b).b(null);
                return;
            case 13:
                ((cy4) this.b).E();
                return;
            case 14:
                sy4 sy4Var = (sy4) this.b;
                a01 a01Var = sy4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                a01Var.a = -1L;
                a01Var.b = uptimeMillis;
                if (a.x) {
                    sy4Var.i = true;
                    return;
                } else {
                    sy4Var.d(1, 0);
                    return;
                }
            case 15:
                o73 o73Var = (o73) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                sy4 sy4Var2 = (sy4) o73Var.b;
                a01 a01Var2 = sy4Var2.l;
                if (!sy4Var2.m) {
                    a01Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    a01Var2.a = j;
                } else {
                    long j2 = a01Var2.a;
                    if (j2 < 0) {
                        j = Math.max(300 + uptimeMillis2, a01Var2.b + 1000);
                        a01Var2.a = j;
                    } else {
                        j = j2;
                    }
                }
                bm.r(((sy4) o73Var.b).k);
                bm.g3(((sy4) o73Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 16:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 17:
                o05 o05Var = ((n05) this.b).r;
                hu8 hu8Var = new hu8(o05Var.n1, o05Var.a, null, null, null, o05Var.H0);
                hu8Var.A2 = true;
                hu8Var.T1 = true;
                o05Var.n1.showDialog(hu8Var);
                return;
            case 18:
                ((ll9) this.b).a.z0();
                return;
            case 19:
                r15 r15Var = (r15) this.b;
                Drawable drawable = r15Var.Q;
                if (drawable != null && !r15Var.b0) {
                    drawable.setAlpha(255);
                }
                r15Var.a.setAlpha(1.0f);
                if (r15Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) r15Var.getParent()).removeView(r15Var);
                }
                Runnable runnable = r15Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 20:
                EditTextBoldCursor editTextBoldCursor = ((j25) this.b).n1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            case 21:
                vjc vjcVar = ((s35) this.b).P1;
                if (vjcVar != null) {
                    vjcVar.O(false);
                    return;
                }
                return;
            case 22:
                ((j35) this.b).d();
                return;
            case 23:
                ((p35) this.b).invalidateSelf();
                return;
            case 24:
                r35 r35Var = (r35) this.b;
                x9b x9bVar = r35Var.e;
                if (x9bVar != null) {
                    x9bVar.d();
                    r35Var.invalidateSelf();
                    return;
                }
                return;
            case 25:
                ((y55) this.b).k();
                return;
            case 26:
                a();
                return;
            case 27:
                ((b95) this.b).close();
                return;
            case 28:
                b();
                return;
            default:
                x95 x95Var = (x95) this.b;
                x95Var.c("AUTH_CANCELED");
                x95Var.e();
                if (mze.b == x95Var) {
                    mze.b = null;
                    return;
                }
                return;
        }
    }
}
