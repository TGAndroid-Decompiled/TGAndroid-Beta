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
        jd6 jd6Var;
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
        dr3[] dr3VarArr;
        boolean z6;
        boolean z7;
        er3[] er3VarArr;
        int i3;
        int i4;
        int i5;
        int i6;
        Layout layout;
        float lineRight;
        int i7;
        fr3[] fr3VarArr;
        boolean z8;
        int i8;
        boolean z9 = true;
        int i9 = 0;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.b;
                jd6 jd6Var2 = t1Var.x;
                if (jd6Var2 != null) {
                    CharacterStyle characterStyle = jd6Var2.i;
                    if (characterStyle instanceof oic) {
                        obj = ((oic) characterStyle).getURL();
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
                        jd6Var = null;
                        vy0 g = ss9.g(1, null, t1Var.getContext(), false);
                        g.O = str;
                        g.P = false;
                        CharSequence[] charSequenceArr = {ki6.M0(2131747459, null), ki6.M0(2131751726, null)};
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
                                            zu2.u(null, 2131743223, m41.b0(eVar), 2131623994, 36);
                                        } else if (!str2.startsWith("#") && !str2.startsWith("$")) {
                                            zu2.u(null, 2131748639, m41.b0(eVar), 2131623994, 36);
                                        } else {
                                            zu2.u(null, 2131749083, m41.b0(eVar), 2131623994, 36);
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
                        jd6Var = null;
                    }
                    t1Var.x = jd6Var;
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
                        b32 b32Var = (b32) hzVar;
                        b32Var.p1.setTranslationX(0.0f);
                        b32Var.d.setTranslationY(b32Var.d.getMeasuredHeight());
                        AnimatorSet animatorSet = new AnimatorSet();
                        b32Var.S3 = animatorSet;
                        h22 h22Var = b32Var.Q3;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(b32Var, h22Var, 0.0f, 400.0f));
                        b32Var.S3.setDuration(400L);
                        b32Var.S3.setStartDelay(20L);
                        Float valueOf = Float.valueOf(0.0f);
                        h22Var.getClass();
                        h22Var.a(b32Var, valueOf);
                        b32Var.S3.start();
                        pza pzaVar = b32Var.R3;
                        if (pzaVar != null) {
                            pzaVar.d();
                        }
                        pza pzaVar2 = new pza((Object) b32Var.d, (to4) pza.p, 0.0f);
                        b32Var.R3 = pzaVar2;
                        qza qzaVar = pzaVar2.m;
                        if (b32Var.I0) {
                            f = 0.86f;
                        } else {
                            f = 0.75f;
                        }
                        qzaVar.a(f);
                        b32Var.R3.m.b(350.0f);
                        b32Var.R3.h();
                        b32Var.E = (byte) 1;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        b32Var.y = animatorSet2;
                        ba baVar = b32Var.f;
                        ro roVar = to.d;
                        if (b32Var.h) {
                            i = b32Var.n;
                        } else {
                            i = 0;
                        }
                        animatorSet2.playTogether(ObjectAnimator.ofInt(baVar, roVar, i));
                        b32Var.y.setDuration(400L);
                        b32Var.y.setStartDelay(20L);
                        b32Var.y.setInterpolator(b32Var.F);
                        qo qoVar = new qo((int[]) null);
                        b32Var.T3 = new ip1(b32Var, qoVar, b32Var.x, (byte) 11);
                        b32Var.R3.a(new qx0(b32Var, (byte) 4));
                        b32Var.y.addListener(new bz(b32Var, (byte) 2));
                        qoVar.d();
                        uv7.e().k(101, 512);
                        b32Var.y.start();
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        b32Var.H();
                        b32Var.b.invalidate();
                        ofFloat.addUpdateListener(new f12(b32Var, (byte) 1));
                        ofFloat.setStartDelay(25L);
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(f73.f);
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
                            p30Var.N0();
                        } else if (p30Var.w2 == 1) {
                            bm.r(p30Var.D2);
                            p30Var.A2 = 0L;
                        }
                        MediaController.y().k0(true, 4.0f);
                        bm.g3(this, 2000L);
                        return;
                    } else if (i10 == 2) {
                        MediaController.y().k0(true, 7.0f);
                        bm.g3(this, 2000L);
                        return;
                    } else {
                        MediaController.y().k0(true, 13.0f);
                        return;
                    }
                }
                return;
            case 5:
                p30 p30Var2 = (p30) this.b;
                xpc xpcVar = MediaController.y().j0;
                if (xpcVar == null) {
                    U = 0;
                } else {
                    U = xpcVar.U();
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
                    db7 db7Var = MediaController.y().v0;
                    if (db7Var != null && db7Var.K3()) {
                        if (!MediaController.y().G()) {
                            MediaController.y().v0.b0 = p30Var2.x2;
                        }
                        p30Var2.R0(db7Var, false);
                    }
                    if (p30Var2.w2 == 1 && p30Var2.y2 > 0 && MediaController.y().G()) {
                        if (j4 > 200 || p30Var2.x2 == 0.0f) {
                            p30Var2.A2 = currentTimeMillis;
                            MediaController.y().f0(MediaController.y().v0, f9);
                        }
                        if (p30Var2.y2 > 0 && p30Var2.x2 > 0.0f) {
                            bm.g3(p30Var2.D2, 16L);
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
                eVar.P = new wo6();
                eVar.Q = new ArrayList();
                eVar.y = (byte) 1;
                eVar.H = false;
                f80 f80Var = (f80) this.b;
                eVar.T = f80Var.a0();
                eVar.n = new m0(this, (byte) 25);
                f80Var.presentFragment((e) eVar);
                return;
            case 7:
                pe6 pe6Var = (pe6) this.b;
                vu3 vu3Var = pe6Var.c;
                y80 y80Var = pe6Var.a;
                if (pe6Var.E) {
                    if (pe6Var.x) {
                        pe6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        y80Var.d = currentAnimationTimeMillis;
                        y80Var.f = -1L;
                        y80Var.e = currentAnimationTimeMillis;
                        y80Var.g = 0.5f;
                    }
                    if ((y80Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > y80Var.f + y80Var.h) || !pe6Var.e()) {
                        pe6Var.E = false;
                        return;
                    }
                    if (pe6Var.y) {
                        pe6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        vu3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (y80Var.e != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a = y80Var.a(currentAnimationTimeMillis2);
                        y80Var.e = currentAnimationTimeMillis2;
                        pe6Var.G.scrollListBy((int) (((float) (currentAnimationTimeMillis2 - y80Var.e)) * ((a * 4.0f) + ((-4.0f) * a * a)) * y80Var.c));
                        WeakHashMap weakHashMap = vrc.a;
                        vu3Var.postOnAnimation(this);
                        return;
                    }
                    lm4.j("Cannot compute scroll delta before calling start()");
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
                for (Thread thread : ol0.w.keySet()) {
                    if (!thread.isAlive()) {
                        ol0.w.remove(thread);
                    }
                }
                if (!ol0.w.isEmpty()) {
                    bm.g3(((ol0) this.b).p, 5000L);
                    return;
                } else {
                    ol0.x = false;
                    return;
                }
            case 10:
                vy0 vy0Var = (vy0) this.b;
                if (vy0Var.G == this && !(z2 = vy0Var.I)) {
                    vy0Var.G = null;
                    f73 f73Var = vy0Var.j0;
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
                        ro roVar2 = to.d;
                        if (vy0Var.n0) {
                            i2 = vy0Var.o0;
                        } else {
                            i2 = 0;
                        }
                        arrayList.add(ObjectAnimator.ofInt(scVar, roVar2, i2));
                        arrayList.add(vy0Var.A0);
                        vy0Var.z(arrayList, true);
                        vy0Var.y0.playTogether(arrayList);
                        boolean z11 = vy0Var.T0;
                        AnimatorSet animatorSet3 = vy0Var.y0;
                        if (z11) {
                            animatorSet3.setDuration(250L);
                            vy0Var.y0.setInterpolator(f73.f);
                        } else {
                            animatorSet3.setDuration(vy0Var.i0);
                            vy0Var.y0.setInterpolator(f73Var);
                        }
                        AnimatorSet animatorSet4 = vy0Var.y0;
                        if (vy0Var.y) {
                            j2 = 0;
                        } else {
                            j2 = 20;
                        }
                        animatorSet4.setStartDelay(j2);
                        vy0Var.y0.setInterpolator(f73Var);
                        vy0Var.K0.d();
                        vy0Var.y0.addListener(new oy0(vy0Var, (byte) 0));
                        if (vy0Var.J0) {
                            uv7.e().k(101, 512);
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
                            cg4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (o21.a) {
                        cg4.b("didn't pass lock check");
                    }
                    bubbleActivity.Z = null;
                    return;
                }
                return;
            case 12:
                zb1 zb1Var = (zb1) this.b;
                CameraView cameraView = zb1Var.d;
                if (cameraView != null && !zb1Var.P && cameraView.getCameraSession() != null) {
                    zb1Var.f.post(new ct0(this, (byte) 19));
                    return;
                }
                return;
            case 13:
                nc1 nc1Var = (nc1) this.b;
                nc1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                nc1Var.f.performHapticFeedback(0);
                Runnable runnable = nc1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                td1 td1Var = (td1) this.b;
                yd1 yd1Var = td1Var.f;
                if (yd1Var != null && td1Var.e != null) {
                    float[] fArr2 = td1Var.h;
                    float[] fArr3 = td1Var.g;
                    float width = yd1Var.getWidth();
                    float height = yd1Var.getHeight();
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
                        td1Var.d(yd1Var, f4, f5);
                        f11 = Math.min(f11, fArr3[1]);
                        f10 = Math.max(f10, fArr3[1]);
                    }
                    float f12 = width / 2.0f;
                    float f13 = height / 2.0f;
                    float d = td1Var.d(yd1Var, f12, f13);
                    float f14 = fArr3[1];
                    float d2 = td1Var.d(yd1Var, width, f13) - d;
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
                    td1.g(yd1Var, fArr);
                    od1 od1Var = td1Var.e;
                    float degrees = (float) Math.toDegrees(Math.atan2(f15, d2));
                    TextPaint paint = yd1Var.getEditText().getPaint();
                    int currentTextColor = yd1Var.getEditText().getCurrentTextColor();
                    float f16 = fArr[0];
                    float f17 = fArr[1];
                    float f18 = fArr[2];
                    if (yd1Var.getEditText().getLayout() != null) {
                        alignment = yd1Var.getEditText().getLayout().getAlignment();
                    } else {
                        alignment = null;
                    }
                    od1Var.d(d, f14, f11, f3, degrees, hypot, paint, currentTextColor, f16, f17, f18, alignment);
                    ViewParent parent = yd1Var.getParent();
                    od1 od1Var2 = td1Var.e;
                    if (parent == null) {
                        od1Var2.e(null, null);
                    } else {
                        od1Var2.e(yd1Var.x(-1), yd1Var.x(1));
                    }
                    td1Var.e.postOnAnimation(this);
                    return;
                }
                return;
            case 15:
                yd1 yd1Var2 = (yd1) this.b;
                if (yd1Var2.isAttachedToWindow()) {
                    yd1Var2.z();
                    yd1Var2.postOnAnimation(this);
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
                    float max = Math.max(0.0f, (v72Var.Q - Math.max(0, computeVerticalScrollOffset - v72Var.getListTopPadding())) - bm.M(52.0f));
                    float max2 = Math.max(0.0f, ((v72Var.K.getMeasuredHeight() - (v72Var.Q - computeVerticalScrollOffset)) - v72Var.getListTopPadding()) - bm.M(84.0f));
                    float M = bm.M(32.0f);
                    if (max < M && computeVerticalScrollOffset > v72Var.getListTopPadding()) {
                        f6 = (-(1.0f - (max / M))) * bm.M(6.0f);
                    } else if (max2 < M) {
                        f6 = bm.M(6.0f) * (1.0f - (max2 / M));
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
                wq8 wq8Var = v82Var.s1;
                if (wq8Var != null) {
                    EditTextBoldCursor editField = wq8Var.getEditField();
                    if (!v82Var.T && editField != null && v82Var.S && !v82Var.q1 && !bm.D && !bm.E && b32Var3.m()) {
                        editField.requestFocus();
                        b32Var3.w(editField);
                        bm.r(p1Var);
                        bm.g3(p1Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                try {
                    super/*android.app.Activity*/.onBackPressed();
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
                pi3 pi3Var = (pi3) this.b;
                pi3Var.o0.onDismiss(pi3Var.w0);
                return;
            case 23:
                bm.r(this);
                zp3 zp3Var = (zp3) this.b;
                if (zp3Var.r == 1 && zp3Var.s != null) {
                    Editable text = zp3Var.f.a.F0.getText();
                    if (text != null && text.toString().trim().length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (zp3Var.s.getRightMode() == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j5 = zp3Var.s0;
                    if (uptimeMillis2 - j5 >= 300) {
                        if (!z5) {
                            if (z4 && uptimeMillis2 - zp3Var.V > 1200 && uptimeMillis2 - zp3Var.r0 > 1200) {
                                zp3Var.s.setRightMode(2);
                                zp3Var.s0 = uptimeMillis2;
                            }
                        } else if (!z4 || zp3Var.V > j5) {
                            zp3Var.s.setRightMode(0);
                            zp3Var.s0 = uptimeMillis2;
                        }
                    }
                    bm.g3(this, 50L);
                    return;
                }
                return;
            case 24:
                cq3 cq3Var = (cq3) this.b;
                cq3Var.j1 = false;
                if (cq3Var.isAttachedToWindow() && cq3Var.getVisibility() == 0) {
                    cq3Var.invalidate();
                    cq3Var.j1 = true;
                    cq3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                hr3 hr3Var = (hr3) this.b;
                TextView textView = hr3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    hr3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                fr3[] fr3VarArr2 = (fr3[]) editableText.getSpans(0, editableText.length(), fr3.class);
                int length = fr3VarArr2.length;
                int i15 = 0;
                boolean z12 = false;
                while (true) {
                    int i16 = 33;
                    if (i15 < length) {
                        fr3 fr3Var = fr3VarArr2[i15];
                        int spanStart = editableText.getSpanStart(fr3Var);
                        int spanEnd = editableText.getSpanEnd(fr3Var);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            z8 = z9;
                            i8 = length;
                            fr3VarArr = fr3VarArr2;
                            if (uptimeMillis3 < (Math.max(0, fr3Var.c - 1) * 22) + fr3Var.a + 320) {
                                editableText.setSpan(fr3Var, spanStart, spanEnd, 33);
                                z12 = z8;
                                i15++;
                                length = i8;
                                fr3VarArr2 = fr3VarArr;
                                z9 = z8;
                            }
                        } else {
                            fr3VarArr = fr3VarArr2;
                            z8 = z9;
                            i8 = length;
                        }
                        editableText.removeSpan(fr3Var);
                        i15++;
                        length = i8;
                        fr3VarArr2 = fr3VarArr;
                        z9 = z8;
                    } else {
                        boolean z13 = z9;
                        float f19 = 0.5f;
                        er3[] er3VarArr2 = (er3[]) editableText.getSpans(0, editableText.length(), er3.class);
                        int length2 = er3VarArr2.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            er3 er3Var = er3VarArr2[i17];
                            int spanStart2 = editableText.getSpanStart(er3Var);
                            int spanEnd2 = editableText.getSpanEnd(er3Var);
                            if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                i5 = i9;
                                if (g37.d((float) (uptimeMillis3 - er3Var.a), 750.0f, 1.0f, 0.0f) >= 1.0f) {
                                    editableText.removeSpan(er3Var);
                                    er3VarArr = er3VarArr2;
                                    i3 = length2;
                                    i4 = i17;
                                } else {
                                    long j6 = er3Var.b;
                                    if (j6 <= 0) {
                                        j6 = er3Var.a;
                                    }
                                    if (uptimeMillis3 >= j6 - 16) {
                                        if (!er3Var.e) {
                                            er3Var.e = z13;
                                            sp3 sp3Var = hr3Var.h;
                                            if (sp3Var != null) {
                                                zp3 zp3Var2 = sp3Var.b;
                                                float[] fArr4 = zp3Var2.E0;
                                                gn gnVar = zp3Var2.Z;
                                                if (gnVar != null && gnVar.c >= 0.2f && zp3Var2.u(fArr4) && (layout = zp3Var2.f.a.F0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                                    int lineForOffset = layout.getLineForOffset(spanStart2);
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                                    if (layout.getLineForOffset(spanEnd2) == lineForOffset) {
                                                        lineRight = layout.getPrimaryHorizontal(spanEnd2);
                                                    } else {
                                                        lineRight = layout.getLineRight(lineForOffset);
                                                    }
                                                    er3VarArr = er3VarArr2;
                                                    dq3 dq3Var = zp3Var2.x;
                                                    float f20 = primaryHorizontal + fArr4[i5];
                                                    i3 = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr4[1];
                                                    float max3 = Math.max(primaryHorizontal, lineRight) + fArr4[i5];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr4[1];
                                                    int i18 = ((int) (zp3Var2.R * 2.5f)) + 2;
                                                    Random random = dq3Var.t;
                                                    if (random.nextFloat() < f19) {
                                                        i7 = 1;
                                                    } else {
                                                        i7 = i5;
                                                    }
                                                    int i19 = i18 + i7;
                                                    int i20 = i5;
                                                    while (i20 < i19) {
                                                        dq3 dq3Var2 = dq3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f20) * random.nextFloat()) + f20;
                                                        float z14 = jo4.z(lineBottom, lineTop, ft8.e(random, 0.85f, 0.15f), lineTop);
                                                        float M2 = bm.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        float f21 = lineTop;
                                                        double nextFloat = ((random.nextFloat() - f19) * 2.2f) - 1.5707963267948966d;
                                                        dq3Var2.j(max4, z14, ((float) Math.cos(nextFloat)) * M2, ((float) Math.sin(nextFloat)) * M2, ft8.e(random, 0.55f, 0.45f), ft8.e(random, f19, 0.55f));
                                                        i20++;
                                                        lineTop = f21;
                                                        dq3Var = dq3Var2;
                                                        i17 = i17;
                                                        f19 = 0.5f;
                                                    }
                                                } else {
                                                    er3VarArr = er3VarArr2;
                                                    i3 = length2;
                                                }
                                                i4 = i17;
                                                i6 = 33;
                                                editableText.setSpan(er3Var, spanStart2, spanEnd2, i6);
                                            }
                                        }
                                        er3VarArr = er3VarArr2;
                                        i3 = length2;
                                        i4 = i17;
                                        i6 = i16;
                                        editableText.setSpan(er3Var, spanStart2, spanEnd2, i6);
                                    } else {
                                        er3VarArr = er3VarArr2;
                                        i3 = length2;
                                        i4 = i17;
                                    }
                                    z12 = true;
                                }
                            } else {
                                er3VarArr = er3VarArr2;
                                i3 = length2;
                                i4 = i17;
                                i5 = i9;
                                editableText.removeSpan(er3Var);
                            }
                            i17 = i4 + 1;
                            i9 = i5;
                            er3VarArr2 = er3VarArr;
                            length2 = i3;
                            i16 = 33;
                            f19 = 0.5f;
                            z13 = true;
                        }
                        for (dr3 dr3Var : (dr3[]) editableText.getSpans(i9, editableText.length(), dr3.class)) {
                            if (dr3Var.a != 0) {
                                int spanStart3 = editableText.getSpanStart(dr3Var);
                                int spanEnd3 = editableText.getSpanEnd(dr3Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    long j7 = dr3Var.a;
                                    if (j7 == 0 || uptimeMillis3 < j7 + 300) {
                                        editableText.setSpan(dr3Var, spanStart3, spanEnd3, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(dr3Var);
                            }
                        }
                        gr3 gr3Var = hr3Var.j;
                        if (gr3Var != null && hr3Var.m > 0.0f && editableText.getSpanStart(gr3Var) >= 0) {
                            z6 = false;
                            editableText.setSpan(hr3Var.j, 0, editableText.length(), 18);
                            z7 = true;
                        } else {
                            z6 = false;
                            z7 = z12;
                        }
                        if (z7) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            hr3Var.g = z6;
                            return;
                        }
                    }
                }
                break;
            case 26:
                if (!((vr3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i21 = 0;
                    while (i21 < ((vr3) this.b).a.size()) {
                        ur3 ur3Var = (ur3) ((vr3) this.b).a.get(i21);
                        if (ur3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            ur3Var.recycle();
                            ((vr3) this.b).a.remove(i21);
                            ((vr3) this.b).e--;
                            i21--;
                        }
                        i21++;
                    }
                }
                if (((vr3) this.b).a.isEmpty() && ((vr3) this.b).c.isEmpty()) {
                    ((vr3) this.b).h = false;
                    return;
                }
                Utilities.e.c(this, 30000L);
                ((vr3) this.b).h = true;
                return;
            case 27:
                lt3 lt3Var = (lt3) this.b;
                lt3Var.J.clear();
                lt3Var.getNotificationCenter().k(310, new Object[0]);
                return;
            case 28:
                xn xnVar = (xn) this.b;
                xnVar.a(true);
                xnVar.invalidateSelf();
                return;
            default:
                vu3 vu3Var2 = (vu3) this.b;
                vu3Var2.x = null;
                vu3Var2.drawableStateChanged();
                return;
        }
    }
}
