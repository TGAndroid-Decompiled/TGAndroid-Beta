package defpackage;

import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.Serializable;
import java.util.ArrayList;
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
public final class e58 implements yd1, re, f05, b8f, NativeLifecycleLock.NativePointerCallable, ec6, uh8, vg8, OnSuccessListener, ym0, kc4, l8, c08, x7f, jq6, a66, eb9 {
    public final byte a;
    public final Object b;

    public e58(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        jp8 jp8Var = (jp8) this.b;
        hua huaVar = jp8Var.f;
        qu4.d(huaVar, jp8Var.L.e);
        int i2 = aje.u6;
        yv1 yv1Var = jp8Var.d;
        huaVar.setTextColor(ro2.f(jp8Var.M.e, aje.u0(i2, yv1Var.getResourceProvider()), aje.u0(aje.j7, yv1Var.getResourceProvider())));
    }

    @Override
    public final boolean b(kq6 kq6Var, boolean z) {
        m82 m82Var = (m82) this.b;
        if (z) {
            ((gw8) m82Var.e).h0((Long) kq6Var.getTag(), kq6Var);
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
        ((vq8) this.b).e();
    }

    @Override
    public final void e() {
        ((jf8) this.b).z0(true);
    }

    @Override
    public final void f(int i, int i2) {
        kh8 kh8Var = (kh8) ((m82) this.b).e;
        if (i == kh8Var.b) {
            kh8Var.K = i2;
        } else if (i == kh8Var.r) {
            kh8Var.T = i2;
        } else if (i == kh8Var.d) {
            kh8Var.M = i2;
        } else if (i == kh8Var.c) {
            kh8Var.L = i2;
        } else if (i == kh8Var.f) {
            kh8Var.N = i2;
        } else if (i == kh8Var.e) {
            kh8Var.O = i2;
        } else if (i == kh8Var.w) {
            kh8Var.V = i2;
        } else if (i == kh8Var.s) {
            kh8Var.U = i2;
        } else if (i == kh8Var.x) {
            kh8Var.W = i2;
        } else if (i == kh8Var.y) {
            kh8Var.b0 = i2;
        } else if (i == kh8Var.h) {
            kh8Var.P = i2;
        } else if (i == kh8Var.n) {
            kh8Var.Q = i2;
        }
        lk4 lk4Var = kh8Var.p0;
        if (lk4Var != null) {
            lk4Var.b(true, false, false);
        }
        kh8Var.d();
    }

    @Override
    public final long get() {
        return ((p77) this.b).S();
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((aw8) this.b).d;
        if (num.intValue() == 0) {
            if (!privacyControlActivity.getUserConfig().p()) {
                if (privacyControlActivity.E0 == null) {
                    SpannableString spannableString = new SpannableString("l");
                    so2 so2Var = new so2(2131232258, 0);
                    so2Var.r = nm.M(2.0f);
                    so2Var.s = nm.M(1.0f);
                    spannableString.setSpan(so2Var, 0, 1, 33);
                    privacyControlActivity.E0 = spannableString;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) privacyControlActivity.E0);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) ki6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return ki6.H(',', "Stars", num2.intValue());
        }
        return ki6.E(num2.intValue(), ',');
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 4:
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((PasskeysActivity) obj3).l0((d3f) obj, (View) obj2);
                return;
            default:
                zr8 zr8Var = (zr8) obj3;
                View view = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                Object obj4 = ((d3f) obj).H;
                if (obj4 instanceof xa7) {
                    xa7 xa7Var = (xa7) obj4;
                    Bundle bundle = new Bundle();
                    int i = (xa7.E0(xa7Var.k) > 0L ? 1 : (xa7.E0(xa7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = xa7Var.k;
                    if (i >= 0) {
                        bundle.putLong("user_id", xa7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -xa7.E0(message));
                    }
                    bundle.putInt("message_id", xa7Var.j1());
                    yv1 yv1Var = new yv1(bundle);
                    e eVar = zr8Var.a;
                    zm3.J3(yv1Var, xa7Var);
                    eVar.presentFragment(yv1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        wn7 wn7Var = (wn7) obj;
        return Float.valueOf(((op4) this.b).a / 100.0f);
    }

    @Override
    public final void l(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                ((hm8) obj).j(canvas, i);
                return;
            default:
                w99 w99Var = (w99) obj;
                canvas.save();
                RectF rectF = w99Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + nm.M(30.0f));
                w99Var.f(canvas, true, i);
                canvas.restore();
                return;
        }
    }

    @Override
    public final void o(Exception exc) {
        RectF rectF = ProfileActivity.o7;
        tg4.e("mlkit: failed to detect language in selection", exc);
        ((bv) this.b).run();
    }

    @Override
    public final void onSuccess(Object obj) {
        ei8 ei8Var = (ei8) this.b;
        hmb hmbVar = (hmb) obj;
        ei8Var.H0 = true;
        ei8Var.G0 = false;
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                dx5 J0 = nm.J0(g0gVar, false);
                premiumPreviewFragment.s0 = J0;
                premiumPreviewFragment.a.setPadding(0, J0.b, 0, nm.M(48.0f) + premiumPreviewFragment.s0.d);
                kf9 kf9Var = premiumPreviewFragment.a;
                dx5 dx5Var = premiumPreviewFragment.s0;
                nm.A3(kf9Var, dx5Var.a, 0, dx5Var.c, 0);
                fu8 fu8Var = premiumPreviewFragment.Y;
                dx5 dx5Var2 = premiumPreviewFragment.s0;
                fu8Var.setPadding(dx5Var2.a, 0, dx5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.N;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.s0.a;
                    int M = nm.M(14.0f);
                    dx5 dx5Var3 = premiumPreviewFragment.s0;
                    frameLayout.setPadding(i, M, dx5Var3.c, dx5Var3.d);
                }
                return g0g.b;
            default:
                j49 j49Var = (j49) obj;
                j49Var.L = g0gVar.a.f(647);
                j49Var.h.requestLayout();
                return g0g.b;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((s58) obj).a.Z1.p();
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                fna.q = "";
                fna.v = false;
                fna.z();
                passcodeActivity.getMediaDataController().p();
                int childCount = passcodeActivity.c.getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i2);
                        if (childAt instanceof rhe) {
                            cke.X(((rhe) childAt).getTextView(), aje.y6, null);
                        } else {
                            i2++;
                        }
                    }
                }
                yv7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                return;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) ((e51) obj).c;
                try {
                    nm.v2(photoViewer.V4, photoViewer.H, photoViewer.z2, true);
                    photoViewer.A(false, false);
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 13:
                ((iq8) obj).finishFragment();
                return;
            case 14:
                ((cq8) obj).a.V.p();
                return;
            case 16:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i3 = PopupNotificationActivity.f0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 21:
                RectF rectF = ProfileActivity.o7;
                ((ly8) obj).a(1);
                return;
            case 26:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((gb2) obj).c;
                ArrayList arrayList = proxyListActivity.I;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    fna.i((ena) obj2);
                }
                if (fna.x1 == null) {
                    proxyListActivity.d = false;
                }
                yv7.e().n(proxyListActivity, 287);
                yv7.e().k(287, new Object[0]);
                yv7.e().b(proxyListActivity, 287);
                proxyListActivity.p0(true);
                m82 m82Var = proxyListActivity.a;
                if (m82Var != null) {
                    if (fna.x1 == null) {
                        m82Var.h(ProxyListActivity.i0(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                m99 m99Var = (m99) ((uv8) obj).b;
                q99 f = q99.f(m99.k0(m99Var));
                ArrayList arrayList2 = m99Var.b;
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
                        p99 c = f.c(((Integer) arrayList2.get(i7)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        ?? tLMethod = new TLMethod();
                        tLMethod.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i5).sendRequest(tLMethod, new ag1((byte) 8));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i5).sendRequest(new TLMethod<>(), null);
                            rzc c2 = gj7.w1(i5).c2(b6f.h(i5).e());
                            if (c2 != null) {
                                c2.flags2 &= -5;
                                c2.business_greeting_message = null;
                                xl7.b0(i5).q2(c2, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i5).sendRequest(new TLMethod<>(), null);
                            rzc c22 = gj7.w1(i5).c2(b6f.h(i5).e());
                            if (c22 != null) {
                                c22.flags2 &= -9;
                                c22.business_away_message = null;
                                xl7.b0(i5).q2(c22, true);
                            }
                        }
                    }
                    f.l();
                    xl7 b0 = xl7.b0(i5);
                    b0.a.b(new h61(b0, arrayList2, (byte) 24));
                    yv7.f(i5).k(124, new Object[0]);
                }
                m99Var.m0();
                return;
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
    public final void a0(float f, int i) {
    }
}
