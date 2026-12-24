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
        vd6 vd6Var;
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
        gr3[] gr3VarArr;
        boolean z6;
        boolean z7;
        hr3[] hr3VarArr;
        int i3;
        int i4;
        int i5;
        int i6;
        Layout layout;
        float lineRight;
        int i7;
        ir3[] ir3VarArr;
        boolean z8;
        int i8;
        boolean z9 = true;
        int i9 = 0;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.b;
                vd6 vd6Var2 = t1Var.x;
                if (vd6Var2 != null) {
                    CharacterStyle characterStyle = vd6Var2.i;
                    if (characterStyle instanceof clc) {
                        obj = ((clc) characterStyle).getURL();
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
                    final float f7 = t1Var.y;
                    if (t1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) t1Var.x.i;
                        vd6Var = null;
                        ry0 g = nu9.g(1, null, t1Var.getContext(), false);
                        g.O = str;
                        g.P = false;
                        CharSequence[] charSequenceArr = {wi6.M0(2131747410, null), wi6.M0(2131751723, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                            @Override
                            public final void onClick(DialogInterface dialogInterface, int i10) {
                                t1 t1Var2 = (t1) p1.this.b;
                                e eVar = t1Var2.I;
                                if (i10 == 0) {
                                    t1Var2.d(clickableSpan, staticLayout, f7);
                                } else if (i10 == 1) {
                                    String str2 = str;
                                    bm.g(str2);
                                    if (bm.G3()) {
                                        if (str2.startsWith("@")) {
                                            xu2.u(null, 2131743142, j41.b0(eVar), 2131623994, 36);
                                        } else if (!str2.startsWith("#") && !str2.startsWith("$")) {
                                            xu2.u(null, 2131748590, j41.b0(eVar), 2131623994, 36);
                                        } else {
                                            xu2.u(null, 2131749034, j41.b0(eVar), 2131623994, 36);
                                        }
                                    }
                                }
                            }
                        };
                        g.L = charSequenceArr;
                        g.K = onClickListener;
                        g.G0 = new o1(this, (byte) 0);
                        g.show();
                    } else {
                        vd6Var = null;
                    }
                    t1Var.x = vd6Var;
                    return;
                }
                return;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.b;
                if (actionBarLayout.d == this) {
                    actionBarLayout.d = null;
                    actionBarLayout.f0(false, true, false);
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
                hz hzVar = (hz) this.b;
                if (hzVar.O == this && !(z = hzVar.N)) {
                    hzVar.O = null;
                    if (!hzVar.T.a) {
                        hzVar.P = true;
                        return;
                    } else if (!z) {
                        hzVar.d.setVisibility(0);
                        u22 u22Var = (u22) hzVar;
                        u22Var.p1.setTranslationX(0.0f);
                        u22Var.d.setTranslationY(u22Var.d.getMeasuredHeight());
                        AnimatorSet animatorSet = new AnimatorSet();
                        u22Var.S3 = animatorSet;
                        a22 a22Var = u22Var.Q3;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(u22Var, a22Var, 0.0f, 400.0f));
                        u22Var.S3.setDuration(400L);
                        u22Var.S3.setStartDelay(20L);
                        Float valueOf = Float.valueOf(0.0f);
                        a22Var.getClass();
                        a22Var.a(u22Var, valueOf);
                        u22Var.S3.start();
                        l1b l1bVar = u22Var.R3;
                        if (l1bVar != null) {
                            l1bVar.d();
                        }
                        l1b l1bVar2 = new l1b((Object) u22Var.d, (ro4) l1b.p, 0.0f);
                        u22Var.R3 = l1bVar2;
                        m1b m1bVar = l1bVar2.m;
                        if (u22Var.I0) {
                            f = 0.86f;
                        } else {
                            f = 0.75f;
                        }
                        m1bVar.a(f);
                        u22Var.R3.m.b(350.0f);
                        u22Var.R3.h();
                        u22Var.E = (byte) 1;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        u22Var.y = animatorSet2;
                        ba baVar = u22Var.f;
                        ro roVar = to.d;
                        if (u22Var.h) {
                            i = u22Var.n;
                        } else {
                            i = 0;
                        }
                        animatorSet2.playTogether(ObjectAnimator.ofInt(baVar, roVar, i));
                        u22Var.y.setDuration(400L);
                        u22Var.y.setStartDelay(20L);
                        u22Var.y.setInterpolator(u22Var.F);
                        qo qoVar = new qo((int[]) null);
                        u22Var.T3 = new op1(u22Var, qoVar, u22Var.x, (byte) 11);
                        u22Var.R3.a(new mx0(u22Var, (byte) 4));
                        u22Var.y.addListener(new bz(u22Var, (byte) 2));
                        qoVar.d();
                        xw7.e().k(101, 512);
                        u22Var.y.start();
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        u22Var.G();
                        u22Var.b.invalidate();
                        ofFloat.addUpdateListener(new y02(u22Var, (byte) 1));
                        ofFloat.setStartDelay(25L);
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(a73.f);
                        ofFloat.start();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                v20 v20Var = (v20) this.b;
                p30 p30Var = v20Var.E;
                if (MediaController.y().v0 != null) {
                    int i10 = p30Var.y2 + 1;
                    p30Var.y2 = i10;
                    if (i10 == 1) {
                        v20Var.w = true;
                        p30Var.w2 = 1;
                        if (MediaController.y().G()) {
                            p30Var.O0();
                        } else if (p30Var.w2 == 1) {
                            bm.r(p30Var.D2);
                            p30Var.A2 = 0L;
                        }
                        MediaController.y().k0(true, 4.0f);
                        bm.h3(this, 2000L);
                        return;
                    } else if (i10 == 2) {
                        MediaController.y().k0(true, 7.0f);
                        bm.h3(this, 2000L);
                        return;
                    } else {
                        MediaController.y().k0(true, 13.0f);
                        return;
                    }
                }
                return;
            case 5:
                p30 p30Var2 = (p30) this.b;
                ctc ctcVar = MediaController.y().j0;
                if (ctcVar == null) {
                    U = 0;
                } else {
                    U = ctcVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f8 = p30Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = currentTimeMillis - p30Var2.z2;
                    p30Var2.z2 = currentTimeMillis;
                    long j4 = currentTimeMillis - p30Var2.A2;
                    int i11 = p30Var2.y2;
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
                    p30Var2.x2 = f9;
                    fc7 fc7Var = MediaController.y().v0;
                    if (fc7Var != null && fc7Var.S3()) {
                        if (!MediaController.y().G()) {
                            MediaController.y().v0.b0 = p30Var2.x2;
                        }
                        p30Var2.S0(fc7Var, false);
                    }
                    if (p30Var2.w2 == 1 && p30Var2.y2 > 0 && MediaController.y().G()) {
                        if (j4 > 200 || p30Var2.x2 == 0.0f) {
                            p30Var2.A2 = currentTimeMillis;
                            MediaController.y().f0(MediaController.y().v0, f9);
                        }
                        if (p30Var2.y2 > 0 && p30Var2.x2 > 0.0f) {
                            bm.h3(p30Var2.D2, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                p30Var2.z2 = System.currentTimeMillis();
                return;
            case 6:
                ?? eVar = new e(null);
                eVar.P = new kp6();
                eVar.Q = new ArrayList();
                eVar.y = (byte) 1;
                eVar.H = false;
                f80 f80Var = (f80) this.b;
                eVar.T = f80Var.Z();
                eVar.n = new m0(this, (byte) 25);
                f80Var.presentFragment((e) eVar);
                return;
            case 7:
                bf6 bf6Var = (bf6) this.b;
                wu3 wu3Var = bf6Var.c;
                y80 y80Var = bf6Var.a;
                if (bf6Var.E) {
                    if (bf6Var.x) {
                        bf6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        y80Var.d = currentAnimationTimeMillis;
                        y80Var.f = -1L;
                        y80Var.e = currentAnimationTimeMillis;
                        y80Var.g = 0.5f;
                    }
                    if ((y80Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > y80Var.f + y80Var.h) || !bf6Var.e()) {
                        bf6Var.E = false;
                        return;
                    }
                    if (bf6Var.y) {
                        bf6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        wu3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (y80Var.e != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a = y80Var.a(currentAnimationTimeMillis2);
                        y80Var.e = currentAnimationTimeMillis2;
                        bf6Var.G.scrollListBy((int) (((float) (currentAnimationTimeMillis2 - y80Var.e)) * ((a * 4.0f) + ((-4.0f) * a * a)) * y80Var.c));
                        WeakHashMap weakHashMap = cvc.a;
                        wu3Var.postOnAnimation(this);
                        return;
                    }
                    nm4.j("Cannot compute scroll delta before calling start()");
                    return;
                }
                return;
            case 8:
                rg0 rg0Var = (rg0) this.b;
                pg0 pg0Var = rg0Var.b;
                if (pg0Var == null) {
                    pg0Var = new pg0(rg0Var, (byte) 0);
                    rg0Var.b = pg0Var;
                }
                int i12 = rg0Var.c + 1;
                rg0Var.c = i12;
                pg0Var.b = i12;
                rg0Var.postDelayed(pg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 9:
                for (Thread thread : nl0.w.keySet()) {
                    if (!thread.isAlive()) {
                        nl0.w.remove(thread);
                    }
                }
                if (!nl0.w.isEmpty()) {
                    bm.h3(((nl0) this.b).p, 5000L);
                    return;
                } else {
                    nl0.x = false;
                    return;
                }
            case 10:
                ry0 ry0Var = (ry0) this.b;
                if (ry0Var.G == this && !(z2 = ry0Var.I)) {
                    ry0Var.G = null;
                    a73 a73Var = ry0Var.j0;
                    if (!z2) {
                        ry0Var.b.setVisibility(0);
                        ry0Var.f0();
                        if (ry0Var.J) {
                            ry0Var.c.setLayerType(2, null);
                        }
                        boolean z10 = ry0Var.T0;
                        ViewGroup viewGroup = ry0Var.b;
                        if (z10) {
                            viewGroup.setTranslationX(bm.M(48.0f));
                            ry0Var.b.setAlpha(0.0f);
                            ry0Var.b.setTranslationY(0.0f);
                        } else {
                            viewGroup.setTranslationY(Math.max(0, Math.min(bm.n, ry0Var.J())) + bm.M(10.0f) + ry0Var.L() + ry0Var.e);
                        }
                        ry0Var.b0();
                        ry0Var.z0 = (byte) 1;
                        ValueAnimator valueAnimator2 = ry0Var.A0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ry0Var.B0, 1.0f);
                        ry0Var.A0 = ofFloat2;
                        ofFloat2.addUpdateListener(new fy0(ry0Var, (byte) 0));
                        ry0Var.y0 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(ry0Var.b, View.TRANSLATION_X, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(ry0Var.b, View.ALPHA, 1.0f));
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ry0Var.b, View.TRANSLATION_Y, 0.0f);
                        ofFloat3.addUpdateListener(new fy0(ry0Var, (byte) 1));
                        arrayList.add(ofFloat3);
                        sc scVar = ry0Var.Y;
                        ro roVar2 = to.d;
                        if (ry0Var.n0) {
                            i2 = ry0Var.o0;
                        } else {
                            i2 = 0;
                        }
                        arrayList.add(ObjectAnimator.ofInt(scVar, roVar2, i2));
                        arrayList.add(ry0Var.A0);
                        ry0Var.z(arrayList, true);
                        ry0Var.y0.playTogether(arrayList);
                        boolean z11 = ry0Var.T0;
                        AnimatorSet animatorSet3 = ry0Var.y0;
                        if (z11) {
                            animatorSet3.setDuration(250L);
                            ry0Var.y0.setInterpolator(a73.f);
                        } else {
                            animatorSet3.setDuration(ry0Var.i0);
                            ry0Var.y0.setInterpolator(a73Var);
                        }
                        AnimatorSet animatorSet4 = ry0Var.y0;
                        if (ry0Var.y) {
                            j2 = 0;
                        } else {
                            j2 = 20;
                        }
                        animatorSet4.setStartDelay(j2);
                        ry0Var.y0.setInterpolator(a73Var);
                        ry0Var.K0.d();
                        ry0Var.y0.addListener(new ky0(ry0Var, (byte) 0));
                        if (ry0Var.J0) {
                            xw7.e().k(101, 512);
                        }
                        ry0Var.y0.start();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.Z == this) {
                    if (bm.r2(true)) {
                        if (l21.a) {
                            zf4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (l21.a) {
                        zf4.b("didn't pass lock check");
                    }
                    bubbleActivity.Z = null;
                    return;
                }
                return;
            case 12:
                wb1 wb1Var = (wb1) this.b;
                CameraView cameraView = wb1Var.d;
                if (cameraView != null && !wb1Var.P && cameraView.getCameraSession() != null) {
                    wb1Var.f.post(new ys0(this, (byte) 19));
                    return;
                }
                return;
            case 13:
                kc1 kc1Var = (kc1) this.b;
                kc1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                kc1Var.f.performHapticFeedback(0);
                Runnable runnable = kc1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                qd1 qd1Var = (qd1) this.b;
                vd1 vd1Var = qd1Var.f;
                if (vd1Var != null && qd1Var.e != null) {
                    float[] fArr2 = qd1Var.h;
                    float[] fArr3 = qd1Var.g;
                    float width = vd1Var.getWidth();
                    float height = vd1Var.getHeight();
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
                        qd1Var.d(vd1Var, f4, f5);
                        f11 = Math.min(f11, fArr3[1]);
                        f10 = Math.max(f10, fArr3[1]);
                    }
                    float f12 = width / 2.0f;
                    float f13 = height / 2.0f;
                    float d = qd1Var.d(vd1Var, f12, f13);
                    float f14 = fArr3[1];
                    float d2 = qd1Var.d(vd1Var, width, f13) - d;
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
                    qd1.g(vd1Var, fArr);
                    ld1 ld1Var = qd1Var.e;
                    float degrees = (float) Math.toDegrees(Math.atan2(f15, d2));
                    TextPaint paint = vd1Var.getEditText().getPaint();
                    int currentTextColor = vd1Var.getEditText().getCurrentTextColor();
                    float f16 = fArr[0];
                    float f17 = fArr[1];
                    float f18 = fArr[2];
                    if (vd1Var.getEditText().getLayout() != null) {
                        alignment = vd1Var.getEditText().getLayout().getAlignment();
                    } else {
                        alignment = null;
                    }
                    ld1Var.d(d, f14, f11, f3, degrees, hypot, paint, currentTextColor, f16, f17, f18, alignment);
                    ViewParent parent = vd1Var.getParent();
                    ld1 ld1Var2 = qd1Var.e;
                    if (parent == null) {
                        ld1Var2.e(null, null);
                    } else {
                        ld1Var2.e(vd1Var.x(-1), vd1Var.x(1));
                    }
                    qd1Var.e.postOnAnimation(this);
                    return;
                }
                return;
            case 15:
                vd1 vd1Var2 = (vd1) this.b;
                if (vd1Var2.isAttachedToWindow()) {
                    vd1Var2.z();
                    vd1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                u22 u22Var2 = (u22) this.b;
                if (u22Var2.C4 == this) {
                    u22Var2.C4 = null;
                    u22Var2.P0();
                    return;
                }
                return;
            case 17:
                a52 a52Var = (a52) this.b;
                if (a52Var.T) {
                    a52Var.O.clear();
                    a52Var.Q.clear();
                    a52Var.R.clear();
                    a52Var.f();
                    return;
                }
                return;
            case 18:
                p72 p72Var = (p72) this.b;
                q72 q72Var = p72Var.Q;
                if (q72Var.V != null && !q72Var.W) {
                    int computeVerticalScrollOffset = q72Var.K.computeVerticalScrollOffset();
                    if (q72Var.K.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (p72Var.e() - p72Var.r) + p72Var.n) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    float max = Math.max(0.0f, (q72Var.Q - Math.max(0, computeVerticalScrollOffset - q72Var.getListTopPadding())) - bm.M(52.0f));
                    float max2 = Math.max(0.0f, ((q72Var.K.getMeasuredHeight() - (q72Var.Q - computeVerticalScrollOffset)) - q72Var.getListTopPadding()) - bm.M(84.0f));
                    float M = bm.M(32.0f);
                    if (max < M && computeVerticalScrollOffset > q72Var.getListTopPadding()) {
                        f6 = (-(1.0f - (max / M))) * bm.M(6.0f);
                    } else if (max2 < M) {
                        f6 = bm.M(6.0f) * (1.0f - (max2 / M));
                    } else {
                        f6 = 0.0f;
                    }
                    int i14 = (int) f6;
                    if (Math.abs(i14) > 0 && q72Var.K.canScrollVertically(i14) && (f6 <= 0.0f || !z3)) {
                        q72Var.Q += f6;
                        q72Var.K.scrollBy(0, i14);
                        p72Var.invalidate();
                    }
                    p72Var.M = true;
                    p72Var.postDelayed(this, 15L);
                    return;
                }
                return;
            case 19:
                q82 q82Var = (q82) this.b;
                p1 p1Var = q82Var.g1;
                u22 u22Var3 = q82Var.d;
                ms8 ms8Var = q82Var.s1;
                if (ms8Var != null) {
                    EditTextBoldCursor editField = ms8Var.getEditField();
                    if (!q82Var.T && editField != null && q82Var.S && !q82Var.q1 && !bm.D && !bm.E && u22Var3.m()) {
                        editField.requestFocus();
                        u22Var3.v(editField);
                        bm.r(p1Var);
                        bm.h3(p1Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                try {
                    ys2.n((ys2) this.b);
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
                ni3 ni3Var = (ni3) this.b;
                ni3Var.o0.onDismiss(ni3Var.w0);
                return;
            case 23:
                bm.r(this);
                cq3 cq3Var = (cq3) this.b;
                if (cq3Var.r == 1 && cq3Var.s != null) {
                    Editable text = cq3Var.f.a.F0.getText();
                    if (text != null && text.toString().trim().length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (cq3Var.s.getRightMode() == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j5 = cq3Var.s0;
                    if (uptimeMillis2 - j5 >= 300) {
                        if (!z5) {
                            if (z4 && uptimeMillis2 - cq3Var.V > 1200 && uptimeMillis2 - cq3Var.r0 > 1200) {
                                cq3Var.s.setRightMode(2);
                                cq3Var.s0 = uptimeMillis2;
                            }
                        } else if (!z4 || cq3Var.V > j5) {
                            cq3Var.s.setRightMode(0);
                            cq3Var.s0 = uptimeMillis2;
                        }
                    }
                    bm.h3(this, 50L);
                    return;
                }
                return;
            case 24:
                fq3 fq3Var = (fq3) this.b;
                fq3Var.j1 = false;
                if (fq3Var.isAttachedToWindow() && fq3Var.getVisibility() == 0) {
                    fq3Var.invalidate();
                    fq3Var.j1 = true;
                    fq3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                kr3 kr3Var = (kr3) this.b;
                TextView textView = kr3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    kr3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                ir3[] ir3VarArr2 = (ir3[]) editableText.getSpans(0, editableText.length(), ir3.class);
                int length = ir3VarArr2.length;
                int i15 = 0;
                boolean z12 = false;
                while (true) {
                    int i16 = 33;
                    if (i15 < length) {
                        ir3 ir3Var = ir3VarArr2[i15];
                        int spanStart = editableText.getSpanStart(ir3Var);
                        int spanEnd = editableText.getSpanEnd(ir3Var);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            z8 = z9;
                            i8 = length;
                            ir3VarArr = ir3VarArr2;
                            if (uptimeMillis3 < (Math.max(0, ir3Var.c - 1) * 22) + ir3Var.a + 320) {
                                editableText.setSpan(ir3Var, spanStart, spanEnd, 33);
                                z12 = z8;
                                i15++;
                                length = i8;
                                ir3VarArr2 = ir3VarArr;
                                z9 = z8;
                            }
                        } else {
                            ir3VarArr = ir3VarArr2;
                            z8 = z9;
                            i8 = length;
                        }
                        editableText.removeSpan(ir3Var);
                        i15++;
                        length = i8;
                        ir3VarArr2 = ir3VarArr;
                        z9 = z8;
                    } else {
                        boolean z13 = z9;
                        float f19 = 0.5f;
                        hr3[] hr3VarArr2 = (hr3[]) editableText.getSpans(0, editableText.length(), hr3.class);
                        int length2 = hr3VarArr2.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            hr3 hr3Var = hr3VarArr2[i17];
                            int spanStart2 = editableText.getSpanStart(hr3Var);
                            int spanEnd2 = editableText.getSpanEnd(hr3Var);
                            if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                i5 = i9;
                                if (j47.d((float) (uptimeMillis3 - hr3Var.a), 750.0f, 1.0f, 0.0f) >= 1.0f) {
                                    editableText.removeSpan(hr3Var);
                                    hr3VarArr = hr3VarArr2;
                                    i3 = length2;
                                    i4 = i17;
                                } else {
                                    long j6 = hr3Var.b;
                                    if (j6 <= 0) {
                                        j6 = hr3Var.a;
                                    }
                                    if (uptimeMillis3 >= j6 - 16) {
                                        if (!hr3Var.e) {
                                            hr3Var.e = z13;
                                            vp3 vp3Var = kr3Var.h;
                                            if (vp3Var != null) {
                                                cq3 cq3Var2 = vp3Var.b;
                                                float[] fArr4 = cq3Var2.E0;
                                                gn gnVar = cq3Var2.Z;
                                                if (gnVar != null && gnVar.c >= 0.2f && cq3Var2.u(fArr4) && (layout = cq3Var2.f.a.F0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                                    int lineForOffset = layout.getLineForOffset(spanStart2);
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                                    if (layout.getLineForOffset(spanEnd2) == lineForOffset) {
                                                        lineRight = layout.getPrimaryHorizontal(spanEnd2);
                                                    } else {
                                                        lineRight = layout.getLineRight(lineForOffset);
                                                    }
                                                    hr3VarArr = hr3VarArr2;
                                                    gq3 gq3Var = cq3Var2.x;
                                                    float f20 = primaryHorizontal + fArr4[i5];
                                                    i3 = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr4[1];
                                                    float max3 = Math.max(primaryHorizontal, lineRight) + fArr4[i5];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr4[1];
                                                    int i18 = ((int) (cq3Var2.R * 2.5f)) + 2;
                                                    Random random = gq3Var.t;
                                                    if (random.nextFloat() < f19) {
                                                        i7 = 1;
                                                    } else {
                                                        i7 = i5;
                                                    }
                                                    int i19 = i18 + i7;
                                                    int i20 = i5;
                                                    while (i20 < i19) {
                                                        gq3 gq3Var2 = gq3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f20) * random.nextFloat()) + f20;
                                                        float z14 = ho4.z(lineBottom, lineTop, vu8.f(random, 0.85f, 0.15f), lineTop);
                                                        float M2 = bm.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        float f21 = lineTop;
                                                        double nextFloat = ((random.nextFloat() - f19) * 2.2f) - 1.5707963267948966d;
                                                        gq3Var2.j(max4, z14, ((float) Math.cos(nextFloat)) * M2, ((float) Math.sin(nextFloat)) * M2, vu8.f(random, 0.55f, 0.45f), vu8.f(random, f19, 0.55f));
                                                        i20++;
                                                        lineTop = f21;
                                                        gq3Var = gq3Var2;
                                                        i17 = i17;
                                                        f19 = 0.5f;
                                                    }
                                                } else {
                                                    hr3VarArr = hr3VarArr2;
                                                    i3 = length2;
                                                }
                                                i4 = i17;
                                                i6 = 33;
                                                editableText.setSpan(hr3Var, spanStart2, spanEnd2, i6);
                                            }
                                        }
                                        hr3VarArr = hr3VarArr2;
                                        i3 = length2;
                                        i4 = i17;
                                        i6 = i16;
                                        editableText.setSpan(hr3Var, spanStart2, spanEnd2, i6);
                                    } else {
                                        hr3VarArr = hr3VarArr2;
                                        i3 = length2;
                                        i4 = i17;
                                    }
                                    z12 = true;
                                }
                            } else {
                                hr3VarArr = hr3VarArr2;
                                i3 = length2;
                                i4 = i17;
                                i5 = i9;
                                editableText.removeSpan(hr3Var);
                            }
                            i17 = i4 + 1;
                            i9 = i5;
                            hr3VarArr2 = hr3VarArr;
                            length2 = i3;
                            i16 = 33;
                            f19 = 0.5f;
                            z13 = true;
                        }
                        for (gr3 gr3Var : (gr3[]) editableText.getSpans(i9, editableText.length(), gr3.class)) {
                            if (gr3Var.a != 0) {
                                int spanStart3 = editableText.getSpanStart(gr3Var);
                                int spanEnd3 = editableText.getSpanEnd(gr3Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    long j7 = gr3Var.a;
                                    if (j7 == 0 || uptimeMillis3 < j7 + 300) {
                                        editableText.setSpan(gr3Var, spanStart3, spanEnd3, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(gr3Var);
                            }
                        }
                        jr3 jr3Var = kr3Var.j;
                        if (jr3Var != null && kr3Var.m > 0.0f && editableText.getSpanStart(jr3Var) >= 0) {
                            z6 = false;
                            editableText.setSpan(kr3Var.j, 0, editableText.length(), 18);
                            z7 = true;
                        } else {
                            z6 = false;
                            z7 = z12;
                        }
                        if (z7) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            kr3Var.g = z6;
                            return;
                        }
                    }
                }
                break;
            case 26:
                if (!((yr3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i21 = 0;
                    while (i21 < ((yr3) this.b).a.size()) {
                        xr3 xr3Var = (xr3) ((yr3) this.b).a.get(i21);
                        if (xr3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            xr3Var.recycle();
                            ((yr3) this.b).a.remove(i21);
                            ((yr3) this.b).e--;
                            i21--;
                        }
                        i21++;
                    }
                }
                if (((yr3) this.b).a.isEmpty() && ((yr3) this.b).c.isEmpty()) {
                    ((yr3) this.b).h = false;
                    return;
                }
                Utilities.e.c(this, 30000L);
                ((yr3) this.b).h = true;
                return;
            case 27:
                ot3 ot3Var = (ot3) this.b;
                ot3Var.J.clear();
                ot3Var.getNotificationCenter().k(313, new Object[0]);
                return;
            case 28:
                xn xnVar = (xn) this.b;
                xnVar.a(true);
                xnVar.invalidateSelf();
                return;
            default:
                wu3 wu3Var2 = (wu3) this.b;
                wu3Var2.x = null;
                wu3Var2.drawableStateChanged();
                return;
        }
    }
}
