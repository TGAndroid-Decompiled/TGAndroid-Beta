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
        ic6 ic6Var;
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
        mq3[] mq3VarArr;
        boolean z6;
        boolean z7;
        nq3[] nq3VarArr;
        int i3;
        int i4;
        int i5;
        int i6;
        Layout layout;
        float lineRight;
        int i7;
        oq3[] oq3VarArr;
        boolean z8;
        int i8;
        boolean z9 = true;
        int i9 = 0;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.b;
                ic6 ic6Var2 = t1Var.x;
                if (ic6Var2 != null) {
                    CharacterStyle characterStyle = ic6Var2.i;
                    if (characterStyle instanceof kgc) {
                        obj = ((kgc) characterStyle).getURL();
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
                        ic6Var = null;
                        vy0 h = gp9.h(1, null, t1Var.getContext(), false);
                        h.O = str;
                        h.P = false;
                        CharSequence[] charSequenceArr = {jh6.M0(2131747475, null), jh6.M0(2131751726, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                            @Override
                            public final void onClick(DialogInterface dialogInterface, int i10) {
                                t1 t1Var2 = (t1) p1.this.b;
                                e eVar = t1Var2.I;
                                if (i10 == 0) {
                                    t1Var2.d(clickableSpan, staticLayout, f7);
                                } else if (i10 == 1) {
                                    String str2 = str;
                                    am.g(str2);
                                    if (am.F3()) {
                                        if (str2.startsWith("@")) {
                                            ku2.u(null, 2131743239, m41.b0(eVar), 2131623994, 36);
                                        } else if (!str2.startsWith("#") && !str2.startsWith("$")) {
                                            ku2.u(null, 2131748648, m41.b0(eVar), 2131623994, 36);
                                        } else {
                                            ku2.u(null, 2131749092, m41.b0(eVar), 2131623994, 36);
                                        }
                                    }
                                }
                            }
                        };
                        h.L = charSequenceArr;
                        h.K = onClickListener;
                        h.G0 = new o1(this, (byte) 0);
                        h.show();
                    } else {
                        ic6Var = null;
                    }
                    t1Var.x = ic6Var;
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
                jb jbVar = (jb) this.b;
                ValueAnimator valueAnimator = jbVar.m;
                if (valueAnimator != null && !valueAnimator.isRunning()) {
                    jbVar.m.start();
                    return;
                }
                return;
            case 3:
                gz gzVar = (gz) this.b;
                if (gzVar.O == this && !(z = gzVar.N)) {
                    gzVar.O = null;
                    if (!gzVar.T.a) {
                        gzVar.P = true;
                        return;
                    } else if (!z) {
                        gzVar.d.setVisibility(0);
                        b32 b32Var = (b32) gzVar;
                        b32Var.p1.setTranslationX(0.0f);
                        b32Var.d.setTranslationY(b32Var.d.getMeasuredHeight());
                        AnimatorSet animatorSet = new AnimatorSet();
                        b32Var.S3 = animatorSet;
                        h22 h22Var = b32Var.Q3;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(b32Var, h22Var, 0.0f, 400.0f));
                        b32Var.S3.setDuration(400L);
                        b32Var.S3.setStartDelay(20L);
                        h22Var.getClass();
                        h22Var.c(b32Var, 0.0f);
                        b32Var.S3.start();
                        zxa zxaVar = b32Var.R3;
                        if (zxaVar != null) {
                            zxaVar.d();
                        }
                        zxa zxaVar2 = new zxa((Object) b32Var.d, (co4) zxa.p, 0.0f);
                        b32Var.R3 = zxaVar2;
                        aya ayaVar = zxaVar2.m;
                        if (b32Var.I0) {
                            f = 0.86f;
                        } else {
                            f = 0.75f;
                        }
                        ayaVar.a(f);
                        b32Var.R3.m.b(350.0f);
                        b32Var.R3.h();
                        b32Var.E = (byte) 1;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        b32Var.y = animatorSet2;
                        aa aaVar = b32Var.f;
                        qo qoVar = so.d;
                        if (b32Var.h) {
                            i = b32Var.n;
                        } else {
                            i = 0;
                        }
                        animatorSet2.playTogether(ObjectAnimator.ofInt(aaVar, qoVar, i));
                        b32Var.y.setDuration(400L);
                        b32Var.y.setStartDelay(20L);
                        b32Var.y.setInterpolator(b32Var.F);
                        po poVar = new po((int[]) null);
                        b32Var.T3 = new wo1(b32Var, poVar, b32Var.x, (byte) 13);
                        b32Var.R3.a(new qx0(b32Var, (byte) 4));
                        b32Var.y.addListener(new az(b32Var, (byte) 2));
                        poVar.d();
                        ru7.e().k(101, 512);
                        b32Var.y.start();
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        b32Var.G();
                        b32Var.b.invalidate();
                        ofFloat.addUpdateListener(new f12(b32Var, (byte) 1));
                        ofFloat.setStartDelay(25L);
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(r63.f);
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
                        if (MediaController.y().H()) {
                            p30Var.N0();
                        } else if (p30Var.w2 == 1) {
                            am.r(p30Var.D2);
                            p30Var.A2 = 0L;
                        }
                        MediaController.y().l0(true, 4.0f);
                        am.g3(this, 2000L);
                        return;
                    } else if (i10 == 2) {
                        MediaController.y().l0(true, 7.0f);
                        am.g3(this, 2000L);
                        return;
                    } else {
                        MediaController.y().l0(true, 13.0f);
                        return;
                    }
                }
                return;
            case 5:
                p30 p30Var2 = (p30) this.b;
                tnc tncVar = MediaController.y().j0;
                if (tncVar == null) {
                    U = 0;
                } else {
                    U = tncVar.U();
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
                    ca7 ca7Var = MediaController.y().v0;
                    if (ca7Var != null && ca7Var.J3()) {
                        if (!MediaController.y().H()) {
                            MediaController.y().v0.b0 = p30Var2.x2;
                        }
                        p30Var2.R0(ca7Var, false);
                    }
                    if (p30Var2.w2 == 1 && p30Var2.y2 > 0 && MediaController.y().H()) {
                        if (j4 > 200 || p30Var2.x2 == 0.0f) {
                            p30Var2.A2 = currentTimeMillis;
                            MediaController.y().g0(MediaController.y().v0, f9);
                        }
                        if (p30Var2.y2 > 0 && p30Var2.x2 > 0.0f) {
                            am.g3(p30Var2.D2, 16L);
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
                eVar.P = new vn6();
                eVar.Q = new ArrayList();
                eVar.y = (byte) 1;
                eVar.H = false;
                e80 e80Var = (e80) this.b;
                eVar.T = e80Var.a0();
                eVar.n = new m0(this, (byte) 25);
                e80Var.presentFragment((e) eVar);
                return;
            case 7:
                od6 od6Var = (od6) this.b;
                eu3 eu3Var = od6Var.c;
                x80 x80Var = od6Var.a;
                if (od6Var.E) {
                    if (od6Var.x) {
                        od6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        x80Var.d = currentAnimationTimeMillis;
                        x80Var.f = -1L;
                        x80Var.e = currentAnimationTimeMillis;
                        x80Var.g = 0.5f;
                    }
                    if ((x80Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > x80Var.f + x80Var.h) || !od6Var.e()) {
                        od6Var.E = false;
                        return;
                    }
                    if (od6Var.y) {
                        od6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        eu3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (x80Var.e != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a = x80Var.a(currentAnimationTimeMillis2);
                        x80Var.e = currentAnimationTimeMillis2;
                        od6Var.G.scrollListBy((int) (((float) (currentAnimationTimeMillis2 - x80Var.e)) * ((a * 4.0f) + ((-4.0f) * a * a)) * x80Var.c));
                        WeakHashMap weakHashMap = qpc.a;
                        eu3Var.postOnAnimation(this);
                        return;
                    }
                    ul4.i("Cannot compute scroll delta before calling start()");
                    return;
                }
                return;
            case 8:
                rg0 rg0Var = (rg0) this.b;
                og0 og0Var = rg0Var.b;
                if (og0Var == null) {
                    og0Var = new og0(rg0Var, (byte) 0);
                    rg0Var.b = og0Var;
                }
                int i12 = rg0Var.c + 1;
                rg0Var.c = i12;
                og0Var.b = i12;
                rg0Var.postDelayed(og0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 9:
                for (Thread thread : ol0.w.keySet()) {
                    if (!thread.isAlive()) {
                        ol0.w.remove(thread);
                    }
                }
                if (!ol0.w.isEmpty()) {
                    am.g3(((ol0) this.b).p, 5000L);
                    return;
                } else {
                    ol0.x = false;
                    return;
                }
            case 10:
                vy0 vy0Var = (vy0) this.b;
                if (vy0Var.G == this && !(z2 = vy0Var.I)) {
                    vy0Var.G = null;
                    r63 r63Var = vy0Var.j0;
                    if (!z2) {
                        vy0Var.b.setVisibility(0);
                        vy0Var.f0();
                        if (vy0Var.J) {
                            vy0Var.c.setLayerType(2, null);
                        }
                        boolean z10 = vy0Var.T0;
                        ViewGroup viewGroup = vy0Var.b;
                        if (z10) {
                            viewGroup.setTranslationX(am.M(48.0f));
                            vy0Var.b.setAlpha(0.0f);
                            vy0Var.b.setTranslationY(0.0f);
                        } else {
                            viewGroup.setTranslationY(Math.max(0, Math.min(am.n, vy0Var.K())) + am.M(10.0f) + vy0Var.L() + vy0Var.e);
                        }
                        vy0Var.b0();
                        vy0Var.z0 = (byte) 1;
                        ValueAnimator valueAnimator2 = vy0Var.A0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(vy0Var.B0, 1.0f);
                        vy0Var.A0 = ofFloat2;
                        ofFloat2.addUpdateListener(new jy0(vy0Var, (byte) 0));
                        vy0Var.y0 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(vy0Var.b, View.TRANSLATION_X, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(vy0Var.b, View.ALPHA, 1.0f));
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(vy0Var.b, View.TRANSLATION_Y, 0.0f);
                        ofFloat3.addUpdateListener(new jy0(vy0Var, (byte) 1));
                        arrayList.add(ofFloat3);
                        rc rcVar = vy0Var.Y;
                        qo qoVar2 = so.d;
                        if (vy0Var.n0) {
                            i2 = vy0Var.o0;
                        } else {
                            i2 = 0;
                        }
                        arrayList.add(ObjectAnimator.ofInt(rcVar, qoVar2, i2));
                        arrayList.add(vy0Var.A0);
                        vy0Var.z(arrayList, true);
                        vy0Var.y0.playTogether(arrayList);
                        boolean z11 = vy0Var.T0;
                        AnimatorSet animatorSet3 = vy0Var.y0;
                        if (z11) {
                            animatorSet3.setDuration(250L);
                            vy0Var.y0.setInterpolator(r63.f);
                        } else {
                            animatorSet3.setDuration(vy0Var.i0);
                            vy0Var.y0.setInterpolator(r63Var);
                        }
                        AnimatorSet animatorSet4 = vy0Var.y0;
                        if (vy0Var.y) {
                            j2 = 0;
                        } else {
                            j2 = 20;
                        }
                        animatorSet4.setStartDelay(j2);
                        vy0Var.y0.setInterpolator(r63Var);
                        vy0Var.K0.d();
                        vy0Var.y0.addListener(new oy0(vy0Var, (byte) 0));
                        if (vy0Var.J0) {
                            ru7.e().k(101, 512);
                        }
                        vy0Var.y0.start();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.Z == this) {
                    if (am.q2(true)) {
                        if (o21.a) {
                            lf4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (o21.a) {
                        lf4.b("didn't pass lock check");
                    }
                    bubbleActivity.Z = null;
                    return;
                }
                return;
            case 12:
                wb1 wb1Var = (wb1) this.b;
                CameraView cameraView = wb1Var.d;
                if (cameraView != null && !wb1Var.P && cameraView.getCameraSession() != null) {
                    wb1Var.f.post(new ct0(this, (byte) 19));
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
                u72 u72Var = (u72) this.b;
                v72 v72Var = u72Var.Q;
                if (v72Var.V != null && !v72Var.W) {
                    int computeVerticalScrollOffset = v72Var.K.computeVerticalScrollOffset();
                    if (v72Var.K.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (u72Var.e() - u72Var.r) + u72Var.n) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    float max = Math.max(0.0f, (v72Var.Q - Math.max(0, computeVerticalScrollOffset - v72Var.getListTopPadding())) - am.M(52.0f));
                    float max2 = Math.max(0.0f, ((v72Var.K.getMeasuredHeight() - (v72Var.Q - computeVerticalScrollOffset)) - v72Var.getListTopPadding()) - am.M(84.0f));
                    float M = am.M(32.0f);
                    if (max < M && computeVerticalScrollOffset > v72Var.getListTopPadding()) {
                        f6 = (-(1.0f - (max / M))) * am.M(6.0f);
                    } else if (max2 < M) {
                        f6 = am.M(6.0f) * (1.0f - (max2 / M));
                    } else {
                        f6 = 0.0f;
                    }
                    int i14 = (int) f6;
                    if (Math.abs(i14) > 0 && v72Var.K.canScrollVertically(i14) && (f6 <= 0.0f || !z3)) {
                        v72Var.Q += f6;
                        v72Var.K.scrollBy(0, i14);
                        u72Var.invalidate();
                    }
                    u72Var.M = true;
                    u72Var.postDelayed(this, 15L);
                    return;
                }
                return;
            case 19:
                v82 v82Var = (v82) this.b;
                p1 p1Var = v82Var.g1;
                b32 b32Var3 = v82Var.d;
                qp8 qp8Var = v82Var.s1;
                if (qp8Var != null) {
                    EditTextBoldCursor editField = qp8Var.getEditField();
                    if (!v82Var.T && editField != null && v82Var.S && !v82Var.q1 && !am.D && !am.E && b32Var3.m()) {
                        editField.requestFocus();
                        b32Var3.w(editField);
                        am.r(p1Var);
                        am.g3(p1Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                try {
                    os2.n((os2) this.b);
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
                ci3 ci3Var = (ci3) this.b;
                ci3Var.o0.onDismiss(ci3Var.w0);
                return;
            case 23:
                am.r(this);
                kp3 kp3Var = (kp3) this.b;
                if (kp3Var.r == 1 && kp3Var.s != null) {
                    Editable text = kp3Var.f.a.F0.getText();
                    if (text != null && text.toString().trim().length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (kp3Var.s.getRightMode() == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j5 = kp3Var.s0;
                    if (uptimeMillis2 - j5 >= 300) {
                        if (!z5) {
                            if (z4 && uptimeMillis2 - kp3Var.V > 1200 && uptimeMillis2 - kp3Var.r0 > 1200) {
                                kp3Var.s.setRightMode(2);
                                kp3Var.s0 = uptimeMillis2;
                            }
                        } else if (!z4 || kp3Var.V > j5) {
                            kp3Var.s.setRightMode(0);
                            kp3Var.s0 = uptimeMillis2;
                        }
                    }
                    am.g3(this, 50L);
                    return;
                }
                return;
            case 24:
                np3 np3Var = (np3) this.b;
                np3Var.j1 = false;
                if (np3Var.isAttachedToWindow() && np3Var.getVisibility() == 0) {
                    np3Var.invalidate();
                    np3Var.j1 = true;
                    np3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                qq3 qq3Var = (qq3) this.b;
                TextView textView = qq3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    qq3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                oq3[] oq3VarArr2 = (oq3[]) editableText.getSpans(0, editableText.length(), oq3.class);
                int length = oq3VarArr2.length;
                int i15 = 0;
                boolean z12 = false;
                while (true) {
                    int i16 = 33;
                    if (i15 < length) {
                        oq3 oq3Var = oq3VarArr2[i15];
                        int spanStart = editableText.getSpanStart(oq3Var);
                        int spanEnd = editableText.getSpanEnd(oq3Var);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            z8 = z9;
                            i8 = length;
                            oq3VarArr = oq3VarArr2;
                            if (uptimeMillis3 < (Math.max(0, oq3Var.c - 1) * 22) + oq3Var.a + 320) {
                                editableText.setSpan(oq3Var, spanStart, spanEnd, 33);
                                z12 = z8;
                                i15++;
                                length = i8;
                                oq3VarArr2 = oq3VarArr;
                                z9 = z8;
                            }
                        } else {
                            oq3VarArr = oq3VarArr2;
                            z8 = z9;
                            i8 = length;
                        }
                        editableText.removeSpan(oq3Var);
                        i15++;
                        length = i8;
                        oq3VarArr2 = oq3VarArr;
                        z9 = z8;
                    } else {
                        boolean z13 = z9;
                        float f19 = 0.5f;
                        nq3[] nq3VarArr2 = (nq3[]) editableText.getSpans(0, editableText.length(), nq3.class);
                        int length2 = nq3VarArr2.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            nq3 nq3Var = nq3VarArr2[i17];
                            int spanStart2 = editableText.getSpanStart(nq3Var);
                            int spanEnd2 = editableText.getSpanEnd(nq3Var);
                            if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                i5 = i9;
                                if (xz6.w((float) (uptimeMillis3 - nq3Var.a), 750.0f, 1.0f, 0.0f) >= 1.0f) {
                                    editableText.removeSpan(nq3Var);
                                    nq3VarArr = nq3VarArr2;
                                    i3 = length2;
                                    i4 = i17;
                                } else {
                                    long j6 = nq3Var.b;
                                    if (j6 <= 0) {
                                        j6 = nq3Var.a;
                                    }
                                    if (uptimeMillis3 >= j6 - 16) {
                                        if (!nq3Var.e) {
                                            nq3Var.e = z13;
                                            dp3 dp3Var = qq3Var.h;
                                            if (dp3Var != null) {
                                                kp3 kp3Var2 = dp3Var.b;
                                                float[] fArr4 = kp3Var2.E0;
                                                fn fnVar = kp3Var2.Z;
                                                if (fnVar != null && fnVar.c >= 0.2f && kp3Var2.u(fArr4) && (layout = kp3Var2.f.a.F0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                                    int lineForOffset = layout.getLineForOffset(spanStart2);
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                                    if (layout.getLineForOffset(spanEnd2) == lineForOffset) {
                                                        lineRight = layout.getPrimaryHorizontal(spanEnd2);
                                                    } else {
                                                        lineRight = layout.getLineRight(lineForOffset);
                                                    }
                                                    nq3VarArr = nq3VarArr2;
                                                    op3 op3Var = kp3Var2.x;
                                                    float f20 = primaryHorizontal + fArr4[i5];
                                                    i3 = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr4[1];
                                                    float max3 = Math.max(primaryHorizontal, lineRight) + fArr4[i5];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr4[1];
                                                    int i18 = ((int) (kp3Var2.R * 2.5f)) + 2;
                                                    Random random = op3Var.t;
                                                    if (random.nextFloat() < f19) {
                                                        i7 = 1;
                                                    } else {
                                                        i7 = i5;
                                                    }
                                                    int i19 = i18 + i7;
                                                    int i20 = i5;
                                                    while (i20 < i19) {
                                                        op3 op3Var2 = op3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f20) * random.nextFloat()) + f20;
                                                        float A = ah4.A(lineBottom, lineTop, zr8.e(random, 0.85f, 0.15f), lineTop);
                                                        float M2 = am.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        float f21 = lineTop;
                                                        double nextFloat = ((random.nextFloat() - f19) * 2.2f) - 1.5707963267948966d;
                                                        op3Var2.j(max4, A, ((float) Math.cos(nextFloat)) * M2, ((float) Math.sin(nextFloat)) * M2, zr8.e(random, 0.55f, 0.45f), zr8.e(random, f19, 0.55f));
                                                        i20++;
                                                        lineTop = f21;
                                                        op3Var = op3Var2;
                                                        i17 = i17;
                                                        f19 = 0.5f;
                                                    }
                                                } else {
                                                    nq3VarArr = nq3VarArr2;
                                                    i3 = length2;
                                                }
                                                i4 = i17;
                                                i6 = 33;
                                                editableText.setSpan(nq3Var, spanStart2, spanEnd2, i6);
                                            }
                                        }
                                        nq3VarArr = nq3VarArr2;
                                        i3 = length2;
                                        i4 = i17;
                                        i6 = i16;
                                        editableText.setSpan(nq3Var, spanStart2, spanEnd2, i6);
                                    } else {
                                        nq3VarArr = nq3VarArr2;
                                        i3 = length2;
                                        i4 = i17;
                                    }
                                    z12 = true;
                                }
                            } else {
                                nq3VarArr = nq3VarArr2;
                                i3 = length2;
                                i4 = i17;
                                i5 = i9;
                                editableText.removeSpan(nq3Var);
                            }
                            i17 = i4 + 1;
                            i9 = i5;
                            nq3VarArr2 = nq3VarArr;
                            length2 = i3;
                            i16 = 33;
                            f19 = 0.5f;
                            z13 = true;
                        }
                        for (mq3 mq3Var : (mq3[]) editableText.getSpans(i9, editableText.length(), mq3.class)) {
                            if (mq3Var.a != 0) {
                                int spanStart3 = editableText.getSpanStart(mq3Var);
                                int spanEnd3 = editableText.getSpanEnd(mq3Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    long j7 = mq3Var.a;
                                    if (j7 == 0 || uptimeMillis3 < j7 + 300) {
                                        editableText.setSpan(mq3Var, spanStart3, spanEnd3, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(mq3Var);
                            }
                        }
                        pq3 pq3Var = qq3Var.j;
                        if (pq3Var != null && qq3Var.m > 0.0f && editableText.getSpanStart(pq3Var) >= 0) {
                            z6 = false;
                            editableText.setSpan(qq3Var.j, 0, editableText.length(), 18);
                            z7 = true;
                        } else {
                            z6 = false;
                            z7 = z12;
                        }
                        if (z7) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            qq3Var.g = z6;
                            return;
                        }
                    }
                }
                break;
            case 26:
                if (!((er3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i21 = 0;
                    while (i21 < ((er3) this.b).a.size()) {
                        dr3 dr3Var = (dr3) ((er3) this.b).a.get(i21);
                        if (dr3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            dr3Var.recycle();
                            ((er3) this.b).a.remove(i21);
                            ((er3) this.b).e--;
                            i21--;
                        }
                        i21++;
                    }
                }
                if (((er3) this.b).a.isEmpty() && ((er3) this.b).c.isEmpty()) {
                    ((er3) this.b).h = false;
                    return;
                }
                Utilities.e.c(this, 30000L);
                ((er3) this.b).h = true;
                return;
            case 27:
                us3 us3Var = (us3) this.b;
                us3Var.J.clear();
                us3Var.getNotificationCenter().k(310, new Object[0]);
                return;
            case 28:
                wn wnVar = (wn) this.b;
                wnVar.a(true);
                wnVar.invalidateSelf();
                return;
            default:
                eu3 eu3Var2 = (eu3) this.b;
                eu3Var2.x = null;
                eu3Var2.drawableStateChanged();
                return;
        }
    }
}
