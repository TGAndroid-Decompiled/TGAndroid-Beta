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
        kq3[] kq3VarArr;
        boolean z6;
        boolean z7;
        lq3[] lq3VarArr;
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
                eb6 eb6Var = t1Var.x;
                if (eb6Var != null) {
                    CharacterStyle characterStyle = eb6Var.i;
                    if (characterStyle instanceof cgc) {
                        obj = ((cgc) characterStyle).getURL();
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
                        qy0 h = to9.h(1, null, t1Var.getContext(), false);
                        h.O = str;
                        h.P = false;
                        CharSequence[] charSequenceArr = {fg6.M0(2131747492, null), fg6.M0(2131751725, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                            @Override
                            public final void onClick(DialogInterface dialogInterface, int i8) {
                                t1 t1Var2 = (t1) p1.this.b;
                                e eVar = t1Var2.I;
                                if (i8 == 0) {
                                    t1Var2.d(clickableSpan, staticLayout, f8);
                                } else if (i8 == 1) {
                                    String str2 = str;
                                    ul.g(str2);
                                    if (ul.E3()) {
                                        if (str2.startsWith("@")) {
                                            gu2.u(null, 2131743262, h41.b0(eVar), 2131623994, 36);
                                        } else if (!str2.startsWith("#") && !str2.startsWith("$")) {
                                            gu2.u(null, 2131748665, h41.b0(eVar), 2131623994, 36);
                                        } else {
                                            gu2.u(null, 2131749109, h41.b0(eVar), 2131623994, 36);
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
                jb jbVar = (jb) this.b;
                ValueAnimator valueAnimator = jbVar.m;
                if (valueAnimator != null && !valueAnimator.isRunning()) {
                    jbVar.m.start();
                    return;
                }
                return;
            case 3:
                cz czVar = (cz) this.b;
                if (czVar.O == this && !(z = czVar.N)) {
                    czVar.O = null;
                    if (!czVar.T.a) {
                        czVar.P = true;
                        return;
                    } else if (!z) {
                        czVar.d.setVisibility(0);
                        b32 b32Var = (b32) czVar;
                        b32Var.p1.setTranslationX(0.0f);
                        b32Var.d.setTranslationY(b32Var.d.getMeasuredHeight());
                        AnimatorSet animatorSet = new AnimatorSet();
                        b32Var.S3 = animatorSet;
                        h22 h22Var = b32Var.Q3;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(b32Var, h22Var, 0.0f, 400.0f));
                        b32Var.S3.setDuration(400L);
                        b32Var.S3.setStartDelay(20L);
                        h22Var.getClass();
                        h22Var.b(b32Var, 0.0f);
                        b32Var.S3.start();
                        jxa jxaVar = b32Var.R3;
                        if (jxaVar != null) {
                            jxaVar.d();
                        }
                        jxa jxaVar2 = new jxa((Object) b32Var.d, (yn4) jxa.p, 0.0f);
                        b32Var.R3 = jxaVar2;
                        kxa kxaVar = jxaVar2.m;
                        if (b32Var.I0) {
                            f = 0.86f;
                        } else {
                            f = 0.75f;
                        }
                        kxaVar.a(f);
                        b32Var.R3.m.b(350.0f);
                        b32Var.R3.h();
                        b32Var.E = (byte) 1;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        b32Var.y = animatorSet2;
                        aa aaVar = b32Var.f;
                        jo joVar = lo.d;
                        if (b32Var.h) {
                            i = b32Var.n;
                        } else {
                            i = 0;
                        }
                        animatorSet2.playTogether(ObjectAnimator.ofInt(aaVar, joVar, i));
                        b32Var.y.setDuration(400L);
                        b32Var.y.setStartDelay(20L);
                        b32Var.y.setInterpolator(b32Var.F);
                        io ioVar = new io((int[]) null);
                        b32Var.T3 = new to1(b32Var, ioVar, b32Var.x, (byte) 14);
                        b32Var.R3.a(new lx0(b32Var, (byte) 4));
                        b32Var.y.addListener(new wy(b32Var, (byte) 2));
                        ioVar.d();
                        yt7.e().k(101, 512);
                        b32Var.y.start();
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        b32Var.G();
                        b32Var.b.invalidate();
                        ofFloat.addUpdateListener(new e12(b32Var, (byte) 1));
                        ofFloat.setStartDelay(25L);
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(n63.f);
                        ofFloat.start();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                r20 r20Var = (r20) this.b;
                l30 l30Var = r20Var.E;
                if (MediaController.z().v0 != null) {
                    int i8 = l30Var.y2 + 1;
                    l30Var.y2 = i8;
                    if (i8 == 1) {
                        r20Var.w = true;
                        l30Var.w2 = 1;
                        if (MediaController.z().G()) {
                            l30Var.N0();
                        } else if (l30Var.w2 == 1) {
                            ul.r(l30Var.D2);
                            l30Var.A2 = 0L;
                        }
                        MediaController.z().o0(true, 4.0f);
                        ul.f3(this, 2000L);
                        return;
                    } else if (i8 == 2) {
                        MediaController.z().o0(true, 7.0f);
                        ul.f3(this, 2000L);
                        return;
                    } else {
                        MediaController.z().o0(true, 13.0f);
                        return;
                    }
                }
                return;
            case 5:
                l30 l30Var2 = (l30) this.b;
                inc incVar = MediaController.z().j0;
                if (incVar == null) {
                    U = 0;
                } else {
                    U = incVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f9 = l30Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = currentTimeMillis - l30Var2.z2;
                    l30Var2.z2 = currentTimeMillis;
                    long j4 = currentTimeMillis - l30Var2.A2;
                    int i9 = l30Var2.y2;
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
                    l30Var2.x2 = f10;
                    k97 k97Var = MediaController.z().v0;
                    if (k97Var != null && k97Var.J3()) {
                        if (!MediaController.z().G()) {
                            MediaController.z().v0.b0 = l30Var2.x2;
                        }
                        l30Var2.R0(k97Var, false);
                    }
                    if (l30Var2.w2 == 1 && l30Var2.y2 > 0 && MediaController.z().G()) {
                        if (j4 > 200 || l30Var2.x2 == 0.0f) {
                            l30Var2.A2 = currentTimeMillis;
                            MediaController.z().k0(MediaController.z().v0, f10);
                        }
                        if (l30Var2.y2 > 0 && l30Var2.x2 > 0.0f) {
                            ul.f3(l30Var2.D2, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                l30Var2.z2 = System.currentTimeMillis();
                return;
            case 6:
                ?? eVar = new e(null);
                eVar.P = new qm6();
                eVar.Q = new ArrayList();
                eVar.y = (byte) 1;
                eVar.H = false;
                z70 z70Var = (z70) this.b;
                eVar.T = z70Var.Z();
                eVar.n = new m0(this, (byte) 24);
                z70Var.presentFragment((e) eVar);
                return;
            case 7:
                kc6 kc6Var = (kc6) this.b;
                cu3 cu3Var = kc6Var.c;
                s80 s80Var = kc6Var.a;
                if (kc6Var.E) {
                    if (kc6Var.x) {
                        kc6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        s80Var.d = currentAnimationTimeMillis;
                        s80Var.f = -1L;
                        s80Var.e = currentAnimationTimeMillis;
                        s80Var.g = 0.5f;
                    }
                    if ((s80Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > s80Var.f + s80Var.h) || !kc6Var.e()) {
                        kc6Var.E = false;
                        return;
                    }
                    if (kc6Var.y) {
                        kc6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        cu3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (s80Var.e != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a = s80Var.a(currentAnimationTimeMillis2);
                        s80Var.e = currentAnimationTimeMillis2;
                        kc6Var.G.scrollListBy((int) (((float) (currentAnimationTimeMillis2 - s80Var.e)) * ((a * 4.0f) + ((-4.0f) * a * a)) * s80Var.c));
                        WeakHashMap weakHashMap = gpc.a;
                        cu3Var.postOnAnimation(this);
                        return;
                    }
                    ql4.i("Cannot compute scroll delta before calling start()");
                    return;
                }
                return;
            case 8:
                mg0 mg0Var = (mg0) this.b;
                jg0 jg0Var = mg0Var.b;
                if (jg0Var == null) {
                    jg0Var = new jg0(mg0Var, (byte) 0);
                    mg0Var.b = jg0Var;
                }
                int i10 = mg0Var.c + 1;
                mg0Var.c = i10;
                jg0Var.b = i10;
                mg0Var.postDelayed(jg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 9:
                for (Thread thread : il0.w.keySet()) {
                    if (!thread.isAlive()) {
                        il0.w.remove(thread);
                    }
                }
                if (!il0.w.isEmpty()) {
                    ul.f3(((il0) this.b).p, 5000L);
                    return;
                } else {
                    il0.x = false;
                    return;
                }
            case 10:
                qy0 qy0Var = (qy0) this.b;
                if (qy0Var.G == this && !(z2 = qy0Var.I)) {
                    qy0Var.G = null;
                    n63 n63Var = qy0Var.j0;
                    if (!z2) {
                        qy0Var.b.setVisibility(0);
                        qy0Var.f0();
                        if (qy0Var.J) {
                            qy0Var.c.setLayerType(2, null);
                        }
                        boolean z10 = qy0Var.T0;
                        ViewGroup viewGroup = qy0Var.b;
                        if (z10) {
                            viewGroup.setTranslationX(ul.M(48.0f));
                            qy0Var.b.setAlpha(0.0f);
                            qy0Var.b.setTranslationY(0.0f);
                        } else {
                            viewGroup.setTranslationY(Math.max(0, Math.min(ul.n, qy0Var.K())) + ul.M(10.0f) + qy0Var.L() + qy0Var.e);
                        }
                        qy0Var.b0();
                        qy0Var.z0 = (byte) 1;
                        ValueAnimator valueAnimator2 = qy0Var.A0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(qy0Var.B0, 1.0f);
                        qy0Var.A0 = ofFloat2;
                        ofFloat2.addUpdateListener(new ey0(qy0Var, (byte) 0));
                        qy0Var.y0 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(qy0Var.b, View.TRANSLATION_X, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(qy0Var.b, View.ALPHA, 1.0f));
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(qy0Var.b, View.TRANSLATION_Y, 0.0f);
                        ofFloat3.addUpdateListener(new ey0(qy0Var, (byte) 1));
                        arrayList.add(ofFloat3);
                        rc rcVar = qy0Var.Y;
                        jo joVar2 = lo.d;
                        if (qy0Var.n0) {
                            i2 = qy0Var.o0;
                        } else {
                            i2 = 0;
                        }
                        arrayList.add(ObjectAnimator.ofInt(rcVar, joVar2, i2));
                        arrayList.add(qy0Var.A0);
                        qy0Var.z(arrayList, true);
                        qy0Var.y0.playTogether(arrayList);
                        boolean z11 = qy0Var.T0;
                        AnimatorSet animatorSet3 = qy0Var.y0;
                        if (z11) {
                            animatorSet3.setDuration(250L);
                            qy0Var.y0.setInterpolator(n63.f);
                        } else {
                            animatorSet3.setDuration(qy0Var.i0);
                            qy0Var.y0.setInterpolator(n63Var);
                        }
                        AnimatorSet animatorSet4 = qy0Var.y0;
                        if (qy0Var.y) {
                            j2 = 0;
                        } else {
                            j2 = 20;
                        }
                        animatorSet4.setStartDelay(j2);
                        qy0Var.y0.setInterpolator(n63Var);
                        qy0Var.K0.d();
                        qy0Var.y0.addListener(new jy0(qy0Var, (byte) 0));
                        if (qy0Var.J0) {
                            yt7.e().k(101, 512);
                        }
                        qy0Var.y0.start();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.Z == this) {
                    if (ul.p2(true)) {
                        if (j21.a) {
                            if4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (j21.a) {
                        if4.b("didn't pass lock check");
                    }
                    bubbleActivity.Z = null;
                    return;
                }
                return;
            case 12:
                rb1 rb1Var = (rb1) this.b;
                CameraView cameraView = rb1Var.d;
                if (cameraView != null && !rb1Var.P && cameraView.getCameraSession() != null) {
                    rb1Var.f.post(new ys0(this, (byte) 18));
                    return;
                }
                return;
            case 13:
                fc1 fc1Var = (fc1) this.b;
                fc1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                fc1Var.f.performHapticFeedback(0);
                Runnable runnable = fc1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                ld1 ld1Var = (ld1) this.b;
                qd1 qd1Var = ld1Var.f;
                if (qd1Var != null && ld1Var.e != null) {
                    float[] fArr = ld1Var.h;
                    float[] fArr2 = ld1Var.g;
                    float width = qd1Var.getWidth();
                    float height = qd1Var.getHeight();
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
                        ld1Var.d(qd1Var, f3, f4);
                        f11 = Math.min(f11, fArr2[1]);
                        f12 = Math.max(f12, fArr2[1]);
                    }
                    float f13 = width / 2.0f;
                    float f14 = height / 2.0f;
                    float d = ld1Var.d(qd1Var, f13, f14);
                    float f15 = fArr2[1];
                    float d2 = ld1Var.d(qd1Var, width, f14) - d;
                    float f16 = fArr2[1] - f15;
                    if (width <= 0.0f) {
                        hypot = 1.0f;
                    } else {
                        hypot = ((float) Math.hypot(d2, f16)) / f13;
                    }
                    ld1.g(qd1Var, fArr);
                    gd1 gd1Var = ld1Var.e;
                    float degrees = (float) Math.toDegrees(Math.atan2(f16, d2));
                    TextPaint paint = qd1Var.getEditText().getPaint();
                    int currentTextColor = qd1Var.getEditText().getCurrentTextColor();
                    float f17 = fArr[0];
                    float f18 = fArr[1];
                    float f19 = fArr[2];
                    if (qd1Var.getEditText().getLayout() != null) {
                        alignment = qd1Var.getEditText().getLayout().getAlignment();
                    } else {
                        alignment = null;
                    }
                    gd1Var.d(d, f15, f11, f12, degrees, hypot, paint, currentTextColor, f17, f18, f19, alignment);
                    ViewParent parent = qd1Var.getParent();
                    gd1 gd1Var2 = ld1Var.e;
                    if (parent == null) {
                        gd1Var2.e(null, null);
                    } else {
                        gd1Var2.e(qd1Var.x(-1), qd1Var.x(1));
                    }
                    ld1Var.e.postOnAnimation(this);
                    return;
                }
                return;
            case 15:
                qd1 qd1Var2 = (qd1) this.b;
                if (qd1Var2.isAttachedToWindow()) {
                    qd1Var2.z();
                    qd1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                b32 b32Var2 = (b32) this.b;
                if (b32Var2.C4 == this) {
                    b32Var2.C4 = null;
                    b32Var2.P0();
                    return;
                }
                return;
            case 17:
                g52 g52Var = (g52) this.b;
                if (g52Var.T) {
                    g52Var.O.clear();
                    g52Var.Q.clear();
                    g52Var.R.clear();
                    g52Var.f();
                    return;
                }
                return;
            case 18:
                t72 t72Var = (t72) this.b;
                u72 u72Var = t72Var.Q;
                if (u72Var.V != null && !u72Var.W) {
                    int computeVerticalScrollOffset = u72Var.K.computeVerticalScrollOffset();
                    if (u72Var.K.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (t72Var.e() - t72Var.r) + t72Var.n) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    float max = Math.max(0.0f, (u72Var.Q - Math.max(0, computeVerticalScrollOffset - u72Var.getListTopPadding())) - ul.M(52.0f));
                    float max2 = Math.max(0.0f, ((u72Var.K.getMeasuredHeight() - (u72Var.Q - computeVerticalScrollOffset)) - u72Var.getListTopPadding()) - ul.M(84.0f));
                    float M = ul.M(32.0f);
                    if (max < M && computeVerticalScrollOffset > u72Var.getListTopPadding()) {
                        f5 = (-(1.0f - (max / M))) * ul.M(6.0f);
                    } else if (max2 < M) {
                        f5 = ul.M(6.0f) * (1.0f - (max2 / M));
                    } else {
                        f5 = 0.0f;
                    }
                    int i12 = (int) f5;
                    if (Math.abs(i12) > 0 && u72Var.K.canScrollVertically(i12) && (f5 <= 0.0f || !z3)) {
                        u72Var.Q += f5;
                        u72Var.K.scrollBy(0, i12);
                        t72Var.invalidate();
                    }
                    t72Var.M = true;
                    t72Var.postDelayed(this, 15L);
                    return;
                }
                return;
            case 19:
                t82 t82Var = (t82) this.b;
                p1 p1Var = t82Var.g1;
                b32 b32Var3 = t82Var.d;
                to8 to8Var = t82Var.s1;
                if (to8Var != null) {
                    EditTextBoldCursor editField = to8Var.getEditField();
                    if (!t82Var.T && editField != null && t82Var.S && !t82Var.q1 && !ul.D && !ul.E && b32Var3.m()) {
                        editField.requestFocus();
                        b32Var3.w(editField);
                        ul.r(p1Var);
                        ul.f3(p1Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                try {
                    ks2.n((ks2) this.b);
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
                xh3 xh3Var = (xh3) this.b;
                xh3Var.o0.onDismiss(xh3Var.w0);
                return;
            case 23:
                ul.r(this);
                ip3 ip3Var = (ip3) this.b;
                if (ip3Var.r == 1 && ip3Var.s != null) {
                    Editable text = ip3Var.f.a.F0.getText();
                    if (text != null && text.toString().trim().length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (ip3Var.s.getRightMode() == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j5 = ip3Var.s0;
                    if (uptimeMillis2 - j5 >= 300) {
                        if (!z5) {
                            if (z4 && uptimeMillis2 - ip3Var.V > 1200 && uptimeMillis2 - ip3Var.r0 > 1200) {
                                ip3Var.s.setRightMode(2);
                                ip3Var.s0 = uptimeMillis2;
                            }
                        } else if (!z4 || ip3Var.V > j5) {
                            ip3Var.s.setRightMode(0);
                            ip3Var.s0 = uptimeMillis2;
                        }
                    }
                    ul.f3(this, 50L);
                    return;
                }
                return;
            case 24:
                lp3 lp3Var = (lp3) this.b;
                lp3Var.j1 = false;
                if (lp3Var.isAttachedToWindow() && lp3Var.getVisibility() == 0) {
                    lp3Var.invalidate();
                    lp3Var.j1 = true;
                    lp3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                oq3 oq3Var = (oq3) this.b;
                TextView textView = oq3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    oq3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                mq3[] mq3VarArr = (mq3[]) editableText.getSpans(0, editableText.length(), mq3.class);
                int length = mq3VarArr.length;
                int i13 = 0;
                boolean z12 = false;
                while (true) {
                    int i14 = 33;
                    if (i13 < length) {
                        mq3 mq3Var = mq3VarArr[i13];
                        int spanStart = editableText.getSpanStart(mq3Var);
                        int spanEnd = editableText.getSpanEnd(mq3Var);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            z8 = z9;
                            if (uptimeMillis3 < (Math.max(i7, mq3Var.c - 1) * 22) + mq3Var.a + 320) {
                                editableText.setSpan(mq3Var, spanStart, spanEnd, 33);
                                z12 = z8;
                                i13++;
                                z9 = z8;
                                i7 = 0;
                            }
                        } else {
                            z8 = z9;
                        }
                        editableText.removeSpan(mq3Var);
                        i13++;
                        z9 = z8;
                        i7 = 0;
                    } else {
                        boolean z13 = z9;
                        float f20 = 0.5f;
                        lq3[] lq3VarArr2 = (lq3[]) editableText.getSpans(0, editableText.length(), lq3.class);
                        int length2 = lq3VarArr2.length;
                        int i15 = 0;
                        while (i15 < length2) {
                            lq3 lq3Var = lq3VarArr2[i15];
                            int spanStart2 = editableText.getSpanStart(lq3Var);
                            int spanEnd2 = editableText.getSpanEnd(lq3Var);
                            if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                if (ez6.w((float) (uptimeMillis3 - lq3Var.a), 750.0f, 1.0f, f7) >= 1.0f) {
                                    editableText.removeSpan(lq3Var);
                                    lq3VarArr = lq3VarArr2;
                                    i3 = length2;
                                    i4 = i15;
                                    f6 = f7;
                                } else {
                                    long j6 = lq3Var.b;
                                    if (j6 <= 0) {
                                        j6 = lq3Var.a;
                                    }
                                    if (uptimeMillis3 >= j6 - 16) {
                                        if (!lq3Var.e) {
                                            lq3Var.e = z13;
                                            bp3 bp3Var = oq3Var.h;
                                            if (bp3Var != null) {
                                                ip3 ip3Var2 = bp3Var.b;
                                                float[] fArr3 = ip3Var2.E0;
                                                zm zmVar = ip3Var2.Z;
                                                if (zmVar != null && zmVar.c >= 0.2f && ip3Var2.u(fArr3) && (layout = ip3Var2.f.a.F0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                                    int lineForOffset = layout.getLineForOffset(spanStart2);
                                                    f6 = f7;
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                                    if (layout.getLineForOffset(spanEnd2) == lineForOffset) {
                                                        lineRight = layout.getPrimaryHorizontal(spanEnd2);
                                                    } else {
                                                        lineRight = layout.getLineRight(lineForOffset);
                                                    }
                                                    lq3VarArr = lq3VarArr2;
                                                    mp3 mp3Var = ip3Var2.x;
                                                    float f21 = primaryHorizontal + fArr3[0];
                                                    i3 = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr3[1];
                                                    float max3 = Math.max(primaryHorizontal, lineRight) + fArr3[0];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr3[1];
                                                    int i16 = ((int) (ip3Var2.R * 2.5f)) + 2;
                                                    Random random = mp3Var.t;
                                                    if (random.nextFloat() < f20) {
                                                        i6 = 1;
                                                    } else {
                                                        i6 = 0;
                                                    }
                                                    int i17 = i16 + i6;
                                                    int i18 = 0;
                                                    while (i18 < i17) {
                                                        mp3 mp3Var2 = mp3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f21) * random.nextFloat()) + f21;
                                                        float A = xg4.A(lineBottom, lineTop, er8.e(random, 0.85f, 0.15f), lineTop);
                                                        float M2 = ul.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        double nextFloat = ((random.nextFloat() - f20) * 2.2f) - 1.5707963267948966d;
                                                        mp3Var2.j(max4, A, ((float) Math.cos(nextFloat)) * M2, ((float) Math.sin(nextFloat)) * M2, er8.e(random, 0.55f, 0.45f), er8.e(random, f20, 0.55f));
                                                        i18++;
                                                        lineTop = lineTop;
                                                        mp3Var = mp3Var2;
                                                        i15 = i15;
                                                        f20 = 0.5f;
                                                    }
                                                    i4 = i15;
                                                } else {
                                                    lq3VarArr = lq3VarArr2;
                                                    i3 = length2;
                                                    i4 = i15;
                                                    f6 = f7;
                                                }
                                                i5 = 33;
                                                editableText.setSpan(lq3Var, spanStart2, spanEnd2, i5);
                                            }
                                        }
                                        lq3VarArr = lq3VarArr2;
                                        i3 = length2;
                                        i4 = i15;
                                        f6 = f7;
                                        i5 = i14;
                                        editableText.setSpan(lq3Var, spanStart2, spanEnd2, i5);
                                    } else {
                                        lq3VarArr = lq3VarArr2;
                                        i3 = length2;
                                        i4 = i15;
                                        f6 = f7;
                                    }
                                    z12 = true;
                                }
                            } else {
                                lq3VarArr = lq3VarArr2;
                                i3 = length2;
                                i4 = i15;
                                f6 = f7;
                                editableText.removeSpan(lq3Var);
                            }
                            i15 = i4 + 1;
                            lq3VarArr2 = lq3VarArr;
                            length2 = i3;
                            f7 = f6;
                            i14 = 33;
                            z13 = true;
                            f20 = 0.5f;
                        }
                        float f22 = f7;
                        for (kq3 kq3Var : (kq3[]) editableText.getSpans(0, editableText.length(), kq3.class)) {
                            if (kq3Var.a != 0) {
                                int spanStart3 = editableText.getSpanStart(kq3Var);
                                int spanEnd3 = editableText.getSpanEnd(kq3Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    long j7 = kq3Var.a;
                                    if (j7 == 0 || uptimeMillis3 < j7 + 300) {
                                        editableText.setSpan(kq3Var, spanStart3, spanEnd3, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(kq3Var);
                            }
                        }
                        nq3 nq3Var = oq3Var.j;
                        if (nq3Var != null && oq3Var.m > f22 && editableText.getSpanStart(nq3Var) >= 0) {
                            z6 = false;
                            editableText.setSpan(oq3Var.j, 0, editableText.length(), 18);
                            z7 = true;
                        } else {
                            z6 = false;
                            z7 = z12;
                        }
                        if (z7) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            oq3Var.g = z6;
                            return;
                        }
                    }
                }
                break;
            case 26:
                if (!((cr3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i19 = 0;
                    while (i19 < ((cr3) this.b).a.size()) {
                        br3 br3Var = (br3) ((cr3) this.b).a.get(i19);
                        if (br3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            br3Var.recycle();
                            ((cr3) this.b).a.remove(i19);
                            ((cr3) this.b).e--;
                            i19--;
                        }
                        i19++;
                    }
                }
                if (((cr3) this.b).a.isEmpty() && ((cr3) this.b).c.isEmpty()) {
                    ((cr3) this.b).h = false;
                    return;
                }
                Utilities.e.c(this, 30000L);
                ((cr3) this.b).h = true;
                return;
            case 27:
                ss3 ss3Var = (ss3) this.b;
                ss3Var.J.clear();
                ss3Var.getNotificationCenter().k(310, new Object[0]);
                return;
            case 28:
                qn qnVar = (qn) this.b;
                qnVar.a(true);
                qnVar.invalidateSelf();
                return;
            default:
                cu3 cu3Var2 = (cu3) this.b;
                cu3Var2.x = null;
                cu3Var2.drawableStateChanged();
                return;
        }
    }
}
