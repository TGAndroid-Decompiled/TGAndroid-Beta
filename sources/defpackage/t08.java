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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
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
public final class t08 implements kv4, efc, NativeLifecycleLock.NativePointerCallable, k66, lb8, na8, OnSuccessListener, ed, zk0, b94, l8, it7, afc, pk6, f06, x49, b99 {
    public final byte a;
    public final Object b;

    public t08(hf3 hf3Var, nb9 nb9Var) {
        this.a = (byte) 29;
        this.b = hf3Var;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                lr5 I0 = gl.I0(i5dVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, gl.M(48.0f) + premiumPreviewFragment.p0.d);
                l99 l99Var = premiumPreviewFragment.a;
                lr5 lr5Var = premiumPreviewFragment.p0;
                gl.w3(l99Var, lr5Var.a, 0, lr5Var.c, 0);
                wn8 wn8Var = premiumPreviewFragment.V;
                lr5 lr5Var2 = premiumPreviewFragment.p0;
                wn8Var.setPadding(lr5Var2.a, 0, lr5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = gl.M(14.0f);
                    lr5 lr5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, lr5Var3.c, lr5Var3.d);
                }
                return i5d.b;
            default:
                yx8 yx8Var = (yx8) obj;
                yx8Var.I = i5dVar.a.f(647);
                yx8Var.h.requestLayout();
                return i5d.b;
        }
    }

    @Override
    public final boolean a(qk6 qk6Var, boolean z) {
        aq8 aq8Var = (aq8) this.b;
        if (z) {
            aq8Var.d.X((Long) qk6Var.getTag(), qk6Var);
            return true;
        }
        return true;
    }

    @Override
    public final void c() {
        ((lk8) this.b).e();
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.c((MediaConstraints) this.b, j);
    }

    @Override
    public final void d() {
        ((u88) this.b).E0(true);
    }

    @Override
    public final boolean e(int i, View view) {
        v59 v59Var;
        w59 w59Var = (w59) this.b;
        ArrayList arrayList = w59Var.n;
        if (w59Var.f.d(i) == 0 && (v59Var = w59Var.G) != null) {
            v59Var.h(y57.B1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
            return true;
        }
        return true;
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((rp8) this.b).d;
        if (num.intValue() == 0) {
            if (!privacyControlActivity.getUserConfig().p()) {
                if (privacyControlActivity.B0 == null) {
                    SpannableString spannableString = new SpannableString("l");
                    fn2 fn2Var = new fn2(2131232251, 0);
                    fn2Var.r = gl.M(2.0f);
                    fn2Var.s = gl.M(1.0f);
                    spannableString.setSpan(fn2Var, 0, 1, 33);
                    privacyControlActivity.B0 = spannableString;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) sc6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return sc6.H(',', "Stars", num2.intValue());
        }
        return sc6.E(num2.intValue(), ',');
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((PasskeysActivity) obj3).b0((tac) obj, (View) obj2);
                return;
            case 14:
                ol8 ol8Var = (ol8) obj3;
                View view = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                Object obj4 = ((tac) obj).H;
                if (obj4 instanceof y57) {
                    y57 y57Var = (y57) obj4;
                    Bundle bundle = new Bundle();
                    int i = (y57.B0(y57Var.k) > 0L ? 1 : (y57.B0(y57Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = y57Var.k;
                    if (i >= 0) {
                        bundle.putLong("user_id", y57.B0(message));
                    } else {
                        bundle.putLong("chat_id", -y57.B0(message));
                    }
                    bundle.putInt("message_id", y57Var.e1());
                    cv1 cv1Var = new cv1(bundle);
                    e eVar = ol8Var.a;
                    dk3.B3(cv1Var, y57Var);
                    eVar.presentFragment(cv1Var);
                    return;
                }
                return;
            default:
                ((l99) obj3).R0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                return;
        }
    }

    @Override
    public final Object j(Object obj) {
        pi7 pi7Var = (pi7) obj;
        return Float.valueOf(((tl4) this.b).a / 100.0f);
    }

    @Override
    public final void k(int i, int i2) {
        ab8 ab8Var = (ab8) ((s20) this.b).e;
        if (i == ab8Var.b) {
            ab8Var.H = i2;
        } else if (i == ab8Var.r) {
            ab8Var.Q = i2;
        } else if (i == ab8Var.d) {
            ab8Var.J = i2;
        } else if (i == ab8Var.c) {
            ab8Var.I = i2;
        } else if (i == ab8Var.f) {
            ab8Var.K = i2;
        } else if (i == ab8Var.e) {
            ab8Var.L = i2;
        } else if (i == ab8Var.w) {
            ab8Var.S = i2;
        } else if (i == ab8Var.s) {
            ab8Var.R = i2;
        } else if (i == ab8Var.x) {
            ab8Var.T = i2;
        } else if (i == ab8Var.y) {
            ab8Var.V = i2;
        } else if (i == ab8Var.h) {
            ab8Var.M = i2;
        } else if (i == ab8Var.n) {
            ab8Var.N = i2;
        }
        og4 og4Var = ab8Var.m0;
        if (og4Var != null) {
            og4Var.b(true, false, false);
        }
        ab8Var.d();
    }

    @Override
    public final void l(Exception exc) {
        RectF rectF = ProfileActivity.Z6;
        yc4.e("mlkit: failed to detect language in selection", exc);
        ((rt) this.b).run();
    }

    @Override
    public final void o(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ((yf8) obj).j(canvas, i);
                return;
            default:
                q39 q39Var = (q39) obj;
                canvas.save();
                RectF rectF = q39Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + gl.M(30.0f));
                q39Var.f(canvas, true, i);
                canvas.restore();
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        vb8 vb8Var = (vb8) this.b;
        sgb sgbVar = (sgb) obj;
        vb8Var.E0 = true;
        vb8Var.D0 = false;
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        zi8 zi8Var = (zi8) this.b;
        qoa qoaVar = zi8Var.f;
        wq4.d(qoaVar, zi8Var.I.e);
        int i2 = pqb.A6;
        cv1 cv1Var = zi8Var.d;
        qoaVar.setTextColor(en2.f(zi8Var.J.e, pqb.v0(i2, cv1Var.getResourceProvider()), pqb.v0(pqb.p7, cv1Var.getResourceProvider())));
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) ((o31) obj).c;
                try {
                    gl.s2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.A(false, false);
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 10:
                ((yj8) obj).finishFragment();
                return;
            case 11:
                ((sj8) obj).a.S.p();
                return;
            case 13:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i2 = PopupNotificationActivity.c0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 19:
                RectF rectF = ProfileActivity.Z6;
                ((ir8) obj).a(1);
                return;
            case 23:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((n08) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    kha.i((jha) obj2);
                }
                if (kha.x1 == null) {
                    proxyListActivity.d = false;
                }
                ep7.e().n(proxyListActivity, 281);
                ep7.e().k(281, new Object[0]);
                ep7.e().b(proxyListActivity, 281);
                proxyListActivity.f0(true);
                s20 s20Var = proxyListActivity.a;
                if (s20Var != null) {
                    if (kha.x1 == null) {
                        s20Var.h(ProxyListActivity.Y(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                f39 f39Var = (f39) ((xp8) obj).b;
                j39 f = j39.f(f39.a0(f39Var));
                ArrayList arrayList2 = f39Var.b;
                int i4 = f.a;
                int i5 = 0;
                while (i5 < arrayList2.size()) {
                    if (f.c(((Integer) arrayList2.get(i5)).intValue()) == null) {
                        arrayList2.remove(i5);
                        i5--;
                    }
                    i5++;
                }
                if (!arrayList2.isEmpty()) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        i39 c = f.c(((Integer) arrayList2.get(i6)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i4).sendRequest(tL_messages_deleteQuickReplyShortcut, new gf2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = ce7.s1(i4).Y1(pdc.h(i4).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                rg7.a0(i4).l2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = ce7.s1(i4).Y1(pdc.h(i4).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                rg7.a0(i4).l2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    rg7 a0 = rg7.a0(i4);
                    a0.a.c(new r41(a0, arrayList2, (byte) 24));
                    ep7.f(i4).k(122, new Object[0]);
                }
                f39Var.c0();
                return;
        }
    }

    public t08(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
