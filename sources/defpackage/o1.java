package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Random;
import java.util.WeakHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ContactsActivity;
public final class o1 implements Runnable {
    public final byte a;
    public final Object b;

    public o1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        String obj;
        qj6 qj6Var;
        boolean z;
        float f;
        int i;
        long U;
        long j;
        float f2;
        boolean z2;
        int i2;
        long j2;
        float f3;
        float[] fArr;
        float hypot;
        Layout.Alignment alignment;
        float f4;
        float f5;
        boolean z3;
        float f6;
        boolean z4;
        boolean z5;
        su3[] su3VarArr;
        boolean z6;
        boolean z7;
        tu3[] tu3VarArr;
        int i3;
        int i4;
        int i5;
        int i6;
        Layout layout;
        float lineRight;
        int i7;
        uu3[] uu3VarArr;
        boolean z8;
        int i8;
        boolean z9 = true;
        int i9 = 0;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.b;
                qj6 qj6Var2 = s1Var.x;
                if (qj6Var2 != null) {
                    CharacterStyle characterStyle = qj6Var2.i;
                    if (characterStyle instanceof pce) {
                        obj = ((pce) characterStyle).getURL();
                    } else if (characterStyle instanceof URLSpan) {
                        obj = ((URLSpan) characterStyle).getURL();
                    } else {
                        obj = characterStyle.toString();
                    }
                    final String str = obj;
                    try {
                        s1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = s1Var.H;
                    final float f7 = s1Var.y;
                    if (s1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) s1Var.x.i;
                        qj6Var = null;
                        d01 h = de9.h(1, null, s1Var.getContext(), false);
                        h.R = str;
                        h.S = false;
                        CharSequence[] charSequenceArr = {qo6.M0(2131747382, null), qo6.M0(2131751690, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                            @Override
                            public final void onClick(DialogInterface dialogInterface, int i10) {
                                s1 s1Var2 = (s1) o1.this.b;
                                e eVar = s1Var2.L;
                                if (i10 == 0) {
                                    s1Var2.d(clickableSpan, staticLayout, f7);
                                } else if (i10 == 1) {
                                    String str2 = str;
                                    an.g(str2);
                                    if (an.H3()) {
                                        if (str2.startsWith("@")) {
                                            sw2.v(null, 2131743114, x51.b0(eVar), 2131623994, 36);
                                        } else if (!str2.startsWith("#") && !str2.startsWith("$")) {
                                            sw2.v(null, 2131748560, x51.b0(eVar), 2131623994, 36);
                                        } else {
                                            sw2.v(null, 2131749004, x51.b0(eVar), 2131623994, 36);
                                        }
                                    }
                                }
                            }
                        };
                        h.O = charSequenceArr;
                        h.N = onClickListener;
                        h.J0 = new n1(this, (byte) 0);
                        h.show();
                    } else {
                        qj6Var = null;
                    }
                    s1Var.x = qj6Var;
                    return;
                }
                return;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.b;
                if (actionBarLayout.d == this) {
                    actionBarLayout.d = null;
                    actionBarLayout.g0(false, true, false);
                    return;
                }
                return;
            case 2:
                kb kbVar = (kb) this.b;
                ValueAnimator valueAnimator = kbVar.m;
                if (valueAnimator != null && !valueAnimator.isRunning()) {
                    kbVar.m.start();
                    return;
                }
                return;
            case 3:
                m00 m00Var = (m00) this.b;
                if (m00Var.R == this && !(z = m00Var.Q)) {
                    m00Var.R = null;
                    if (!m00Var.W.a) {
                        m00Var.S = true;
                        return;
                    } else if (!z) {
                        m00Var.d.setVisibility(0);
                        t42 t42Var = (t42) m00Var;
                        t42Var.s1.setTranslationX(0.0f);
                        t42Var.d.setTranslationY(t42Var.d.getMeasuredHeight());
                        AnimatorSet animatorSet = new AnimatorSet();
                        t42Var.V3 = animatorSet;
                        z32 z32Var = t42Var.T3;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(t42Var, z32Var, 0.0f, 400.0f));
                        t42Var.V3.setDuration(400L);
                        t42Var.V3.setStartDelay(20L);
                        Float valueOf = Float.valueOf(0.0f);
                        z32Var.getClass();
                        z32Var.a(t42Var, valueOf);
                        t42Var.V3.start();
                        z8b z8bVar = t42Var.U3;
                        if (z8bVar != null) {
                            z8bVar.d();
                        }
                        z8b z8bVar2 = new z8b((Object) t42Var.d, (kt4) z8b.p, 0.0f);
                        t42Var.U3 = z8bVar2;
                        a9b a9bVar = z8bVar2.m;
                        if (t42Var.L0) {
                            f = 0.86f;
                        } else {
                            f = 0.75f;
                        }
                        a9bVar.a(f);
                        t42Var.U3.m.b(350.0f);
                        t42Var.U3.h();
                        t42Var.H = (byte) 1;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        t42Var.y = animatorSet2;
                        ba baVar = t42Var.f;
                        qp qpVar = sp.d;
                        if (t42Var.h) {
                            i = t42Var.n;
                        } else {
                            i = 0;
                        }
                        animatorSet2.playTogether(ObjectAnimator.ofInt(baVar, qpVar, i));
                        t42Var.y.setDuration(400L);
                        t42Var.y.setStartDelay(20L);
                        t42Var.y.setInterpolator(t42Var.I);
                        pp ppVar = new pp((int[]) null);
                        t42Var.W3 = new dr1(t42Var, ppVar, t42Var.x, (byte) 11);
                        t42Var.U3.a(new yy0(t42Var, (byte) 4));
                        t42Var.y.addListener(new g00(t42Var, (byte) 2));
                        ppVar.d();
                        e38.e().k(101, 512);
                        t42Var.y.start();
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        t42Var.F();
                        t42Var.b.invalidate();
                        ofFloat.addUpdateListener(new x22(t42Var, (byte) 1));
                        ofFloat.setStartDelay(25L);
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(d93.f);
                        ofFloat.start();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                e40 e40Var = (e40) this.b;
                y40 y40Var = e40Var.H;
                if (MediaController.x().y0 != null) {
                    int i10 = y40Var.B2 + 1;
                    y40Var.B2 = i10;
                    if (i10 == 1) {
                        e40Var.w = true;
                        y40Var.z2 = 1;
                        if (MediaController.x().G()) {
                            y40Var.O0();
                        } else if (y40Var.z2 == 1) {
                            an.r(y40Var.G2);
                            y40Var.D2 = 0L;
                        }
                        MediaController.x().k0(true, 4.0f);
                        an.i3(this, 2000L);
                        return;
                    } else if (i10 == 2) {
                        MediaController.x().k0(true, 7.0f);
                        an.i3(this, 2000L);
                        return;
                    } else {
                        MediaController.x().k0(true, 13.0f);
                        return;
                    }
                }
                return;
            case 5:
                y40 y40Var2 = (y40) this.b;
                rle rleVar = MediaController.x().m0;
                if (rleVar == null) {
                    U = 0;
                } else {
                    U = rleVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f8 = y40Var2.A2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = currentTimeMillis - y40Var2.C2;
                    y40Var2.C2 = currentTimeMillis;
                    long j4 = currentTimeMillis - y40Var2.D2;
                    int i11 = y40Var2.B2;
                    if (i11 == 1) {
                        j = 3;
                    } else if (i11 == 2) {
                        j = 6;
                    } else {
                        j = 12;
                    }
                    float f9 = ((f8 * f2) + ((float) ((j * j3) - j3))) / ((float) U);
                    if (f9 < 0.0f) {
                        f9 = 0.0f;
                    }
                    y40Var2.A2 = f9;
                    vh7 vh7Var = MediaController.x().y0;
                    if (vh7Var != null && vh7Var.U3()) {
                        if (!MediaController.x().G()) {
                            MediaController.x().y0.b0 = y40Var2.A2;
                        }
                        y40Var2.S0(vh7Var, false);
                    }
                    if (y40Var2.z2 == 1 && y40Var2.B2 > 0 && MediaController.x().G()) {
                        if (j4 > 200 || y40Var2.A2 == 0.0f) {
                            y40Var2.D2 = currentTimeMillis;
                            MediaController.x().f0(MediaController.x().y0, f9);
                        }
                        if (y40Var2.B2 > 0 && y40Var2.A2 > 0.0f) {
                            an.i3(y40Var2.G2, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                y40Var2.C2 = System.currentTimeMillis();
                return;
            case 6:
                ?? eVar = new e(null);
                eVar.S = new fv6();
                eVar.T = new ArrayList();
                eVar.y = (byte) 1;
                eVar.K = false;
                o90 o90Var = (o90) this.b;
                eVar.W = o90Var.h0();
                eVar.n = new l0(this, (byte) 27);
                o90Var.presentFragment((e) eVar);
                return;
            case 7:
                wk6 wk6Var = (wk6) this.b;
                ly3 ly3Var = wk6Var.c;
                ha0 ha0Var = wk6Var.a;
                if (wk6Var.H) {
                    if (wk6Var.x) {
                        wk6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        ha0Var.d = currentAnimationTimeMillis;
                        ha0Var.f = -1L;
                        ha0Var.e = currentAnimationTimeMillis;
                        ha0Var.g = 0.5f;
                    }
                    if ((ha0Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > ha0Var.f + ha0Var.h) || !wk6Var.e()) {
                        wk6Var.H = false;
                        return;
                    }
                    if (wk6Var.y) {
                        wk6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        ly3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (ha0Var.e != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a = ha0Var.a(currentAnimationTimeMillis2);
                        ha0Var.e = currentAnimationTimeMillis2;
                        wk6Var.J.scrollListBy((int) (((float) (currentAnimationTimeMillis2 - ha0Var.e)) * ((a * 4.0f) + ((-4.0f) * a * a)) * ha0Var.c));
                        WeakHashMap weakHashMap = sne.a;
                        ly3Var.postOnAnimation(this);
                        return;
                    }
                    ar4.i("Cannot compute scroll delta before calling start()");
                    return;
                }
                return;
            case 8:
                ai0 ai0Var = (ai0) this.b;
                yh0 yh0Var = ai0Var.b;
                if (yh0Var == null) {
                    yh0Var = new yh0(ai0Var, (byte) 0);
                    ai0Var.b = yh0Var;
                }
                int i12 = ai0Var.c + 1;
                ai0Var.c = i12;
                yh0Var.b = i12;
                ai0Var.postDelayed(yh0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 9:
                for (Thread thread : bn0.w.keySet()) {
                    if (!thread.isAlive()) {
                        bn0.w.remove(thread);
                    }
                }
                if (!bn0.w.isEmpty()) {
                    an.i3(((bn0) this.b).p, 5000L);
                    return;
                } else {
                    bn0.x = false;
                    return;
                }
            case 10:
                d01 d01Var = (d01) this.b;
                if (d01Var.J == this && !(z2 = d01Var.L)) {
                    d01Var.J = null;
                    d93 d93Var = d01Var.m0;
                    if (!z2) {
                        d01Var.b.setVisibility(0);
                        d01Var.g0();
                        if (d01Var.M) {
                            d01Var.c.setLayerType(2, null);
                        }
                        boolean z10 = d01Var.W0;
                        ViewGroup viewGroup = d01Var.b;
                        if (z10) {
                            viewGroup.setTranslationX(an.M(48.0f));
                            d01Var.b.setAlpha(0.0f);
                            d01Var.b.setTranslationY(0.0f);
                        } else {
                            viewGroup.setTranslationY(Math.max(0, Math.min(an.n, d01Var.I())) + an.M(10.0f) + d01Var.K() + d01Var.e);
                        }
                        d01Var.b0();
                        d01Var.C0 = (byte) 1;
                        ValueAnimator valueAnimator2 = d01Var.D0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(d01Var.E0, 1.0f);
                        d01Var.D0 = ofFloat2;
                        ofFloat2.addUpdateListener(new rz0(d01Var, (byte) 0));
                        d01Var.B0 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(d01Var.b, View.TRANSLATION_X, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(d01Var.b, View.ALPHA, 1.0f));
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(d01Var.b, View.TRANSLATION_Y, 0.0f);
                        ofFloat3.addUpdateListener(new rz0(d01Var, (byte) 1));
                        arrayList.add(ofFloat3);
                        ud udVar = d01Var.b0;
                        qp qpVar2 = sp.d;
                        if (d01Var.q0) {
                            i2 = d01Var.r0;
                        } else {
                            i2 = 0;
                        }
                        arrayList.add(ObjectAnimator.ofInt(udVar, qpVar2, i2));
                        arrayList.add(d01Var.D0);
                        d01Var.y(arrayList, true);
                        d01Var.B0.playTogether(arrayList);
                        boolean z11 = d01Var.W0;
                        AnimatorSet animatorSet3 = d01Var.B0;
                        if (z11) {
                            animatorSet3.setDuration(250L);
                            d01Var.B0.setInterpolator(d93.f);
                        } else {
                            animatorSet3.setDuration(d01Var.l0);
                            d01Var.B0.setInterpolator(d93Var);
                        }
                        AnimatorSet animatorSet4 = d01Var.B0;
                        if (d01Var.y) {
                            j2 = 0;
                        } else {
                            j2 = 20;
                        }
                        animatorSet4.setStartDelay(j2);
                        d01Var.B0.setInterpolator(d93Var);
                        d01Var.N0.d();
                        d01Var.B0.addListener(new wz0(d01Var, (byte) 0));
                        if (d01Var.M0) {
                            e38.e().k(101, 512);
                        }
                        d01Var.B0.start();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.c0 == this) {
                    if (an.r2(true)) {
                        if (a41.a) {
                            mk4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (a41.a) {
                        mk4.b("didn't pass lock check");
                    }
                    bubbleActivity.c0 = null;
                    return;
                }
                return;
            case 12:
                jd1 jd1Var = (jd1) this.b;
                CameraView cameraView = jd1Var.d;
                if (cameraView != null && !jd1Var.S && cameraView.getCameraSession() != null) {
                    jd1Var.f.post(new lu0(this, (byte) 20));
                    return;
                }
                return;
            case 13:
                xd1 xd1Var = (xd1) this.b;
                xd1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                xd1Var.f.performHapticFeedback(0);
                Runnable runnable = xd1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                ef1 ef1Var = (ef1) this.b;
                jf1 jf1Var = ef1Var.f;
                if (jf1Var != null && ef1Var.e != null) {
                    float[] fArr2 = ef1Var.h;
                    float[] fArr3 = ef1Var.g;
                    float width = jf1Var.getWidth();
                    float height = jf1Var.getHeight();
                    float f10 = -3.4028235E38f;
                    float f11 = Float.MAX_VALUE;
                    for (int i13 = 0; i13 < 4; i13++) {
                        if (i13 % 2 == 0) {
                            f4 = 0.0f;
                        } else {
                            f4 = width;
                        }
                        if (i13 < 2) {
                            f5 = 0.0f;
                        } else {
                            f5 = height;
                        }
                        ef1Var.d(jf1Var, f4, f5);
                        f11 = Math.min(f11, fArr3[1]);
                        f10 = Math.max(f10, fArr3[1]);
                    }
                    float f12 = width / 2.0f;
                    float f13 = height / 2.0f;
                    float d = ef1Var.d(jf1Var, f12, f13);
                    float f14 = fArr3[1];
                    float d2 = ef1Var.d(jf1Var, width, f13) - d;
                    float f15 = fArr3[1] - f14;
                    if (width <= 0.0f) {
                        fArr = fArr2;
                        f3 = f10;
                        hypot = 1.0f;
                    } else {
                        f3 = f10;
                        fArr = fArr2;
                        hypot = ((float) Math.hypot(d2, f15)) / f12;
                    }
                    ef1.g(jf1Var, fArr);
                    ze1 ze1Var = ef1Var.e;
                    float degrees = (float) Math.toDegrees(Math.atan2(f15, d2));
                    TextPaint paint = jf1Var.getEditText().getPaint();
                    int currentTextColor = jf1Var.getEditText().getCurrentTextColor();
                    float f16 = fArr[0];
                    float f17 = fArr[1];
                    float f18 = fArr[2];
                    if (jf1Var.getEditText().getLayout() != null) {
                        alignment = jf1Var.getEditText().getLayout().getAlignment();
                    } else {
                        alignment = null;
                    }
                    ze1Var.d(d, f14, f11, f3, degrees, hypot, paint, currentTextColor, f16, f17, f18, alignment);
                    ViewParent parent = jf1Var.getParent();
                    ze1 ze1Var2 = ef1Var.e;
                    if (parent == null) {
                        ze1Var2.e(null, null);
                    } else {
                        ze1Var2.e(jf1Var.x(-1), jf1Var.x(1));
                    }
                    ef1Var.e.postOnAnimation(this);
                    return;
                }
                return;
            case 15:
                jf1 jf1Var2 = (jf1) this.b;
                if (jf1Var2.isAttachedToWindow()) {
                    jf1Var2.z();
                    jf1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                t42 t42Var2 = (t42) this.b;
                if (t42Var2.F4 == this) {
                    t42Var2.F4 = null;
                    t42Var2.P0();
                    return;
                }
                return;
            case 17:
                y62 y62Var = (y62) this.b;
                if (y62Var.W) {
                    y62Var.R.clear();
                    y62Var.T.clear();
                    y62Var.U.clear();
                    y62Var.f();
                    return;
                }
                return;
            case 18:
                n92 n92Var = (n92) this.b;
                o92 o92Var = n92Var.T;
                if (o92Var.b0 != null && !o92Var.c0) {
                    int computeVerticalScrollOffset = o92Var.N.computeVerticalScrollOffset();
                    if (o92Var.N.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (n92Var.e() - n92Var.r) + n92Var.n) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    float max = Math.max(0.0f, (o92Var.T - Math.max(0, computeVerticalScrollOffset - o92Var.getListTopPadding())) - an.M(52.0f));
                    float max2 = Math.max(0.0f, ((o92Var.N.getMeasuredHeight() - (o92Var.T - computeVerticalScrollOffset)) - o92Var.getListTopPadding()) - an.M(84.0f));
                    float M = an.M(32.0f);
                    if (max < M && computeVerticalScrollOffset > o92Var.getListTopPadding()) {
                        f6 = (-(1.0f - (max / M))) * an.M(6.0f);
                    } else if (max2 < M) {
                        f6 = an.M(6.0f) * (1.0f - (max2 / M));
                    } else {
                        f6 = 0.0f;
                    }
                    int i14 = (int) f6;
                    if (Math.abs(i14) > 0 && o92Var.N.canScrollVertically(i14) && (f6 <= 0.0f || !z3)) {
                        o92Var.T += f6;
                        o92Var.N.scrollBy(0, i14);
                        n92Var.invalidate();
                    }
                    n92Var.P = true;
                    n92Var.postDelayed(this, 15L);
                    return;
                }
                return;
            case 19:
                oa2 oa2Var = (oa2) this.b;
                o1 o1Var = oa2Var.j1;
                t42 t42Var3 = oa2Var.d;
                vy8 vy8Var = oa2Var.v1;
                if (vy8Var != null) {
                    EditTextBoldCursor editField = vy8Var.getEditField();
                    if (!oa2Var.W && editField != null && oa2Var.V && !oa2Var.t1 && !an.D && !an.E && t42Var3.m()) {
                        editField.requestFocus();
                        t42Var3.v(editField);
                        an.r(o1Var);
                        an.i3(o1Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                try {
                    av2.n((av2) this.b);
                    return;
                } catch (IllegalStateException e) {
                    if (TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        return;
                    }
                    throw e;
                } catch (NullPointerException e2) {
                    if (!TextUtils.equals(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e2;
                    }
                    return;
                }
            case 21:
                ContactsActivity contactsActivity = (ContactsActivity) this.b;
                contactsActivity.b.Z();
                contactsActivity.j0 = false;
                return;
            case 22:
                am3 am3Var = (am3) this.b;
                am3Var.r0.onDismiss(am3Var.z0);
                return;
            case 23:
                an.r(this);
                nt3 nt3Var = (nt3) this.b;
                if (nt3Var.r == 1 && nt3Var.s != null) {
                    Editable text = nt3Var.f.a.I0.getText();
                    if (text != null && text.toString().trim().length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (nt3Var.s.getRightMode() == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j5 = nt3Var.v0;
                    if (uptimeMillis2 - j5 >= 300) {
                        if (!z5) {
                            if (z4 && uptimeMillis2 - nt3Var.Y > 1200 && uptimeMillis2 - nt3Var.u0 > 1200) {
                                nt3Var.s.setRightMode(2);
                                nt3Var.v0 = uptimeMillis2;
                            }
                        } else if (!z4 || nt3Var.Y > j5) {
                            nt3Var.s.setRightMode(0);
                            nt3Var.v0 = uptimeMillis2;
                        }
                    }
                    an.i3(this, 50L);
                    return;
                }
                return;
            case 24:
                qt3 qt3Var = (qt3) this.b;
                qt3Var.m1 = false;
                if (qt3Var.isAttachedToWindow() && qt3Var.getVisibility() == 0) {
                    qt3Var.invalidate();
                    qt3Var.m1 = true;
                    qt3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                wu3 wu3Var = (wu3) this.b;
                TextView textView = wu3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    wu3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                uu3[] uu3VarArr2 = (uu3[]) editableText.getSpans(0, editableText.length(), uu3.class);
                int length = uu3VarArr2.length;
                int i15 = 0;
                boolean z12 = false;
                while (true) {
                    int i16 = 33;
                    if (i15 < length) {
                        uu3 uu3Var = uu3VarArr2[i15];
                        int spanStart = editableText.getSpanStart(uu3Var);
                        int spanEnd = editableText.getSpanEnd(uu3Var);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            z8 = z9;
                            i8 = length;
                            uu3VarArr = uu3VarArr2;
                            if (uptimeMillis3 < (Math.max(0, uu3Var.c - 1) * 22) + uu3Var.a + 320) {
                                editableText.setSpan(uu3Var, spanStart, spanEnd, 33);
                                z12 = z8;
                                i15++;
                                length = i8;
                                uu3VarArr2 = uu3VarArr;
                                z9 = z8;
                            }
                        } else {
                            uu3VarArr = uu3VarArr2;
                            z8 = z9;
                            i8 = length;
                        }
                        editableText.removeSpan(uu3Var);
                        i15++;
                        length = i8;
                        uu3VarArr2 = uu3VarArr;
                        z9 = z8;
                    } else {
                        boolean z13 = z9;
                        float f19 = 0.5f;
                        tu3[] tu3VarArr2 = (tu3[]) editableText.getSpans(0, editableText.length(), tu3.class);
                        int length2 = tu3VarArr2.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            tu3 tu3Var = tu3VarArr2[i17];
                            int spanStart2 = editableText.getSpanStart(tu3Var);
                            int spanEnd2 = editableText.getSpanEnd(tu3Var);
                            if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                i5 = i9;
                                if (qz6.y((float) (uptimeMillis3 - tu3Var.a), 750.0f, 1.0f, 0.0f) >= 1.0f) {
                                    editableText.removeSpan(tu3Var);
                                    tu3VarArr = tu3VarArr2;
                                    i3 = length2;
                                    i4 = i17;
                                } else {
                                    long j6 = tu3Var.b;
                                    if (j6 <= 0) {
                                        j6 = tu3Var.a;
                                    }
                                    if (uptimeMillis3 >= j6 - 16) {
                                        if (!tu3Var.e) {
                                            tu3Var.e = z13;
                                            gt3 gt3Var = wu3Var.h;
                                            if (gt3Var != null) {
                                                nt3 nt3Var2 = gt3Var.b;
                                                float[] fArr4 = nt3Var2.H0;
                                                go goVar = nt3Var2.c0;
                                                if (goVar != null && goVar.c >= 0.2f && nt3Var2.u(fArr4) && (layout = nt3Var2.f.a.I0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                                    int lineForOffset = layout.getLineForOffset(spanStart2);
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                                    if (layout.getLineForOffset(spanEnd2) == lineForOffset) {
                                                        lineRight = layout.getPrimaryHorizontal(spanEnd2);
                                                    } else {
                                                        lineRight = layout.getLineRight(lineForOffset);
                                                    }
                                                    tu3VarArr = tu3VarArr2;
                                                    rt3 rt3Var = nt3Var2.x;
                                                    float f20 = primaryHorizontal + fArr4[i5];
                                                    i3 = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr4[1];
                                                    float max3 = Math.max(primaryHorizontal, lineRight) + fArr4[i5];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr4[1];
                                                    int i18 = ((int) (nt3Var2.U * 2.5f)) + 2;
                                                    Random random = rt3Var.t;
                                                    if (random.nextFloat() < f19) {
                                                        i7 = 1;
                                                    } else {
                                                        i7 = i5;
                                                    }
                                                    int i19 = i18 + i7;
                                                    int i20 = i5;
                                                    while (i20 < i19) {
                                                        rt3 rt3Var2 = rt3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f20) * random.nextFloat()) + f20;
                                                        float z14 = kl4.z(lineBottom, lineTop, g19.f(random, 0.85f, 0.15f), lineTop);
                                                        float M2 = an.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        float f21 = lineTop;
                                                        double nextFloat = ((random.nextFloat() - f19) * 2.2f) - 1.5707963267948966d;
                                                        rt3Var2.j(max4, z14, ((float) Math.cos(nextFloat)) * M2, ((float) Math.sin(nextFloat)) * M2, g19.f(random, 0.55f, 0.45f), g19.f(random, f19, 0.55f));
                                                        i20++;
                                                        lineTop = f21;
                                                        rt3Var = rt3Var2;
                                                        i17 = i17;
                                                        f19 = 0.5f;
                                                    }
                                                } else {
                                                    tu3VarArr = tu3VarArr2;
                                                    i3 = length2;
                                                }
                                                i4 = i17;
                                                i6 = 33;
                                                editableText.setSpan(tu3Var, spanStart2, spanEnd2, i6);
                                            }
                                        }
                                        tu3VarArr = tu3VarArr2;
                                        i3 = length2;
                                        i4 = i17;
                                        i6 = i16;
                                        editableText.setSpan(tu3Var, spanStart2, spanEnd2, i6);
                                    } else {
                                        tu3VarArr = tu3VarArr2;
                                        i3 = length2;
                                        i4 = i17;
                                    }
                                    z12 = true;
                                }
                            } else {
                                tu3VarArr = tu3VarArr2;
                                i3 = length2;
                                i4 = i17;
                                i5 = i9;
                                editableText.removeSpan(tu3Var);
                            }
                            i17 = i4 + 1;
                            i9 = i5;
                            tu3VarArr2 = tu3VarArr;
                            length2 = i3;
                            i16 = 33;
                            f19 = 0.5f;
                            z13 = true;
                        }
                        for (su3 su3Var : (su3[]) editableText.getSpans(i9, editableText.length(), su3.class)) {
                            if (su3Var.a != 0) {
                                int spanStart3 = editableText.getSpanStart(su3Var);
                                int spanEnd3 = editableText.getSpanEnd(su3Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    long j7 = su3Var.a;
                                    if (j7 == 0 || uptimeMillis3 < j7 + 300) {
                                        editableText.setSpan(su3Var, spanStart3, spanEnd3, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(su3Var);
                            }
                        }
                        vu3 vu3Var = wu3Var.j;
                        if (vu3Var != null && wu3Var.m > 0.0f && editableText.getSpanStart(vu3Var) >= 0) {
                            z6 = false;
                            editableText.setSpan(wu3Var.j, 0, editableText.length(), 18);
                            z7 = true;
                        } else {
                            z6 = false;
                            z7 = z12;
                        }
                        if (z7) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            wu3Var.g = z6;
                            return;
                        }
                    }
                }
                break;
            case 26:
                if (!((lv3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i21 = 0;
                    while (i21 < ((lv3) this.b).a.size()) {
                        kv3 kv3Var = (kv3) ((lv3) this.b).a.get(i21);
                        if (kv3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            kv3Var.recycle();
                            ((lv3) this.b).a.remove(i21);
                            ((lv3) this.b).e--;
                            i21--;
                        }
                        i21++;
                    }
                }
                if (((lv3) this.b).a.isEmpty() && ((lv3) this.b).c.isEmpty()) {
                    ((lv3) this.b).h = false;
                    return;
                }
                Utilities.e.c(this, 30000L);
                ((lv3) this.b).h = true;
                return;
            case 27:
                cx3 cx3Var = (cx3) this.b;
                cx3Var.M.clear();
                cx3Var.getNotificationCenter().k(314, new Object[0]);
                return;
            case 28:
                xo xoVar = (xo) this.b;
                xoVar.a(true);
                xoVar.invalidateSelf();
                return;
            default:
                ly3 ly3Var2 = (ly3) this.b;
                ly3Var2.x = null;
                ly3Var2.drawableStateChanged();
                return;
        }
    }
}
