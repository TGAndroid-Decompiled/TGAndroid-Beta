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
        uj6 uj6Var;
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
        wu3[] wu3VarArr;
        boolean z6;
        boolean z7;
        xu3[] xu3VarArr;
        int i3;
        int i4;
        int i5;
        int i6;
        Layout layout;
        float lineRight;
        int i7;
        yu3[] yu3VarArr;
        boolean z8;
        int i8;
        boolean z9 = true;
        int i9 = 0;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.b;
                uj6 uj6Var2 = s1Var.x;
                if (uj6Var2 != null) {
                    CharacterStyle characterStyle = uj6Var2.i;
                    if (characterStyle instanceof csc) {
                        obj = ((csc) characterStyle).getURL();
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
                        uj6Var = null;
                        h01 h = hd9.h(1, null, s1Var.getContext(), false);
                        h.R = str;
                        h.S = false;
                        CharSequence[] charSequenceArr = {uo6.M0(2131747382, null), uo6.M0(2131751690, null)};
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
                                            yw2.v(null, 2131743114, b61.b0(eVar), 2131623994, 36);
                                        } else if (!str2.startsWith("#") && !str2.startsWith("$")) {
                                            yw2.v(null, 2131748560, b61.b0(eVar), 2131623994, 36);
                                        } else {
                                            yw2.v(null, 2131749004, b61.b0(eVar), 2131623994, 36);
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
                        uj6Var = null;
                    }
                    s1Var.x = uj6Var;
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
                        y42 y42Var = (y42) o00Var;
                        y42Var.s1.setTranslationX(0.0f);
                        y42Var.d.setTranslationY(y42Var.d.getMeasuredHeight());
                        AnimatorSet animatorSet = new AnimatorSet();
                        y42Var.V3 = animatorSet;
                        e42 e42Var = y42Var.T3;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(y42Var, e42Var, 0.0f, 400.0f));
                        y42Var.V3.setDuration(400L);
                        y42Var.V3.setStartDelay(20L);
                        Float valueOf = Float.valueOf(0.0f);
                        e42Var.getClass();
                        e42Var.a(y42Var, valueOf);
                        y42Var.V3.start();
                        h8b h8bVar = y42Var.U3;
                        if (h8bVar != null) {
                            h8bVar.d();
                        }
                        h8b h8bVar2 = new h8b((Object) y42Var.d, (pt4) h8b.p, 0.0f);
                        y42Var.U3 = h8bVar2;
                        i8b i8bVar = h8bVar2.m;
                        if (y42Var.L0) {
                            f = 0.86f;
                        } else {
                            f = 0.75f;
                        }
                        i8bVar.a(f);
                        y42Var.U3.m.b(350.0f);
                        y42Var.U3.h();
                        y42Var.H = (byte) 1;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        y42Var.y = animatorSet2;
                        ba baVar = y42Var.f;
                        sp spVar = up.d;
                        if (y42Var.h) {
                            i = y42Var.n;
                        } else {
                            i = 0;
                        }
                        animatorSet2.playTogether(ObjectAnimator.ofInt(baVar, spVar, i));
                        y42Var.y.setDuration(400L);
                        y42Var.y.setStartDelay(20L);
                        y42Var.y.setInterpolator(y42Var.I);
                        rp rpVar = new rp((int[]) null);
                        y42Var.W3 = new hr1(y42Var, rpVar, y42Var.x, (byte) 11);
                        y42Var.U3.a(new cz0(y42Var, (byte) 4));
                        y42Var.y.addListener(new i00(y42Var, (byte) 2));
                        rpVar.d();
                        v28.e().k(101, 512);
                        y42Var.y.start();
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        y42Var.G();
                        y42Var.b.invalidate();
                        ofFloat.addUpdateListener(new c32(y42Var, (byte) 1));
                        ofFloat.setStartDelay(25L);
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(k93.f);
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
                a1d a1dVar = MediaController.x().m0;
                if (a1dVar == null) {
                    U = 0;
                } else {
                    U = a1dVar.U();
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
                    qh7 qh7Var = MediaController.x().y0;
                    if (qh7Var != null && qh7Var.U3()) {
                        if (!MediaController.x().G()) {
                            MediaController.x().y0.b0 = a50Var2.A2;
                        }
                        a50Var2.S0(qh7Var, false);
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
                eVar.S = new jv6();
                eVar.T = new ArrayList();
                eVar.y = (byte) 1;
                eVar.K = false;
                q90 q90Var = (q90) this.b;
                eVar.W = q90Var.g0();
                eVar.n = new l0(this, (byte) 27);
                q90Var.presentFragment((e) eVar);
                return;
            case 7:
                al6 al6Var = (al6) this.b;
                py3 py3Var = al6Var.c;
                ja0 ja0Var = al6Var.a;
                if (al6Var.H) {
                    if (al6Var.x) {
                        al6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        ja0Var.d = currentAnimationTimeMillis;
                        ja0Var.f = -1L;
                        ja0Var.e = currentAnimationTimeMillis;
                        ja0Var.g = 0.5f;
                    }
                    if ((ja0Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > ja0Var.f + ja0Var.h) || !al6Var.e()) {
                        al6Var.H = false;
                        return;
                    }
                    if (al6Var.y) {
                        al6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        py3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (ja0Var.e != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a = ja0Var.a(currentAnimationTimeMillis2);
                        ja0Var.e = currentAnimationTimeMillis2;
                        al6Var.J.scrollListBy((int) (((float) (currentAnimationTimeMillis2 - ja0Var.e)) * ((a * 4.0f) + ((-4.0f) * a * a)) * ja0Var.c));
                        WeakHashMap weakHashMap = b3d.a;
                        py3Var.postOnAnimation(this);
                        return;
                    }
                    hr4.g("Cannot compute scroll delta before calling start()");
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
                for (Thread thread : en0.w.keySet()) {
                    if (!thread.isAlive()) {
                        en0.w.remove(thread);
                    }
                }
                if (!en0.w.isEmpty()) {
                    cn.h3(((en0) this.b).p, 5000L);
                    return;
                } else {
                    en0.x = false;
                    return;
                }
            case 10:
                h01 h01Var = (h01) this.b;
                if (h01Var.J == this && !(z2 = h01Var.L)) {
                    h01Var.J = null;
                    k93 k93Var = h01Var.m0;
                    if (!z2) {
                        h01Var.b.setVisibility(0);
                        h01Var.f0();
                        if (h01Var.M) {
                            h01Var.c.setLayerType(2, null);
                        }
                        boolean z10 = h01Var.W0;
                        ViewGroup viewGroup = h01Var.b;
                        if (z10) {
                            viewGroup.setTranslationX(cn.M(48.0f));
                            h01Var.b.setAlpha(0.0f);
                            h01Var.b.setTranslationY(0.0f);
                        } else {
                            viewGroup.setTranslationY(Math.max(0, Math.min(cn.n, h01Var.J())) + cn.M(10.0f) + h01Var.L() + h01Var.e);
                        }
                        h01Var.b0();
                        h01Var.C0 = (byte) 1;
                        ValueAnimator valueAnimator2 = h01Var.D0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(h01Var.E0, 1.0f);
                        h01Var.D0 = ofFloat2;
                        ofFloat2.addUpdateListener(new vz0(h01Var, (byte) 0));
                        h01Var.B0 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(h01Var.b, View.TRANSLATION_X, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(h01Var.b, View.ALPHA, 1.0f));
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(h01Var.b, View.TRANSLATION_Y, 0.0f);
                        ofFloat3.addUpdateListener(new vz0(h01Var, (byte) 1));
                        arrayList.add(ofFloat3);
                        ud udVar = h01Var.b0;
                        sp spVar2 = up.d;
                        if (h01Var.q0) {
                            i2 = h01Var.r0;
                        } else {
                            i2 = 0;
                        }
                        arrayList.add(ObjectAnimator.ofInt(udVar, spVar2, i2));
                        arrayList.add(h01Var.D0);
                        h01Var.z(arrayList, true);
                        h01Var.B0.playTogether(arrayList);
                        boolean z11 = h01Var.W0;
                        AnimatorSet animatorSet3 = h01Var.B0;
                        if (z11) {
                            animatorSet3.setDuration(250L);
                            h01Var.B0.setInterpolator(k93.f);
                        } else {
                            animatorSet3.setDuration(h01Var.l0);
                            h01Var.B0.setInterpolator(k93Var);
                        }
                        AnimatorSet animatorSet4 = h01Var.B0;
                        if (h01Var.y) {
                            j2 = 0;
                        } else {
                            j2 = 20;
                        }
                        animatorSet4.setStartDelay(j2);
                        h01Var.B0.setInterpolator(k93Var);
                        h01Var.N0.d();
                        h01Var.B0.addListener(new a01(h01Var, (byte) 0));
                        if (h01Var.M0) {
                            v28.e().k(101, 512);
                        }
                        h01Var.B0.start();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.c0 == this) {
                    if (cn.r2(true)) {
                        if (e41.a) {
                            rk4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (e41.a) {
                        rk4.b("didn't pass lock check");
                    }
                    bubbleActivity.c0 = null;
                    return;
                }
                return;
            case 12:
                nd1 nd1Var = (nd1) this.b;
                CameraView cameraView = nd1Var.d;
                if (cameraView != null && !nd1Var.S && cameraView.getCameraSession() != null) {
                    nd1Var.f.post(new pu0(this, (byte) 20));
                    return;
                }
                return;
            case 13:
                be1 be1Var = (be1) this.b;
                be1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                be1Var.f.performHapticFeedback(0);
                Runnable runnable = be1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                if1 if1Var = (if1) this.b;
                nf1 nf1Var = if1Var.f;
                if (nf1Var != null && if1Var.e != null) {
                    float[] fArr2 = if1Var.h;
                    float[] fArr3 = if1Var.g;
                    float width = nf1Var.getWidth();
                    float height = nf1Var.getHeight();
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
                        if1Var.d(nf1Var, f4, f5);
                        f11 = Math.min(f11, fArr3[1]);
                        f10 = Math.max(f10, fArr3[1]);
                    }
                    float f12 = width / 2.0f;
                    float f13 = height / 2.0f;
                    float d = if1Var.d(nf1Var, f12, f13);
                    float f14 = fArr3[1];
                    float d2 = if1Var.d(nf1Var, width, f13) - d;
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
                    if1.g(nf1Var, fArr);
                    df1 df1Var = if1Var.e;
                    float degrees = (float) Math.toDegrees(Math.atan2(f15, d2));
                    TextPaint paint = nf1Var.getEditText().getPaint();
                    int currentTextColor = nf1Var.getEditText().getCurrentTextColor();
                    float f16 = fArr[0];
                    float f17 = fArr[1];
                    float f18 = fArr[2];
                    if (nf1Var.getEditText().getLayout() != null) {
                        alignment = nf1Var.getEditText().getLayout().getAlignment();
                    } else {
                        alignment = null;
                    }
                    df1Var.d(d, f14, f11, f3, degrees, hypot, paint, currentTextColor, f16, f17, f18, alignment);
                    ViewParent parent = nf1Var.getParent();
                    df1 df1Var2 = if1Var.e;
                    if (parent == null) {
                        df1Var2.e(null, null);
                    } else {
                        df1Var2.e(nf1Var.x(-1), nf1Var.x(1));
                    }
                    if1Var.e.postOnAnimation(this);
                    return;
                }
                return;
            case 15:
                nf1 nf1Var2 = (nf1) this.b;
                if (nf1Var2.isAttachedToWindow()) {
                    nf1Var2.z();
                    nf1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                y42 y42Var2 = (y42) this.b;
                if (y42Var2.F4 == this) {
                    y42Var2.F4 = null;
                    y42Var2.P0();
                    return;
                }
                return;
            case 17:
                d72 d72Var = (d72) this.b;
                if (d72Var.W) {
                    d72Var.R.clear();
                    d72Var.T.clear();
                    d72Var.U.clear();
                    d72Var.f();
                    return;
                }
                return;
            case 18:
                s92 s92Var = (s92) this.b;
                t92 t92Var = s92Var.T;
                if (t92Var.b0 != null && !t92Var.c0) {
                    int computeVerticalScrollOffset = t92Var.N.computeVerticalScrollOffset();
                    if (t92Var.N.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (s92Var.e() - s92Var.r) + s92Var.n) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    float max = Math.max(0.0f, (t92Var.T - Math.max(0, computeVerticalScrollOffset - t92Var.getListTopPadding())) - cn.M(52.0f));
                    float max2 = Math.max(0.0f, ((t92Var.N.getMeasuredHeight() - (t92Var.T - computeVerticalScrollOffset)) - t92Var.getListTopPadding()) - cn.M(84.0f));
                    float M = cn.M(32.0f);
                    if (max < M && computeVerticalScrollOffset > t92Var.getListTopPadding()) {
                        f6 = (-(1.0f - (max / M))) * cn.M(6.0f);
                    } else if (max2 < M) {
                        f6 = cn.M(6.0f) * (1.0f - (max2 / M));
                    } else {
                        f6 = 0.0f;
                    }
                    int i14 = (int) f6;
                    if (Math.abs(i14) > 0 && t92Var.N.canScrollVertically(i14) && (f6 <= 0.0f || !z3)) {
                        t92Var.T += f6;
                        t92Var.N.scrollBy(0, i14);
                        s92Var.invalidate();
                    }
                    s92Var.P = true;
                    s92Var.postDelayed(this, 15L);
                    return;
                }
                return;
            case 19:
                ta2 ta2Var = (ta2) this.b;
                o1 o1Var = ta2Var.j1;
                y42 y42Var3 = ta2Var.d;
                ay8 ay8Var = ta2Var.v1;
                if (ay8Var != null) {
                    EditTextBoldCursor editField = ay8Var.getEditField();
                    if (!ta2Var.W && editField != null && ta2Var.V && !ta2Var.t1 && !cn.D && !cn.E && y42Var3.m()) {
                        editField.requestFocus();
                        y42Var3.v(editField);
                        cn.r(o1Var);
                        cn.h3(o1Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                try {
                    gv2.n((gv2) this.b);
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
                fm3 fm3Var = (fm3) this.b;
                fm3Var.r0.onDismiss(fm3Var.z0);
                return;
            case 23:
                cn.r(this);
                st3 st3Var = (st3) this.b;
                if (st3Var.r == 1 && st3Var.s != null) {
                    Editable text = st3Var.f.a.I0.getText();
                    if (text != null && text.toString().trim().length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (st3Var.s.getRightMode() == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j5 = st3Var.v0;
                    if (uptimeMillis2 - j5 >= 300) {
                        if (!z5) {
                            if (z4 && uptimeMillis2 - st3Var.Y > 1200 && uptimeMillis2 - st3Var.u0 > 1200) {
                                st3Var.s.setRightMode(2);
                                st3Var.v0 = uptimeMillis2;
                            }
                        } else if (!z4 || st3Var.Y > j5) {
                            st3Var.s.setRightMode(0);
                            st3Var.v0 = uptimeMillis2;
                        }
                    }
                    cn.h3(this, 50L);
                    return;
                }
                return;
            case 24:
                vt3 vt3Var = (vt3) this.b;
                vt3Var.m1 = false;
                if (vt3Var.isAttachedToWindow() && vt3Var.getVisibility() == 0) {
                    vt3Var.invalidate();
                    vt3Var.m1 = true;
                    vt3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                av3 av3Var = (av3) this.b;
                TextView textView = av3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    av3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                yu3[] yu3VarArr2 = (yu3[]) editableText.getSpans(0, editableText.length(), yu3.class);
                int length = yu3VarArr2.length;
                int i15 = 0;
                boolean z12 = false;
                while (true) {
                    int i16 = 33;
                    if (i15 < length) {
                        yu3 yu3Var = yu3VarArr2[i15];
                        int spanStart = editableText.getSpanStart(yu3Var);
                        int spanEnd = editableText.getSpanEnd(yu3Var);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            z8 = z9;
                            i8 = length;
                            yu3VarArr = yu3VarArr2;
                            if (uptimeMillis3 < (Math.max(0, yu3Var.c - 1) * 22) + yu3Var.a + 320) {
                                editableText.setSpan(yu3Var, spanStart, spanEnd, 33);
                                z12 = z8;
                                i15++;
                                length = i8;
                                yu3VarArr2 = yu3VarArr;
                                z9 = z8;
                            }
                        } else {
                            yu3VarArr = yu3VarArr2;
                            z8 = z9;
                            i8 = length;
                        }
                        editableText.removeSpan(yu3Var);
                        i15++;
                        length = i8;
                        yu3VarArr2 = yu3VarArr;
                        z9 = z8;
                    } else {
                        boolean z13 = z9;
                        float f19 = 0.5f;
                        xu3[] xu3VarArr2 = (xu3[]) editableText.getSpans(0, editableText.length(), xu3.class);
                        int length2 = xu3VarArr2.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            xu3 xu3Var = xu3VarArr2[i17];
                            int spanStart2 = editableText.getSpanStart(xu3Var);
                            int spanEnd2 = editableText.getSpanEnd(xu3Var);
                            if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                i5 = i9;
                                if (jz6.y((float) (uptimeMillis3 - xu3Var.a), 750.0f, 1.0f, 0.0f) >= 1.0f) {
                                    editableText.removeSpan(xu3Var);
                                    xu3VarArr = xu3VarArr2;
                                    i3 = length2;
                                    i4 = i17;
                                } else {
                                    long j6 = xu3Var.b;
                                    if (j6 <= 0) {
                                        j6 = xu3Var.a;
                                    }
                                    if (uptimeMillis3 >= j6 - 16) {
                                        if (!xu3Var.e) {
                                            xu3Var.e = z13;
                                            lt3 lt3Var = av3Var.h;
                                            if (lt3Var != null) {
                                                st3 st3Var2 = lt3Var.b;
                                                float[] fArr4 = st3Var2.H0;
                                                io ioVar = st3Var2.c0;
                                                if (ioVar != null && ioVar.c >= 0.2f && st3Var2.u(fArr4) && (layout = st3Var2.f.a.I0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                                    int lineForOffset = layout.getLineForOffset(spanStart2);
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                                    if (layout.getLineForOffset(spanEnd2) == lineForOffset) {
                                                        lineRight = layout.getPrimaryHorizontal(spanEnd2);
                                                    } else {
                                                        lineRight = layout.getLineRight(lineForOffset);
                                                    }
                                                    xu3VarArr = xu3VarArr2;
                                                    wt3 wt3Var = st3Var2.x;
                                                    float f20 = primaryHorizontal + fArr4[i5];
                                                    i3 = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr4[1];
                                                    float max3 = Math.max(primaryHorizontal, lineRight) + fArr4[i5];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr4[1];
                                                    int i18 = ((int) (st3Var2.U * 2.5f)) + 2;
                                                    Random random = wt3Var.t;
                                                    if (random.nextFloat() < f19) {
                                                        i7 = 1;
                                                    } else {
                                                        i7 = i5;
                                                    }
                                                    int i19 = i18 + i7;
                                                    int i20 = i5;
                                                    while (i20 < i19) {
                                                        wt3 wt3Var2 = wt3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f20) * random.nextFloat()) + f20;
                                                        float z14 = pl4.z(lineBottom, lineTop, k09.f(random, 0.85f, 0.15f), lineTop);
                                                        float M2 = cn.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        float f21 = lineTop;
                                                        double nextFloat = ((random.nextFloat() - f19) * 2.2f) - 1.5707963267948966d;
                                                        wt3Var2.j(max4, z14, ((float) Math.cos(nextFloat)) * M2, ((float) Math.sin(nextFloat)) * M2, k09.f(random, 0.55f, 0.45f), k09.f(random, f19, 0.55f));
                                                        i20++;
                                                        lineTop = f21;
                                                        wt3Var = wt3Var2;
                                                        i17 = i17;
                                                        f19 = 0.5f;
                                                    }
                                                } else {
                                                    xu3VarArr = xu3VarArr2;
                                                    i3 = length2;
                                                }
                                                i4 = i17;
                                                i6 = 33;
                                                editableText.setSpan(xu3Var, spanStart2, spanEnd2, i6);
                                            }
                                        }
                                        xu3VarArr = xu3VarArr2;
                                        i3 = length2;
                                        i4 = i17;
                                        i6 = i16;
                                        editableText.setSpan(xu3Var, spanStart2, spanEnd2, i6);
                                    } else {
                                        xu3VarArr = xu3VarArr2;
                                        i3 = length2;
                                        i4 = i17;
                                    }
                                    z12 = true;
                                }
                            } else {
                                xu3VarArr = xu3VarArr2;
                                i3 = length2;
                                i4 = i17;
                                i5 = i9;
                                editableText.removeSpan(xu3Var);
                            }
                            i17 = i4 + 1;
                            i9 = i5;
                            xu3VarArr2 = xu3VarArr;
                            length2 = i3;
                            i16 = 33;
                            f19 = 0.5f;
                            z13 = true;
                        }
                        for (wu3 wu3Var : (wu3[]) editableText.getSpans(i9, editableText.length(), wu3.class)) {
                            if (wu3Var.a != 0) {
                                int spanStart3 = editableText.getSpanStart(wu3Var);
                                int spanEnd3 = editableText.getSpanEnd(wu3Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    long j7 = wu3Var.a;
                                    if (j7 == 0 || uptimeMillis3 < j7 + 300) {
                                        editableText.setSpan(wu3Var, spanStart3, spanEnd3, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(wu3Var);
                            }
                        }
                        zu3 zu3Var = av3Var.j;
                        if (zu3Var != null && av3Var.m > 0.0f && editableText.getSpanStart(zu3Var) >= 0) {
                            z6 = false;
                            editableText.setSpan(av3Var.j, 0, editableText.length(), 18);
                            z7 = true;
                        } else {
                            z6 = false;
                            z7 = z12;
                        }
                        if (z7) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            av3Var.g = z6;
                            return;
                        }
                    }
                }
                break;
            case 26:
                if (!((pv3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i21 = 0;
                    while (i21 < ((pv3) this.b).a.size()) {
                        ov3 ov3Var = (ov3) ((pv3) this.b).a.get(i21);
                        if (ov3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            ov3Var.recycle();
                            ((pv3) this.b).a.remove(i21);
                            ((pv3) this.b).e--;
                            i21--;
                        }
                        i21++;
                    }
                }
                if (((pv3) this.b).a.isEmpty() && ((pv3) this.b).c.isEmpty()) {
                    ((pv3) this.b).h = false;
                    return;
                }
                Utilities.e.c(this, 30000L);
                ((pv3) this.b).h = true;
                return;
            case 27:
                gx3 gx3Var = (gx3) this.b;
                gx3Var.M.clear();
                gx3Var.getNotificationCenter().k(314, new Object[0]);
                return;
            case 28:
                zo zoVar = (zo) this.b;
                zoVar.a(true);
                zoVar.invalidateSelf();
                return;
            default:
                py3 py3Var2 = (py3) this.b;
                py3Var2.x = null;
                py3Var2.drawableStateChanged();
                return;
        }
    }
}
