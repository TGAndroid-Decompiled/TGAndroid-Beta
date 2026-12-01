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
public final class p1 implements Runnable {
    public final byte a;
    public final Object b;

    public p1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        String obj;
        boolean z;
        float f;
        int i;
        long U;
        long j;
        float f2;
        boolean z2;
        int i2;
        long j2;
        float hypot;
        Layout.Alignment alignment;
        float f3;
        float f4;
        boolean z3;
        float f5;
        boolean z4;
        boolean z5;
        jp3[] jp3VarArr;
        boolean z6;
        boolean z7;
        kp3[] kp3VarArr;
        int i3;
        int i4;
        float f6;
        int i5;
        Layout layout;
        float lineRight;
        int i6;
        boolean z8;
        float f7 = 0.0f;
        boolean z9 = true;
        int i7 = 0;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.b;
                u96 u96Var = t1Var.x;
                if (u96Var != null) {
                    CharacterStyle characterStyle = u96Var.i;
                    if (characterStyle instanceof ldc) {
                        obj = ((ldc) characterStyle).getURL();
                    } else if (characterStyle instanceof URLSpan) {
                        obj = ((URLSpan) characterStyle).getURL();
                    } else {
                        obj = characterStyle.toString();
                    }
                    final String str = obj;
                    try {
                        t1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = t1Var.E;
                    final float f8 = t1Var.y;
                    if (t1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) t1Var.x.i;
                        yx0 h = nm9.h(1, null, t1Var.getContext(), false);
                        h.O = str;
                        h.P = false;
                        CharSequence[] charSequenceArr = {ue6.M0(2131747534, null), ue6.M0(2131751724, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                            @Override
                            public final void onClick(DialogInterface dialogInterface, int i8) {
                                t1 t1Var2 = (t1) p1.this.b;
                                e eVar = t1Var2.I;
                                if (i8 == 0) {
                                    t1Var2.d(clickableSpan, staticLayout, f8);
                                } else if (i8 == 1) {
                                    String str2 = str;
                                    gl.g(str2);
                                    if (gl.D3()) {
                                        if (str2.startsWith("@")) {
                                            et2.u(null, 2131743310, p31.b0(eVar), 2131623994, 36);
                                        } else if (!str2.startsWith("#") && !str2.startsWith("$")) {
                                            et2.u(null, 2131748667, p31.b0(eVar), 2131623994, 36);
                                        } else {
                                            et2.u(null, 2131749108, p31.b0(eVar), 2131623994, 36);
                                        }
                                    }
                                }
                            }
                        };
                        h.L = charSequenceArr;
                        h.K = onClickListener;
                        h.G0 = new o1(this, (byte) 0);
                        h.show();
                    }
                    t1Var.x = null;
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
                gb gbVar = (gb) this.b;
                ValueAnimator valueAnimator = gbVar.m;
                if (valueAnimator != null && !valueAnimator.isRunning()) {
                    gbVar.m.start();
                    return;
                }
                return;
            case 3:
                jy jyVar = (jy) this.b;
                if (jyVar.O == this && !(z = jyVar.N)) {
                    jyVar.O = null;
                    if (!jyVar.T.a) {
                        jyVar.P = true;
                        return;
                    } else if (!z) {
                        jyVar.d.setVisibility(0);
                        j22 j22Var = (j22) jyVar;
                        j22Var.p1.setTranslationX(0.0f);
                        j22Var.d.setTranslationY(j22Var.d.getMeasuredHeight());
                        AnimatorSet animatorSet = new AnimatorSet();
                        j22Var.S3 = animatorSet;
                        p12 p12Var = j22Var.Q3;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(j22Var, p12Var, 0.0f, 400.0f));
                        j22Var.S3.setDuration(400L);
                        j22Var.S3.setStartDelay(20L);
                        Float valueOf = Float.valueOf(0.0f);
                        p12Var.getClass();
                        p12Var.a(j22Var, valueOf);
                        j22Var.S3.start();
                        uua uuaVar = j22Var.R3;
                        if (uuaVar != null) {
                            uuaVar.d();
                        }
                        uua uuaVar2 = new uua((Object) j22Var.d, (tm4) uua.p, 0.0f);
                        j22Var.R3 = uuaVar2;
                        vua vuaVar = uuaVar2.m;
                        if (j22Var.I0) {
                            f = 0.86f;
                        } else {
                            f = 0.75f;
                        }
                        vuaVar.a(f);
                        j22Var.R3.m.b(350.0f);
                        j22Var.R3.h();
                        j22Var.E = (byte) 1;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        j22Var.y = animatorSet2;
                        x9 x9Var = j22Var.f;
                        pn pnVar = rn.d;
                        if (j22Var.h) {
                            i = j22Var.n;
                        } else {
                            i = 0;
                        }
                        animatorSet2.playTogether(ObjectAnimator.ofInt(x9Var, pnVar, i));
                        j22Var.y.setDuration(400L);
                        j22Var.y.setStartDelay(20L);
                        j22Var.y.setInterpolator(j22Var.F);
                        on onVar = new on((int[]) null);
                        j22Var.T3 = new co1(j22Var, onVar, j22Var.x, (byte) 14);
                        j22Var.R3.a(new tw0(j22Var, (byte) 4));
                        j22Var.y.addListener(new dy(j22Var, (byte) 2));
                        onVar.d();
                        or7.e().k(99, 512);
                        j22Var.y.start();
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        j22Var.H();
                        j22Var.b.invalidate();
                        ofFloat.addUpdateListener(new m02(j22Var, (byte) 1));
                        ofFloat.setStartDelay(25L);
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(q53.f);
                        ofFloat.start();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                y10 y10Var = (y10) this.b;
                s20 s20Var = y10Var.E;
                if (MediaController.z().v0 != null) {
                    int i8 = s20Var.y2 + 1;
                    s20Var.y2 = i8;
                    if (i8 == 1) {
                        y10Var.w = true;
                        s20Var.w2 = 1;
                        if (MediaController.z().G()) {
                            s20Var.N0();
                        } else if (s20Var.w2 == 1) {
                            gl.r(s20Var.D2);
                            s20Var.A2 = 0L;
                        }
                        MediaController.z().o0(true, 4.0f);
                        gl.e3(this, 2000L);
                        return;
                    } else if (i8 == 2) {
                        MediaController.z().o0(true, 7.0f);
                        gl.e3(this, 2000L);
                        return;
                    } else {
                        MediaController.z().o0(true, 13.0f);
                        return;
                    }
                }
                return;
            case 5:
                s20 s20Var2 = (s20) this.b;
                rkc rkcVar = MediaController.z().j0;
                if (rkcVar == null) {
                    U = 0;
                } else {
                    U = rkcVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f9 = s20Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = currentTimeMillis - s20Var2.z2;
                    s20Var2.z2 = currentTimeMillis;
                    long j4 = currentTimeMillis - s20Var2.A2;
                    int i9 = s20Var2.y2;
                    if (i9 == 1) {
                        j = 3;
                    } else if (i9 == 2) {
                        j = 6;
                    } else {
                        j = 12;
                    }
                    float f10 = ((f9 * f2) + ((float) ((j * j3) - j3))) / ((float) U);
                    if (f10 < 0.0f) {
                        f10 = 0.0f;
                    }
                    s20Var2.x2 = f10;
                    z77 z77Var = MediaController.z().v0;
                    if (z77Var != null && z77Var.I3()) {
                        if (!MediaController.z().G()) {
                            MediaController.z().v0.b0 = s20Var2.x2;
                        }
                        s20Var2.R0(z77Var, false);
                    }
                    if (s20Var2.w2 == 1 && s20Var2.y2 > 0 && MediaController.z().G()) {
                        if (j4 > 200 || s20Var2.x2 == 0.0f) {
                            s20Var2.A2 = currentTimeMillis;
                            MediaController.z().k0(MediaController.z().v0, f10);
                        }
                        if (s20Var2.y2 > 0 && s20Var2.x2 > 0.0f) {
                            gl.e3(s20Var2.D2, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                s20Var2.z2 = System.currentTimeMillis();
                return;
            case 6:
                ?? eVar = new e(null);
                eVar.P = new fl6();
                eVar.Q = new ArrayList();
                eVar.y = (byte) 1;
                eVar.H = false;
                g70 g70Var = (g70) this.b;
                eVar.T = g70Var.Z();
                eVar.n = new m0(this, (byte) 25);
                g70Var.presentFragment((e) eVar);
                return;
            case 7:
                ab6 ab6Var = (ab6) this.b;
                ct3 ct3Var = ab6Var.c;
                z70 z70Var = ab6Var.a;
                if (ab6Var.E) {
                    if (ab6Var.x) {
                        ab6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        z70Var.d = currentAnimationTimeMillis;
                        z70Var.f = -1L;
                        z70Var.e = currentAnimationTimeMillis;
                        z70Var.g = 0.5f;
                    }
                    if ((z70Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > z70Var.f + z70Var.h) || !ab6Var.e()) {
                        ab6Var.E = false;
                        return;
                    }
                    if (ab6Var.y) {
                        ab6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        ct3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (z70Var.e != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a = z70Var.a(currentAnimationTimeMillis2);
                        z70Var.e = currentAnimationTimeMillis2;
                        ab6Var.G.scrollListBy((int) (((float) (currentAnimationTimeMillis2 - z70Var.e)) * ((a * 4.0f) + ((-4.0f) * a * a)) * z70Var.c));
                        WeakHashMap weakHashMap = pmc.a;
                        ct3Var.postOnAnimation(this);
                        return;
                    }
                    kk4.i("Cannot compute scroll delta before calling start()");
                    return;
                }
                return;
            case 8:
                tf0 tf0Var = (tf0) this.b;
                qf0 qf0Var = tf0Var.b;
                if (qf0Var == null) {
                    qf0Var = new qf0(tf0Var, (byte) 0);
                    tf0Var.b = qf0Var;
                }
                int i10 = tf0Var.c + 1;
                tf0Var.c = i10;
                qf0Var.b = i10;
                tf0Var.postDelayed(qf0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 9:
                for (Thread thread : pk0.w.keySet()) {
                    if (!thread.isAlive()) {
                        pk0.w.remove(thread);
                    }
                }
                if (!pk0.w.isEmpty()) {
                    gl.e3(((pk0) this.b).p, 5000L);
                    return;
                } else {
                    pk0.x = false;
                    return;
                }
            case 10:
                yx0 yx0Var = (yx0) this.b;
                if (yx0Var.G == this && !(z2 = yx0Var.I)) {
                    yx0Var.G = null;
                    q53 q53Var = yx0Var.j0;
                    if (!z2) {
                        yx0Var.b.setVisibility(0);
                        yx0Var.f0();
                        if (yx0Var.J) {
                            yx0Var.c.setLayerType(2, null);
                        }
                        boolean z10 = yx0Var.T0;
                        ViewGroup viewGroup = yx0Var.b;
                        if (z10) {
                            viewGroup.setTranslationX(gl.M(48.0f));
                            yx0Var.b.setAlpha(0.0f);
                            yx0Var.b.setTranslationY(0.0f);
                        } else {
                            viewGroup.setTranslationY(Math.max(0, Math.min(gl.n, yx0Var.K())) + gl.M(10.0f) + yx0Var.L() + yx0Var.e);
                        }
                        yx0Var.b0();
                        yx0Var.z0 = (byte) 1;
                        ValueAnimator valueAnimator2 = yx0Var.A0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(yx0Var.B0, 1.0f);
                        yx0Var.A0 = ofFloat2;
                        ofFloat2.addUpdateListener(new mx0(yx0Var, (byte) 0));
                        yx0Var.y0 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(yx0Var.b, View.TRANSLATION_X, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(yx0Var.b, View.ALPHA, 1.0f));
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(yx0Var.b, View.TRANSLATION_Y, 0.0f);
                        ofFloat3.addUpdateListener(new mx0(yx0Var, (byte) 1));
                        arrayList.add(ofFloat3);
                        gc gcVar = yx0Var.Y;
                        pn pnVar2 = rn.d;
                        if (yx0Var.n0) {
                            i2 = yx0Var.o0;
                        } else {
                            i2 = 0;
                        }
                        arrayList.add(ObjectAnimator.ofInt(gcVar, pnVar2, i2));
                        arrayList.add(yx0Var.A0);
                        yx0Var.z(arrayList, true);
                        yx0Var.y0.playTogether(arrayList);
                        boolean z11 = yx0Var.T0;
                        AnimatorSet animatorSet3 = yx0Var.y0;
                        if (z11) {
                            animatorSet3.setDuration(250L);
                            yx0Var.y0.setInterpolator(q53.f);
                        } else {
                            animatorSet3.setDuration(yx0Var.i0);
                            yx0Var.y0.setInterpolator(q53Var);
                        }
                        AnimatorSet animatorSet4 = yx0Var.y0;
                        if (yx0Var.y) {
                            j2 = 0;
                        } else {
                            j2 = 20;
                        }
                        animatorSet4.setStartDelay(j2);
                        yx0Var.y0.setInterpolator(q53Var);
                        yx0Var.K0.d();
                        yx0Var.y0.addListener(new rx0(yx0Var, (byte) 0));
                        if (yx0Var.J0) {
                            or7.e().k(99, 512);
                        }
                        yx0Var.y0.start();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.Z == this) {
                    if (gl.o2(true)) {
                        if (r11.a) {
                            zd4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (r11.a) {
                        zd4.b("didn't pass lock check");
                    }
                    bubbleActivity.Z = null;
                    return;
                }
                return;
            case 12:
                za1 za1Var = (za1) this.b;
                CameraView cameraView = za1Var.d;
                if (cameraView != null && !za1Var.P && cameraView.getCameraSession() != null) {
                    za1Var.f.post(new gs0(this, (byte) 18));
                    return;
                }
                return;
            case 13:
                nb1 nb1Var = (nb1) this.b;
                nb1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                nb1Var.f.performHapticFeedback(0);
                Runnable runnable = nb1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                tc1 tc1Var = (tc1) this.b;
                yc1 yc1Var = tc1Var.f;
                if (yc1Var != null && tc1Var.e != null) {
                    float[] fArr = tc1Var.h;
                    float[] fArr2 = tc1Var.g;
                    float width = yc1Var.getWidth();
                    float height = yc1Var.getHeight();
                    float f11 = Float.MAX_VALUE;
                    float f12 = -3.4028235E38f;
                    for (int i11 = 0; i11 < 4; i11++) {
                        if (i11 % 2 == 0) {
                            f3 = 0.0f;
                        } else {
                            f3 = width;
                        }
                        if (i11 < 2) {
                            f4 = 0.0f;
                        } else {
                            f4 = height;
                        }
                        tc1Var.d(yc1Var, f3, f4);
                        f11 = Math.min(f11, fArr2[1]);
                        f12 = Math.max(f12, fArr2[1]);
                    }
                    float f13 = width / 2.0f;
                    float f14 = height / 2.0f;
                    float d = tc1Var.d(yc1Var, f13, f14);
                    float f15 = fArr2[1];
                    float d2 = tc1Var.d(yc1Var, width, f14) - d;
                    float f16 = fArr2[1] - f15;
                    if (width <= 0.0f) {
                        hypot = 1.0f;
                    } else {
                        hypot = ((float) Math.hypot(d2, f16)) / f13;
                    }
                    tc1.g(yc1Var, fArr);
                    oc1 oc1Var = tc1Var.e;
                    float degrees = (float) Math.toDegrees(Math.atan2(f16, d2));
                    TextPaint paint = yc1Var.getEditText().getPaint();
                    int currentTextColor = yc1Var.getEditText().getCurrentTextColor();
                    float f17 = fArr[0];
                    float f18 = fArr[1];
                    float f19 = fArr[2];
                    if (yc1Var.getEditText().getLayout() != null) {
                        alignment = yc1Var.getEditText().getLayout().getAlignment();
                    } else {
                        alignment = null;
                    }
                    oc1Var.d(d, f15, f11, f12, degrees, hypot, paint, currentTextColor, f17, f18, f19, alignment);
                    ViewParent parent = yc1Var.getParent();
                    oc1 oc1Var2 = tc1Var.e;
                    if (parent == null) {
                        oc1Var2.e(null, null);
                    } else {
                        oc1Var2.e(yc1Var.x(-1), yc1Var.x(1));
                    }
                    tc1Var.e.postOnAnimation(this);
                    return;
                }
                return;
            case 15:
                yc1 yc1Var2 = (yc1) this.b;
                if (yc1Var2.isAttachedToWindow()) {
                    yc1Var2.z();
                    yc1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                j22 j22Var2 = (j22) this.b;
                if (j22Var2.C4 == this) {
                    j22Var2.C4 = null;
                    j22Var2.P0();
                    return;
                }
                return;
            case 17:
                o42 o42Var = (o42) this.b;
                if (o42Var.T) {
                    o42Var.O.clear();
                    o42Var.Q.clear();
                    o42Var.R.clear();
                    o42Var.f();
                    return;
                }
                return;
            case 18:
                b72 b72Var = (b72) this.b;
                c72 c72Var = b72Var.Q;
                if (c72Var.V != null && !c72Var.W) {
                    int computeVerticalScrollOffset = c72Var.K.computeVerticalScrollOffset();
                    if (c72Var.K.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (b72Var.e() - b72Var.r) + b72Var.n) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    float max = Math.max(0.0f, (c72Var.Q - Math.max(0, computeVerticalScrollOffset - c72Var.getListTopPadding())) - gl.M(52.0f));
                    float max2 = Math.max(0.0f, ((c72Var.K.getMeasuredHeight() - (c72Var.Q - computeVerticalScrollOffset)) - c72Var.getListTopPadding()) - gl.M(84.0f));
                    float M = gl.M(32.0f);
                    if (max < M && computeVerticalScrollOffset > c72Var.getListTopPadding()) {
                        f5 = (-(1.0f - (max / M))) * gl.M(6.0f);
                    } else if (max2 < M) {
                        f5 = gl.M(6.0f) * (1.0f - (max2 / M));
                    } else {
                        f5 = 0.0f;
                    }
                    int i12 = (int) f5;
                    if (Math.abs(i12) > 0 && c72Var.K.canScrollVertically(i12) && (f5 <= 0.0f || !z3)) {
                        c72Var.Q += f5;
                        c72Var.K.scrollBy(0, i12);
                        b72Var.invalidate();
                    }
                    b72Var.M = true;
                    b72Var.postDelayed(this, 15L);
                    return;
                }
                return;
            case 19:
                b82 b82Var = (b82) this.b;
                p1 p1Var = b82Var.g1;
                j22 j22Var3 = b82Var.d;
                pm8 pm8Var = b82Var.s1;
                if (pm8Var != null) {
                    EditTextBoldCursor editField = pm8Var.getEditField();
                    if (!b82Var.T && editField != null && b82Var.S && !b82Var.q1 && !gl.D && !gl.E && j22Var3.m()) {
                        editField.requestFocus();
                        j22Var3.w(editField);
                        gl.r(p1Var);
                        gl.e3(p1Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                try {
                    sr2.n((sr2) this.b);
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
                contactsActivity.g0 = false;
                return;
            case 22:
                yg3 yg3Var = (yg3) this.b;
                yg3Var.o0.onDismiss(yg3Var.w0);
                return;
            case 23:
                gl.r(this);
                ho3 ho3Var = (ho3) this.b;
                if (ho3Var.r == 1 && ho3Var.s != null) {
                    Editable text = ho3Var.f.a.F0.getText();
                    if (text != null && text.toString().trim().length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (ho3Var.s.getRightMode() == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j5 = ho3Var.s0;
                    if (uptimeMillis2 - j5 >= 300) {
                        if (!z5) {
                            if (z4 && uptimeMillis2 - ho3Var.V > 1200 && uptimeMillis2 - ho3Var.r0 > 1200) {
                                ho3Var.s.setRightMode(2);
                                ho3Var.s0 = uptimeMillis2;
                            }
                        } else if (!z4 || ho3Var.V > j5) {
                            ho3Var.s.setRightMode(0);
                            ho3Var.s0 = uptimeMillis2;
                        }
                    }
                    gl.e3(this, 50L);
                    return;
                }
                return;
            case 24:
                ko3 ko3Var = (ko3) this.b;
                ko3Var.j1 = false;
                if (ko3Var.isAttachedToWindow() && ko3Var.getVisibility() == 0) {
                    ko3Var.invalidate();
                    ko3Var.j1 = true;
                    ko3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                np3 np3Var = (np3) this.b;
                TextView textView = np3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    np3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                lp3[] lp3VarArr = (lp3[]) editableText.getSpans(0, editableText.length(), lp3.class);
                int length = lp3VarArr.length;
                int i13 = 0;
                boolean z12 = false;
                while (true) {
                    int i14 = 33;
                    if (i13 < length) {
                        lp3 lp3Var = lp3VarArr[i13];
                        int spanStart = editableText.getSpanStart(lp3Var);
                        int spanEnd = editableText.getSpanEnd(lp3Var);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            z8 = z9;
                            if (uptimeMillis3 < (Math.max(i7, lp3Var.c - 1) * 22) + lp3Var.a + 320) {
                                editableText.setSpan(lp3Var, spanStart, spanEnd, 33);
                                z12 = z8;
                                i13++;
                                z9 = z8;
                                i7 = 0;
                            }
                        } else {
                            z8 = z9;
                        }
                        editableText.removeSpan(lp3Var);
                        i13++;
                        z9 = z8;
                        i7 = 0;
                    } else {
                        boolean z13 = z9;
                        float f20 = 0.5f;
                        kp3[] kp3VarArr2 = (kp3[]) editableText.getSpans(0, editableText.length(), kp3.class);
                        int length2 = kp3VarArr2.length;
                        int i15 = 0;
                        while (i15 < length2) {
                            kp3 kp3Var = kp3VarArr2[i15];
                            int spanStart2 = editableText.getSpanStart(kp3Var);
                            int spanEnd2 = editableText.getSpanEnd(kp3Var);
                            if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                if (rw6.x((float) (uptimeMillis3 - kp3Var.a), 750.0f, 1.0f, f7) >= 1.0f) {
                                    editableText.removeSpan(kp3Var);
                                    kp3VarArr = kp3VarArr2;
                                    i3 = length2;
                                    i4 = i15;
                                    f6 = f7;
                                } else {
                                    long j6 = kp3Var.b;
                                    if (j6 <= 0) {
                                        j6 = kp3Var.a;
                                    }
                                    if (uptimeMillis3 >= j6 - 16) {
                                        if (!kp3Var.e) {
                                            kp3Var.e = z13;
                                            zn3 zn3Var = np3Var.h;
                                            if (zn3Var != null) {
                                                ho3 ho3Var2 = zn3Var.b;
                                                float[] fArr3 = ho3Var2.E0;
                                                lm lmVar = ho3Var2.Z;
                                                if (lmVar != null && lmVar.c >= 0.2f && ho3Var2.u(fArr3) && (layout = ho3Var2.f.a.F0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                                    int lineForOffset = layout.getLineForOffset(spanStart2);
                                                    f6 = f7;
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                                    if (layout.getLineForOffset(spanEnd2) == lineForOffset) {
                                                        lineRight = layout.getPrimaryHorizontal(spanEnd2);
                                                    } else {
                                                        lineRight = layout.getLineRight(lineForOffset);
                                                    }
                                                    kp3VarArr = kp3VarArr2;
                                                    mo3 mo3Var = ho3Var2.x;
                                                    float f21 = primaryHorizontal + fArr3[0];
                                                    i3 = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr3[1];
                                                    float max3 = Math.max(primaryHorizontal, lineRight) + fArr3[0];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr3[1];
                                                    int i16 = ((int) (ho3Var2.R * 2.5f)) + 2;
                                                    Random random = mo3Var.t;
                                                    if (random.nextFloat() < f20) {
                                                        i6 = 1;
                                                    } else {
                                                        i6 = 0;
                                                    }
                                                    int i17 = i16 + i6;
                                                    int i18 = 0;
                                                    while (i18 < i17) {
                                                        mo3 mo3Var2 = mo3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f21) * random.nextFloat()) + f21;
                                                        float A = nf4.A(lineBottom, lineTop, zo8.e(random, 0.85f, 0.15f), lineTop);
                                                        float M2 = gl.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        double nextFloat = ((random.nextFloat() - f20) * 2.2f) - 1.5707963267948966d;
                                                        mo3Var2.j(max4, A, ((float) Math.cos(nextFloat)) * M2, ((float) Math.sin(nextFloat)) * M2, zo8.e(random, 0.55f, 0.45f), zo8.e(random, f20, 0.55f));
                                                        i18++;
                                                        lineTop = lineTop;
                                                        mo3Var = mo3Var2;
                                                        i15 = i15;
                                                        f20 = 0.5f;
                                                    }
                                                    i4 = i15;
                                                } else {
                                                    kp3VarArr = kp3VarArr2;
                                                    i3 = length2;
                                                    i4 = i15;
                                                    f6 = f7;
                                                }
                                                i5 = 33;
                                                editableText.setSpan(kp3Var, spanStart2, spanEnd2, i5);
                                            }
                                        }
                                        kp3VarArr = kp3VarArr2;
                                        i3 = length2;
                                        i4 = i15;
                                        f6 = f7;
                                        i5 = i14;
                                        editableText.setSpan(kp3Var, spanStart2, spanEnd2, i5);
                                    } else {
                                        kp3VarArr = kp3VarArr2;
                                        i3 = length2;
                                        i4 = i15;
                                        f6 = f7;
                                    }
                                    z12 = true;
                                }
                            } else {
                                kp3VarArr = kp3VarArr2;
                                i3 = length2;
                                i4 = i15;
                                f6 = f7;
                                editableText.removeSpan(kp3Var);
                            }
                            i15 = i4 + 1;
                            kp3VarArr2 = kp3VarArr;
                            length2 = i3;
                            f7 = f6;
                            i14 = 33;
                            z13 = true;
                            f20 = 0.5f;
                        }
                        float f22 = f7;
                        for (jp3 jp3Var : (jp3[]) editableText.getSpans(0, editableText.length(), jp3.class)) {
                            if (jp3Var.a != 0) {
                                int spanStart3 = editableText.getSpanStart(jp3Var);
                                int spanEnd3 = editableText.getSpanEnd(jp3Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    long j7 = jp3Var.a;
                                    if (j7 == 0 || uptimeMillis3 < j7 + 300) {
                                        editableText.setSpan(jp3Var, spanStart3, spanEnd3, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(jp3Var);
                            }
                        }
                        mp3 mp3Var = np3Var.j;
                        if (mp3Var != null && np3Var.m > f22 && editableText.getSpanStart(mp3Var) >= 0) {
                            z6 = false;
                            editableText.setSpan(np3Var.j, 0, editableText.length(), 18);
                            z7 = true;
                        } else {
                            z6 = false;
                            z7 = z12;
                        }
                        if (z7) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            np3Var.g = z6;
                            return;
                        }
                    }
                }
                break;
            case 26:
                if (!((bq3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i19 = 0;
                    while (i19 < ((bq3) this.b).a.size()) {
                        aq3 aq3Var = (aq3) ((bq3) this.b).a.get(i19);
                        if (aq3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            aq3Var.recycle();
                            ((bq3) this.b).a.remove(i19);
                            ((bq3) this.b).e--;
                            i19--;
                        }
                        i19++;
                    }
                }
                if (((bq3) this.b).a.isEmpty() && ((bq3) this.b).c.isEmpty()) {
                    ((bq3) this.b).h = false;
                    return;
                }
                Utilities.e.d(this, 30000L);
                ((bq3) this.b).h = true;
                return;
            case 27:
                sr3 sr3Var = (sr3) this.b;
                sr3Var.J.clear();
                sr3Var.getNotificationCenter().k(308, new Object[0]);
                return;
            case 28:
                xm xmVar = (xm) this.b;
                xmVar.a(true);
                xmVar.invalidateSelf();
                return;
            default:
                ct3 ct3Var2 = (ct3) this.b;
                ct3Var2.x = null;
                ct3Var2.drawableStateChanged();
                return;
        }
    }
}
