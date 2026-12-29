package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class c18 implements l18, sbf, t7f, zd1, re, g05, NativeLifecycleLock.NativePointerCallable, ic6, mj8, oi8, OnSuccessListener, ym0, lc4, l8, t18, obf, er6, c66 {
    public final byte a;
    public final Object b;

    public c18(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        br8 br8Var = (br8) this.b;
        bwa bwaVar = br8Var.f;
        ru4.d(bwaVar, br8Var.L.e);
        int i2 = yle.u6;
        yv1 yv1Var = br8Var.d;
        bwaVar.setTextColor(so2.f(br8Var.M.e, yle.u0(i2, yv1Var.getResourceProvider()), yle.u0(yle.j7, yv1Var.getResourceProvider())));
    }

    @Override
    public final void Z() {
        float f;
        wkb wkbVar = (wkb) this.b;
        TextView textView = wkbVar.U0;
        boolean a = wkbVar.h0.a();
        ImageView imageView = wkbVar.R0;
        imageView.animate().cancel();
        ViewPropertyAnimator animate = imageView.animate();
        float f2 = 0.6f;
        if (a) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        animate.alpha(f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        ViewPropertyAnimator animate2 = textView.animate();
        if (a) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override
    public final boolean b(fr6 fr6Var, boolean z) {
        n82 n82Var = (n82) this.b;
        if (z) {
            ((xx8) n82Var.e).h0((Long) fr6Var.getTag(), fr6Var);
            return true;
        }
        return true;
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.c((MediaConstraints) this.b, j);
    }

    @Override
    public final void d() {
        ((ns8) this.b).e();
    }

    @Override
    public final void e() {
        ((bh8) this.b).z0(true);
    }

    @Override
    public final void f(int i, int i2) {
        cj8 cj8Var = (cj8) ((n82) this.b).e;
        if (i == cj8Var.b) {
            cj8Var.K = i2;
        } else if (i == cj8Var.r) {
            cj8Var.T = i2;
        } else if (i == cj8Var.d) {
            cj8Var.M = i2;
        } else if (i == cj8Var.c) {
            cj8Var.L = i2;
        } else if (i == cj8Var.f) {
            cj8Var.N = i2;
        } else if (i == cj8Var.e) {
            cj8Var.O = i2;
        } else if (i == cj8Var.w) {
            cj8Var.V = i2;
        } else if (i == cj8Var.s) {
            cj8Var.U = i2;
        } else if (i == cj8Var.x) {
            cj8Var.W = i2;
        } else if (i == cj8Var.y) {
            cj8Var.b0 = i2;
        } else if (i == cj8Var.h) {
            cj8Var.P = i2;
        } else if (i == cj8Var.n) {
            cj8Var.Q = i2;
        }
        mk4 mk4Var = cj8Var.p0;
        if (mk4Var != null) {
            mk4Var.b(true, false, false);
        }
        cj8Var.d();
    }

    @Override
    public final long get() {
        return ((v87) this.b).U();
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((sx8) this.b).d;
        if (num.intValue() == 0) {
            if (!privacyControlActivity.getUserConfig().p()) {
                if (privacyControlActivity.E0 == null) {
                    SpannableString spannableString = new SpannableString("l");
                    to2 to2Var = new to2(2131232258, 0);
                    to2Var.r = nm.M(2.0f);
                    to2Var.s = nm.M(1.0f);
                    spannableString.setSpan(to2Var, 0, 1, 33);
                    privacyControlActivity.E0 = spannableString;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) privacyControlActivity.E0);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) fj6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return fj6.H(',', "Stars", num2.intValue());
        }
        return fj6.E(num2.intValue(), ',');
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        g48 g48Var;
        g48 g48Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                h48 h48Var = (h48) obj3;
                v6f v6fVar = (v6f) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f = (Float) serializable2;
                int i3 = v6fVar.d;
                if (i3 == -1) {
                    boolean z = !h48Var.d;
                    h48Var.d = z;
                    ((tie) view).setChecked(z);
                    h48Var.a.j3.O(true);
                    h48Var.i0(true);
                    return;
                } else if (i3 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = h48Var.n;
                    eVar.c = new ca5(h48Var, view, (byte) 18);
                    h48Var.presentFragment((e) eVar);
                    return;
                } else if (v6fVar.a == 5 && i3 >= 0 && i3 < h48Var.f.length) {
                    if (!fj6.a0 ? floatValue >= view.getMeasuredWidth() - nm.M(76.0f) : floatValue <= nm.M(76.0f)) {
                        if (h48Var.f[v6fVar.d].isEmpty()) {
                            ((qy7) view).setChecked(true);
                            h48Var.f[v6fVar.d].add(new g48(0, 1439));
                            h48Var.h0(v6fVar.d);
                        } else {
                            h48Var.f[v6fVar.d].clear();
                            ((qy7) view).setChecked(false);
                        }
                        ((qy7) view).setValue(h48.l0(h48Var.f[v6fVar.d]));
                        h48Var.i0(true);
                        return;
                    }
                    int i4 = (v6fVar.d + 6) % 7;
                    int i5 = 0;
                    for (int i6 = 0; i6 < h48Var.f[i4].size(); i6++) {
                        if (((g48) h48Var.f[i4].get(i6)).b > i5) {
                            i5 = ((g48) h48Var.f[i4].get(i6)).b;
                        }
                    }
                    int max = Math.max(0, i5 - 1439);
                    int i7 = (v6fVar.d + 1) % 7;
                    int i8 = 1440;
                    for (int i9 = 0; i9 < h48Var.f[i7].size(); i9++) {
                        if (((g48) h48Var.f[i7].get(i9)).a < i8) {
                            i8 = ((g48) h48Var.f[i7].get(i9)).a;
                        }
                    }
                    int i10 = i8 + 1439;
                    CharSequence charSequence = v6fVar.m;
                    ArrayList arrayList = h48Var.f[v6fVar.d];
                    int i11 = 0;
                    for (int i12 = 0; i12 < 7; i12++) {
                        ArrayList arrayList2 = h48Var.f[i12];
                        if (arrayList2 != null) {
                            i11 = Math.max(1, arrayList2.size()) + i11;
                        }
                    }
                    j48 j48Var = new j48(charSequence, arrayList, max, i10, 28 - i11);
                    j48Var.f = new kv7(h48Var, (byte) 11);
                    j48Var.h = new lv7(h48Var, v6fVar, (byte) 17);
                    h48Var.presentFragment(j48Var);
                    return;
                } else {
                    return;
                }
            case 2:
                final j48 j48Var2 = (j48) obj3;
                v6f v6fVar2 = (v6f) obj;
                final View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                int i13 = j48Var2.c;
                int i14 = j48Var2.d;
                ArrayList arrayList3 = j48Var2.b;
                int i15 = v6fVar2.d;
                if (i15 == -1) {
                    j48Var2.r = !j48Var2.r;
                    arrayList3.clear();
                    if (j48Var2.r) {
                        arrayList3.add(new g48(0, 1439));
                    }
                    tie tieVar = (tie) view2;
                    boolean z2 = j48Var2.r;
                    v6fVar2.e = z2;
                    tieVar.setChecked(z2);
                    boolean z3 = j48Var2.r;
                    if (z3) {
                        i2 = yle.Z5;
                    } else {
                        i2 = yle.Y5;
                    }
                    tieVar.b(yle.v0(null, i2, false), z3);
                    j48Var2.n.j3.O(true);
                    kv7 kv7Var = j48Var2.f;
                    if (kv7Var != null) {
                        kv7Var.run();
                        return;
                    }
                    return;
                } else if (i15 == -2) {
                    if (!arrayList3.isEmpty() && !j48Var2.h0()) {
                        int i16 = ((g48) h50.g(1, arrayList3)).b;
                        int j = Utilities.j(i16 + 30, i14 - 1, i13);
                        arrayList3.add(new g48(j, Utilities.j((i16 + 1560) / 2, i14, j + 1)));
                    } else {
                        if (j48Var2.h0()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i14 - 1, i13);
                        arrayList3.add(new g48(j2, Utilities.j(1200, i14, j2 + 1)));
                    }
                    kv7 kv7Var2 = j48Var2.f;
                    if (kv7Var2 != null) {
                        kv7Var2.run();
                    }
                    j48Var2.n.j3.O(true);
                    return;
                } else if (v6fVar2.a == 3 && (i = i15 / 3) >= 0 && i < arrayList3.size()) {
                    int i17 = i - 1;
                    if (i17 >= 0) {
                        g48Var = (g48) arrayList3.get(i17);
                    } else {
                        g48Var = null;
                    }
                    final g48 g48Var3 = (g48) arrayList3.get(i);
                    int i18 = i + 1;
                    if (i18 < arrayList3.size()) {
                        g48Var2 = (g48) arrayList3.get(i18);
                    } else {
                        g48Var2 = null;
                    }
                    int i19 = v6fVar2.d % 3;
                    if (i19 == 0) {
                        Activity parentActivity = j48Var2.getParentActivity();
                        String M0 = fj6.M0(2131752693, null);
                        int i20 = g48Var3.a;
                        if (g48Var != null) {
                            i13 = g48Var.b + 1;
                        }
                        qk.U(parentActivity, M0, i20, i13, g48Var3.b - 1, new ubf() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                g48 g48Var4 = g48Var3;
                                View view3 = view2;
                                j48 j48Var3 = j48Var2;
                                Integer num3 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean i0 = j48Var3.i0();
                                        int intValue = num3.intValue();
                                        g48Var4.a = intValue;
                                        ((pie) view3).w(g48.a(intValue), true);
                                        if (i0 != j48Var3.i0()) {
                                            j48Var3.n.j3.O(true);
                                        }
                                        kv7 kv7Var3 = j48Var3.f;
                                        if (kv7Var3 != null) {
                                            kv7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean i02 = j48Var3.i0();
                                        int intValue2 = num3.intValue();
                                        g48Var4.b = intValue2;
                                        ((pie) view3).w(g48.a(intValue2), true);
                                        if (i02 != j48Var3.i0()) {
                                            j48Var3.n.j3.O(true);
                                        }
                                        kv7 kv7Var4 = j48Var3.f;
                                        if (kv7Var4 != null) {
                                            kv7Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i19 == 1) {
                        Activity parentActivity2 = j48Var2.getParentActivity();
                        String M02 = fj6.M0(2131752699, null);
                        int i21 = g48Var3.b;
                        int i22 = g48Var3.a + 1;
                        if (g48Var2 != null) {
                            i14 = g48Var2.a - 1;
                        }
                        qk.U(parentActivity2, M02, i21, i22, i14, new ubf() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                g48 g48Var4 = g48Var3;
                                View view3 = view2;
                                j48 j48Var3 = j48Var2;
                                Integer num3 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean i0 = j48Var3.i0();
                                        int intValue = num3.intValue();
                                        g48Var4.a = intValue;
                                        ((pie) view3).w(g48.a(intValue), true);
                                        if (i0 != j48Var3.i0()) {
                                            j48Var3.n.j3.O(true);
                                        }
                                        kv7 kv7Var3 = j48Var3.f;
                                        if (kv7Var3 != null) {
                                            kv7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean i02 = j48Var3.i0();
                                        int intValue2 = num3.intValue();
                                        g48Var4.b = intValue2;
                                        ((pie) view3).w(g48.a(intValue2), true);
                                        if (i02 != j48Var3.i0()) {
                                            j48Var3.n.j3.O(true);
                                        }
                                        kv7 kv7Var4 = j48Var3.f;
                                        if (kv7Var4 != null) {
                                            kv7Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i19 == 2) {
                        arrayList3.remove(i);
                        if (arrayList3.isEmpty()) {
                            arrayList3.add(new g48(0, 1439));
                        }
                        j48Var2.n.j3.O(true);
                        kv7 kv7Var3 = j48Var2.f;
                        if (kv7Var3 != null) {
                            kv7Var3.run();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 8:
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                ((PasskeysActivity) obj3).l0((v6f) obj, (View) obj2);
                return;
            default:
                rt8 rt8Var = (rt8) obj3;
                View view3 = (View) obj2;
                Integer num4 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                Object obj4 = ((v6f) obj).H;
                if (obj4 instanceof dc7) {
                    dc7 dc7Var = (dc7) obj4;
                    Bundle bundle = new Bundle();
                    int i23 = (dc7.E0(dc7Var.k) > 0L ? 1 : (dc7.E0(dc7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = dc7Var.k;
                    if (i23 >= 0) {
                        bundle.putLong("user_id", dc7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -dc7.E0(message));
                    }
                    bundle.putInt("message_id", dc7Var.j1());
                    yv1 yv1Var = new yv1(bundle);
                    e eVar2 = rt8Var.a;
                    an3.J3(yv1Var, dc7Var);
                    eVar2.presentFragment(yv1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        bp7 bp7Var = (bp7) obj;
        return Float.valueOf(((pp4) this.b).a / 100.0f);
    }

    @Override
    public final void l(Exception exc) {
        RectF rectF = ProfileActivity.o7;
        ug4.e("mlkit: failed to detect language in selection", exc);
        ((bv) this.b).run();
    }

    @Override
    public final void n(Canvas canvas, int i) {
        ((zn8) this.b).j(canvas, i);
    }

    @Override
    public final void onSuccess(Object obj) {
        wj8 wj8Var = (wj8) this.b;
        pob pobVar = (pob) obj;
        wj8Var.H0 = true;
        wj8Var.G0 = false;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                ((k78) obj).a.Z1.p();
                return;
            case 6:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                apa.q = "";
                apa.v = false;
                apa.z();
                passcodeActivity.getMediaDataController().p();
                int childCount = passcodeActivity.c.getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i2);
                        if (childAt instanceof nke) {
                            ane.X(((nke) childAt).getTextView(), yle.y6, null);
                        } else {
                            i2++;
                        }
                    }
                }
                ex7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                return;
            case 14:
                PhotoViewer photoViewer = (PhotoViewer) ((f51) obj).c;
                try {
                    nm.v2(photoViewer.V4, photoViewer.H, photoViewer.z2, true);
                    photoViewer.A(false, false);
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 17:
                ((as8) obj).finishFragment();
                return;
            case 18:
                ((ur8) obj).a.V.p();
                return;
            case 20:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i3 = PopupNotificationActivity.f0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            default:
                RectF rectF = ProfileActivity.o7;
                ((d09) obj).a(1);
                return;
        }
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                ex5 J0 = nm.J0(b4gVar, false);
                premiumPreviewFragment.s0 = J0;
                premiumPreviewFragment.a.setPadding(0, J0.b, 0, nm.M(48.0f) + premiumPreviewFragment.s0.d);
                ch9 ch9Var = premiumPreviewFragment.a;
                ex5 ex5Var = premiumPreviewFragment.s0;
                nm.A3(ch9Var, ex5Var.a, 0, ex5Var.c, 0);
                yv8 yv8Var = premiumPreviewFragment.Y;
                ex5 ex5Var2 = premiumPreviewFragment.s0;
                yv8Var.setPadding(ex5Var2.a, 0, ex5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.N;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.s0.a;
                    int M = nm.M(14.0f);
                    ex5 ex5Var3 = premiumPreviewFragment.s0;
                    frameLayout.setPadding(i, M, ex5Var3.c, ex5Var3.d);
                }
                return b4g.b;
            default:
                b69 b69Var = (b69) obj;
                b69Var.L = b4gVar.a.f(647);
                b69Var.h.requestLayout();
                return b4g.b;
        }
    }

    @Override
    public final void c() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void V(float f, int i) {
    }
}
