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
        eq3[] eq3VarArr;
        boolean z6;
        boolean z7;
        fq3[] fq3VarArr;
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
                na6 na6Var = t1Var.x;
                if (na6Var != null) {
                    CharacterStyle characterStyle = na6Var.i;
                    if (characterStyle instanceof fec) {
                        obj = ((fec) characterStyle).getURL();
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
                        ky0 h = cn9.h(1, null, t1Var.getContext(), false);
                        h.O = str;
                        h.P = false;
                        CharSequence[] charSequenceArr = {of6.M0(2131747531, null), of6.M0(2131751724, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                            @Override
                            public final void onClick(DialogInterface dialogInterface, int i8) {
                                t1 t1Var2 = (t1) p1.this.b;
                                e eVar = t1Var2.I;
                                if (i8 == 0) {
                                    t1Var2.d(clickableSpan, staticLayout, f8);
                                } else if (i8 == 1) {
                                    String str2 = str;
                                    ol.g(str2);
                                    if (ol.D3()) {
                                        if (str2.startsWith("@")) {
                                            wt2.v(null, 2131743306, b41.b0(eVar), 2131623994, 36);
                                        } else if (!str2.startsWith("#") && !str2.startsWith("$")) {
                                            wt2.v(null, 2131748664, b41.b0(eVar), 2131623994, 36);
                                        } else {
                                            wt2.v(null, 2131749108, b41.b0(eVar), 2131623994, 36);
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
                hb hbVar = (hb) this.b;
                ValueAnimator valueAnimator = hbVar.m;
                if (valueAnimator != null && !valueAnimator.isRunning()) {
                    hbVar.m.start();
                    return;
                }
                return;
            case 3:
                wy wyVar = (wy) this.b;
                if (wyVar.O == this && !(z = wyVar.N)) {
                    wyVar.O = null;
                    if (!wyVar.T.a) {
                        wyVar.P = true;
                        return;
                    } else if (!z) {
                        wyVar.d.setVisibility(0);
                        w22 w22Var = (w22) wyVar;
                        w22Var.p1.setTranslationX(0.0f);
                        w22Var.d.setTranslationY(w22Var.d.getMeasuredHeight());
                        AnimatorSet animatorSet = new AnimatorSet();
                        w22Var.S3 = animatorSet;
                        c22 c22Var = w22Var.Q3;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(w22Var, c22Var, 0.0f, 400.0f));
                        w22Var.S3.setDuration(400L);
                        w22Var.S3.setStartDelay(20L);
                        c22Var.getClass();
                        c22Var.b(w22Var, 0.0f);
                        w22Var.S3.start();
                        mva mvaVar = w22Var.R3;
                        if (mvaVar != null) {
                            mvaVar.d();
                        }
                        mva mvaVar2 = new mva((Object) w22Var.d, (mn4) mva.p, 0.0f);
                        w22Var.R3 = mvaVar2;
                        nva nvaVar = mvaVar2.m;
                        if (w22Var.I0) {
                            f = 0.86f;
                        } else {
                            f = 0.75f;
                        }
                        nvaVar.a(f);
                        w22Var.R3.m.b(350.0f);
                        w22Var.R3.h();
                        w22Var.E = (byte) 1;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        w22Var.y = animatorSet2;
                        y9 y9Var = w22Var.f;
                        co coVar = fo.d;
                        if (w22Var.h) {
                            i = w22Var.n;
                        } else {
                            i = 0;
                        }
                        animatorSet2.playTogether(ObjectAnimator.ofInt(y9Var, coVar, i));
                        w22Var.y.setDuration(400L);
                        w22Var.y.setStartDelay(20L);
                        w22Var.y.setInterpolator(w22Var.F);
                        bo boVar = new bo((int[]) null);
                        w22Var.T3 = new po1(w22Var, boVar, w22Var.x, (byte) 14);
                        w22Var.R3.a(new fx0(w22Var, (byte) 4));
                        w22Var.y.addListener(new qy(w22Var, (byte) 2));
                        boVar.d();
                        ds7.e().k(99, 512);
                        w22Var.y.start();
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        w22Var.H();
                        w22Var.b.invalidate();
                        ofFloat.addUpdateListener(new z02(w22Var, (byte) 1));
                        ofFloat.setStartDelay(25L);
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(j63.f);
                        ofFloat.start();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                l20 l20Var = (l20) this.b;
                f30 f30Var = l20Var.E;
                if (MediaController.y().v0 != null) {
                    int i8 = f30Var.y2 + 1;
                    f30Var.y2 = i8;
                    if (i8 == 1) {
                        l20Var.w = true;
                        f30Var.w2 = 1;
                        if (MediaController.y().F()) {
                            f30Var.N0();
                        } else if (f30Var.w2 == 1) {
                            ol.r(f30Var.D2);
                            f30Var.A2 = 0L;
                        }
                        MediaController.y().n0(true, 4.0f);
                        ol.e3(this, 2000L);
                        return;
                    } else if (i8 == 2) {
                        MediaController.y().n0(true, 7.0f);
                        ol.e3(this, 2000L);
                        return;
                    } else {
                        MediaController.y().n0(true, 13.0f);
                        return;
                    }
                }
                return;
            case 5:
                f30 f30Var2 = (f30) this.b;
                llc llcVar = MediaController.y().j0;
                if (llcVar == null) {
                    U = 0;
                } else {
                    U = llcVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f9 = f30Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = currentTimeMillis - f30Var2.z2;
                    f30Var2.z2 = currentTimeMillis;
                    long j4 = currentTimeMillis - f30Var2.A2;
                    int i9 = f30Var2.y2;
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
                    f30Var2.x2 = f10;
                    s87 s87Var = MediaController.y().v0;
                    if (s87Var != null && s87Var.I3()) {
                        if (!MediaController.y().F()) {
                            MediaController.y().v0.b0 = f30Var2.x2;
                        }
                        f30Var2.R0(s87Var, false);
                    }
                    if (f30Var2.w2 == 1 && f30Var2.y2 > 0 && MediaController.y().F()) {
                        if (j4 > 200 || f30Var2.x2 == 0.0f) {
                            f30Var2.A2 = currentTimeMillis;
                            MediaController.y().j0(MediaController.y().v0, f10);
                        }
                        if (f30Var2.y2 > 0 && f30Var2.x2 > 0.0f) {
                            ol.e3(f30Var2.D2, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                f30Var2.z2 = System.currentTimeMillis();
                return;
            case 6:
                ?? eVar = new e(null);
                eVar.P = new zl6();
                eVar.Q = new ArrayList();
                eVar.y = (byte) 1;
                eVar.H = false;
                t70 t70Var = (t70) this.b;
                eVar.T = t70Var.Z();
                eVar.n = new m0(this, (byte) 25);
                t70Var.presentFragment((e) eVar);
                return;
            case 7:
                tb6 tb6Var = (tb6) this.b;
                wt3 wt3Var = tb6Var.c;
                m80 m80Var = tb6Var.a;
                if (tb6Var.E) {
                    if (tb6Var.x) {
                        tb6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        m80Var.d = currentAnimationTimeMillis;
                        m80Var.f = -1L;
                        m80Var.e = currentAnimationTimeMillis;
                        m80Var.g = 0.5f;
                    }
                    if ((m80Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > m80Var.f + m80Var.h) || !tb6Var.e()) {
                        tb6Var.E = false;
                        return;
                    }
                    if (tb6Var.y) {
                        tb6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        wt3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (m80Var.e != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a = m80Var.a(currentAnimationTimeMillis2);
                        m80Var.e = currentAnimationTimeMillis2;
                        tb6Var.G.scrollListBy((int) (((float) (currentAnimationTimeMillis2 - m80Var.e)) * ((a * 4.0f) + ((-4.0f) * a * a)) * m80Var.c));
                        WeakHashMap weakHashMap = jnc.a;
                        wt3Var.postOnAnimation(this);
                        return;
                    }
                    dl4.i("Cannot compute scroll delta before calling start()");
                    return;
                }
                return;
            case 8:
                gg0 gg0Var = (gg0) this.b;
                dg0 dg0Var = gg0Var.b;
                if (dg0Var == null) {
                    dg0Var = new dg0(gg0Var, (byte) 0);
                    gg0Var.b = dg0Var;
                }
                int i10 = gg0Var.c + 1;
                gg0Var.c = i10;
                dg0Var.b = i10;
                gg0Var.postDelayed(dg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 9:
                for (Thread thread : bl0.w.keySet()) {
                    if (!thread.isAlive()) {
                        bl0.w.remove(thread);
                    }
                }
                if (!bl0.w.isEmpty()) {
                    ol.e3(((bl0) this.b).p, 5000L);
                    return;
                } else {
                    bl0.x = false;
                    return;
                }
            case 10:
                ky0 ky0Var = (ky0) this.b;
                if (ky0Var.G == this && !(z2 = ky0Var.I)) {
                    ky0Var.G = null;
                    j63 j63Var = ky0Var.j0;
                    if (!z2) {
                        ky0Var.b.setVisibility(0);
                        ky0Var.f0();
                        if (ky0Var.J) {
                            ky0Var.c.setLayerType(2, null);
                        }
                        boolean z10 = ky0Var.T0;
                        ViewGroup viewGroup = ky0Var.b;
                        if (z10) {
                            viewGroup.setTranslationX(ol.M(48.0f));
                            ky0Var.b.setAlpha(0.0f);
                            ky0Var.b.setTranslationY(0.0f);
                        } else {
                            viewGroup.setTranslationY(Math.max(0, Math.min(ol.n, ky0Var.K())) + ol.M(10.0f) + ky0Var.L() + ky0Var.e);
                        }
                        ky0Var.b0();
                        ky0Var.z0 = (byte) 1;
                        ValueAnimator valueAnimator2 = ky0Var.A0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ky0Var.B0, 1.0f);
                        ky0Var.A0 = ofFloat2;
                        ofFloat2.addUpdateListener(new yx0(ky0Var, (byte) 0));
                        ky0Var.y0 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(ky0Var.b, View.TRANSLATION_X, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(ky0Var.b, View.ALPHA, 1.0f));
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ky0Var.b, View.TRANSLATION_Y, 0.0f);
                        ofFloat3.addUpdateListener(new yx0(ky0Var, (byte) 1));
                        arrayList.add(ofFloat3);
                        oc ocVar = ky0Var.Y;
                        co coVar2 = fo.d;
                        if (ky0Var.n0) {
                            i2 = ky0Var.o0;
                        } else {
                            i2 = 0;
                        }
                        arrayList.add(ObjectAnimator.ofInt(ocVar, coVar2, i2));
                        arrayList.add(ky0Var.A0);
                        ky0Var.y(arrayList, true);
                        ky0Var.y0.playTogether(arrayList);
                        boolean z11 = ky0Var.T0;
                        AnimatorSet animatorSet3 = ky0Var.y0;
                        if (z11) {
                            animatorSet3.setDuration(250L);
                            ky0Var.y0.setInterpolator(j63.f);
                        } else {
                            animatorSet3.setDuration(ky0Var.i0);
                            ky0Var.y0.setInterpolator(j63Var);
                        }
                        AnimatorSet animatorSet4 = ky0Var.y0;
                        if (ky0Var.y) {
                            j2 = 0;
                        } else {
                            j2 = 20;
                        }
                        animatorSet4.setStartDelay(j2);
                        ky0Var.y0.setInterpolator(j63Var);
                        ky0Var.K0.d();
                        ky0Var.y0.addListener(new dy0(ky0Var, (byte) 0));
                        if (ky0Var.J0) {
                            ds7.e().k(99, 512);
                        }
                        ky0Var.y0.start();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.Z == this) {
                    if (ol.o2(true)) {
                        if (d21.a) {
                            ue4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (d21.a) {
                        ue4.b("didn't pass lock check");
                    }
                    bubbleActivity.Z = null;
                    return;
                }
                return;
            case 12:
                lb1 lb1Var = (lb1) this.b;
                CameraView cameraView = lb1Var.d;
                if (cameraView != null && !lb1Var.P && cameraView.getCameraSession() != null) {
                    lb1Var.f.post(new ss0(this, (byte) 18));
                    return;
                }
                return;
            case 13:
                zb1 zb1Var = (zb1) this.b;
                zb1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                zb1Var.f.performHapticFeedback(0);
                Runnable runnable = zb1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                fd1 fd1Var = (fd1) this.b;
                kd1 kd1Var = fd1Var.f;
                if (kd1Var != null && fd1Var.e != null) {
                    float[] fArr = fd1Var.h;
                    float[] fArr2 = fd1Var.g;
                    float width = kd1Var.getWidth();
                    float height = kd1Var.getHeight();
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
                        fd1Var.d(kd1Var, f3, f4);
                        f11 = Math.min(f11, fArr2[1]);
                        f12 = Math.max(f12, fArr2[1]);
                    }
                    float f13 = width / 2.0f;
                    float f14 = height / 2.0f;
                    float d = fd1Var.d(kd1Var, f13, f14);
                    float f15 = fArr2[1];
                    float d2 = fd1Var.d(kd1Var, width, f14) - d;
                    float f16 = fArr2[1] - f15;
                    if (width <= 0.0f) {
                        hypot = 1.0f;
                    } else {
                        hypot = ((float) Math.hypot(d2, f16)) / f13;
                    }
                    fd1.g(kd1Var, fArr);
                    ad1 ad1Var = fd1Var.e;
                    float degrees = (float) Math.toDegrees(Math.atan2(f16, d2));
                    TextPaint paint = kd1Var.getEditText().getPaint();
                    int currentTextColor = kd1Var.getEditText().getCurrentTextColor();
                    float f17 = fArr[0];
                    float f18 = fArr[1];
                    float f19 = fArr[2];
                    if (kd1Var.getEditText().getLayout() != null) {
                        alignment = kd1Var.getEditText().getLayout().getAlignment();
                    } else {
                        alignment = null;
                    }
                    ad1Var.d(d, f15, f11, f12, degrees, hypot, paint, currentTextColor, f17, f18, f19, alignment);
                    ViewParent parent = kd1Var.getParent();
                    ad1 ad1Var2 = fd1Var.e;
                    if (parent == null) {
                        ad1Var2.e(null, null);
                    } else {
                        ad1Var2.e(kd1Var.x(-1), kd1Var.x(1));
                    }
                    fd1Var.e.postOnAnimation(this);
                    return;
                }
                return;
            case 15:
                kd1 kd1Var2 = (kd1) this.b;
                if (kd1Var2.isAttachedToWindow()) {
                    kd1Var2.z();
                    kd1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                w22 w22Var2 = (w22) this.b;
                if (w22Var2.C4 == this) {
                    w22Var2.C4 = null;
                    w22Var2.P0();
                    return;
                }
                return;
            case 17:
                b52 b52Var = (b52) this.b;
                if (b52Var.T) {
                    b52Var.O.clear();
                    b52Var.Q.clear();
                    b52Var.R.clear();
                    b52Var.f();
                    return;
                }
                return;
            case 18:
                o72 o72Var = (o72) this.b;
                p72 p72Var = o72Var.Q;
                if (p72Var.V != null && !p72Var.W) {
                    int computeVerticalScrollOffset = p72Var.K.computeVerticalScrollOffset();
                    if (p72Var.K.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (o72Var.e() - o72Var.r) + o72Var.n) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    float max = Math.max(0.0f, (p72Var.Q - Math.max(0, computeVerticalScrollOffset - p72Var.getListTopPadding())) - ol.M(52.0f));
                    float max2 = Math.max(0.0f, ((p72Var.K.getMeasuredHeight() - (p72Var.Q - computeVerticalScrollOffset)) - p72Var.getListTopPadding()) - ol.M(84.0f));
                    float M = ol.M(32.0f);
                    if (max < M && computeVerticalScrollOffset > p72Var.getListTopPadding()) {
                        f5 = (-(1.0f - (max / M))) * ol.M(6.0f);
                    } else if (max2 < M) {
                        f5 = ol.M(6.0f) * (1.0f - (max2 / M));
                    } else {
                        f5 = 0.0f;
                    }
                    int i12 = (int) f5;
                    if (Math.abs(i12) > 0 && p72Var.K.canScrollVertically(i12) && (f5 <= 0.0f || !z3)) {
                        p72Var.Q += f5;
                        p72Var.K.scrollBy(0, i12);
                        o72Var.invalidate();
                    }
                    o72Var.M = true;
                    o72Var.postDelayed(this, 15L);
                    return;
                }
                return;
            case 19:
                o82 o82Var = (o82) this.b;
                p1 p1Var = o82Var.g1;
                w22 w22Var3 = o82Var.d;
                en8 en8Var = o82Var.s1;
                if (en8Var != null) {
                    EditTextBoldCursor editField = en8Var.getEditField();
                    if (!o82Var.T && editField != null && o82Var.S && !o82Var.q1 && !ol.D && !ol.E && w22Var3.m()) {
                        editField.requestFocus();
                        w22Var3.v(editField);
                        ol.r(p1Var);
                        ol.e3(p1Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                try {
                    fs2.n((fs2) this.b);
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
                rh3 rh3Var = (rh3) this.b;
                rh3Var.o0.onDismiss(rh3Var.w0);
                return;
            case 23:
                ol.r(this);
                cp3 cp3Var = (cp3) this.b;
                if (cp3Var.r == 1 && cp3Var.s != null) {
                    Editable text = cp3Var.f.a.F0.getText();
                    if (text != null && text.toString().trim().length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (cp3Var.s.getRightMode() == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j5 = cp3Var.s0;
                    if (uptimeMillis2 - j5 >= 300) {
                        if (!z5) {
                            if (z4 && uptimeMillis2 - cp3Var.V > 1200 && uptimeMillis2 - cp3Var.r0 > 1200) {
                                cp3Var.s.setRightMode(2);
                                cp3Var.s0 = uptimeMillis2;
                            }
                        } else if (!z4 || cp3Var.V > j5) {
                            cp3Var.s.setRightMode(0);
                            cp3Var.s0 = uptimeMillis2;
                        }
                    }
                    ol.e3(this, 50L);
                    return;
                }
                return;
            case 24:
                fp3 fp3Var = (fp3) this.b;
                fp3Var.j1 = false;
                if (fp3Var.isAttachedToWindow() && fp3Var.getVisibility() == 0) {
                    fp3Var.invalidate();
                    fp3Var.j1 = true;
                    fp3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                iq3 iq3Var = (iq3) this.b;
                TextView textView = iq3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    iq3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                gq3[] gq3VarArr = (gq3[]) editableText.getSpans(0, editableText.length(), gq3.class);
                int length = gq3VarArr.length;
                int i13 = 0;
                boolean z12 = false;
                while (true) {
                    int i14 = 33;
                    if (i13 < length) {
                        gq3 gq3Var = gq3VarArr[i13];
                        int spanStart = editableText.getSpanStart(gq3Var);
                        int spanEnd = editableText.getSpanEnd(gq3Var);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            z8 = z9;
                            if (uptimeMillis3 < (Math.max(i7, gq3Var.c - 1) * 22) + gq3Var.a + 320) {
                                editableText.setSpan(gq3Var, spanStart, spanEnd, 33);
                                z12 = z8;
                                i13++;
                                z9 = z8;
                                i7 = 0;
                            }
                        } else {
                            z8 = z9;
                        }
                        editableText.removeSpan(gq3Var);
                        i13++;
                        z9 = z8;
                        i7 = 0;
                    } else {
                        boolean z13 = z9;
                        float f20 = 0.5f;
                        fq3[] fq3VarArr2 = (fq3[]) editableText.getSpans(0, editableText.length(), fq3.class);
                        int length2 = fq3VarArr2.length;
                        int i15 = 0;
                        while (i15 < length2) {
                            fq3 fq3Var = fq3VarArr2[i15];
                            int spanStart2 = editableText.getSpanStart(fq3Var);
                            int spanEnd2 = editableText.getSpanEnd(fq3Var);
                            if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                if (my6.w((float) (uptimeMillis3 - fq3Var.a), 750.0f, 1.0f, f7) >= 1.0f) {
                                    editableText.removeSpan(fq3Var);
                                    fq3VarArr = fq3VarArr2;
                                    i3 = length2;
                                    i4 = i15;
                                    f6 = f7;
                                } else {
                                    long j6 = fq3Var.b;
                                    if (j6 <= 0) {
                                        j6 = fq3Var.a;
                                    }
                                    if (uptimeMillis3 >= j6 - 16) {
                                        if (!fq3Var.e) {
                                            fq3Var.e = z13;
                                            uo3 uo3Var = iq3Var.h;
                                            if (uo3Var != null) {
                                                cp3 cp3Var2 = uo3Var.b;
                                                float[] fArr3 = cp3Var2.E0;
                                                tm tmVar = cp3Var2.Z;
                                                if (tmVar != null && tmVar.c >= 0.2f && cp3Var2.u(fArr3) && (layout = cp3Var2.f.a.F0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                                    int lineForOffset = layout.getLineForOffset(spanStart2);
                                                    f6 = f7;
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                                    if (layout.getLineForOffset(spanEnd2) == lineForOffset) {
                                                        lineRight = layout.getPrimaryHorizontal(spanEnd2);
                                                    } else {
                                                        lineRight = layout.getLineRight(lineForOffset);
                                                    }
                                                    fq3VarArr = fq3VarArr2;
                                                    gp3 gp3Var = cp3Var2.x;
                                                    float f21 = primaryHorizontal + fArr3[0];
                                                    i3 = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr3[1];
                                                    float max3 = Math.max(primaryHorizontal, lineRight) + fArr3[0];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr3[1];
                                                    int i16 = ((int) (cp3Var2.R * 2.5f)) + 2;
                                                    Random random = gp3Var.t;
                                                    if (random.nextFloat() < f20) {
                                                        i6 = 1;
                                                    } else {
                                                        i6 = 0;
                                                    }
                                                    int i17 = i16 + i6;
                                                    int i18 = 0;
                                                    while (i18 < i17) {
                                                        gp3 gp3Var2 = gp3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f21) * random.nextFloat()) + f21;
                                                        float A = ig4.A(lineBottom, lineTop, np8.e(random, 0.85f, 0.15f), lineTop);
                                                        float M2 = ol.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        double nextFloat = ((random.nextFloat() - f20) * 2.2f) - 1.5707963267948966d;
                                                        gp3Var2.j(max4, A, ((float) Math.cos(nextFloat)) * M2, ((float) Math.sin(nextFloat)) * M2, np8.e(random, 0.55f, 0.45f), np8.e(random, f20, 0.55f));
                                                        i18++;
                                                        lineTop = lineTop;
                                                        gp3Var = gp3Var2;
                                                        i15 = i15;
                                                        f20 = 0.5f;
                                                    }
                                                    i4 = i15;
                                                } else {
                                                    fq3VarArr = fq3VarArr2;
                                                    i3 = length2;
                                                    i4 = i15;
                                                    f6 = f7;
                                                }
                                                i5 = 33;
                                                editableText.setSpan(fq3Var, spanStart2, spanEnd2, i5);
                                            }
                                        }
                                        fq3VarArr = fq3VarArr2;
                                        i3 = length2;
                                        i4 = i15;
                                        f6 = f7;
                                        i5 = i14;
                                        editableText.setSpan(fq3Var, spanStart2, spanEnd2, i5);
                                    } else {
                                        fq3VarArr = fq3VarArr2;
                                        i3 = length2;
                                        i4 = i15;
                                        f6 = f7;
                                    }
                                    z12 = true;
                                }
                            } else {
                                fq3VarArr = fq3VarArr2;
                                i3 = length2;
                                i4 = i15;
                                f6 = f7;
                                editableText.removeSpan(fq3Var);
                            }
                            i15 = i4 + 1;
                            fq3VarArr2 = fq3VarArr;
                            length2 = i3;
                            f7 = f6;
                            i14 = 33;
                            z13 = true;
                            f20 = 0.5f;
                        }
                        float f22 = f7;
                        for (eq3 eq3Var : (eq3[]) editableText.getSpans(0, editableText.length(), eq3.class)) {
                            if (eq3Var.a != 0) {
                                int spanStart3 = editableText.getSpanStart(eq3Var);
                                int spanEnd3 = editableText.getSpanEnd(eq3Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    long j7 = eq3Var.a;
                                    if (j7 == 0 || uptimeMillis3 < j7 + 300) {
                                        editableText.setSpan(eq3Var, spanStart3, spanEnd3, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(eq3Var);
                            }
                        }
                        hq3 hq3Var = iq3Var.j;
                        if (hq3Var != null && iq3Var.m > f22 && editableText.getSpanStart(hq3Var) >= 0) {
                            z6 = false;
                            editableText.setSpan(iq3Var.j, 0, editableText.length(), 18);
                            z7 = true;
                        } else {
                            z6 = false;
                            z7 = z12;
                        }
                        if (z7) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            iq3Var.g = z6;
                            return;
                        }
                    }
                }
                break;
            case 26:
                if (!((wq3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i19 = 0;
                    while (i19 < ((wq3) this.b).a.size()) {
                        vq3 vq3Var = (vq3) ((wq3) this.b).a.get(i19);
                        if (vq3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            vq3Var.recycle();
                            ((wq3) this.b).a.remove(i19);
                            ((wq3) this.b).e--;
                            i19--;
                        }
                        i19++;
                    }
                }
                if (((wq3) this.b).a.isEmpty() && ((wq3) this.b).c.isEmpty()) {
                    ((wq3) this.b).h = false;
                    return;
                }
                Utilities.e.d(this, 30000L);
                ((wq3) this.b).h = true;
                return;
            case 27:
                ms3 ms3Var = (ms3) this.b;
                ms3Var.J.clear();
                ms3Var.getNotificationCenter().k(308, new Object[0]);
                return;
            case 28:
                kn knVar = (kn) this.b;
                knVar.a(true);
                knVar.invalidateSelf();
                return;
            default:
                wt3 wt3Var2 = (wt3) this.b;
                wt3Var2.x = null;
                wt3Var2.drawableStateChanged();
                return;
        }
    }
}
