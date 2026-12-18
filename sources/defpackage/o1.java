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
        rt3[] rt3VarArr;
        boolean z6;
        boolean z7;
        st3[] st3VarArr;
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
                s1 s1Var = (s1) this.b;
                ni6 ni6Var = s1Var.x;
                if (ni6Var != null) {
                    CharacterStyle characterStyle = ni6Var.i;
                    if (characterStyle instanceof drc) {
                        obj = ((drc) characterStyle).getURL();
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
                    final float f8 = s1Var.y;
                    if (s1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) s1Var.x.i;
                        jz0 i8 = le9.i(1, null, s1Var.getContext(), false);
                        i8.R = str;
                        i8.S = false;
                        CharSequence[] charSequenceArr = {on6.M0(2131747423, null), on6.M0(2131751726, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                            @Override
                            public final void onClick(DialogInterface dialogInterface, int i9) {
                                s1 s1Var2 = (s1) o1.this.b;
                                e eVar = s1Var2.L;
                                if (i9 == 0) {
                                    s1Var2.d(clickableSpan, staticLayout, f8);
                                } else if (i9 == 1) {
                                    String str2 = str;
                                    cm.g(str2);
                                    if (cm.F3()) {
                                        if (str2.startsWith("@")) {
                                            xv2.v(null, 2131743187, d51.b0(eVar), 2131623994, 36);
                                        } else if (!str2.startsWith("#") && !str2.startsWith("$")) {
                                            xv2.v(null, 2131748603, d51.b0(eVar), 2131623994, 36);
                                        } else {
                                            xv2.v(null, 2131749047, d51.b0(eVar), 2131623994, 36);
                                        }
                                    }
                                }
                            }
                        };
                        i8.O = charSequenceArr;
                        i8.N = onClickListener;
                        i8.J0 = new n1(this, (byte) 0);
                        i8.show();
                    }
                    s1Var.x = null;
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
                mz mzVar = (mz) this.b;
                if (mzVar.R == this && !(z = mzVar.Q)) {
                    mzVar.R = null;
                    if (!mzVar.W.a) {
                        mzVar.S = true;
                        return;
                    } else if (!z) {
                        mzVar.d.setVisibility(0);
                        d42 d42Var = (d42) mzVar;
                        d42Var.s1.setTranslationX(0.0f);
                        d42Var.d.setTranslationY(d42Var.d.getMeasuredHeight());
                        AnimatorSet animatorSet = new AnimatorSet();
                        d42Var.V3 = animatorSet;
                        j32 j32Var = d42Var.T3;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(d42Var, j32Var, 0.0f, 400.0f));
                        d42Var.V3.setDuration(400L);
                        d42Var.V3.setStartDelay(20L);
                        j32Var.getClass();
                        j32Var.b(d42Var, 0.0f);
                        d42Var.V3.start();
                        j7b j7bVar = d42Var.U3;
                        if (j7bVar != null) {
                            j7bVar.d();
                        }
                        j7b j7bVar2 = new j7b((Object) d42Var.d, (ls4) j7b.p, 0.0f);
                        d42Var.U3 = j7bVar2;
                        k7b k7bVar = j7bVar2.m;
                        if (d42Var.L0) {
                            f = 0.86f;
                        } else {
                            f = 0.75f;
                        }
                        k7bVar.a(f);
                        d42Var.U3.m.b(350.0f);
                        d42Var.U3.h();
                        d42Var.H = (byte) 1;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        d42Var.y = animatorSet2;
                        ba baVar = d42Var.f;
                        so soVar = uo.d;
                        if (d42Var.h) {
                            i = d42Var.n;
                        } else {
                            i = 0;
                        }
                        animatorSet2.playTogether(ObjectAnimator.ofInt(baVar, soVar, i));
                        d42Var.y.setDuration(400L);
                        d42Var.y.setStartDelay(20L);
                        d42Var.y.setInterpolator(d42Var.I);
                        ro roVar = new ro((int[]) null);
                        d42Var.W3 = new hq1(d42Var, roVar, d42Var.x, (byte) 11);
                        d42Var.U3.a(new ey0(d42Var, (byte) 4));
                        d42Var.y.addListener(new gz(d42Var, (byte) 2));
                        roVar.d();
                        v18.e().k(101, 512);
                        d42Var.y.start();
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        d42Var.F();
                        d42Var.b.invalidate();
                        ofFloat.addUpdateListener(new h22(d42Var, (byte) 1));
                        ofFloat.setStartDelay(25L);
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(i83.f);
                        ofFloat.start();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                f30 f30Var = (f30) this.b;
                z30 z30Var = f30Var.H;
                if (MediaController.x().y0 != null) {
                    int i9 = z30Var.B2 + 1;
                    z30Var.B2 = i9;
                    if (i9 == 1) {
                        f30Var.w = true;
                        z30Var.z2 = 1;
                        if (MediaController.x().G()) {
                            z30Var.N0();
                        } else if (z30Var.z2 == 1) {
                            cm.r(z30Var.G2);
                            z30Var.D2 = 0L;
                        }
                        MediaController.x().k0(true, 4.0f);
                        cm.g3(this, 2000L);
                        return;
                    } else if (i9 == 2) {
                        MediaController.x().k0(true, 7.0f);
                        cm.g3(this, 2000L);
                        return;
                    } else {
                        MediaController.x().k0(true, 13.0f);
                        return;
                    }
                }
                return;
            case 5:
                z30 z30Var2 = (z30) this.b;
                b0d b0dVar = MediaController.x().m0;
                if (b0dVar == null) {
                    U = 0;
                } else {
                    U = b0dVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f9 = z30Var2.A2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = currentTimeMillis - z30Var2.C2;
                    z30Var2.C2 = currentTimeMillis;
                    long j4 = currentTimeMillis - z30Var2.D2;
                    int i10 = z30Var2.B2;
                    if (i10 == 1) {
                        j = 3;
                    } else if (i10 == 2) {
                        j = 6;
                    } else {
                        j = 12;
                    }
                    float f10 = ((f9 * f2) + ((float) ((j * j3) - j3))) / ((float) U);
                    if (f10 < 0.0f) {
                        f10 = 0.0f;
                    }
                    z30Var2.A2 = f10;
                    ug7 ug7Var = MediaController.x().y0;
                    if (ug7Var != null && ug7Var.N3()) {
                        if (!MediaController.x().G()) {
                            MediaController.x().y0.b0 = z30Var2.A2;
                        }
                        z30Var2.R0(ug7Var, false);
                    }
                    if (z30Var2.z2 == 1 && z30Var2.B2 > 0 && MediaController.x().G()) {
                        if (j4 > 200 || z30Var2.A2 == 0.0f) {
                            z30Var2.D2 = currentTimeMillis;
                            MediaController.x().f0(MediaController.x().y0, f10);
                        }
                        if (z30Var2.B2 > 0 && z30Var2.A2 > 0.0f) {
                            cm.g3(z30Var2.G2, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                z30Var2.C2 = System.currentTimeMillis();
                return;
            case 6:
                ?? eVar = new e(null);
                eVar.S = new cu6();
                eVar.T = new ArrayList();
                eVar.y = (byte) 1;
                eVar.K = false;
                q80 q80Var = (q80) this.b;
                eVar.W = q80Var.g0();
                eVar.n = new l0(this, (byte) 25);
                q80Var.presentFragment((e) eVar);
                return;
            case 7:
                tj6 tj6Var = (tj6) this.b;
                jx3 jx3Var = tj6Var.c;
                j90 j90Var = tj6Var.a;
                if (tj6Var.H) {
                    if (tj6Var.x) {
                        tj6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        j90Var.d = currentAnimationTimeMillis;
                        j90Var.f = -1L;
                        j90Var.e = currentAnimationTimeMillis;
                        j90Var.g = 0.5f;
                    }
                    if ((j90Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > j90Var.f + j90Var.h) || !tj6Var.e()) {
                        tj6Var.H = false;
                        return;
                    }
                    if (tj6Var.y) {
                        tj6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        jx3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (j90Var.e != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a = j90Var.a(currentAnimationTimeMillis2);
                        j90Var.e = currentAnimationTimeMillis2;
                        tj6Var.J.scrollListBy((int) (((float) (currentAnimationTimeMillis2 - j90Var.e)) * ((a * 4.0f) + ((-4.0f) * a * a)) * j90Var.c));
                        WeakHashMap weakHashMap = c2d.a;
                        jx3Var.postOnAnimation(this);
                        return;
                    }
                    cq4.i("Cannot compute scroll delta before calling start()");
                    return;
                }
                return;
            case 8:
                ch0 ch0Var = (ch0) this.b;
                ah0 ah0Var = ch0Var.b;
                if (ah0Var == null) {
                    ah0Var = new ah0(ch0Var, (byte) 0);
                    ch0Var.b = ah0Var;
                }
                int i11 = ch0Var.c + 1;
                ch0Var.c = i11;
                ah0Var.b = i11;
                ch0Var.postDelayed(ah0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 9:
                for (Thread thread : em0.w.keySet()) {
                    if (!thread.isAlive()) {
                        em0.w.remove(thread);
                    }
                }
                if (!em0.w.isEmpty()) {
                    cm.g3(((em0) this.b).p, 5000L);
                    return;
                } else {
                    em0.x = false;
                    return;
                }
            case 10:
                jz0 jz0Var = (jz0) this.b;
                if (jz0Var.J == this && !(z2 = jz0Var.L)) {
                    jz0Var.J = null;
                    i83 i83Var = jz0Var.m0;
                    if (!z2) {
                        jz0Var.b.setVisibility(0);
                        jz0Var.e0();
                        if (jz0Var.M) {
                            jz0Var.c.setLayerType(2, null);
                        }
                        boolean z10 = jz0Var.W0;
                        ViewGroup viewGroup = jz0Var.b;
                        if (z10) {
                            viewGroup.setTranslationX(cm.M(48.0f));
                            jz0Var.b.setAlpha(0.0f);
                            jz0Var.b.setTranslationY(0.0f);
                        } else {
                            viewGroup.setTranslationY(Math.max(0, Math.min(cm.n, jz0Var.I())) + cm.M(10.0f) + jz0Var.J() + jz0Var.e);
                        }
                        jz0Var.a0();
                        jz0Var.C0 = (byte) 1;
                        ValueAnimator valueAnimator2 = jz0Var.D0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(jz0Var.E0, 1.0f);
                        jz0Var.D0 = ofFloat2;
                        ofFloat2.addUpdateListener(new xy0(jz0Var, (byte) 0));
                        jz0Var.B0 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(jz0Var.b, View.TRANSLATION_X, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(jz0Var.b, View.ALPHA, 1.0f));
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(jz0Var.b, View.TRANSLATION_Y, 0.0f);
                        ofFloat3.addUpdateListener(new xy0(jz0Var, (byte) 1));
                        arrayList.add(ofFloat3);
                        sc scVar = jz0Var.b0;
                        so soVar2 = uo.d;
                        if (jz0Var.q0) {
                            i2 = jz0Var.r0;
                        } else {
                            i2 = 0;
                        }
                        arrayList.add(ObjectAnimator.ofInt(scVar, soVar2, i2));
                        arrayList.add(jz0Var.D0);
                        jz0Var.y(arrayList, true);
                        jz0Var.B0.playTogether(arrayList);
                        boolean z11 = jz0Var.W0;
                        AnimatorSet animatorSet3 = jz0Var.B0;
                        if (z11) {
                            animatorSet3.setDuration(250L);
                            jz0Var.B0.setInterpolator(i83.f);
                        } else {
                            animatorSet3.setDuration(jz0Var.l0);
                            jz0Var.B0.setInterpolator(i83Var);
                        }
                        AnimatorSet animatorSet4 = jz0Var.B0;
                        if (jz0Var.y) {
                            j2 = 0;
                        } else {
                            j2 = 20;
                        }
                        animatorSet4.setStartDelay(j2);
                        jz0Var.B0.setInterpolator(i83Var);
                        jz0Var.N0.d();
                        jz0Var.B0.addListener(new cz0(jz0Var, (byte) 0));
                        if (jz0Var.M0) {
                            v18.e().k(101, 512);
                        }
                        jz0Var.B0.start();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.c0 == this) {
                    if (cm.q2(true)) {
                        if (g31.a) {
                            pj4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (g31.a) {
                        pj4.b("didn't pass lock check");
                    }
                    bubbleActivity.c0 = null;
                    return;
                }
                return;
            case 12:
                qc1 qc1Var = (qc1) this.b;
                CameraView cameraView = qc1Var.d;
                if (cameraView != null && !qc1Var.S && cameraView.getCameraSession() != null) {
                    qc1Var.f.post(new rt0(this, (byte) 18));
                    return;
                }
                return;
            case 13:
                ed1 ed1Var = (ed1) this.b;
                ed1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                ed1Var.f.performHapticFeedback(0);
                Runnable runnable = ed1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                ke1 ke1Var = (ke1) this.b;
                pe1 pe1Var = ke1Var.f;
                if (pe1Var != null && ke1Var.e != null) {
                    float[] fArr = ke1Var.h;
                    float[] fArr2 = ke1Var.g;
                    float width = pe1Var.getWidth();
                    float height = pe1Var.getHeight();
                    float f11 = Float.MAX_VALUE;
                    float f12 = -3.4028235E38f;
                    for (int i12 = 0; i12 < 4; i12++) {
                        if (i12 % 2 == 0) {
                            f3 = 0.0f;
                        } else {
                            f3 = width;
                        }
                        if (i12 < 2) {
                            f4 = 0.0f;
                        } else {
                            f4 = height;
                        }
                        ke1Var.d(pe1Var, f3, f4);
                        f11 = Math.min(f11, fArr2[1]);
                        f12 = Math.max(f12, fArr2[1]);
                    }
                    float f13 = width / 2.0f;
                    float f14 = height / 2.0f;
                    float d = ke1Var.d(pe1Var, f13, f14);
                    float f15 = fArr2[1];
                    float d2 = ke1Var.d(pe1Var, width, f14) - d;
                    float f16 = fArr2[1] - f15;
                    if (width <= 0.0f) {
                        hypot = 1.0f;
                    } else {
                        hypot = ((float) Math.hypot(d2, f16)) / f13;
                    }
                    ke1.g(pe1Var, fArr);
                    fe1 fe1Var = ke1Var.e;
                    float degrees = (float) Math.toDegrees(Math.atan2(f16, d2));
                    TextPaint paint = pe1Var.getEditText().getPaint();
                    int currentTextColor = pe1Var.getEditText().getCurrentTextColor();
                    float f17 = fArr[0];
                    float f18 = fArr[1];
                    float f19 = fArr[2];
                    if (pe1Var.getEditText().getLayout() != null) {
                        alignment = pe1Var.getEditText().getLayout().getAlignment();
                    } else {
                        alignment = null;
                    }
                    fe1Var.d(d, f15, f11, f12, degrees, hypot, paint, currentTextColor, f17, f18, f19, alignment);
                    ViewParent parent = pe1Var.getParent();
                    fe1 fe1Var2 = ke1Var.e;
                    if (parent == null) {
                        fe1Var2.e(null, null);
                    } else {
                        fe1Var2.e(pe1Var.x(-1), pe1Var.x(1));
                    }
                    ke1Var.e.postOnAnimation(this);
                    return;
                }
                return;
            case 15:
                pe1 pe1Var2 = (pe1) this.b;
                if (pe1Var2.isAttachedToWindow()) {
                    pe1Var2.z();
                    pe1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                d42 d42Var2 = (d42) this.b;
                if (d42Var2.F4 == this) {
                    d42Var2.F4 = null;
                    d42Var2.P0();
                    return;
                }
                return;
            case 17:
                i62 i62Var = (i62) this.b;
                if (i62Var.W) {
                    i62Var.R.clear();
                    i62Var.T.clear();
                    i62Var.U.clear();
                    i62Var.f();
                    return;
                }
                return;
            case 18:
                x82 x82Var = (x82) this.b;
                y82 y82Var = x82Var.T;
                if (y82Var.b0 != null && !y82Var.c0) {
                    int computeVerticalScrollOffset = y82Var.N.computeVerticalScrollOffset();
                    if (y82Var.N.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (x82Var.e() - x82Var.r) + x82Var.n) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    float max = Math.max(0.0f, (y82Var.T - Math.max(0, computeVerticalScrollOffset - y82Var.getListTopPadding())) - cm.M(52.0f));
                    float max2 = Math.max(0.0f, ((y82Var.N.getMeasuredHeight() - (y82Var.T - computeVerticalScrollOffset)) - y82Var.getListTopPadding()) - cm.M(84.0f));
                    float M = cm.M(32.0f);
                    if (max < M && computeVerticalScrollOffset > y82Var.getListTopPadding()) {
                        f5 = (-(1.0f - (max / M))) * cm.M(6.0f);
                    } else if (max2 < M) {
                        f5 = cm.M(6.0f) * (1.0f - (max2 / M));
                    } else {
                        f5 = 0.0f;
                    }
                    int i13 = (int) f5;
                    if (Math.abs(i13) > 0 && y82Var.N.canScrollVertically(i13) && (f5 <= 0.0f || !z3)) {
                        y82Var.T += f5;
                        y82Var.N.scrollBy(0, i13);
                        x82Var.invalidate();
                    }
                    x82Var.P = true;
                    x82Var.postDelayed(this, 15L);
                    return;
                }
                return;
            case 19:
                y92 y92Var = (y92) this.b;
                o1 o1Var = y92Var.j1;
                d42 d42Var3 = y92Var.d;
                nx8 nx8Var = y92Var.v1;
                if (nx8Var != null) {
                    EditTextBoldCursor editField = nx8Var.getEditField();
                    if (!y92Var.W && editField != null && y92Var.V && !y92Var.t1 && !cm.D && !cm.E && d42Var3.m()) {
                        editField.requestFocus();
                        d42Var3.v(editField);
                        cm.r(o1Var);
                        cm.g3(o1Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                try {
                    fu2.n((fu2) this.b);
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
                dl3 dl3Var = (dl3) this.b;
                dl3Var.r0.onDismiss(dl3Var.z0);
                return;
            case 23:
                cm.r(this);
                ns3 ns3Var = (ns3) this.b;
                if (ns3Var.r == 1 && ns3Var.s != null) {
                    Editable text = ns3Var.f.a.I0.getText();
                    if (text != null && text.toString().trim().length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (ns3Var.s.getRightMode() == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j5 = ns3Var.v0;
                    if (uptimeMillis2 - j5 >= 300) {
                        if (!z5) {
                            if (z4 && uptimeMillis2 - ns3Var.Y > 1200 && uptimeMillis2 - ns3Var.u0 > 1200) {
                                ns3Var.s.setRightMode(2);
                                ns3Var.v0 = uptimeMillis2;
                            }
                        } else if (!z4 || ns3Var.Y > j5) {
                            ns3Var.s.setRightMode(0);
                            ns3Var.v0 = uptimeMillis2;
                        }
                    }
                    cm.g3(this, 50L);
                    return;
                }
                return;
            case 24:
                qs3 qs3Var = (qs3) this.b;
                qs3Var.m1 = false;
                if (qs3Var.isAttachedToWindow() && qs3Var.getVisibility() == 0) {
                    qs3Var.invalidate();
                    qs3Var.m1 = true;
                    qs3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                vt3 vt3Var = (vt3) this.b;
                TextView textView = vt3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    vt3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                tt3[] tt3VarArr = (tt3[]) editableText.getSpans(0, editableText.length(), tt3.class);
                int length = tt3VarArr.length;
                int i14 = 0;
                boolean z12 = false;
                while (true) {
                    int i15 = 33;
                    if (i14 < length) {
                        tt3 tt3Var = tt3VarArr[i14];
                        int spanStart = editableText.getSpanStart(tt3Var);
                        int spanEnd = editableText.getSpanEnd(tt3Var);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            z8 = z9;
                            if (uptimeMillis3 < (Math.max(i7, tt3Var.c - 1) * 22) + tt3Var.a + 320) {
                                editableText.setSpan(tt3Var, spanStart, spanEnd, 33);
                                z12 = z8;
                                i14++;
                                z9 = z8;
                                i7 = 0;
                            }
                        } else {
                            z8 = z9;
                        }
                        editableText.removeSpan(tt3Var);
                        i14++;
                        z9 = z8;
                        i7 = 0;
                    } else {
                        boolean z13 = z9;
                        float f20 = 0.5f;
                        st3[] st3VarArr2 = (st3[]) editableText.getSpans(0, editableText.length(), st3.class);
                        int length2 = st3VarArr2.length;
                        int i16 = 0;
                        while (i16 < length2) {
                            st3 st3Var = st3VarArr2[i16];
                            int spanStart2 = editableText.getSpanStart(st3Var);
                            int spanEnd2 = editableText.getSpanEnd(st3Var);
                            if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                if (ny6.x((float) (uptimeMillis3 - st3Var.a), 750.0f, 1.0f, f7) >= 1.0f) {
                                    editableText.removeSpan(st3Var);
                                    st3VarArr = st3VarArr2;
                                    i3 = length2;
                                    i4 = i16;
                                    f6 = f7;
                                } else {
                                    long j6 = st3Var.b;
                                    if (j6 <= 0) {
                                        j6 = st3Var.a;
                                    }
                                    if (uptimeMillis3 >= j6 - 16) {
                                        if (!st3Var.e) {
                                            st3Var.e = z13;
                                            gs3 gs3Var = vt3Var.h;
                                            if (gs3Var != null) {
                                                ns3 ns3Var2 = gs3Var.b;
                                                float[] fArr3 = ns3Var2.H0;
                                                hn hnVar = ns3Var2.c0;
                                                if (hnVar != null && hnVar.c >= 0.2f && ns3Var2.u(fArr3) && (layout = ns3Var2.f.a.I0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                                    int lineForOffset = layout.getLineForOffset(spanStart2);
                                                    f6 = f7;
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                                    if (layout.getLineForOffset(spanEnd2) == lineForOffset) {
                                                        lineRight = layout.getPrimaryHorizontal(spanEnd2);
                                                    } else {
                                                        lineRight = layout.getLineRight(lineForOffset);
                                                    }
                                                    st3VarArr = st3VarArr2;
                                                    rs3 rs3Var = ns3Var2.x;
                                                    float f21 = primaryHorizontal + fArr3[0];
                                                    i3 = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr3[1];
                                                    float max3 = Math.max(primaryHorizontal, lineRight) + fArr3[0];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr3[1];
                                                    int i17 = ((int) (ns3Var2.U * 2.5f)) + 2;
                                                    Random random = rs3Var.t;
                                                    if (random.nextFloat() < f20) {
                                                        i6 = 1;
                                                    } else {
                                                        i6 = 0;
                                                    }
                                                    int i18 = i17 + i6;
                                                    int i19 = 0;
                                                    while (i19 < i18) {
                                                        rs3 rs3Var2 = rs3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f21) * random.nextFloat()) + f21;
                                                        float z14 = nk4.z(lineBottom, lineTop, wz8.e(random, 0.85f, 0.15f), lineTop);
                                                        float M2 = cm.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        double nextFloat = ((random.nextFloat() - f20) * 2.2f) - 1.5707963267948966d;
                                                        rs3Var2.j(max4, z14, ((float) Math.cos(nextFloat)) * M2, ((float) Math.sin(nextFloat)) * M2, wz8.e(random, 0.55f, 0.45f), wz8.e(random, f20, 0.55f));
                                                        i19++;
                                                        lineTop = lineTop;
                                                        rs3Var = rs3Var2;
                                                        i16 = i16;
                                                        f20 = 0.5f;
                                                    }
                                                    i4 = i16;
                                                } else {
                                                    st3VarArr = st3VarArr2;
                                                    i3 = length2;
                                                    i4 = i16;
                                                    f6 = f7;
                                                }
                                                i5 = 33;
                                                editableText.setSpan(st3Var, spanStart2, spanEnd2, i5);
                                            }
                                        }
                                        st3VarArr = st3VarArr2;
                                        i3 = length2;
                                        i4 = i16;
                                        f6 = f7;
                                        i5 = i15;
                                        editableText.setSpan(st3Var, spanStart2, spanEnd2, i5);
                                    } else {
                                        st3VarArr = st3VarArr2;
                                        i3 = length2;
                                        i4 = i16;
                                        f6 = f7;
                                    }
                                    z12 = true;
                                }
                            } else {
                                st3VarArr = st3VarArr2;
                                i3 = length2;
                                i4 = i16;
                                f6 = f7;
                                editableText.removeSpan(st3Var);
                            }
                            i16 = i4 + 1;
                            st3VarArr2 = st3VarArr;
                            length2 = i3;
                            f7 = f6;
                            i15 = 33;
                            z13 = true;
                            f20 = 0.5f;
                        }
                        float f22 = f7;
                        for (rt3 rt3Var : (rt3[]) editableText.getSpans(0, editableText.length(), rt3.class)) {
                            if (rt3Var.a != 0) {
                                int spanStart3 = editableText.getSpanStart(rt3Var);
                                int spanEnd3 = editableText.getSpanEnd(rt3Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    long j7 = rt3Var.a;
                                    if (j7 == 0 || uptimeMillis3 < j7 + 300) {
                                        editableText.setSpan(rt3Var, spanStart3, spanEnd3, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(rt3Var);
                            }
                        }
                        ut3 ut3Var = vt3Var.j;
                        if (ut3Var != null && vt3Var.m > f22 && editableText.getSpanStart(ut3Var) >= 0) {
                            z6 = false;
                            editableText.setSpan(vt3Var.j, 0, editableText.length(), 18);
                            z7 = true;
                        } else {
                            z6 = false;
                            z7 = z12;
                        }
                        if (z7) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            vt3Var.g = z6;
                            return;
                        }
                    }
                }
                break;
            case 26:
                if (!((ku3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i20 = 0;
                    while (i20 < ((ku3) this.b).a.size()) {
                        ju3 ju3Var = (ju3) ((ku3) this.b).a.get(i20);
                        if (ju3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            ju3Var.recycle();
                            ((ku3) this.b).a.remove(i20);
                            ((ku3) this.b).e--;
                            i20--;
                        }
                        i20++;
                    }
                }
                if (((ku3) this.b).a.isEmpty() && ((ku3) this.b).c.isEmpty()) {
                    ((ku3) this.b).h = false;
                    return;
                }
                Utilities.e.c(this, 30000L);
                ((ku3) this.b).h = true;
                return;
            case 27:
                bw3 bw3Var = (bw3) this.b;
                bw3Var.M.clear();
                bw3Var.getNotificationCenter().k(310, new Object[0]);
                return;
            case 28:
                yn ynVar = (yn) this.b;
                ynVar.a(true);
                ynVar.invalidateSelf();
                return;
            default:
                jx3 jx3Var2 = (jx3) this.b;
                jx3Var2.x = null;
                jx3Var2.drawableStateChanged();
                return;
        }
    }
}
