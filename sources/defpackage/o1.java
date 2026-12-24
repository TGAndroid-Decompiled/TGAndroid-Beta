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
        wj6 wj6Var;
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
        yu3[] yu3VarArr;
        boolean z6;
        boolean z7;
        zu3[] zu3VarArr;
        int i3;
        int i4;
        int i5;
        int i6;
        Layout layout;
        float lineRight;
        int i7;
        av3[] av3VarArr;
        boolean z8;
        int i8;
        boolean z9 = true;
        int i9 = 0;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.b;
                wj6 wj6Var2 = s1Var.x;
                if (wj6Var2 != null) {
                    CharacterStyle characterStyle = wj6Var2.i;
                    if (characterStyle instanceof ltc) {
                        obj = ((ltc) characterStyle).getURL();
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
                        wj6Var = null;
                        i01 h = dg9.h(1, null, s1Var.getContext(), false);
                        h.R = str;
                        h.S = false;
                        CharSequence[] charSequenceArr = {xo6.M0(2131747379, null), xo6.M0(2131751690, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                            @Override
                            public final void onClick(DialogInterface dialogInterface, int i10) {
                                s1 s1Var2 = (s1) o1.this.b;
                                e eVar = s1Var2.L;
                                if (i10 == 0) {
                                    s1Var2.d(clickableSpan, staticLayout, f7);
                                } else if (i10 == 1) {
                                    String str2 = str;
                                    cn.g(str2);
                                    if (cn.G3()) {
                                        if (str2.startsWith("@")) {
                                            ax2.v(null, 2131743111, d61.b0(eVar), 2131623994, 36);
                                        } else if (!str2.startsWith("#") && !str2.startsWith("$")) {
                                            ax2.v(null, 2131748557, d61.b0(eVar), 2131623994, 36);
                                        } else {
                                            ax2.v(null, 2131749001, d61.b0(eVar), 2131623994, 36);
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
                        wj6Var = null;
                    }
                    s1Var.x = wj6Var;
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
                o00 o00Var = (o00) this.b;
                if (o00Var.R == this && !(z = o00Var.Q)) {
                    o00Var.R = null;
                    if (!o00Var.W.a) {
                        o00Var.S = true;
                        return;
                    } else if (!z) {
                        o00Var.d.setVisibility(0);
                        a52 a52Var = (a52) o00Var;
                        a52Var.s1.setTranslationX(0.0f);
                        a52Var.d.setTranslationY(a52Var.d.getMeasuredHeight());
                        AnimatorSet animatorSet = new AnimatorSet();
                        a52Var.V3 = animatorSet;
                        g42 g42Var = a52Var.T3;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(a52Var, g42Var, 0.0f, 400.0f));
                        a52Var.V3.setDuration(400L);
                        a52Var.V3.setStartDelay(20L);
                        Float valueOf = Float.valueOf(0.0f);
                        g42Var.getClass();
                        g42Var.a(a52Var, valueOf);
                        a52Var.V3.start();
                        g9b g9bVar = a52Var.U3;
                        if (g9bVar != null) {
                            g9bVar.d();
                        }
                        g9b g9bVar2 = new g9b((Object) a52Var.d, (rt4) g9b.p, 0.0f);
                        a52Var.U3 = g9bVar2;
                        h9b h9bVar = g9bVar2.m;
                        if (a52Var.L0) {
                            f = 0.86f;
                        } else {
                            f = 0.75f;
                        }
                        h9bVar.a(f);
                        a52Var.U3.m.b(350.0f);
                        a52Var.U3.h();
                        a52Var.H = (byte) 1;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        a52Var.y = animatorSet2;
                        ba baVar = a52Var.f;
                        sp spVar = up.d;
                        if (a52Var.h) {
                            i = a52Var.n;
                        } else {
                            i = 0;
                        }
                        animatorSet2.playTogether(ObjectAnimator.ofInt(baVar, spVar, i));
                        a52Var.y.setDuration(400L);
                        a52Var.y.setStartDelay(20L);
                        a52Var.y.setInterpolator(a52Var.I);
                        rp rpVar = new rp((int[]) null);
                        a52Var.W3 = new jr1(a52Var, rpVar, a52Var.x, (byte) 11);
                        a52Var.U3.a(new dz0(a52Var, (byte) 4));
                        a52Var.y.addListener(new i00(a52Var, (byte) 2));
                        rpVar.d();
                        j38.e().k(101, 512);
                        a52Var.y.start();
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        a52Var.G();
                        a52Var.b.invalidate();
                        ofFloat.addUpdateListener(new e32(a52Var, (byte) 1));
                        ofFloat.setStartDelay(25L);
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(m93.f);
                        ofFloat.start();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                g40 g40Var = (g40) this.b;
                a50 a50Var = g40Var.H;
                if (MediaController.x().y0 != null) {
                    int i10 = a50Var.B2 + 1;
                    a50Var.B2 = i10;
                    if (i10 == 1) {
                        g40Var.w = true;
                        a50Var.z2 = 1;
                        if (MediaController.x().G()) {
                            a50Var.O0();
                        } else if (a50Var.z2 == 1) {
                            cn.r(a50Var.G2);
                            a50Var.D2 = 0L;
                        }
                        MediaController.x().k0(true, 4.0f);
                        cn.h3(this, 2000L);
                        return;
                    } else if (i10 == 2) {
                        MediaController.x().k0(true, 7.0f);
                        cn.h3(this, 2000L);
                        return;
                    } else {
                        MediaController.x().k0(true, 13.0f);
                        return;
                    }
                }
                return;
            case 5:
                a50 a50Var2 = (a50) this.b;
                m2d m2dVar = MediaController.x().m0;
                if (m2dVar == null) {
                    U = 0;
                } else {
                    U = m2dVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f8 = a50Var2.A2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = currentTimeMillis - a50Var2.C2;
                    a50Var2.C2 = currentTimeMillis;
                    long j4 = currentTimeMillis - a50Var2.D2;
                    int i11 = a50Var2.B2;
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
                    a50Var2.A2 = f9;
                    fi7 fi7Var = MediaController.x().y0;
                    if (fi7Var != null && fi7Var.U3()) {
                        if (!MediaController.x().G()) {
                            MediaController.x().y0.b0 = a50Var2.A2;
                        }
                        a50Var2.S0(fi7Var, false);
                    }
                    if (a50Var2.z2 == 1 && a50Var2.B2 > 0 && MediaController.x().G()) {
                        if (j4 > 200 || a50Var2.A2 == 0.0f) {
                            a50Var2.D2 = currentTimeMillis;
                            MediaController.x().f0(MediaController.x().y0, f9);
                        }
                        if (a50Var2.B2 > 0 && a50Var2.A2 > 0.0f) {
                            cn.h3(a50Var2.G2, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                a50Var2.C2 = System.currentTimeMillis();
                return;
            case 6:
                ?? eVar = new e(null);
                eVar.S = new mv6();
                eVar.T = new ArrayList();
                eVar.y = (byte) 1;
                eVar.K = false;
                q90 q90Var = (q90) this.b;
                eVar.W = q90Var.g0();
                eVar.n = new l0(this, (byte) 27);
                q90Var.presentFragment((e) eVar);
                return;
            case 7:
                cl6 cl6Var = (cl6) this.b;
                ry3 ry3Var = cl6Var.c;
                ja0 ja0Var = cl6Var.a;
                if (cl6Var.H) {
                    if (cl6Var.x) {
                        cl6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        ja0Var.d = currentAnimationTimeMillis;
                        ja0Var.f = -1L;
                        ja0Var.e = currentAnimationTimeMillis;
                        ja0Var.g = 0.5f;
                    }
                    if ((ja0Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > ja0Var.f + ja0Var.h) || !cl6Var.e()) {
                        cl6Var.H = false;
                        return;
                    }
                    if (cl6Var.y) {
                        cl6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        ry3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (ja0Var.e != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a = ja0Var.a(currentAnimationTimeMillis2);
                        ja0Var.e = currentAnimationTimeMillis2;
                        cl6Var.J.scrollListBy((int) (((float) (currentAnimationTimeMillis2 - ja0Var.e)) * ((a * 4.0f) + ((-4.0f) * a * a)) * ja0Var.c));
                        WeakHashMap weakHashMap = m4d.a;
                        ry3Var.postOnAnimation(this);
                        return;
                    }
                    jr4.h("Cannot compute scroll delta before calling start()");
                    return;
                }
                return;
            case 8:
                di0 di0Var = (di0) this.b;
                bi0 bi0Var = di0Var.b;
                if (bi0Var == null) {
                    bi0Var = new bi0(di0Var, (byte) 0);
                    di0Var.b = bi0Var;
                }
                int i12 = di0Var.c + 1;
                di0Var.c = i12;
                bi0Var.b = i12;
                di0Var.postDelayed(bi0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 9:
                for (Thread thread : fn0.w.keySet()) {
                    if (!thread.isAlive()) {
                        fn0.w.remove(thread);
                    }
                }
                if (!fn0.w.isEmpty()) {
                    cn.h3(((fn0) this.b).p, 5000L);
                    return;
                } else {
                    fn0.x = false;
                    return;
                }
            case 10:
                i01 i01Var = (i01) this.b;
                if (i01Var.J == this && !(z2 = i01Var.L)) {
                    i01Var.J = null;
                    m93 m93Var = i01Var.m0;
                    if (!z2) {
                        i01Var.b.setVisibility(0);
                        i01Var.f0();
                        if (i01Var.M) {
                            i01Var.c.setLayerType(2, null);
                        }
                        boolean z10 = i01Var.W0;
                        ViewGroup viewGroup = i01Var.b;
                        if (z10) {
                            viewGroup.setTranslationX(cn.M(48.0f));
                            i01Var.b.setAlpha(0.0f);
                            i01Var.b.setTranslationY(0.0f);
                        } else {
                            viewGroup.setTranslationY(Math.max(0, Math.min(cn.n, i01Var.J())) + cn.M(10.0f) + i01Var.L() + i01Var.e);
                        }
                        i01Var.b0();
                        i01Var.C0 = (byte) 1;
                        ValueAnimator valueAnimator2 = i01Var.D0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(i01Var.E0, 1.0f);
                        i01Var.D0 = ofFloat2;
                        ofFloat2.addUpdateListener(new wz0(i01Var, (byte) 0));
                        i01Var.B0 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(i01Var.b, View.TRANSLATION_X, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(i01Var.b, View.ALPHA, 1.0f));
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(i01Var.b, View.TRANSLATION_Y, 0.0f);
                        ofFloat3.addUpdateListener(new wz0(i01Var, (byte) 1));
                        arrayList.add(ofFloat3);
                        ud udVar = i01Var.b0;
                        sp spVar2 = up.d;
                        if (i01Var.q0) {
                            i2 = i01Var.r0;
                        } else {
                            i2 = 0;
                        }
                        arrayList.add(ObjectAnimator.ofInt(udVar, spVar2, i2));
                        arrayList.add(i01Var.D0);
                        i01Var.z(arrayList, true);
                        i01Var.B0.playTogether(arrayList);
                        boolean z11 = i01Var.W0;
                        AnimatorSet animatorSet3 = i01Var.B0;
                        if (z11) {
                            animatorSet3.setDuration(250L);
                            i01Var.B0.setInterpolator(m93.f);
                        } else {
                            animatorSet3.setDuration(i01Var.l0);
                            i01Var.B0.setInterpolator(m93Var);
                        }
                        AnimatorSet animatorSet4 = i01Var.B0;
                        if (i01Var.y) {
                            j2 = 0;
                        } else {
                            j2 = 20;
                        }
                        animatorSet4.setStartDelay(j2);
                        i01Var.B0.setInterpolator(m93Var);
                        i01Var.N0.d();
                        i01Var.B0.addListener(new b01(i01Var, (byte) 0));
                        if (i01Var.M0) {
                            j38.e().k(101, 512);
                        }
                        i01Var.B0.start();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.c0 == this) {
                    if (cn.r2(true)) {
                        if (g41.a) {
                            tk4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (g41.a) {
                        tk4.b("didn't pass lock check");
                    }
                    bubbleActivity.c0 = null;
                    return;
                }
                return;
            case 12:
                pd1 pd1Var = (pd1) this.b;
                CameraView cameraView = pd1Var.d;
                if (cameraView != null && !pd1Var.S && cameraView.getCameraSession() != null) {
                    pd1Var.f.post(new qu0(this, (byte) 20));
                    return;
                }
                return;
            case 13:
                de1 de1Var = (de1) this.b;
                de1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                de1Var.f.performHapticFeedback(0);
                Runnable runnable = de1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                kf1 kf1Var = (kf1) this.b;
                pf1 pf1Var = kf1Var.f;
                if (pf1Var != null && kf1Var.e != null) {
                    float[] fArr2 = kf1Var.h;
                    float[] fArr3 = kf1Var.g;
                    float width = pf1Var.getWidth();
                    float height = pf1Var.getHeight();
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
                        kf1Var.d(pf1Var, f4, f5);
                        f11 = Math.min(f11, fArr3[1]);
                        f10 = Math.max(f10, fArr3[1]);
                    }
                    float f12 = width / 2.0f;
                    float f13 = height / 2.0f;
                    float d = kf1Var.d(pf1Var, f12, f13);
                    float f14 = fArr3[1];
                    float d2 = kf1Var.d(pf1Var, width, f13) - d;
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
                    kf1.g(pf1Var, fArr);
                    ff1 ff1Var = kf1Var.e;
                    float degrees = (float) Math.toDegrees(Math.atan2(f15, d2));
                    TextPaint paint = pf1Var.getEditText().getPaint();
                    int currentTextColor = pf1Var.getEditText().getCurrentTextColor();
                    float f16 = fArr[0];
                    float f17 = fArr[1];
                    float f18 = fArr[2];
                    if (pf1Var.getEditText().getLayout() != null) {
                        alignment = pf1Var.getEditText().getLayout().getAlignment();
                    } else {
                        alignment = null;
                    }
                    ff1Var.d(d, f14, f11, f3, degrees, hypot, paint, currentTextColor, f16, f17, f18, alignment);
                    ViewParent parent = pf1Var.getParent();
                    ff1 ff1Var2 = kf1Var.e;
                    if (parent == null) {
                        ff1Var2.e(null, null);
                    } else {
                        ff1Var2.e(pf1Var.x(-1), pf1Var.x(1));
                    }
                    kf1Var.e.postOnAnimation(this);
                    return;
                }
                return;
            case 15:
                pf1 pf1Var2 = (pf1) this.b;
                if (pf1Var2.isAttachedToWindow()) {
                    pf1Var2.z();
                    pf1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                a52 a52Var2 = (a52) this.b;
                if (a52Var2.F4 == this) {
                    a52Var2.F4 = null;
                    a52Var2.P0();
                    return;
                }
                return;
            case 17:
                f72 f72Var = (f72) this.b;
                if (f72Var.W) {
                    f72Var.R.clear();
                    f72Var.T.clear();
                    f72Var.U.clear();
                    f72Var.f();
                    return;
                }
                return;
            case 18:
                u92 u92Var = (u92) this.b;
                v92 v92Var = u92Var.T;
                if (v92Var.b0 != null && !v92Var.c0) {
                    int computeVerticalScrollOffset = v92Var.N.computeVerticalScrollOffset();
                    if (v92Var.N.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (u92Var.e() - u92Var.r) + u92Var.n) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    float max = Math.max(0.0f, (v92Var.T - Math.max(0, computeVerticalScrollOffset - v92Var.getListTopPadding())) - cn.M(52.0f));
                    float max2 = Math.max(0.0f, ((v92Var.N.getMeasuredHeight() - (v92Var.T - computeVerticalScrollOffset)) - v92Var.getListTopPadding()) - cn.M(84.0f));
                    float M = cn.M(32.0f);
                    if (max < M && computeVerticalScrollOffset > v92Var.getListTopPadding()) {
                        f6 = (-(1.0f - (max / M))) * cn.M(6.0f);
                    } else if (max2 < M) {
                        f6 = cn.M(6.0f) * (1.0f - (max2 / M));
                    } else {
                        f6 = 0.0f;
                    }
                    int i14 = (int) f6;
                    if (Math.abs(i14) > 0 && v92Var.N.canScrollVertically(i14) && (f6 <= 0.0f || !z3)) {
                        v92Var.T += f6;
                        v92Var.N.scrollBy(0, i14);
                        u92Var.invalidate();
                    }
                    u92Var.P = true;
                    u92Var.postDelayed(this, 15L);
                    return;
                }
                return;
            case 19:
                va2 va2Var = (va2) this.b;
                o1 o1Var = va2Var.j1;
                a52 a52Var3 = va2Var.d;
                az8 az8Var = va2Var.v1;
                if (az8Var != null) {
                    EditTextBoldCursor editField = az8Var.getEditField();
                    if (!va2Var.W && editField != null && va2Var.V && !va2Var.t1 && !cn.D && !cn.E && a52Var3.m()) {
                        editField.requestFocus();
                        a52Var3.v(editField);
                        cn.r(o1Var);
                        cn.h3(o1Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                try {
                    iv2.n((iv2) this.b);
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
                hm3 hm3Var = (hm3) this.b;
                hm3Var.r0.onDismiss(hm3Var.z0);
                return;
            case 23:
                cn.r(this);
                ut3 ut3Var = (ut3) this.b;
                if (ut3Var.r == 1 && ut3Var.s != null) {
                    Editable text = ut3Var.f.a.I0.getText();
                    if (text != null && text.toString().trim().length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (ut3Var.s.getRightMode() == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j5 = ut3Var.v0;
                    if (uptimeMillis2 - j5 >= 300) {
                        if (!z5) {
                            if (z4 && uptimeMillis2 - ut3Var.Y > 1200 && uptimeMillis2 - ut3Var.u0 > 1200) {
                                ut3Var.s.setRightMode(2);
                                ut3Var.v0 = uptimeMillis2;
                            }
                        } else if (!z4 || ut3Var.Y > j5) {
                            ut3Var.s.setRightMode(0);
                            ut3Var.v0 = uptimeMillis2;
                        }
                    }
                    cn.h3(this, 50L);
                    return;
                }
                return;
            case 24:
                xt3 xt3Var = (xt3) this.b;
                xt3Var.m1 = false;
                if (xt3Var.isAttachedToWindow() && xt3Var.getVisibility() == 0) {
                    xt3Var.invalidate();
                    xt3Var.m1 = true;
                    xt3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                cv3 cv3Var = (cv3) this.b;
                TextView textView = cv3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    cv3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                av3[] av3VarArr2 = (av3[]) editableText.getSpans(0, editableText.length(), av3.class);
                int length = av3VarArr2.length;
                int i15 = 0;
                boolean z12 = false;
                while (true) {
                    int i16 = 33;
                    if (i15 < length) {
                        av3 av3Var = av3VarArr2[i15];
                        int spanStart = editableText.getSpanStart(av3Var);
                        int spanEnd = editableText.getSpanEnd(av3Var);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            z8 = z9;
                            i8 = length;
                            av3VarArr = av3VarArr2;
                            if (uptimeMillis3 < (Math.max(0, av3Var.c - 1) * 22) + av3Var.a + 320) {
                                editableText.setSpan(av3Var, spanStart, spanEnd, 33);
                                z12 = z8;
                                i15++;
                                length = i8;
                                av3VarArr2 = av3VarArr;
                                z9 = z8;
                            }
                        } else {
                            av3VarArr = av3VarArr2;
                            z8 = z9;
                            i8 = length;
                        }
                        editableText.removeSpan(av3Var);
                        i15++;
                        length = i8;
                        av3VarArr2 = av3VarArr;
                        z9 = z8;
                    } else {
                        boolean z13 = z9;
                        float f19 = 0.5f;
                        zu3[] zu3VarArr2 = (zu3[]) editableText.getSpans(0, editableText.length(), zu3.class);
                        int length2 = zu3VarArr2.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            zu3 zu3Var = zu3VarArr2[i17];
                            int spanStart2 = editableText.getSpanStart(zu3Var);
                            int spanEnd2 = editableText.getSpanEnd(zu3Var);
                            if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                i5 = i9;
                                if (yz6.x((float) (uptimeMillis3 - zu3Var.a), 750.0f, 1.0f, 0.0f) >= 1.0f) {
                                    editableText.removeSpan(zu3Var);
                                    zu3VarArr = zu3VarArr2;
                                    i3 = length2;
                                    i4 = i17;
                                } else {
                                    long j6 = zu3Var.b;
                                    if (j6 <= 0) {
                                        j6 = zu3Var.a;
                                    }
                                    if (uptimeMillis3 >= j6 - 16) {
                                        if (!zu3Var.e) {
                                            zu3Var.e = z13;
                                            nt3 nt3Var = cv3Var.h;
                                            if (nt3Var != null) {
                                                ut3 ut3Var2 = nt3Var.b;
                                                float[] fArr4 = ut3Var2.H0;
                                                io ioVar = ut3Var2.c0;
                                                if (ioVar != null && ioVar.c >= 0.2f && ut3Var2.u(fArr4) && (layout = ut3Var2.f.a.I0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                                    int lineForOffset = layout.getLineForOffset(spanStart2);
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                                    if (layout.getLineForOffset(spanEnd2) == lineForOffset) {
                                                        lineRight = layout.getPrimaryHorizontal(spanEnd2);
                                                    } else {
                                                        lineRight = layout.getLineRight(lineForOffset);
                                                    }
                                                    zu3VarArr = zu3VarArr2;
                                                    yt3 yt3Var = ut3Var2.x;
                                                    float f20 = primaryHorizontal + fArr4[i5];
                                                    i3 = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr4[1];
                                                    float max3 = Math.max(primaryHorizontal, lineRight) + fArr4[i5];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr4[1];
                                                    int i18 = ((int) (ut3Var2.U * 2.5f)) + 2;
                                                    Random random = yt3Var.t;
                                                    if (random.nextFloat() < f19) {
                                                        i7 = 1;
                                                    } else {
                                                        i7 = i5;
                                                    }
                                                    int i19 = i18 + i7;
                                                    int i20 = i5;
                                                    while (i20 < i19) {
                                                        yt3 yt3Var2 = yt3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f20) * random.nextFloat()) + f20;
                                                        float z14 = rl4.z(lineBottom, lineTop, j19.f(random, 0.85f, 0.15f), lineTop);
                                                        float M2 = cn.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        float f21 = lineTop;
                                                        double nextFloat = ((random.nextFloat() - f19) * 2.2f) - 1.5707963267948966d;
                                                        yt3Var2.j(max4, z14, ((float) Math.cos(nextFloat)) * M2, ((float) Math.sin(nextFloat)) * M2, j19.f(random, 0.55f, 0.45f), j19.f(random, f19, 0.55f));
                                                        i20++;
                                                        lineTop = f21;
                                                        yt3Var = yt3Var2;
                                                        i17 = i17;
                                                        f19 = 0.5f;
                                                    }
                                                } else {
                                                    zu3VarArr = zu3VarArr2;
                                                    i3 = length2;
                                                }
                                                i4 = i17;
                                                i6 = 33;
                                                editableText.setSpan(zu3Var, spanStart2, spanEnd2, i6);
                                            }
                                        }
                                        zu3VarArr = zu3VarArr2;
                                        i3 = length2;
                                        i4 = i17;
                                        i6 = i16;
                                        editableText.setSpan(zu3Var, spanStart2, spanEnd2, i6);
                                    } else {
                                        zu3VarArr = zu3VarArr2;
                                        i3 = length2;
                                        i4 = i17;
                                    }
                                    z12 = true;
                                }
                            } else {
                                zu3VarArr = zu3VarArr2;
                                i3 = length2;
                                i4 = i17;
                                i5 = i9;
                                editableText.removeSpan(zu3Var);
                            }
                            i17 = i4 + 1;
                            i9 = i5;
                            zu3VarArr2 = zu3VarArr;
                            length2 = i3;
                            i16 = 33;
                            f19 = 0.5f;
                            z13 = true;
                        }
                        for (yu3 yu3Var : (yu3[]) editableText.getSpans(i9, editableText.length(), yu3.class)) {
                            if (yu3Var.a != 0) {
                                int spanStart3 = editableText.getSpanStart(yu3Var);
                                int spanEnd3 = editableText.getSpanEnd(yu3Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    long j7 = yu3Var.a;
                                    if (j7 == 0 || uptimeMillis3 < j7 + 300) {
                                        editableText.setSpan(yu3Var, spanStart3, spanEnd3, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(yu3Var);
                            }
                        }
                        bv3 bv3Var = cv3Var.j;
                        if (bv3Var != null && cv3Var.m > 0.0f && editableText.getSpanStart(bv3Var) >= 0) {
                            z6 = false;
                            editableText.setSpan(cv3Var.j, 0, editableText.length(), 18);
                            z7 = true;
                        } else {
                            z6 = false;
                            z7 = z12;
                        }
                        if (z7) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            cv3Var.g = z6;
                            return;
                        }
                    }
                }
                break;
            case 26:
                if (!((rv3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i21 = 0;
                    while (i21 < ((rv3) this.b).a.size()) {
                        qv3 qv3Var = (qv3) ((rv3) this.b).a.get(i21);
                        if (qv3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            qv3Var.recycle();
                            ((rv3) this.b).a.remove(i21);
                            ((rv3) this.b).e--;
                            i21--;
                        }
                        i21++;
                    }
                }
                if (((rv3) this.b).a.isEmpty() && ((rv3) this.b).c.isEmpty()) {
                    ((rv3) this.b).h = false;
                    return;
                }
                Utilities.e.c(this, 30000L);
                ((rv3) this.b).h = true;
                return;
            case 27:
                ix3 ix3Var = (ix3) this.b;
                ix3Var.M.clear();
                ix3Var.getNotificationCenter().k(314, new Object[0]);
                return;
            case 28:
                zo zoVar = (zo) this.b;
                zoVar.a(true);
                zoVar.invalidateSelf();
                return;
            default:
                ry3 ry3Var2 = (ry3) this.b;
                ry3Var2.x = null;
                ry3Var2.drawableStateChanged();
                return;
        }
    }
}
