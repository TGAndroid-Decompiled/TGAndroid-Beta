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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class ha8 implements ohe, kde, hf1, ve, g45, NativeLifecycleLock.NativePointerCallable, ii6, dq8, ep8, OnSuccessListener, un0, ag4, n8, s78, khe, rw6, yb6 {
    public final byte a;
    public final Object b;

    public ha8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                t26 J0 = an.J0(w9fVar, false);
                premiumPreviewFragment.s0 = J0;
                premiumPreviewFragment.a.setPadding(0, J0.b, 0, an.M(48.0f) + premiumPreviewFragment.s0.d);
                oo9 oo9Var = premiumPreviewFragment.a;
                t26 t26Var = premiumPreviewFragment.s0;
                an.A3(oo9Var, t26Var.a, 0, t26Var.c, 0);
                r29 r29Var = premiumPreviewFragment.Y;
                t26 t26Var2 = premiumPreviewFragment.s0;
                r29Var.setPadding(t26Var2.a, 0, t26Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.N;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.s0.a;
                    int M = an.M(14.0f);
                    t26 t26Var3 = premiumPreviewFragment.s0;
                    frameLayout.setPadding(i, M, t26Var3.c, t26Var3.d);
                }
                return w9f.b;
            default:
                gd9 gd9Var = (gd9) obj;
                gd9Var.L = w9fVar.a.f(647);
                gd9Var.h.requestLayout();
                return w9f.b;
        }
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        tx8 tx8Var = (tx8) this.b;
        i5b i5bVar = tx8Var.f;
        qy4.d(i5bVar, tx8Var.L.e);
        int i2 = ord.u6;
        rx1 rx1Var = tx8Var.d;
        i5bVar.setTextColor(gr2.f(tx8Var.M.e, ord.u0(i2, rx1Var.getResourceProvider()), ord.u0(ord.j7, rx1Var.getResourceProvider())));
    }

    @Override
    public final void b() {
        ((fz8) this.b).e();
    }

    @Override
    public final boolean c(sw6 sw6Var, boolean z) {
        t49 t49Var = (t49) this.b;
        if (z) {
            t49Var.d.h0((Long) sw6Var.getTag(), sw6Var);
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
        ((nn8) this.b).z0(true);
    }

    @Override
    public final void g() {
        float f;
        qub qubVar = (qub) this.b;
        TextView textView = qubVar.U0;
        boolean a = qubVar.h0.a();
        ImageView imageView = qubVar.R0;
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
    public final long get() {
        return ((bl3) this.b).R();
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((m49) this.b).d;
        if (num.intValue() == 0) {
            if (!privacyControlActivity.getUserConfig().p()) {
                if (privacyControlActivity.E0 == null) {
                    SpannableString spannableString = new SpannableString("l");
                    hr2 hr2Var = new hr2(2131232258, 0);
                    hr2Var.r = an.M(2.0f);
                    hr2Var.s = an.M(1.0f);
                    spannableString.setSpan(hr2Var, 0, 1, 33);
                    privacyControlActivity.E0 = spannableString;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) privacyControlActivity.E0);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) qo6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return qo6.H(',', "Stars", num2.intValue());
        }
        return qo6.E(num2.intValue(), ',');
    }

    @Override
    public final void i(int i, int i2) {
        sp8 sp8Var = (sp8) ((ma2) this.b).e;
        if (i == sp8Var.b) {
            sp8Var.K = i2;
        } else if (i == sp8Var.r) {
            sp8Var.T = i2;
        } else if (i == sp8Var.d) {
            sp8Var.M = i2;
        } else if (i == sp8Var.c) {
            sp8Var.L = i2;
        } else if (i == sp8Var.f) {
            sp8Var.N = i2;
        } else if (i == sp8Var.e) {
            sp8Var.O = i2;
        } else if (i == sp8Var.w) {
            sp8Var.V = i2;
        } else if (i == sp8Var.s) {
            sp8Var.U = i2;
        } else if (i == sp8Var.x) {
            sp8Var.W = i2;
        } else if (i == sp8Var.y) {
            sp8Var.b0 = i2;
        } else if (i == sp8Var.h) {
            sp8Var.P = i2;
        } else if (i == sp8Var.n) {
            sp8Var.Q = i2;
        }
        do4 do4Var = sp8Var.p0;
        if (do4Var != null) {
            do4Var.b(true, false, false);
        }
        sp8Var.d();
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        fa8 fa8Var;
        fa8 fa8Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                final ja8 ja8Var = (ja8) obj3;
                lce lceVar = (lce) obj;
                final View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = ja8Var.c;
                int i4 = ja8Var.d;
                ArrayList arrayList = ja8Var.b;
                int i5 = lceVar.d;
                if (i5 == -1) {
                    ja8Var.r = !ja8Var.r;
                    arrayList.clear();
                    if (ja8Var.r) {
                        arrayList.add(new fa8(0, 1439));
                    }
                    lod lodVar = (lod) view;
                    boolean z = ja8Var.r;
                    lceVar.e = z;
                    lodVar.setChecked(z);
                    boolean z2 = ja8Var.r;
                    if (z2) {
                        i2 = ord.Z5;
                    } else {
                        i2 = ord.Y5;
                    }
                    lodVar.b(ord.v0(null, i2, false), z2);
                    ja8Var.n.j3.O(true);
                    s28 s28Var = ja8Var.f;
                    if (s28Var != null) {
                        s28Var.run();
                        return;
                    }
                    return;
                } else if (i5 == -2) {
                    if (!arrayList.isEmpty() && !ja8Var.h0()) {
                        int i6 = ((fa8) w50.g(1, arrayList)).b;
                        int j = Utilities.j(i6 + 30, i4 - 1, i3);
                        arrayList.add(new fa8(j, Utilities.j((i6 + 1560) / 2, i4, j + 1)));
                    } else {
                        if (ja8Var.h0()) {
                            arrayList.clear();
                        }
                        int j2 = Utilities.j(480, i4 - 1, i3);
                        arrayList.add(new fa8(j2, Utilities.j(1200, i4, j2 + 1)));
                    }
                    s28 s28Var2 = ja8Var.f;
                    if (s28Var2 != null) {
                        s28Var2.run();
                    }
                    ja8Var.n.j3.O(true);
                    return;
                } else if (lceVar.a == 3 && (i = i5 / 3) >= 0 && i < arrayList.size()) {
                    int i7 = i - 1;
                    if (i7 >= 0) {
                        fa8Var = (fa8) arrayList.get(i7);
                    } else {
                        fa8Var = null;
                    }
                    final fa8 fa8Var3 = (fa8) arrayList.get(i);
                    int i8 = i + 1;
                    if (i8 < arrayList.size()) {
                        fa8Var2 = (fa8) arrayList.get(i8);
                    } else {
                        fa8Var2 = null;
                    }
                    int i9 = lceVar.d % 3;
                    if (i9 == 0) {
                        Activity parentActivity = ja8Var.getParentActivity();
                        String M0 = qo6.M0(2131752693, null);
                        int i10 = fa8Var3.a;
                        if (fa8Var != null) {
                            i3 = fa8Var.b + 1;
                        }
                        dl.U(parentActivity, M0, i10, i3, fa8Var3.b - 1, new qhe() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                fa8 fa8Var4 = fa8Var3;
                                View view2 = view;
                                ja8 ja8Var2 = ja8Var;
                                Integer num2 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean i0 = ja8Var2.i0();
                                        int intValue = num2.intValue();
                                        fa8Var4.a = intValue;
                                        ((hod) view2).w(fa8.a(intValue), true);
                                        if (i0 != ja8Var2.i0()) {
                                            ja8Var2.n.j3.O(true);
                                        }
                                        s28 s28Var3 = ja8Var2.f;
                                        if (s28Var3 != null) {
                                            s28Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean i02 = ja8Var2.i0();
                                        int intValue2 = num2.intValue();
                                        fa8Var4.b = intValue2;
                                        ((hod) view2).w(fa8.a(intValue2), true);
                                        if (i02 != ja8Var2.i0()) {
                                            ja8Var2.n.j3.O(true);
                                        }
                                        s28 s28Var4 = ja8Var2.f;
                                        if (s28Var4 != null) {
                                            s28Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i9 == 1) {
                        Activity parentActivity2 = ja8Var.getParentActivity();
                        String M02 = qo6.M0(2131752699, null);
                        int i11 = fa8Var3.b;
                        int i12 = fa8Var3.a + 1;
                        if (fa8Var2 != null) {
                            i4 = fa8Var2.a - 1;
                        }
                        dl.U(parentActivity2, M02, i11, i12, i4, new qhe() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                fa8 fa8Var4 = fa8Var3;
                                View view2 = view;
                                ja8 ja8Var2 = ja8Var;
                                Integer num2 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean i0 = ja8Var2.i0();
                                        int intValue = num2.intValue();
                                        fa8Var4.a = intValue;
                                        ((hod) view2).w(fa8.a(intValue), true);
                                        if (i0 != ja8Var2.i0()) {
                                            ja8Var2.n.j3.O(true);
                                        }
                                        s28 s28Var3 = ja8Var2.f;
                                        if (s28Var3 != null) {
                                            s28Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean i02 = ja8Var2.i0();
                                        int intValue2 = num2.intValue();
                                        fa8Var4.b = intValue2;
                                        ((hod) view2).w(fa8.a(intValue2), true);
                                        if (i02 != ja8Var2.i0()) {
                                            ja8Var2.n.j3.O(true);
                                        }
                                        s28 s28Var4 = ja8Var2.f;
                                        if (s28Var4 != null) {
                                            s28Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i9 == 2) {
                        arrayList.remove(i);
                        if (arrayList.isEmpty()) {
                            arrayList.add(new fa8(0, 1439));
                        }
                        ja8Var.n.j3.O(true);
                        s28 s28Var3 = ja8Var.f;
                        if (s28Var3 != null) {
                            s28Var3.run();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 6:
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((PasskeysActivity) obj3).l0((lce) obj, (View) obj2);
                return;
            default:
                k09 k09Var = (k09) obj3;
                View view2 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f5 = (Float) serializable;
                Float f6 = (Float) serializable2;
                Object obj4 = ((lce) obj).H;
                if (obj4 instanceof vh7) {
                    vh7 vh7Var = (vh7) obj4;
                    Bundle bundle = new Bundle();
                    int i13 = (vh7.E0(vh7Var.k) > 0L ? 1 : (vh7.E0(vh7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = vh7Var.k;
                    if (i13 >= 0) {
                        bundle.putLong("user_id", vh7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -vh7.E0(message));
                    }
                    bundle.putInt("message_id", vh7Var.i1());
                    rx1 rx1Var = new rx1(bundle);
                    e eVar = k09Var.a;
                    zp3.J3(rx1Var, vh7Var);
                    eVar.presentFragment(rx1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        zu7 zu7Var = (zu7) obj;
        return Float.valueOf(((mt4) this.b).a / 100.0f);
    }

    @Override
    public final void l(Canvas canvas, int i) {
        ((ru8) this.b).j(canvas, i);
    }

    @Override
    public final void n(Exception exc) {
        RectF rectF = ProfileActivity.o7;
        mk4.e("mlkit: failed to detect language in selection", exc);
        ((pv) this.b).run();
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((md8) obj).a.Z1.p();
                return;
            case 4:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                pxa.q = "";
                pxa.v = false;
                pxa.z();
                passcodeActivity.getMediaDataController().p();
                int childCount = passcodeActivity.c.getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i2);
                        if (childAt instanceof fqd) {
                            qsd.X(((fqd) childAt).getTextView(), ord.y6, null);
                        } else {
                            i2++;
                        }
                    }
                }
                e38.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) ((h61) obj).c;
                try {
                    an.v2(photoViewer.V4, photoViewer.H, photoViewer.z2, true);
                    photoViewer.B(false, false);
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 15:
                ((sy8) obj).finishFragment();
                return;
            case 16:
                ((my8) obj).a.V.p();
                return;
            case 18:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i3 = PopupNotificationActivity.f0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 24:
                RectF rectF = ProfileActivity.o7;
                ((z69) obj).a(1);
                return;
            case 28:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((ef8) obj).c;
                ArrayList arrayList = proxyListActivity.I;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    pxa.i((oxa) obj2);
                }
                if (pxa.x1 == null) {
                    proxyListActivity.d = false;
                }
                e38.e().n(proxyListActivity, 287);
                e38.e().k(287, new Object[0]);
                e38.e().b(proxyListActivity, 287);
                proxyListActivity.p0(true);
                ma2 ma2Var = proxyListActivity.a;
                if (ma2Var != null) {
                    if (pxa.x1 == null) {
                        ma2Var.h(ProxyListActivity.i0(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                li9 li9Var = (li9) ((q49) obj).b;
                pi9 f = pi9.f(li9.k0(li9Var));
                ArrayList arrayList2 = li9Var.b;
                int i5 = f.a;
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    if (f.c(((Integer) arrayList2.get(i6)).intValue()) == null) {
                        arrayList2.remove(i6);
                        i6--;
                    }
                    i6++;
                }
                if (!arrayList2.isEmpty()) {
                    for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                        oi9 c = f.c(((Integer) arrayList2.get(i7)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        ?? tLMethod = new TLMethod();
                        tLMethod.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i5).sendRequest(tLMethod, new cj2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i5).sendRequest(new TLMethod<>(), null);
                            TLRPC.UserFull c2 = kq7.w1(i5).c2(mfe.h(i5).e());
                            if (c2 != null) {
                                c2.flags2 &= -5;
                                c2.business_greeting_message = null;
                                at7.b0(i5).q2(c2, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i5).sendRequest(new TLMethod<>(), null);
                            TLRPC.UserFull c22 = kq7.w1(i5).c2(mfe.h(i5).e());
                            if (c22 != null) {
                                c22.flags2 &= -9;
                                c22.business_away_message = null;
                                at7.b0(i5).q2(c22, true);
                            }
                        }
                    }
                    f.l();
                    at7 b0 = at7.b0(i5);
                    b0.a.b(new k71(b0, arrayList2, (byte) 24));
                    e38.f(i5).k(124, new Object[0]);
                }
                li9Var.m0();
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        nq8 nq8Var = (nq8) this.b;
        dyb dybVar = (dyb) obj;
        nq8Var.H0 = true;
        nq8Var.G0 = false;
    }

    @Override
    public final void a() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void e0(float f, int i) {
    }
}
