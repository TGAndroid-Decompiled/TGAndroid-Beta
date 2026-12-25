package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.tlgen.TLMethod_messages_updateDialogFilter;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class v44 implements kn9, OnCompleteListener, jn9, we, xz5, yp3, w1b, kv2, xp6 {
    public final byte a;
    public final Object b;
    public final Object c;

    public v44(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void A(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(oq6 oq6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.I1;
        int i = oq6Var.h.K1;
        iArr[0] = i;
        launchActivity.P0(i);
        bq6 bq6Var = new bq6(2);
        bq6Var.O0(oq6Var.h);
        bq6Var.P0 = new j32(iArr, qh7.E0(oq6Var.h.k), (byte) 8);
        launchActivity.u0(bq6Var);
    }

    @Override
    public final void b(org.telegram.tgnet.TLRPC.MessageMedia r1, int r2, boolean r3, int r4, long r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v44.b(org.telegram.tgnet.TLRPC$MessageMedia, int, boolean, int, long):void");
    }

    @Override
    public final boolean d(int i, View view) {
        co coVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                m54 m54Var = (m54) obj2;
                Context context = (Context) obj;
                if (!(view instanceof f54) || (coVar = ((f54) view).a) == null) {
                    return false;
                }
                c8 c8Var = new c8(m54Var.getContext(), true, true);
                c8Var.setItemHeight(48);
                c8Var.setPadding(cn.M(26.0f), 0, cn.M(26.0f), 0);
                c8Var.setText(uo6.M0(2131751690, null));
                c8Var.getTextView().setTextSize(1, 14.4f);
                c8Var.getTextView().setTypeface(cn.o());
                c8Var.setOnClickListener(new wk3(m54Var, coVar, (byte) 9));
                LinearLayout linearLayout = new LinearLayout(context);
                Drawable mutate = m54Var.getContext().getDrawable(2131232595).mutate();
                f8c.x(linearLayout, mutate, d7c.A8, m54Var.K0, PorterDuff.Mode.MULTIPLY);
                linearLayout.setBackground(mutate);
                linearLayout.addView(c8Var);
                o8 o8Var = new o8(linearLayout, -2, -2);
                m54Var.z1 = o8Var;
                o8Var.setClippingEnabled(true);
                m54Var.z1.g();
                m54Var.z1.setInputMethodMode(2);
                m54Var.z1.setSoftInputMode(0);
                m54Var.z1.setOutsideTouchable(true);
                m54Var.z1.setAnimationStyle(2131755191);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                m54Var.z1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - cn.M(49.0f)), iArr[1] - cn.M(52.0f));
                try {
                    view.performHapticFeedback(0, 1);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            default:
                bq6 bq6Var = (bq6) obj2;
                Context context2 = (Context) obj;
                if (bq6Var.Q0 == 2) {
                    Object I = bq6Var.T.I(i);
                    if (I instanceof wp6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                        c8 c8Var2 = new c8(0, bq6Var.getResourceProvider(), bq6Var.getParentActivity(), true, true);
                        c8Var2.setMinimumWidth(cn.M(200.0f));
                        c8Var2.k(uo6.M0(2131750353, null), 2131231110, null);
                        c8Var2.setOnClickListener(new o46(bq6Var, (wp6) I, (byte) 9));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        vp6 vp6Var = new vp6(bq6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        bq6Var.S0 = vp6Var;
                        vp6Var.setOutsideTouchable(true);
                        bq6Var.S0.setClippingEnabled(true);
                        bq6Var.S0.setInputMethodMode(2);
                        bq6Var.S0.setSoftInputMode(0);
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        bq6Var.S0.showAtLocation(view, 48, 0, iArr2[1] - cn.M(52.0f));
                        bq6Var.S0.b();
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).l0((Context) this.c, view, i);
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                ((FirebaseMessagingService) obj2).a((Intent) obj);
                return;
            case 25:
                fj4 fj4Var = (fj4) obj;
                bv6 bv6Var = ((ns6) obj2).d0;
                if (bv6Var.getParentActivity() != null) {
                    bv6Var.getParentActivity().startActivityForResult(fj4Var.h(), 200);
                    return;
                }
                return;
            default:
                fj4 fj4Var2 = (fj4) obj;
                bv6 bv6Var2 = ((qt6) obj2).I;
                if (bv6Var2.getParentActivity() != null && !bv6Var2.getParentActivity().isFinishing()) {
                    bv6Var2.getParentActivity().startActivityForResult(fj4Var2.h(), 200);
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        vi9 x;
        Bitmap p0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                m55 m55Var = (m55) obj2;
                yd2 yd2Var = (yd2) obj;
                if (z && (x = m55Var.e.x()) != null) {
                    qh7 qh7Var = m55Var.i;
                    if (qh7Var != null && !qh7Var.o1) {
                        qh7Var.o1 = true;
                        x.J(0, false, false);
                        cn.g3(new l55(x, (byte) 0));
                        if (qh7Var.n1 || m55Var.i0) {
                            qh7Var.n1 = false;
                            m55Var.i0 = false;
                            try {
                                yd2Var.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (yd2Var.getContext() instanceof LaunchActivity) {
                                ((LaunchActivity) yd2Var.getContext()).z0.c(false);
                            }
                            ao1 delegate = yd2Var.getDelegate();
                            TLRPC.VideoSize videoSize = m55Var.h0;
                            if (videoSize != null && delegate != null) {
                                delegate.C0(yd2Var, m55Var.g0, videoSize);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (x.e0 < 1) {
                        x.stop();
                        x.J(x.e[0] - 1, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                bq6 bq6Var = (bq6) obj2;
                wp6 wp6Var = (wp6) obj;
                if (z && !z2 && wp6Var.e != null && (p0 = bq6Var.p0(wp6Var)) != null) {
                    wp6Var.e.a.a(kge.a(p0));
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                r55 r55Var = (r55) obj2;
                String str = (String) obj;
                r55Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((ps7) arrayList.get(i3)).a;
                    r55Var.e.getSendMessagesHelper().q0(cpa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                eq3Var.finishFragment();
                wp0.h(j);
                return true;
            default:
                ma6 ma6Var = (ma6) obj2;
                eq3 eq3Var2 = (eq3) obj;
                v81 v81Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = ma6Var.j0;
                    v81 v81Var2 = new v81(((ps7) arrayList.get(i3)).a, 3);
                    arrayList2.add(v81Var2);
                    i3++;
                    v81Var = v81Var2;
                }
                ma6Var.h0.h(ma6Var.g0, ma6Var.j0);
                Bundle bundle = new Bundle();
                bundle.putInt("type", ma6Var.g0);
                ia6 ia6Var = new ia6(bundle, eq3Var2);
                ia6Var.d = ma6Var.j0;
                ia6Var.g0();
                ma6Var.k0.presentFragment(ia6Var);
                cn.h3(new af5(ia6Var, v81Var, (byte) 28), 150L);
                return true;
        }
    }

    @Override
    public final boolean v(eq3 eq3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final Object w(pq2 pq2Var) {
        String str = (String) this.b;
        Context context = (Context) pq2Var.a(Context.class);
        String str2 = "";
        switch (((hr4) this.c).a) {
            case 1:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    str2 = String.valueOf(applicationInfo.targetSdkVersion);
                    break;
                }
                break;
            case 2:
                str2 = FirebaseCommonRegistrar.a(context);
                break;
            case 3:
                if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                    str2 = "tv";
                    break;
                } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                    str2 = "watch";
                    break;
                } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                    str2 = "auto";
                    break;
                } else if (Build.VERSION.SDK_INT >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                    str2 = "embedded";
                    break;
                }
                break;
            default:
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName != null) {
                    str2 = FirebaseCommonRegistrar.b(installerPackageName);
                    break;
                }
                break;
        }
        return new uc0(str, str2);
    }

    @Override
    public final void y(ef efVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        ef efVar2 = null;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                eq4 eq4Var = (eq4) obj2;
                ip7 ip7Var = (ip7) obj;
                FiltersSetupActivity filtersSetupActivity = eq4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    ef efVar3 = new ef(3, null, filtersSetupActivity.getParentActivity());
                    efVar3.m0 = false;
                    efVar3.show();
                    efVar2 = efVar3;
                }
                TLMethod_messages_updateDialogFilter tLMethod_messages_updateDialogFilter = new TLMethod_messages_updateDialogFilter();
                tLMethod_messages_updateDialogFilter.id = ip7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFilter, new dq0(eq4Var, efVar2, ip7Var, (byte) 25));
                return;
            case 7:
                ul5 ul5Var = (ul5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = ul5Var.m1;
                if (ul5Var.c1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        dh2 dh2Var = ul5Var.S2;
                        long j = user.id;
                        ArrayList arrayList = dh2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            dh2Var.B();
                            v28.f(dh2Var.C.a).k(168, Long.valueOf(dh2Var.c), Long.valueOf(dh2Var.b.id), Boolean.FALSE);
                        }
                        ul5Var.Y0().k(0L, 102, user, null, null, null);
                        return;
                    }
                    return;
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    cq7.w1(k5Var.a).e0(ul5Var.V0(), user2);
                    ul5Var.Y0().k(0L, 32, user2, null, null, null);
                    return;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    cq7.w1(k5Var.a).f0(ul5Var.V0(), null, chat, false, false);
                    ul5Var.Y0().k(0L, 32, chat, null, null, null);
                    return;
                }
            case 8:
                ap5 ap5Var = (ap5) obj2;
                ap5Var.y.e((TLRPC.User) obj);
                if (ap5Var.f.r.length() > 0) {
                    ap5Var.f.r.setText((CharSequence) null);
                    return;
                }
                return;
            case 9:
                ap5 ap5Var2 = (ap5) obj2;
                hl2 hl2Var = ((hl2[]) obj)[0];
                if (hl2Var != null && hl2Var.b()) {
                    i2 = 100;
                }
                ap5Var2.y0(i2);
                return;
            case 10:
                dr5 dr5Var = (dr5) obj2;
                kr5 a = kr5.a(dr5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                dr5Var.f.O(true);
                return;
            case 13:
                ((LanguageSelectActivity) obj2).q0((ro6) obj);
                return;
            case 15:
                String str = LaunchActivity.I1;
                ((LaunchActivity) obj2).u0((bv6) obj);
                return;
            case 16:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.I1;
                uo6.D0().d(((ro6[]) obj)[0], true, false, launchActivity.S);
                launchActivity.z0(true);
                return;
            case 20:
                ph6 ph6Var = (ph6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ph6Var.dismiss();
                while (i2 < arrayList3.size()) {
                    TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
                    tLMethod_channels_updateUsername.channel = cq7.k1((TLRPC.Chat) arrayList3.get(i2));
                    tLMethod_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(ph6Var.a).sendRequest(tLMethod_channels_updateUsername, new yg6(ph6Var, (byte) 1), 64);
                    i2++;
                }
                return;
            case 26:
                ((ss6) obj2).K.S1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                return;
            case 27:
                vs6 vs6Var = (vs6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", vs6Var.r);
                bundle.putString("requestPhone", vs6Var.s);
                bundle.putString("phoneHash", vs6Var.w);
                bundle.putString("phoneCode", vs6Var.x);
                vs6Var.H.a2(7, true, bundle, false);
                return;
            default:
                ((fu6) obj2).u((Context) obj);
                return;
        }
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void c(int i, Drawable drawable) {
    }

    private final void e(int i, Drawable drawable) {
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
