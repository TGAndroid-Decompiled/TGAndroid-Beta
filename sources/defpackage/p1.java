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
        jc6 jc6Var;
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
        nq3[] nq3VarArr;
        boolean z6;
        boolean z7;
        oq3[] oq3VarArr;
        int i3;
        int i4;
        int i5;
        int i6;
        Layout layout;
        float lineRight;
        int i7;
        pq3[] pq3VarArr;
        boolean z8;
        int i8;
        boolean z9 = true;
        int i9 = 0;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.b;
                jc6 jc6Var2 = t1Var.x;
                if (jc6Var2 != null) {
                    CharacterStyle characterStyle = jc6Var2.i;
                    if (characterStyle instanceof wgc) {
                        obj = ((wgc) characterStyle).getURL();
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
                        jc6Var = null;
                        vy0 h = op9.h(1, null, t1Var.getContext(), false);
                        h.O = str;
                        h.P = false;
                        CharSequence[] charSequenceArr = {kh6.M0(2131747483, null), kh6.M0(2131751725, null)};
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
                                    if (bm.F3()) {
                                        if (str2.startsWith("@")) {
                                            lu2.u(null, 2131743253, m41.b0(eVar), 2131623994, 36);
                                        } else if (!str2.startsWith("#") && !str2.startsWith("$")) {
                                            lu2.u(null, 2131748656, m41.b0(eVar), 2131623994, 36);
                                        } else {
                                            lu2.u(null, 2131749100, m41.b0(eVar), 2131623994, 36);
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
                        jc6Var = null;
                    }
                    t1Var.x = jc6Var;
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
                iz izVar = (iz) this.b;
                if (izVar.O == this && !(z = izVar.N)) {
                    izVar.O = null;
                    if (!izVar.T.a) {
                        izVar.P = true;
                        return;
                    } else if (!z) {
                        izVar.d.setVisibility(0);
                        f32 f32Var = (f32) izVar;
                        f32Var.p1.setTranslationX(0.0f);
                        f32Var.d.setTranslationY(f32Var.d.getMeasuredHeight());
                        AnimatorSet animatorSet = new AnimatorSet();
                        f32Var.S3 = animatorSet;
                        l22 l22Var = f32Var.Q3;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(f32Var, l22Var, 0.0f, 400.0f));
                        f32Var.S3.setDuration(400L);
                        f32Var.S3.setStartDelay(20L);
                        Float valueOf = Float.valueOf(0.0f);
                        l22Var.getClass();
                        l22Var.a(f32Var, valueOf);
                        f32Var.S3.start();
                        fya fyaVar = f32Var.R3;
                        if (fyaVar != null) {
                            fyaVar.d();
                        }
                        fya fyaVar2 = new fya((Object) f32Var.d, (do4) fya.p, 0.0f);
                        f32Var.R3 = fyaVar2;
                        gya gyaVar = fyaVar2.m;
                        if (f32Var.I0) {
                            f = 0.86f;
                        } else {
                            f = 0.75f;
                        }
                        gyaVar.a(f);
                        f32Var.R3.m.b(350.0f);
                        f32Var.R3.h();
                        f32Var.E = (byte) 1;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        f32Var.y = animatorSet2;
                        aa aaVar = f32Var.f;
                        qo qoVar = so.d;
                        if (f32Var.h) {
                            i = f32Var.n;
                        } else {
                            i = 0;
                        }
                        animatorSet2.playTogether(ObjectAnimator.ofInt(aaVar, qoVar, i));
                        f32Var.y.setDuration(400L);
                        f32Var.y.setStartDelay(20L);
                        f32Var.y.setInterpolator(f32Var.F);
                        po poVar = new po((int[]) null);
                        f32Var.T3 = new yo1(f32Var, poVar, f32Var.x, (byte) 14);
                        f32Var.R3.a(new qx0(f32Var, (byte) 4));
                        f32Var.y.addListener(new cz(f32Var, (byte) 2));
                        poVar.d();
                        dv7.e().k(101, 512);
                        f32Var.y.start();
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        f32Var.H();
                        f32Var.b.invalidate();
                        ofFloat.addUpdateListener(new i12(f32Var, (byte) 1));
                        ofFloat.setStartDelay(25L);
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(t63.f);
                        ofFloat.start();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                w20 w20Var = (w20) this.b;
                q30 q30Var = w20Var.E;
                if (MediaController.z().v0 != null) {
                    int i10 = q30Var.y2 + 1;
                    q30Var.y2 = i10;
                    if (i10 == 1) {
                        w20Var.w = true;
                        q30Var.w2 = 1;
                        if (MediaController.z().G()) {
                            q30Var.N0();
                        } else if (q30Var.w2 == 1) {
                            bm.r(q30Var.D2);
                            q30Var.A2 = 0L;
                        }
                        MediaController.z().o0(true, 4.0f);
                        bm.g3(this, 2000L);
                        return;
                    } else if (i10 == 2) {
                        MediaController.z().o0(true, 7.0f);
                        bm.g3(this, 2000L);
                        return;
                    } else {
                        MediaController.z().o0(true, 13.0f);
                        return;
                    }
                }
                return;
            case 5:
                q30 q30Var2 = (q30) this.b;
                doc docVar = MediaController.z().j0;
                if (docVar == null) {
                    U = 0;
                } else {
                    U = docVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f8 = q30Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = currentTimeMillis - q30Var2.z2;
                    q30Var2.z2 = currentTimeMillis;
                    long j4 = currentTimeMillis - q30Var2.A2;
                    int i11 = q30Var2.y2;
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
                    q30Var2.x2 = f9;
                    pa7 pa7Var = MediaController.z().v0;
                    if (pa7Var != null && pa7Var.J3()) {
                        if (!MediaController.z().G()) {
                            MediaController.z().v0.b0 = q30Var2.x2;
                        }
                        q30Var2.R0(pa7Var, false);
                    }
                    if (q30Var2.w2 == 1 && q30Var2.y2 > 0 && MediaController.z().G()) {
                        if (j4 > 200 || q30Var2.x2 == 0.0f) {
                            q30Var2.A2 = currentTimeMillis;
                            MediaController.z().k0(MediaController.z().v0, f9);
                        }
                        if (q30Var2.y2 > 0 && q30Var2.x2 > 0.0f) {
                            bm.g3(q30Var2.D2, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                q30Var2.z2 = System.currentTimeMillis();
                return;
            case 6:
                ?? eVar = new e(null);
                eVar.P = new wn6();
                eVar.Q = new ArrayList();
                eVar.y = (byte) 1;
                eVar.H = false;
                e80 e80Var = (e80) this.b;
                eVar.T = e80Var.Z();
                eVar.n = new m0(this, (byte) 25);
                e80Var.presentFragment((e) eVar);
                return;
            case 7:
                pd6 pd6Var = (pd6) this.b;
                gu3 gu3Var = pd6Var.c;
                x80 x80Var = pd6Var.a;
                if (pd6Var.E) {
                    if (pd6Var.x) {
                        pd6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        x80Var.d = currentAnimationTimeMillis;
                        x80Var.f = -1L;
                        x80Var.e = currentAnimationTimeMillis;
                        x80Var.g = 0.5f;
                    }
                    if ((x80Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > x80Var.f + x80Var.h) || !pd6Var.e()) {
                        pd6Var.E = false;
                        return;
                    }
                    if (pd6Var.y) {
                        pd6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        gu3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (x80Var.e != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a = x80Var.a(currentAnimationTimeMillis2);
                        x80Var.e = currentAnimationTimeMillis2;
                        pd6Var.G.scrollListBy((int) (((float) (currentAnimationTimeMillis2 - x80Var.e)) * ((a * 4.0f) + ((-4.0f) * a * a)) * x80Var.c));
                        WeakHashMap weakHashMap = aqc.a;
                        gu3Var.postOnAnimation(this);
                        return;
                    }
                    ul4.j("Cannot compute scroll delta before calling start()");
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
                for (Thread thread : nl0.w.keySet()) {
                    if (!thread.isAlive()) {
                        nl0.w.remove(thread);
                    }
                }
                if (!nl0.w.isEmpty()) {
                    bm.g3(((nl0) this.b).p, 5000L);
                    return;
                } else {
                    nl0.x = false;
                    return;
                }
            case 10:
                vy0 vy0Var = (vy0) this.b;
                if (vy0Var.G == this && !(z2 = vy0Var.I)) {
                    vy0Var.G = null;
                    t63 t63Var = vy0Var.j0;
                    if (!z2) {
                        vy0Var.b.setVisibility(0);
                        vy0Var.f0();
                        if (vy0Var.J) {
                            vy0Var.c.setLayerType(2, null);
                        }
                        boolean z10 = vy0Var.T0;
                        ViewGroup viewGroup = vy0Var.b;
                        if (z10) {
                            viewGroup.setTranslationX(bm.M(48.0f));
                            vy0Var.b.setAlpha(0.0f);
                            vy0Var.b.setTranslationY(0.0f);
                        } else {
                            viewGroup.setTranslationY(Math.max(0, Math.min(bm.n, vy0Var.K())) + bm.M(10.0f) + vy0Var.L() + vy0Var.e);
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
                        sc scVar = vy0Var.Y;
                        qo qoVar2 = so.d;
                        if (vy0Var.n0) {
                            i2 = vy0Var.o0;
                        } else {
                            i2 = 0;
                        }
                        arrayList.add(ObjectAnimator.ofInt(scVar, qoVar2, i2));
                        arrayList.add(vy0Var.A0);
                        vy0Var.z(arrayList, true);
                        vy0Var.y0.playTogether(arrayList);
                        boolean z11 = vy0Var.T0;
                        AnimatorSet animatorSet3 = vy0Var.y0;
                        if (z11) {
                            animatorSet3.setDuration(250L);
                            vy0Var.y0.setInterpolator(t63.f);
                        } else {
                            animatorSet3.setDuration(vy0Var.i0);
                            vy0Var.y0.setInterpolator(t63Var);
                        }
                        AnimatorSet animatorSet4 = vy0Var.y0;
                        if (vy0Var.y) {
                            j2 = 0;
                        } else {
                            j2 = 20;
                        }
                        animatorSet4.setStartDelay(j2);
                        vy0Var.y0.setInterpolator(t63Var);
                        vy0Var.K0.d();
                        vy0Var.y0.addListener(new oy0(vy0Var, (byte) 0));
                        if (vy0Var.J0) {
                            dv7.e().k(101, 512);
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
                    if (bm.q2(true)) {
                        if (o21.a) {
                            mf4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (o21.a) {
                        mf4.b("didn't pass lock check");
                    }
                    bubbleActivity.Z = null;
                    return;
                }
                return;
            case 12:
                wb1 wb1Var = (wb1) this.b;
                CameraView cameraView = wb1Var.d;
                if (cameraView != null && !wb1Var.P && cameraView.getCameraSession() != null) {
                    wb1Var.f.post(new ct0(this, (byte) 20));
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
                f32 f32Var2 = (f32) this.b;
                if (f32Var2.C4 == this) {
                    f32Var2.C4 = null;
                    f32Var2.P0();
                    return;
                }
                return;
            case 17:
                k52 k52Var = (k52) this.b;
                if (k52Var.T) {
                    k52Var.O.clear();
                    k52Var.Q.clear();
                    k52Var.R.clear();
                    k52Var.f();
                    return;
                }
                return;
            case 18:
                x72 x72Var = (x72) this.b;
                y72 y72Var = x72Var.Q;
                if (y72Var.V != null && !y72Var.W) {
                    int computeVerticalScrollOffset = y72Var.K.computeVerticalScrollOffset();
                    if (y72Var.K.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (x72Var.e() - x72Var.r) + x72Var.n) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    float max = Math.max(0.0f, (y72Var.Q - Math.max(0, computeVerticalScrollOffset - y72Var.getListTopPadding())) - bm.M(52.0f));
                    float max2 = Math.max(0.0f, ((y72Var.K.getMeasuredHeight() - (y72Var.Q - computeVerticalScrollOffset)) - y72Var.getListTopPadding()) - bm.M(84.0f));
                    float M = bm.M(32.0f);
                    if (max < M && computeVerticalScrollOffset > y72Var.getListTopPadding()) {
                        f6 = (-(1.0f - (max / M))) * bm.M(6.0f);
                    } else if (max2 < M) {
                        f6 = bm.M(6.0f) * (1.0f - (max2 / M));
                    } else {
                        f6 = 0.0f;
                    }
                    int i14 = (int) f6;
                    if (Math.abs(i14) > 0 && y72Var.K.canScrollVertically(i14) && (f6 <= 0.0f || !z3)) {
                        y72Var.Q += f6;
                        y72Var.K.scrollBy(0, i14);
                        x72Var.invalidate();
                    }
                    x72Var.M = true;
                    x72Var.postDelayed(this, 15L);
                    return;
                }
                return;
            case 19:
                x82 x82Var = (x82) this.b;
                p1 p1Var = x82Var.g1;
                f32 f32Var3 = x82Var.d;
                aq8 aq8Var = x82Var.s1;
                if (aq8Var != null) {
                    EditTextBoldCursor editField = aq8Var.getEditField();
                    if (!x82Var.T && editField != null && x82Var.S && !x82Var.q1 && !bm.D && !bm.E && f32Var3.m()) {
                        editField.requestFocus();
                        f32Var3.w(editField);
                        bm.r(p1Var);
                        bm.g3(p1Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                try {
                    ps2.n((ps2) this.b);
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
                di3 di3Var = (di3) this.b;
                di3Var.o0.onDismiss(di3Var.w0);
                return;
            case 23:
                bm.r(this);
                lp3 lp3Var = (lp3) this.b;
                if (lp3Var.r == 1 && lp3Var.s != null) {
                    Editable text = lp3Var.f.a.F0.getText();
                    if (text != null && text.toString().trim().length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (lp3Var.s.getRightMode() == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j5 = lp3Var.s0;
                    if (uptimeMillis2 - j5 >= 300) {
                        if (!z5) {
                            if (z4 && uptimeMillis2 - lp3Var.V > 1200 && uptimeMillis2 - lp3Var.r0 > 1200) {
                                lp3Var.s.setRightMode(2);
                                lp3Var.s0 = uptimeMillis2;
                            }
                        } else if (!z4 || lp3Var.V > j5) {
                            lp3Var.s.setRightMode(0);
                            lp3Var.s0 = uptimeMillis2;
                        }
                    }
                    bm.g3(this, 50L);
                    return;
                }
                return;
            case 24:
                op3 op3Var = (op3) this.b;
                op3Var.j1 = false;
                if (op3Var.isAttachedToWindow() && op3Var.getVisibility() == 0) {
                    op3Var.invalidate();
                    op3Var.j1 = true;
                    op3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                rq3 rq3Var = (rq3) this.b;
                TextView textView = rq3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    rq3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                pq3[] pq3VarArr2 = (pq3[]) editableText.getSpans(0, editableText.length(), pq3.class);
                int length = pq3VarArr2.length;
                int i15 = 0;
                boolean z12 = false;
                while (true) {
                    int i16 = 33;
                    if (i15 < length) {
                        pq3 pq3Var = pq3VarArr2[i15];
                        int spanStart = editableText.getSpanStart(pq3Var);
                        int spanEnd = editableText.getSpanEnd(pq3Var);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            z8 = z9;
                            i8 = length;
                            pq3VarArr = pq3VarArr2;
                            if (uptimeMillis3 < (Math.max(0, pq3Var.c - 1) * 22) + pq3Var.a + 320) {
                                editableText.setSpan(pq3Var, spanStart, spanEnd, 33);
                                z12 = z8;
                                i15++;
                                length = i8;
                                pq3VarArr2 = pq3VarArr;
                                z9 = z8;
                            }
                        } else {
                            pq3VarArr = pq3VarArr2;
                            z8 = z9;
                            i8 = length;
                        }
                        editableText.removeSpan(pq3Var);
                        i15++;
                        length = i8;
                        pq3VarArr2 = pq3VarArr;
                        z9 = z8;
                    } else {
                        boolean z13 = z9;
                        float f19 = 0.5f;
                        oq3[] oq3VarArr2 = (oq3[]) editableText.getSpans(0, editableText.length(), oq3.class);
                        int length2 = oq3VarArr2.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            oq3 oq3Var = oq3VarArr2[i17];
                            int spanStart2 = editableText.getSpanStart(oq3Var);
                            int spanEnd2 = editableText.getSpanEnd(oq3Var);
                            if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                i5 = i9;
                                if (j07.w((float) (uptimeMillis3 - oq3Var.a), 750.0f, 1.0f, 0.0f) >= 1.0f) {
                                    editableText.removeSpan(oq3Var);
                                    oq3VarArr = oq3VarArr2;
                                    i3 = length2;
                                    i4 = i17;
                                } else {
                                    long j6 = oq3Var.b;
                                    if (j6 <= 0) {
                                        j6 = oq3Var.a;
                                    }
                                    if (uptimeMillis3 >= j6 - 16) {
                                        if (!oq3Var.e) {
                                            oq3Var.e = z13;
                                            ep3 ep3Var = rq3Var.h;
                                            if (ep3Var != null) {
                                                lp3 lp3Var2 = ep3Var.b;
                                                float[] fArr4 = lp3Var2.E0;
                                                gn gnVar = lp3Var2.Z;
                                                if (gnVar != null && gnVar.c >= 0.2f && lp3Var2.u(fArr4) && (layout = lp3Var2.f.a.F0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                                    int lineForOffset = layout.getLineForOffset(spanStart2);
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                                    if (layout.getLineForOffset(spanEnd2) == lineForOffset) {
                                                        lineRight = layout.getPrimaryHorizontal(spanEnd2);
                                                    } else {
                                                        lineRight = layout.getLineRight(lineForOffset);
                                                    }
                                                    oq3VarArr = oq3VarArr2;
                                                    pp3 pp3Var = lp3Var2.x;
                                                    float f20 = primaryHorizontal + fArr4[i5];
                                                    i3 = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr4[1];
                                                    float max3 = Math.max(primaryHorizontal, lineRight) + fArr4[i5];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr4[1];
                                                    int i18 = ((int) (lp3Var2.R * 2.5f)) + 2;
                                                    Random random = pp3Var.t;
                                                    if (random.nextFloat() < f19) {
                                                        i7 = 1;
                                                    } else {
                                                        i7 = i5;
                                                    }
                                                    int i19 = i18 + i7;
                                                    int i20 = i5;
                                                    while (i20 < i19) {
                                                        pp3 pp3Var2 = pp3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f20) * random.nextFloat()) + f20;
                                                        float A = bh4.A(lineBottom, lineTop, js8.e(random, 0.85f, 0.15f), lineTop);
                                                        float M2 = bm.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        float f21 = lineTop;
                                                        double nextFloat = ((random.nextFloat() - f19) * 2.2f) - 1.5707963267948966d;
                                                        pp3Var2.j(max4, A, ((float) Math.cos(nextFloat)) * M2, ((float) Math.sin(nextFloat)) * M2, js8.e(random, 0.55f, 0.45f), js8.e(random, f19, 0.55f));
                                                        i20++;
                                                        lineTop = f21;
                                                        pp3Var = pp3Var2;
                                                        i17 = i17;
                                                        f19 = 0.5f;
                                                    }
                                                } else {
                                                    oq3VarArr = oq3VarArr2;
                                                    i3 = length2;
                                                }
                                                i4 = i17;
                                                i6 = 33;
                                                editableText.setSpan(oq3Var, spanStart2, spanEnd2, i6);
                                            }
                                        }
                                        oq3VarArr = oq3VarArr2;
                                        i3 = length2;
                                        i4 = i17;
                                        i6 = i16;
                                        editableText.setSpan(oq3Var, spanStart2, spanEnd2, i6);
                                    } else {
                                        oq3VarArr = oq3VarArr2;
                                        i3 = length2;
                                        i4 = i17;
                                    }
                                    z12 = true;
                                }
                            } else {
                                oq3VarArr = oq3VarArr2;
                                i3 = length2;
                                i4 = i17;
                                i5 = i9;
                                editableText.removeSpan(oq3Var);
                            }
                            i17 = i4 + 1;
                            i9 = i5;
                            oq3VarArr2 = oq3VarArr;
                            length2 = i3;
                            i16 = 33;
                            f19 = 0.5f;
                            z13 = true;
                        }
                        for (nq3 nq3Var : (nq3[]) editableText.getSpans(i9, editableText.length(), nq3.class)) {
                            if (nq3Var.a != 0) {
                                int spanStart3 = editableText.getSpanStart(nq3Var);
                                int spanEnd3 = editableText.getSpanEnd(nq3Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    long j7 = nq3Var.a;
                                    if (j7 == 0 || uptimeMillis3 < j7 + 300) {
                                        editableText.setSpan(nq3Var, spanStart3, spanEnd3, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(nq3Var);
                            }
                        }
                        qq3 qq3Var = rq3Var.j;
                        if (qq3Var != null && rq3Var.m > 0.0f && editableText.getSpanStart(qq3Var) >= 0) {
                            z6 = false;
                            editableText.setSpan(rq3Var.j, 0, editableText.length(), 18);
                            z7 = true;
                        } else {
                            z6 = false;
                            z7 = z12;
                        }
                        if (z7) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            rq3Var.g = z6;
                            return;
                        }
                    }
                }
                break;
            case 26:
                if (!((fr3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i21 = 0;
                    while (i21 < ((fr3) this.b).a.size()) {
                        er3 er3Var = (er3) ((fr3) this.b).a.get(i21);
                        if (er3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            er3Var.recycle();
                            ((fr3) this.b).a.remove(i21);
                            ((fr3) this.b).e--;
                            i21--;
                        }
                        i21++;
                    }
                }
                if (((fr3) this.b).a.isEmpty() && ((fr3) this.b).c.isEmpty()) {
                    ((fr3) this.b).h = false;
                    return;
                }
                Utilities.e.c(this, 30000L);
                ((fr3) this.b).h = true;
                return;
            case 27:
                ws3 ws3Var = (ws3) this.b;
                ws3Var.J.clear();
                ws3Var.getNotificationCenter().k(310, new Object[0]);
                return;
            case 28:
                xn xnVar = (xn) this.b;
                xnVar.a(true);
                xnVar.invalidateSelf();
                return;
            default:
                gu3 gu3Var2 = (gu3) this.b;
                gu3Var2.x = null;
                gu3Var2.drawableStateChanged();
                return;
        }
    }
}
