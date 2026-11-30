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
        long U;
        long j;
        float f;
        boolean z;
        int i;
        long j2;
        float hypot;
        Layout.Alignment alignment;
        float f2;
        float f3;
        boolean z2;
        float f4;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ro3[] ro3VarArr;
        int i2;
        int i3;
        int i4;
        Layout layout;
        float lineRight;
        int i5;
        boolean z7;
        int i6;
        int i7;
        boolean z8 = true;
        int i8 = 0;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.b;
                w86 w86Var = t1Var.x;
                if (w86Var != null) {
                    CharacterStyle characterStyle = w86Var.i;
                    if (characterStyle instanceof ecc) {
                        obj = ((ecc) characterStyle).getURL();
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
                    final float f5 = t1Var.y;
                    if (t1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) t1Var.x.i;
                        nx0 h = jl9.h(1, null, t1Var.getContext(), false);
                        h.P = str;
                        h.Q = false;
                        CharSequence[] charSequenceArr = {xd6.M0(2131747536, null), xd6.M0(2131751724, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                            @Override
                            public final void onClick(DialogInterface dialogInterface, int i9) {
                                t1 t1Var2 = (t1) p1.this.b;
                                e eVar = t1Var2.I;
                                if (i9 == 0) {
                                    t1Var2.d(clickableSpan, staticLayout, f5);
                                } else if (i9 == 1) {
                                    String str2 = str;
                                    hl.g(str2);
                                    if (hl.D3()) {
                                        if (str2.startsWith("@")) {
                                            ls2.u(null, 2131743312, e31.b0(eVar), 2131623994, 36);
                                        } else if (!str2.startsWith("#") && !str2.startsWith("$")) {
                                            ls2.u(null, 2131748667, e31.b0(eVar), 2131623994, 36);
                                        } else {
                                            ls2.u(null, 2131749108, e31.b0(eVar), 2131623994, 36);
                                        }
                                    }
                                }
                            }
                        };
                        h.M = charSequenceArr;
                        h.L = onClickListener;
                        h.I0 = new o1(this, (byte) 0);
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
                n10 n10Var = (n10) this.b;
                i20 i20Var = n10Var.E;
                if (MediaController.z().v0 != null) {
                    int i9 = i20Var.C2 + 1;
                    i20Var.C2 = i9;
                    if (i9 == 1) {
                        n10Var.w = true;
                        i20Var.A2 = 1;
                        if (MediaController.z().G()) {
                            i20Var.T0();
                        } else if (i20Var.A2 == 1) {
                            hl.r(i20Var.H2);
                            i20Var.E2 = 0L;
                        }
                        MediaController.z().o0(true, 4.0f);
                        hl.e3(this, 2000L);
                        return;
                    } else if (i9 == 2) {
                        MediaController.z().o0(true, 7.0f);
                        hl.e3(this, 2000L);
                        return;
                    } else {
                        MediaController.z().o0(true, 13.0f);
                        return;
                    }
                }
                return;
            case 4:
                i20 i20Var2 = (i20) this.b;
                jjc jjcVar = MediaController.z().j0;
                if (jjcVar == null) {
                    U = 0;
                } else {
                    U = jjcVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f6 = i20Var2.B2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = currentTimeMillis - i20Var2.D2;
                    i20Var2.D2 = currentTimeMillis;
                    long j4 = currentTimeMillis - i20Var2.E2;
                    int i10 = i20Var2.C2;
                    if (i10 == 1) {
                        j = 3;
                    } else if (i10 == 2) {
                        j = 6;
                    } else {
                        j = 12;
                    }
                    float f7 = ((f6 * f) + ((float) ((j * j3) - j3))) / ((float) U);
                    if (f7 < 0.0f) {
                        f7 = 0.0f;
                    }
                    i20Var2.B2 = f7;
                    a77 a77Var = MediaController.z().v0;
                    if (a77Var != null && a77Var.I3()) {
                        if (!MediaController.z().G()) {
                            MediaController.z().v0.b0 = i20Var2.B2;
                        }
                        i20Var2.X0(a77Var, false);
                    }
                    if (i20Var2.A2 == 1 && i20Var2.C2 > 0 && MediaController.z().G()) {
                        if (j4 > 200 || i20Var2.B2 == 0.0f) {
                            i20Var2.E2 = currentTimeMillis;
                            MediaController.z().k0(MediaController.z().v0, f7);
                        }
                        if (i20Var2.C2 > 0 && i20Var2.B2 > 0.0f) {
                            hl.e3(i20Var2.H2, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                i20Var2.D2 = System.currentTimeMillis();
                return;
            case 5:
                ?? eVar = new e(null);
                eVar.P = new ik6();
                eVar.Q = new ArrayList();
                eVar.y = (byte) 1;
                eVar.H = false;
                w60 w60Var = (w60) this.b;
                eVar.T = w60Var.Y();
                eVar.n = new m0(this, (byte) 24);
                w60Var.presentFragment((e) eVar);
                return;
            case 6:
                ca6 ca6Var = (ca6) this.b;
                is3 is3Var = ca6Var.c;
                p70 p70Var = ca6Var.a;
                if (ca6Var.E) {
                    if (ca6Var.x) {
                        ca6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        p70Var.d = currentAnimationTimeMillis;
                        p70Var.f = -1L;
                        p70Var.e = currentAnimationTimeMillis;
                        p70Var.g = 0.5f;
                    }
                    if ((p70Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > p70Var.f + p70Var.h) || !ca6Var.e()) {
                        ca6Var.E = false;
                        return;
                    }
                    if (ca6Var.y) {
                        ca6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        is3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (p70Var.e != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a = p70Var.a(currentAnimationTimeMillis2);
                        p70Var.e = currentAnimationTimeMillis2;
                        ca6Var.G.scrollListBy((int) (((float) (currentAnimationTimeMillis2 - p70Var.e)) * ((a * 4.0f) + ((-4.0f) * a * a)) * p70Var.c));
                        WeakHashMap weakHashMap = hlc.a;
                        is3Var.postOnAnimation(this);
                        return;
                    }
                    oj4.i("Cannot compute scroll delta before calling start()");
                    return;
                }
                return;
            case 7:
                jf0 jf0Var = (jf0) this.b;
                gf0 gf0Var = jf0Var.b;
                if (gf0Var == null) {
                    gf0Var = new gf0(jf0Var, (byte) 0);
                    jf0Var.b = gf0Var;
                }
                int i11 = jf0Var.c + 1;
                jf0Var.c = i11;
                gf0Var.b = i11;
                jf0Var.postDelayed(gf0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 8:
                for (Thread thread : ek0.w.keySet()) {
                    if (!thread.isAlive()) {
                        ek0.w.remove(thread);
                    }
                }
                if (!ek0.w.isEmpty()) {
                    hl.e3(((ek0) this.b).p, 5000L);
                    return;
                } else {
                    ek0.x = false;
                    return;
                }
            case 9:
                nx0 nx0Var = (nx0) this.b;
                if (nx0Var.H == this && !(z = nx0Var.J)) {
                    nx0Var.H = null;
                    if (!z) {
                        nx0Var.b.setVisibility(0);
                        if (!nx0Var.k0()) {
                            if (nx0Var.K) {
                                nx0Var.c.setLayerType(2, null);
                            }
                            boolean z9 = nx0Var.V0;
                            ViewGroup viewGroup = nx0Var.b;
                            if (z9) {
                                viewGroup.setTranslationX(hl.M(48.0f));
                                nx0Var.b.setAlpha(0.0f);
                                nx0Var.b.setTranslationY(0.0f);
                            } else {
                                viewGroup.setTranslationY(Math.max(0, Math.min(hl.n, nx0Var.O())) + hl.M(10.0f) + nx0Var.P() + nx0Var.f);
                            }
                            nx0Var.f0();
                            nx0Var.B0 = (byte) 1;
                            ValueAnimator valueAnimator2 = nx0Var.C0;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(nx0Var.D0, 1.0f);
                            nx0Var.C0 = ofFloat;
                            ofFloat.addUpdateListener(new bx0(nx0Var, (byte) 0));
                            nx0Var.A0 = new AnimatorSet();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(ObjectAnimator.ofFloat(nx0Var.b, View.TRANSLATION_X, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(nx0Var.b, View.ALPHA, 1.0f));
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(nx0Var.b, View.TRANSLATION_Y, 0.0f);
                            ofFloat2.addUpdateListener(new bx0(nx0Var, (byte) 1));
                            arrayList.add(ofFloat2);
                            hc hcVar = nx0Var.Z;
                            qn qnVar = sn.d;
                            if (nx0Var.p0) {
                                i = nx0Var.q0;
                            } else {
                                i = 0;
                            }
                            arrayList.add(ObjectAnimator.ofInt(hcVar, qnVar, i));
                            arrayList.add(nx0Var.C0);
                            nx0Var.C(arrayList, true);
                            nx0Var.A0.playTogether(arrayList);
                            boolean z10 = nx0Var.V0;
                            AnimatorSet animatorSet = nx0Var.A0;
                            if (z10) {
                                animatorSet.setDuration(250L);
                                nx0Var.A0.setInterpolator(v43.f);
                            } else {
                                animatorSet.setDuration(nx0Var.k0);
                                nx0Var.A0.setInterpolator(nx0Var.l0);
                            }
                            AnimatorSet animatorSet2 = nx0Var.A0;
                            if (nx0Var.E) {
                                j2 = 0;
                            } else {
                                j2 = 20;
                            }
                            animatorSet2.setStartDelay(j2);
                            nx0Var.A0.setInterpolator(nx0Var.l0);
                            nx0Var.M0.d();
                            nx0Var.A0.addListener(new gx0(nx0Var, (byte) 0));
                            if (nx0Var.L0) {
                                lq7.e().k(99, 512);
                            }
                            nx0Var.A0.start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.Z == this) {
                    if (hl.o2(true)) {
                        if (g11.a) {
                            ed4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (g11.a) {
                        ed4.b("didn't pass lock check");
                    }
                    bubbleActivity.Z = null;
                    return;
                }
                return;
            case 11:
                na1 na1Var = (na1) this.b;
                CameraView cameraView = na1Var.d;
                if (cameraView != null && !na1Var.P && cameraView.getCameraSession() != null) {
                    na1Var.f.post(new fv0(this, (byte) 16));
                    return;
                }
                return;
            case 12:
                bb1 bb1Var = (bb1) this.b;
                bb1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                bb1Var.f.performHapticFeedback(0);
                Runnable runnable = bb1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 13:
                ic1 ic1Var = (ic1) this.b;
                nc1 nc1Var = ic1Var.f;
                if (nc1Var != null && ic1Var.e != null) {
                    float[] fArr = ic1Var.h;
                    float[] fArr2 = ic1Var.g;
                    float width = nc1Var.getWidth();
                    float height = nc1Var.getHeight();
                    float f8 = Float.MAX_VALUE;
                    float f9 = -3.4028235E38f;
                    for (int i12 = 0; i12 < 4; i12++) {
                        if (i12 % 2 == 0) {
                            f2 = 0.0f;
                        } else {
                            f2 = width;
                        }
                        if (i12 < 2) {
                            f3 = 0.0f;
                        } else {
                            f3 = height;
                        }
                        ic1Var.d(nc1Var, f2, f3);
                        f8 = Math.min(f8, fArr2[1]);
                        f9 = Math.max(f9, fArr2[1]);
                    }
                    float f10 = width / 2.0f;
                    float f11 = height / 2.0f;
                    float d = ic1Var.d(nc1Var, f10, f11);
                    float f12 = fArr2[1];
                    float d2 = ic1Var.d(nc1Var, width, f11) - d;
                    float f13 = fArr2[1] - f12;
                    if (width <= 0.0f) {
                        hypot = 1.0f;
                    } else {
                        hypot = ((float) Math.hypot(d2, f13)) / f10;
                    }
                    ic1.g(nc1Var, fArr);
                    dc1 dc1Var = ic1Var.e;
                    float degrees = (float) Math.toDegrees(Math.atan2(f13, d2));
                    TextPaint paint = nc1Var.getEditText().getPaint();
                    int currentTextColor = nc1Var.getEditText().getCurrentTextColor();
                    float f14 = fArr[0];
                    float f15 = fArr[1];
                    float f16 = fArr[2];
                    if (nc1Var.getEditText().getLayout() != null) {
                        alignment = nc1Var.getEditText().getLayout().getAlignment();
                    } else {
                        alignment = null;
                    }
                    dc1Var.d(d, f12, f8, f9, degrees, hypot, paint, currentTextColor, f14, f15, f16, alignment);
                    ViewParent parent = nc1Var.getParent();
                    dc1 dc1Var2 = ic1Var.e;
                    if (parent == null) {
                        dc1Var2.e(null, null);
                    } else {
                        dc1Var2.e(nc1Var.x(-1), nc1Var.x(1));
                    }
                    ic1Var.e.postOnAnimation(this);
                    return;
                }
                return;
            case 14:
                nc1 nc1Var2 = (nc1) this.b;
                if (nc1Var2.isAttachedToWindow()) {
                    nc1Var2.z();
                    nc1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 15:
                y32 y32Var = (y32) this.b;
                if (y32Var.T) {
                    y32Var.O.clear();
                    y32Var.Q.clear();
                    y32Var.R.clear();
                    y32Var.f();
                    return;
                }
                return;
            case 16:
                i62 i62Var = (i62) this.b;
                j62 j62Var = i62Var.Q;
                if (j62Var.K != null && !j62Var.L) {
                    int computeVerticalScrollOffset = j62Var.r.computeVerticalScrollOffset();
                    if (j62Var.r.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (i62Var.e() - i62Var.r) + i62Var.n) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    float max = Math.max(0.0f, (j62Var.F - Math.max(0, computeVerticalScrollOffset - j62Var.getListTopPadding())) - hl.M(52.0f));
                    float max2 = Math.max(0.0f, ((j62Var.r.getMeasuredHeight() - (j62Var.F - computeVerticalScrollOffset)) - j62Var.getListTopPadding()) - hl.M(84.0f));
                    float M = hl.M(32.0f);
                    if (max < M && computeVerticalScrollOffset > j62Var.getListTopPadding()) {
                        f4 = (-(1.0f - (max / M))) * hl.M(6.0f);
                    } else if (max2 < M) {
                        f4 = hl.M(6.0f) * (1.0f - (max2 / M));
                    } else {
                        f4 = 0.0f;
                    }
                    int i13 = (int) f4;
                    if (Math.abs(i13) > 0 && j62Var.r.canScrollVertically(i13) && (f4 <= 0.0f || !z2)) {
                        j62Var.F += f4;
                        j62Var.r.scrollBy(0, i13);
                        i62Var.invalidate();
                    }
                    i62Var.M = true;
                    i62Var.postDelayed(this, 15L);
                    return;
                }
                return;
            case 17:
                h72 h72Var = (h72) this.b;
                p1 p1Var = h72Var.V0;
                kl8 kl8Var = h72Var.h1;
                if (kl8Var != null) {
                    EditTextBoldCursor editField = kl8Var.getEditField();
                    if (!h72Var.I && editField != null && h72Var.H && !h72Var.f1 && !hl.D && !hl.E && hl.P1()) {
                        editField.requestFocus();
                        hl.F3(editField);
                        hl.r(p1Var);
                        hl.e3(p1Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                try {
                    zq2.n((zq2) this.b);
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
            case 19:
                ContactsActivity contactsActivity = (ContactsActivity) this.b;
                contactsActivity.b.Z();
                contactsActivity.g0 = false;
                return;
            case 20:
                fg3 fg3Var = (fg3) this.b;
                fg3Var.o0.onDismiss(fg3Var.w0);
                return;
            case 21:
                hl.r(this);
                on3 on3Var = (on3) this.b;
                if (on3Var.r == 1 && on3Var.s != null) {
                    Editable text = on3Var.f.a.F0.getText();
                    if (text != null && text.toString().trim().length() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (on3Var.s.getRightMode() == 2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    long j5 = on3Var.s0;
                    if (uptimeMillis2 - j5 >= 300) {
                        if (!z4) {
                            if (z3 && uptimeMillis2 - on3Var.V > 1200 && uptimeMillis2 - on3Var.r0 > 1200) {
                                on3Var.s.setRightMode(2);
                                on3Var.s0 = uptimeMillis2;
                            }
                        } else if (!z3 || on3Var.V > j5) {
                            on3Var.s.setRightMode(0);
                            on3Var.s0 = uptimeMillis2;
                        }
                    }
                    hl.e3(this, 50L);
                    return;
                }
                return;
            case 22:
                rn3 rn3Var = (rn3) this.b;
                rn3Var.j1 = false;
                if (rn3Var.isAttachedToWindow() && rn3Var.getVisibility() == 0) {
                    rn3Var.invalidate();
                    rn3Var.j1 = true;
                    rn3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 23:
                uo3 uo3Var = (uo3) this.b;
                TextView textView = uo3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    uo3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                so3[] so3VarArr = (so3[]) editableText.getSpans(0, editableText.length(), so3.class);
                int length = so3VarArr.length;
                int i14 = 0;
                boolean z11 = false;
                while (true) {
                    int i15 = 33;
                    if (i14 < length) {
                        so3 so3Var = so3VarArr[i14];
                        int spanStart = editableText.getSpanStart(so3Var);
                        int spanEnd = editableText.getSpanEnd(so3Var);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            i6 = i14;
                            z7 = z8;
                            i7 = length;
                            if (uptimeMillis3 < (Math.max(0, so3Var.c - 1) * 22) + so3Var.a + 320) {
                                editableText.setSpan(so3Var, spanStart, spanEnd, 33);
                                z11 = z7;
                                i14 = i6 + 1;
                                z8 = z7;
                                length = i7;
                            }
                        } else {
                            z7 = z8;
                            i6 = i14;
                            i7 = length;
                        }
                        editableText.removeSpan(so3Var);
                        i14 = i6 + 1;
                        z8 = z7;
                        length = i7;
                    } else {
                        boolean z12 = z8;
                        float f17 = 0.5f;
                        ro3[] ro3VarArr2 = (ro3[]) editableText.getSpans(0, editableText.length(), ro3.class);
                        int length2 = ro3VarArr2.length;
                        int i16 = 0;
                        while (i16 < length2) {
                            ro3 ro3Var = ro3VarArr2[i16];
                            int spanStart2 = editableText.getSpanStart(ro3Var);
                            int spanEnd2 = editableText.getSpanEnd(ro3Var);
                            if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                i3 = i8;
                                if (uv6.x((float) (uptimeMillis3 - ro3Var.a), 750.0f, 1.0f, 0.0f) >= 1.0f) {
                                    editableText.removeSpan(ro3Var);
                                    ro3VarArr = ro3VarArr2;
                                    i2 = length2;
                                } else {
                                    long j6 = ro3Var.b;
                                    if (j6 <= 0) {
                                        j6 = ro3Var.a;
                                    }
                                    if (uptimeMillis3 >= j6 - 16) {
                                        if (!ro3Var.e) {
                                            ro3Var.e = z12;
                                            hn3 hn3Var = uo3Var.h;
                                            if (hn3Var != null) {
                                                on3 on3Var2 = hn3Var.b;
                                                float[] fArr3 = on3Var2.E0;
                                                mm mmVar = on3Var2.Z;
                                                if (mmVar != null && mmVar.c >= 0.2f && on3Var2.u(fArr3) && (layout = on3Var2.f.a.F0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                                    int lineForOffset = layout.getLineForOffset(spanStart2);
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                                    if (layout.getLineForOffset(spanEnd2) == lineForOffset) {
                                                        lineRight = layout.getPrimaryHorizontal(spanEnd2);
                                                    } else {
                                                        lineRight = layout.getLineRight(lineForOffset);
                                                    }
                                                    ro3VarArr = ro3VarArr2;
                                                    tn3 tn3Var = on3Var2.x;
                                                    float f18 = primaryHorizontal + fArr3[i3];
                                                    i2 = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr3[1];
                                                    float max3 = Math.max(primaryHorizontal, lineRight) + fArr3[i3];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr3[1];
                                                    int i17 = ((int) (on3Var2.R * 2.5f)) + 2;
                                                    Random random = tn3Var.t;
                                                    if (random.nextFloat() < f17) {
                                                        i5 = 1;
                                                    } else {
                                                        i5 = i3;
                                                    }
                                                    int i18 = i17 + i5;
                                                    int i19 = i3;
                                                    while (i19 < i18) {
                                                        tn3 tn3Var2 = tn3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f18) * random.nextFloat()) + f18;
                                                        float A = se4.A(lineBottom, lineTop, tn8.e(random, 0.85f, 0.15f), lineTop);
                                                        float M2 = hl.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        double nextFloat = ((random.nextFloat() - f17) * 2.2f) - 1.5707963267948966d;
                                                        tn3Var2.j(max4, A, ((float) Math.cos(nextFloat)) * M2, ((float) Math.sin(nextFloat)) * M2, tn8.e(random, 0.55f, 0.45f), tn8.e(random, f17, 0.55f));
                                                        i19++;
                                                        lineTop = lineTop;
                                                        tn3Var = tn3Var2;
                                                        i18 = i18;
                                                        f17 = 0.5f;
                                                    }
                                                } else {
                                                    ro3VarArr = ro3VarArr2;
                                                    i2 = length2;
                                                }
                                                i4 = 33;
                                                editableText.setSpan(ro3Var, spanStart2, spanEnd2, i4);
                                            }
                                        }
                                        ro3VarArr = ro3VarArr2;
                                        i2 = length2;
                                        i4 = i15;
                                        editableText.setSpan(ro3Var, spanStart2, spanEnd2, i4);
                                    } else {
                                        ro3VarArr = ro3VarArr2;
                                        i2 = length2;
                                    }
                                    z11 = true;
                                }
                            } else {
                                ro3VarArr = ro3VarArr2;
                                i2 = length2;
                                i3 = i8;
                                editableText.removeSpan(ro3Var);
                            }
                            i16++;
                            i8 = i3;
                            ro3VarArr2 = ro3VarArr;
                            length2 = i2;
                            i15 = 33;
                            f17 = 0.5f;
                            z12 = true;
                        }
                        qo3[] qo3VarArr = (qo3[]) editableText.getSpans(i8, editableText.length(), qo3.class);
                        for (qo3 qo3Var : qo3VarArr) {
                            if (qo3Var.a != 0) {
                                int spanStart3 = editableText.getSpanStart(qo3Var);
                                int spanEnd3 = editableText.getSpanEnd(qo3Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    long j7 = qo3Var.a;
                                    if (j7 == 0 || uptimeMillis3 < j7 + 300) {
                                        editableText.setSpan(qo3Var, spanStart3, spanEnd3, 33);
                                        z11 = true;
                                    }
                                }
                                editableText.removeSpan(qo3Var);
                            }
                        }
                        to3 to3Var = uo3Var.j;
                        if (to3Var != null && uo3Var.m > 0.0f && editableText.getSpanStart(to3Var) >= 0) {
                            z5 = false;
                            editableText.setSpan(uo3Var.j, 0, editableText.length(), 18);
                            z6 = true;
                        } else {
                            z5 = false;
                            z6 = z11;
                        }
                        if (z6) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            uo3Var.g = z5;
                            return;
                        }
                    }
                }
                break;
            case 24:
                if (!((ip3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i20 = 0;
                    while (i20 < ((ip3) this.b).a.size()) {
                        hp3 hp3Var = (hp3) ((ip3) this.b).a.get(i20);
                        if (hp3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            hp3Var.recycle();
                            ((ip3) this.b).a.remove(i20);
                            ((ip3) this.b).e--;
                            i20--;
                        }
                        i20++;
                    }
                }
                if (((ip3) this.b).a.isEmpty() && ((ip3) this.b).c.isEmpty()) {
                    ((ip3) this.b).h = false;
                    return;
                }
                Utilities.e.d(this, 30000L);
                ((ip3) this.b).h = true;
                return;
            case 25:
                yq3 yq3Var = (yq3) this.b;
                yq3Var.J.clear();
                yq3Var.getNotificationCenter().k(308, new Object[0]);
                return;
            case 26:
                ym ymVar = (ym) this.b;
                ymVar.a(true);
                ymVar.invalidateSelf();
                return;
            case 27:
                is3 is3Var2 = (is3) this.b;
                is3Var2.x = null;
                is3Var2.drawableStateChanged();
                return;
            case 28:
                vu3 vu3Var = (vu3) this.b;
                p1 p1Var2 = vu3Var.Q;
                qu3 qu3Var = vu3Var.a;
                if (!vu3Var.E && qu3Var != null && vu3Var.O && !vu3Var.w && !hl.D && !hl.E && hl.P1()) {
                    qu3Var.requestFocus();
                    hl.F3(qu3Var);
                    hl.r(p1Var2);
                    hl.e3(p1Var2, 100L);
                    return;
                }
                return;
            default:
                zi4 zi4Var = (zi4) ((i8) this.b).d;
                if (zi4Var.a && !((ArrayList) zi4Var.c).isEmpty() && !((AnimatorSet) zi4Var.d).isRunning()) {
                    try {
                        ((AnimatorSet) zi4Var.d).start();
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                return;
        }
    }
}
