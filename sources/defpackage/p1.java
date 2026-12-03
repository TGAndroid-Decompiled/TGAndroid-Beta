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
        fq3[] fq3VarArr;
        boolean z6;
        boolean z7;
        gq3[] gq3VarArr;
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
                pa6 pa6Var = t1Var.x;
                if (pa6Var != null) {
                    CharacterStyle characterStyle = pa6Var.i;
                    if (characterStyle instanceof gec) {
                        obj = ((gec) characterStyle).getURL();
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
                        ly0 g = ep9.g(1, null, t1Var.getContext(), false);
                        g.O = str;
                        g.P = false;
                        CharSequence[] charSequenceArr = {qf6.M0(2131747531, null), qf6.M0(2131751724, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                            @Override
                            public final void onClick(DialogInterface dialogInterface, int i8) {
                                t1 t1Var2 = (t1) p1.this.b;
                                e eVar = t1Var2.I;
                                if (i8 == 0) {
                                    t1Var2.d(clickableSpan, staticLayout, f8);
                                } else if (i8 == 1) {
                                    String str2 = str;
                                    pl.g(str2);
                                    if (pl.E3()) {
                                        if (str2.startsWith("@")) {
                                            zt2.v(null, 2131743304, c41.b0(eVar), 2131623994, 36);
                                        } else if (!str2.startsWith("#") && !str2.startsWith("$")) {
                                            zt2.v(null, 2131748664, c41.b0(eVar), 2131623994, 36);
                                        } else {
                                            zt2.v(null, 2131749108, c41.b0(eVar), 2131623994, 36);
                                        }
                                    }
                                }
                            }
                        };
                        g.L = charSequenceArr;
                        g.K = onClickListener;
                        g.G0 = new o1(this, (byte) 0);
                        g.show();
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
                xy xyVar = (xy) this.b;
                if (xyVar.O == this && !(z = xyVar.N)) {
                    xyVar.O = null;
                    if (!xyVar.T.a) {
                        xyVar.P = true;
                        return;
                    } else if (!z) {
                        xyVar.d.setVisibility(0);
                        x22 x22Var = (x22) xyVar;
                        x22Var.p1.setTranslationX(0.0f);
                        x22Var.d.setTranslationY(x22Var.d.getMeasuredHeight());
                        AnimatorSet animatorSet = new AnimatorSet();
                        x22Var.S3 = animatorSet;
                        d22 d22Var = x22Var.Q3;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(x22Var, d22Var, 0.0f, 400.0f));
                        x22Var.S3.setDuration(400L);
                        x22Var.S3.setStartDelay(20L);
                        Float valueOf = Float.valueOf(0.0f);
                        d22Var.getClass();
                        d22Var.a(x22Var, valueOf);
                        x22Var.S3.start();
                        nva nvaVar = x22Var.R3;
                        if (nvaVar != null) {
                            nvaVar.d();
                        }
                        nva nvaVar2 = new nva((Object) x22Var.d, (on4) nva.p, 0.0f);
                        x22Var.R3 = nvaVar2;
                        ova ovaVar = nvaVar2.m;
                        if (x22Var.I0) {
                            f = 0.86f;
                        } else {
                            f = 0.75f;
                        }
                        ovaVar.a(f);
                        x22Var.R3.m.b(350.0f);
                        x22Var.R3.h();
                        x22Var.E = (byte) 1;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        x22Var.y = animatorSet2;
                        y9 y9Var = x22Var.f;
                        eo eoVar = go.d;
                        if (x22Var.h) {
                            i = x22Var.n;
                        } else {
                            i = 0;
                        }
                        animatorSet2.playTogether(ObjectAnimator.ofInt(y9Var, eoVar, i));
                        x22Var.y.setDuration(400L);
                        x22Var.y.setStartDelay(20L);
                        x22Var.y.setInterpolator(x22Var.F);
                        co coVar = new co((int[]) null);
                        x22Var.T3 = new ko1(x22Var, coVar, x22Var.x, (byte) 14);
                        x22Var.R3.a(new gx0(x22Var, (byte) 4));
                        x22Var.y.addListener(new ry(x22Var, (byte) 2));
                        coVar.d();
                        es7.e().k(99, 512);
                        x22Var.y.start();
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        x22Var.H();
                        x22Var.b.invalidate();
                        ofFloat.addUpdateListener(new a12(x22Var, (byte) 1));
                        ofFloat.setStartDelay(25L);
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(k63.f);
                        ofFloat.start();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                m20 m20Var = (m20) this.b;
                g30 g30Var = m20Var.E;
                if (MediaController.z().v0 != null) {
                    int i8 = g30Var.y2 + 1;
                    g30Var.y2 = i8;
                    if (i8 == 1) {
                        m20Var.w = true;
                        g30Var.w2 = 1;
                        if (MediaController.z().G()) {
                            g30Var.N0();
                        } else if (g30Var.w2 == 1) {
                            pl.r(g30Var.D2);
                            g30Var.A2 = 0L;
                        }
                        MediaController.z().o0(true, 4.0f);
                        pl.f3(this, 2000L);
                        return;
                    } else if (i8 == 2) {
                        MediaController.z().o0(true, 7.0f);
                        pl.f3(this, 2000L);
                        return;
                    } else {
                        MediaController.z().o0(true, 13.0f);
                        return;
                    }
                }
                return;
            case 5:
                g30 g30Var2 = (g30) this.b;
                mlc mlcVar = MediaController.z().j0;
                if (mlcVar == null) {
                    U = 0;
                } else {
                    U = mlcVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f9 = g30Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = currentTimeMillis - g30Var2.z2;
                    g30Var2.z2 = currentTimeMillis;
                    long j4 = currentTimeMillis - g30Var2.A2;
                    int i9 = g30Var2.y2;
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
                    g30Var2.x2 = f10;
                    u87 u87Var = MediaController.z().v0;
                    if (u87Var != null && u87Var.J3()) {
                        if (!MediaController.z().G()) {
                            MediaController.z().v0.b0 = g30Var2.x2;
                        }
                        g30Var2.R0(u87Var, false);
                    }
                    if (g30Var2.w2 == 1 && g30Var2.y2 > 0 && MediaController.z().G()) {
                        if (j4 > 200 || g30Var2.x2 == 0.0f) {
                            g30Var2.A2 = currentTimeMillis;
                            MediaController.z().k0(MediaController.z().v0, f10);
                        }
                        if (g30Var2.y2 > 0 && g30Var2.x2 > 0.0f) {
                            pl.f3(g30Var2.D2, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                g30Var2.z2 = System.currentTimeMillis();
                return;
            case 6:
                ?? eVar = new e(null);
                eVar.P = new bm6();
                eVar.Q = new ArrayList();
                eVar.y = (byte) 1;
                eVar.H = false;
                u70 u70Var = (u70) this.b;
                eVar.T = u70Var.Z();
                eVar.n = new m0(this, (byte) 25);
                u70Var.presentFragment((e) eVar);
                return;
            case 7:
                vb6 vb6Var = (vb6) this.b;
                xt3 xt3Var = vb6Var.c;
                n80 n80Var = vb6Var.a;
                if (vb6Var.E) {
                    if (vb6Var.x) {
                        vb6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        n80Var.d = currentAnimationTimeMillis;
                        n80Var.f = -1L;
                        n80Var.e = currentAnimationTimeMillis;
                        n80Var.g = 0.5f;
                    }
                    if ((n80Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > n80Var.f + n80Var.h) || !vb6Var.e()) {
                        vb6Var.E = false;
                        return;
                    }
                    if (vb6Var.y) {
                        vb6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        xt3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (n80Var.e != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a = n80Var.a(currentAnimationTimeMillis2);
                        n80Var.e = currentAnimationTimeMillis2;
                        vb6Var.G.scrollListBy((int) (((float) (currentAnimationTimeMillis2 - n80Var.e)) * ((a * 4.0f) + ((-4.0f) * a * a)) * n80Var.c));
                        WeakHashMap weakHashMap = knc.a;
                        xt3Var.postOnAnimation(this);
                        return;
                    }
                    el4.i("Cannot compute scroll delta before calling start()");
                    return;
                }
                return;
            case 8:
                hg0 hg0Var = (hg0) this.b;
                eg0 eg0Var = hg0Var.b;
                if (eg0Var == null) {
                    eg0Var = new eg0(hg0Var, (byte) 0);
                    hg0Var.b = eg0Var;
                }
                int i10 = hg0Var.c + 1;
                hg0Var.c = i10;
                eg0Var.b = i10;
                hg0Var.postDelayed(eg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 9:
                for (Thread thread : cl0.w.keySet()) {
                    if (!thread.isAlive()) {
                        cl0.w.remove(thread);
                    }
                }
                if (!cl0.w.isEmpty()) {
                    pl.f3(((cl0) this.b).p, 5000L);
                    return;
                } else {
                    cl0.x = false;
                    return;
                }
            case 10:
                ly0 ly0Var = (ly0) this.b;
                if (ly0Var.G == this && !(z2 = ly0Var.I)) {
                    ly0Var.G = null;
                    k63 k63Var = ly0Var.j0;
                    if (!z2) {
                        ly0Var.b.setVisibility(0);
                        ly0Var.f0();
                        if (ly0Var.J) {
                            ly0Var.c.setLayerType(2, null);
                        }
                        boolean z10 = ly0Var.T0;
                        ViewGroup viewGroup = ly0Var.b;
                        if (z10) {
                            viewGroup.setTranslationX(pl.M(48.0f));
                            ly0Var.b.setAlpha(0.0f);
                            ly0Var.b.setTranslationY(0.0f);
                        } else {
                            viewGroup.setTranslationY(Math.max(0, Math.min(pl.n, ly0Var.K())) + pl.M(10.0f) + ly0Var.L() + ly0Var.e);
                        }
                        ly0Var.b0();
                        ly0Var.z0 = (byte) 1;
                        ValueAnimator valueAnimator2 = ly0Var.A0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ly0Var.B0, 1.0f);
                        ly0Var.A0 = ofFloat2;
                        ofFloat2.addUpdateListener(new zx0(ly0Var, (byte) 0));
                        ly0Var.y0 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(ly0Var.b, View.TRANSLATION_X, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(ly0Var.b, View.ALPHA, 1.0f));
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ly0Var.b, View.TRANSLATION_Y, 0.0f);
                        ofFloat3.addUpdateListener(new zx0(ly0Var, (byte) 1));
                        arrayList.add(ofFloat3);
                        pc pcVar = ly0Var.Y;
                        eo eoVar2 = go.d;
                        if (ly0Var.n0) {
                            i2 = ly0Var.o0;
                        } else {
                            i2 = 0;
                        }
                        arrayList.add(ObjectAnimator.ofInt(pcVar, eoVar2, i2));
                        arrayList.add(ly0Var.A0);
                        ly0Var.y(arrayList, true);
                        ly0Var.y0.playTogether(arrayList);
                        boolean z11 = ly0Var.T0;
                        AnimatorSet animatorSet3 = ly0Var.y0;
                        if (z11) {
                            animatorSet3.setDuration(250L);
                            ly0Var.y0.setInterpolator(k63.f);
                        } else {
                            animatorSet3.setDuration(ly0Var.i0);
                            ly0Var.y0.setInterpolator(k63Var);
                        }
                        AnimatorSet animatorSet4 = ly0Var.y0;
                        if (ly0Var.y) {
                            j2 = 0;
                        } else {
                            j2 = 20;
                        }
                        animatorSet4.setStartDelay(j2);
                        ly0Var.y0.setInterpolator(k63Var);
                        ly0Var.K0.d();
                        ly0Var.y0.addListener(new ey0(ly0Var, (byte) 0));
                        if (ly0Var.J0) {
                            es7.e().k(99, 512);
                        }
                        ly0Var.y0.start();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.Z == this) {
                    if (pl.p2(true)) {
                        if (e21.a) {
                            ve4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (e21.a) {
                        ve4.b("didn't pass lock check");
                    }
                    bubbleActivity.Z = null;
                    return;
                }
                return;
            case 12:
                mb1 mb1Var = (mb1) this.b;
                CameraView cameraView = mb1Var.d;
                if (cameraView != null && !mb1Var.P && cameraView.getCameraSession() != null) {
                    mb1Var.f.post(new ts0(this, (byte) 18));
                    return;
                }
                return;
            case 13:
                ac1 ac1Var = (ac1) this.b;
                ac1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                ac1Var.f.performHapticFeedback(0);
                Runnable runnable = ac1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                gd1 gd1Var = (gd1) this.b;
                ld1 ld1Var = gd1Var.f;
                if (ld1Var != null && gd1Var.e != null) {
                    float[] fArr = gd1Var.h;
                    float[] fArr2 = gd1Var.g;
                    float width = ld1Var.getWidth();
                    float height = ld1Var.getHeight();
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
                        gd1Var.d(ld1Var, f3, f4);
                        f11 = Math.min(f11, fArr2[1]);
                        f12 = Math.max(f12, fArr2[1]);
                    }
                    float f13 = width / 2.0f;
                    float f14 = height / 2.0f;
                    float d = gd1Var.d(ld1Var, f13, f14);
                    float f15 = fArr2[1];
                    float d2 = gd1Var.d(ld1Var, width, f14) - d;
                    float f16 = fArr2[1] - f15;
                    if (width <= 0.0f) {
                        hypot = 1.0f;
                    } else {
                        hypot = ((float) Math.hypot(d2, f16)) / f13;
                    }
                    gd1.g(ld1Var, fArr);
                    bd1 bd1Var = gd1Var.e;
                    float degrees = (float) Math.toDegrees(Math.atan2(f16, d2));
                    TextPaint paint = ld1Var.getEditText().getPaint();
                    int currentTextColor = ld1Var.getEditText().getCurrentTextColor();
                    float f17 = fArr[0];
                    float f18 = fArr[1];
                    float f19 = fArr[2];
                    if (ld1Var.getEditText().getLayout() != null) {
                        alignment = ld1Var.getEditText().getLayout().getAlignment();
                    } else {
                        alignment = null;
                    }
                    bd1Var.d(d, f15, f11, f12, degrees, hypot, paint, currentTextColor, f17, f18, f19, alignment);
                    ViewParent parent = ld1Var.getParent();
                    bd1 bd1Var2 = gd1Var.e;
                    if (parent == null) {
                        bd1Var2.e(null, null);
                    } else {
                        bd1Var2.e(ld1Var.x(-1), ld1Var.x(1));
                    }
                    gd1Var.e.postOnAnimation(this);
                    return;
                }
                return;
            case 15:
                ld1 ld1Var2 = (ld1) this.b;
                if (ld1Var2.isAttachedToWindow()) {
                    ld1Var2.z();
                    ld1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                x22 x22Var2 = (x22) this.b;
                if (x22Var2.C4 == this) {
                    x22Var2.C4 = null;
                    x22Var2.P0();
                    return;
                }
                return;
            case 17:
                c52 c52Var = (c52) this.b;
                if (c52Var.T) {
                    c52Var.O.clear();
                    c52Var.Q.clear();
                    c52Var.R.clear();
                    c52Var.f();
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
                    float max = Math.max(0.0f, (q72Var.Q - Math.max(0, computeVerticalScrollOffset - q72Var.getListTopPadding())) - pl.M(52.0f));
                    float max2 = Math.max(0.0f, ((q72Var.K.getMeasuredHeight() - (q72Var.Q - computeVerticalScrollOffset)) - q72Var.getListTopPadding()) - pl.M(84.0f));
                    float M = pl.M(32.0f);
                    if (max < M && computeVerticalScrollOffset > q72Var.getListTopPadding()) {
                        f5 = (-(1.0f - (max / M))) * pl.M(6.0f);
                    } else if (max2 < M) {
                        f5 = pl.M(6.0f) * (1.0f - (max2 / M));
                    } else {
                        f5 = 0.0f;
                    }
                    int i12 = (int) f5;
                    if (Math.abs(i12) > 0 && q72Var.K.canScrollVertically(i12) && (f5 <= 0.0f || !z3)) {
                        q72Var.Q += f5;
                        q72Var.K.scrollBy(0, i12);
                        p72Var.invalidate();
                    }
                    p72Var.M = true;
                    p72Var.postDelayed(this, 15L);
                    return;
                }
                return;
            case 19:
                p82 p82Var = (p82) this.b;
                p1 p1Var = p82Var.g1;
                x22 x22Var3 = p82Var.d;
                fn8 fn8Var = p82Var.s1;
                if (fn8Var != null) {
                    EditTextBoldCursor editField = fn8Var.getEditField();
                    if (!p82Var.T && editField != null && p82Var.S && !p82Var.q1 && !pl.D && !pl.E && x22Var3.m()) {
                        editField.requestFocus();
                        x22Var3.v(editField);
                        pl.r(p1Var);
                        pl.f3(p1Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                try {
                    gs2.n((gs2) this.b);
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
                sh3 sh3Var = (sh3) this.b;
                sh3Var.o0.onDismiss(sh3Var.w0);
                return;
            case 23:
                pl.r(this);
                dp3 dp3Var = (dp3) this.b;
                if (dp3Var.r == 1 && dp3Var.s != null) {
                    Editable text = dp3Var.f.a.F0.getText();
                    if (text != null && text.toString().trim().length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (dp3Var.s.getRightMode() == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j5 = dp3Var.s0;
                    if (uptimeMillis2 - j5 >= 300) {
                        if (!z5) {
                            if (z4 && uptimeMillis2 - dp3Var.V > 1200 && uptimeMillis2 - dp3Var.r0 > 1200) {
                                dp3Var.s.setRightMode(2);
                                dp3Var.s0 = uptimeMillis2;
                            }
                        } else if (!z4 || dp3Var.V > j5) {
                            dp3Var.s.setRightMode(0);
                            dp3Var.s0 = uptimeMillis2;
                        }
                    }
                    pl.f3(this, 50L);
                    return;
                }
                return;
            case 24:
                gp3 gp3Var = (gp3) this.b;
                gp3Var.j1 = false;
                if (gp3Var.isAttachedToWindow() && gp3Var.getVisibility() == 0) {
                    gp3Var.invalidate();
                    gp3Var.j1 = true;
                    gp3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                jq3 jq3Var = (jq3) this.b;
                TextView textView = jq3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    jq3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                hq3[] hq3VarArr = (hq3[]) editableText.getSpans(0, editableText.length(), hq3.class);
                int length = hq3VarArr.length;
                int i13 = 0;
                boolean z12 = false;
                while (true) {
                    int i14 = 33;
                    if (i13 < length) {
                        hq3 hq3Var = hq3VarArr[i13];
                        int spanStart = editableText.getSpanStart(hq3Var);
                        int spanEnd = editableText.getSpanEnd(hq3Var);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            z8 = z9;
                            if (uptimeMillis3 < (Math.max(i7, hq3Var.c - 1) * 22) + hq3Var.a + 320) {
                                editableText.setSpan(hq3Var, spanStart, spanEnd, 33);
                                z12 = z8;
                                i13++;
                                z9 = z8;
                                i7 = 0;
                            }
                        } else {
                            z8 = z9;
                        }
                        editableText.removeSpan(hq3Var);
                        i13++;
                        z9 = z8;
                        i7 = 0;
                    } else {
                        boolean z13 = z9;
                        float f20 = 0.5f;
                        gq3[] gq3VarArr2 = (gq3[]) editableText.getSpans(0, editableText.length(), gq3.class);
                        int length2 = gq3VarArr2.length;
                        int i15 = 0;
                        while (i15 < length2) {
                            gq3 gq3Var = gq3VarArr2[i15];
                            int spanStart2 = editableText.getSpanStart(gq3Var);
                            int spanEnd2 = editableText.getSpanEnd(gq3Var);
                            if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                if (x07.d((float) (uptimeMillis3 - gq3Var.a), 750.0f, 1.0f, f7) >= 1.0f) {
                                    editableText.removeSpan(gq3Var);
                                    gq3VarArr = gq3VarArr2;
                                    i3 = length2;
                                    i4 = i15;
                                    f6 = f7;
                                } else {
                                    long j6 = gq3Var.b;
                                    if (j6 <= 0) {
                                        j6 = gq3Var.a;
                                    }
                                    if (uptimeMillis3 >= j6 - 16) {
                                        if (!gq3Var.e) {
                                            gq3Var.e = z13;
                                            vo3 vo3Var = jq3Var.h;
                                            if (vo3Var != null) {
                                                dp3 dp3Var2 = vo3Var.b;
                                                float[] fArr3 = dp3Var2.E0;
                                                um umVar = dp3Var2.Z;
                                                if (umVar != null && umVar.c >= 0.2f && dp3Var2.u(fArr3) && (layout = dp3Var2.f.a.F0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                                    int lineForOffset = layout.getLineForOffset(spanStart2);
                                                    f6 = f7;
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                                    if (layout.getLineForOffset(spanEnd2) == lineForOffset) {
                                                        lineRight = layout.getPrimaryHorizontal(spanEnd2);
                                                    } else {
                                                        lineRight = layout.getLineRight(lineForOffset);
                                                    }
                                                    gq3VarArr = gq3VarArr2;
                                                    hp3 hp3Var = dp3Var2.x;
                                                    float f21 = primaryHorizontal + fArr3[0];
                                                    i3 = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr3[1];
                                                    float max3 = Math.max(primaryHorizontal, lineRight) + fArr3[0];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr3[1];
                                                    int i16 = ((int) (dp3Var2.R * 2.5f)) + 2;
                                                    Random random = hp3Var.t;
                                                    if (random.nextFloat() < f20) {
                                                        i6 = 1;
                                                    } else {
                                                        i6 = 0;
                                                    }
                                                    int i17 = i16 + i6;
                                                    int i18 = 0;
                                                    while (i18 < i17) {
                                                        hp3 hp3Var2 = hp3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f21) * random.nextFloat()) + f21;
                                                        float z14 = en4.z(lineBottom, lineTop, op8.e(random, 0.85f, 0.15f), lineTop);
                                                        float M2 = pl.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        double nextFloat = ((random.nextFloat() - f20) * 2.2f) - 1.5707963267948966d;
                                                        hp3Var2.j(max4, z14, ((float) Math.cos(nextFloat)) * M2, ((float) Math.sin(nextFloat)) * M2, op8.e(random, 0.55f, 0.45f), op8.e(random, f20, 0.55f));
                                                        i18++;
                                                        lineTop = lineTop;
                                                        hp3Var = hp3Var2;
                                                        i15 = i15;
                                                        f20 = 0.5f;
                                                    }
                                                    i4 = i15;
                                                } else {
                                                    gq3VarArr = gq3VarArr2;
                                                    i3 = length2;
                                                    i4 = i15;
                                                    f6 = f7;
                                                }
                                                i5 = 33;
                                                editableText.setSpan(gq3Var, spanStart2, spanEnd2, i5);
                                            }
                                        }
                                        gq3VarArr = gq3VarArr2;
                                        i3 = length2;
                                        i4 = i15;
                                        f6 = f7;
                                        i5 = i14;
                                        editableText.setSpan(gq3Var, spanStart2, spanEnd2, i5);
                                    } else {
                                        gq3VarArr = gq3VarArr2;
                                        i3 = length2;
                                        i4 = i15;
                                        f6 = f7;
                                    }
                                    z12 = true;
                                }
                            } else {
                                gq3VarArr = gq3VarArr2;
                                i3 = length2;
                                i4 = i15;
                                f6 = f7;
                                editableText.removeSpan(gq3Var);
                            }
                            i15 = i4 + 1;
                            gq3VarArr2 = gq3VarArr;
                            length2 = i3;
                            f7 = f6;
                            i14 = 33;
                            z13 = true;
                            f20 = 0.5f;
                        }
                        float f22 = f7;
                        for (fq3 fq3Var : (fq3[]) editableText.getSpans(0, editableText.length(), fq3.class)) {
                            if (fq3Var.a != 0) {
                                int spanStart3 = editableText.getSpanStart(fq3Var);
                                int spanEnd3 = editableText.getSpanEnd(fq3Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    long j7 = fq3Var.a;
                                    if (j7 == 0 || uptimeMillis3 < j7 + 300) {
                                        editableText.setSpan(fq3Var, spanStart3, spanEnd3, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(fq3Var);
                            }
                        }
                        iq3 iq3Var = jq3Var.j;
                        if (iq3Var != null && jq3Var.m > f22 && editableText.getSpanStart(iq3Var) >= 0) {
                            z6 = false;
                            editableText.setSpan(jq3Var.j, 0, editableText.length(), 18);
                            z7 = true;
                        } else {
                            z6 = false;
                            z7 = z12;
                        }
                        if (z7) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            jq3Var.g = z6;
                            return;
                        }
                    }
                }
                break;
            case 26:
                if (!((xq3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i19 = 0;
                    while (i19 < ((xq3) this.b).a.size()) {
                        wq3 wq3Var = (wq3) ((xq3) this.b).a.get(i19);
                        if (wq3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            wq3Var.recycle();
                            ((xq3) this.b).a.remove(i19);
                            ((xq3) this.b).e--;
                            i19--;
                        }
                        i19++;
                    }
                }
                if (((xq3) this.b).a.isEmpty() && ((xq3) this.b).c.isEmpty()) {
                    ((xq3) this.b).h = false;
                    return;
                }
                Utilities.e.c(this, 30000L);
                ((xq3) this.b).h = true;
                return;
            case 27:
                ns3 ns3Var = (ns3) this.b;
                ns3Var.J.clear();
                ns3Var.getNotificationCenter().k(308, new Object[0]);
                return;
            case 28:
                ln lnVar = (ln) this.b;
                lnVar.a(true);
                lnVar.invalidateSelf();
                return;
            default:
                xt3 xt3Var2 = (xt3) this.b;
                xt3Var2.x = null;
                xt3Var2.drawableStateChanged();
                return;
        }
    }
}
