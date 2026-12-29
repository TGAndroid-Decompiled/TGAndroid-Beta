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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class jx3 implements re, sg9, OnCompleteListener, rg9, fu5, um3, jta, qs2, hk6 {
    public final byte a;
    public final Object b;
    public final Object c;

    public jx3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ic9 x;
        Bitmap q0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                j15 j15Var = (j15) obj2;
                pb2 pb2Var = (pb2) obj;
                if (z && (x = j15Var.e.x()) != null) {
                    dc7 dc7Var = j15Var.i;
                    if (dc7Var != null && !dc7Var.o1) {
                        dc7Var.o1 = true;
                        x.J(0, false, false);
                        nm.h3(new i15(x, (byte) 0));
                        if (dc7Var.n1 || j15Var.i0) {
                            dc7Var.n1 = false;
                            j15Var.i0 = false;
                            try {
                                pb2Var.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (pb2Var.getContext() instanceof LaunchActivity) {
                                ((LaunchActivity) pb2Var.getContext()).z0.c(false);
                            }
                            mm1 delegate = pb2Var.getDelegate();
                            TLRPC.VideoSize videoSize = j15Var.h0;
                            if (videoSize != null && delegate != null) {
                                delegate.E0(pb2Var, j15Var.g0, videoSize);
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
                lk6 lk6Var = (lk6) obj2;
                gk6 gk6Var = (gk6) obj;
                if (z && !z2 && gk6Var.e != null && (q0 = lk6Var.q0(gk6Var)) != null) {
                    gk6Var.e.a.a(tvg.a(q0));
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final boolean K() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(yk6 yk6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.I1;
        int i = yk6Var.h.K1;
        iArr[0] = i;
        launchActivity.P0(i);
        lk6 lk6Var = new lk6(2);
        lk6Var.O0(yk6Var.h);
        lk6Var.P0 = new k12(iArr, dc7.E0(yk6Var.h.k), (byte) 8);
        launchActivity.u0(lk6Var);
    }

    @Override
    public final void c(org.telegram.tgnet.TLRPC.MessageMedia r1, int r2, boolean r3, int r4, long r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jx3.c(org.telegram.tgnet.TLRPC$MessageMedia, int, boolean, int, long):void");
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).m0((Context) this.c, view, i);
    }

    @Override
    public final boolean f(int i, View view) {
        nn nnVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                f24 f24Var = (f24) obj2;
                Context context = (Context) obj;
                if (!(view instanceof y14) || (nnVar = ((y14) view).a) == null) {
                    return false;
                }
                a8 a8Var = new a8(f24Var.getContext(), true, true);
                a8Var.setItemHeight(48);
                a8Var.setPadding(nm.M(26.0f), 0, nm.M(26.0f), 0);
                a8Var.setText(fj6.M0(2131751690, null));
                a8Var.getTextView().setTextSize(1, 14.4f);
                a8Var.getTextView().setTypeface(nm.o());
                a8Var.setOnClickListener(new vh3(f24Var, nnVar, (byte) 9));
                LinearLayout linearLayout = new LinearLayout(context);
                Drawable mutate = f24Var.getContext().getDrawable(2131232595).mutate();
                ane.x(linearLayout, mutate, yle.A8, f24Var.K0, PorterDuff.Mode.MULTIPLY);
                linearLayout.setBackground(mutate);
                linearLayout.addView(a8Var);
                m8 m8Var = new m8(linearLayout, -2, -2);
                f24Var.z1 = m8Var;
                m8Var.setClippingEnabled(true);
                f24Var.z1.g();
                f24Var.z1.setInputMethodMode(2);
                f24Var.z1.setSoftInputMode(0);
                f24Var.z1.setOutsideTouchable(true);
                f24Var.z1.setAnimationStyle(2131755191);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                f24Var.z1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - nm.M(49.0f)), iArr[1] - nm.M(52.0f));
                try {
                    view.performHapticFeedback(0, 1);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            default:
                lk6 lk6Var = (lk6) obj2;
                Context context2 = (Context) obj;
                if (lk6Var.Q0 == 2) {
                    Object I = lk6Var.T.I(i);
                    if (I instanceof gk6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                        a8 a8Var2 = new a8(0, lk6Var.getResourceProvider(), lk6Var.getParentActivity(), true, true);
                        a8Var2.setMinimumWidth(nm.M(200.0f));
                        a8Var2.k(fj6.M0(2131750353, null), 2131231110, null);
                        a8Var2.setOnClickListener(new wy5(lk6Var, (gk6) I, (byte) 9));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                        fk6 fk6Var = new fk6(lk6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        lk6Var.S0 = fk6Var;
                        fk6Var.setOutsideTouchable(true);
                        lk6Var.S0.setClippingEnabled(true);
                        lk6Var.S0.setInputMethodMode(2);
                        lk6Var.S0.setSoftInputMode(0);
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        lk6Var.S0.showAtLocation(view, 48, 0, iArr2[1] - nm.M(52.0f));
                        lk6Var.S0.b();
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((FirebaseMessagingService) obj2).a((Intent) obj);
                return;
            default:
                if4 if4Var = (if4) obj;
                kp6 kp6Var = ((vm6) obj2).d0;
                if (kp6Var.getParentActivity() != null) {
                    kp6Var.getParentActivity().startActivityForResult(if4Var.h(), 200);
                    return;
                }
                return;
        }
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final Object q0(vn2 vn2Var) {
        String str = (String) this.b;
        Context context = (Context) vn2Var.b(Context.class);
        String str2 = "";
        switch (((gn4) this.c).a) {
            case 0:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    str2 = String.valueOf(applicationInfo.targetSdkVersion);
                    break;
                }
                break;
            case 1:
                str2 = FirebaseCommonRegistrar.a(context);
                break;
            case 2:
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
        return new cc0(str, str2);
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                o15 o15Var = (o15) obj2;
                String str = (String) obj;
                o15Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((bn7) arrayList.get(i3)).a;
                    o15Var.e.getSendMessagesHelper().q0(mha.c(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                an3Var.finishFragment();
                xo0.h(j);
                return true;
            default:
                l46 l46Var = (l46) obj2;
                an3 an3Var2 = (an3) obj;
                o71 o71Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = l46Var.j0;
                    o71 o71Var2 = new o71(((bn7) arrayList.get(i3)).a, 3);
                    arrayList2.add(o71Var2);
                    i3++;
                    o71Var = o71Var2;
                }
                l46Var.h0.h(l46Var.g0, l46Var.j0);
                Bundle bundle = new Bundle();
                bundle.putInt("type", l46Var.g0);
                h46 h46Var = new h46(bundle, an3Var2);
                h46Var.d = l46Var.j0;
                h46Var.h0();
                l46Var.k0.presentFragment(h46Var);
                nm.i3(new va5(h46Var, o71Var, (byte) 28), 150L);
                return true;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        ze zeVar2 = null;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((nx3) obj2).a(((wc) obj).getText().toString().trim());
                return;
            case 5:
                em4 em4Var = (em4) obj2;
                sj7 sj7Var = (sj7) obj;
                FiltersSetupActivity filtersSetupActivity = em4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    ze zeVar3 = new ze(3, null, filtersSetupActivity.getParentActivity());
                    zeVar3.m0 = false;
                    zeVar3.show();
                    zeVar2 = zeVar3;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.id = sj7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tLMethod, new dp0(em4Var, zeVar2, sj7Var, (byte) 25));
                return;
            case 8:
                og5 og5Var = (og5) obj2;
                TLObject tLObject = (TLObject) obj;
                j5 j5Var = og5Var.m1;
                if (og5Var.c1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof k2d)) {
                        k2d k2dVar = (k2d) tLObject;
                        conferenceCall.kick(k2dVar.id);
                        oe2 oe2Var = og5Var.S2;
                        long j = k2dVar.id;
                        ArrayList arrayList = oe2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            oe2Var.B();
                            ex7.f(oe2Var.C.a).k(168, Long.valueOf(oe2Var.c), Long.valueOf(oe2Var.b.id), Boolean.FALSE);
                        }
                        og5Var.Y0().k(0L, 102, k2dVar, null, null, null);
                        return;
                    }
                    return;
                } else if (tLObject instanceof k2d) {
                    k2d k2dVar2 = (k2d) tLObject;
                    mk7.w1(j5Var.a).e0(og5Var.V0(), k2dVar2);
                    og5Var.Y0().k(0L, 32, k2dVar2, null, null, null);
                    return;
                } else {
                    bxb bxbVar = (bxb) tLObject;
                    mk7.w1(j5Var.a).f0(og5Var.V0(), null, bxbVar, false, false);
                    og5Var.Y0().k(0L, 32, bxbVar, null, null, null);
                    return;
                }
            case 9:
                lj5 lj5Var = (lj5) obj2;
                lj5Var.y.e((k2d) obj);
                if (lj5Var.f.r.length() > 0) {
                    lj5Var.f.r.setText((CharSequence) null);
                    return;
                }
                return;
            case 10:
                lj5 lj5Var2 = (lj5) obj2;
                oi2 oi2Var = ((oi2[]) obj)[0];
                if (oi2Var != null && oi2Var.b()) {
                    i2 = 100;
                }
                lj5Var2.y0(i2);
                return;
            case 11:
                ml5 ml5Var = (ml5) obj2;
                tl5 a = tl5.a(ml5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                ml5Var.f.O(true);
                return;
            case 14:
                ((LanguageSelectActivity) obj2).m0((cj6) obj);
                return;
            case 16:
                String str = LaunchActivity.I1;
                ((LaunchActivity) obj2).u0((kp6) obj);
                return;
            case 17:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.I1;
                fj6.D0().d(((cj6[]) obj)[0], true, false, launchActivity.S);
                launchActivity.z0(true);
                return;
            case 21:
                kb6 kb6Var = (kb6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                kb6Var.dismiss();
                while (i2 < arrayList3.size()) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.channel = mk7.k1((bxb) arrayList3.get(i2));
                    tLMethod2.username = "";
                    ConnectionsManager.getInstance(kb6Var.a).sendRequest(tLMethod2, new va6(kb6Var, (byte) 1), 64);
                    i2++;
                }
                return;
            case 28:
                ((an6) obj2).K.S1((d8d) ((TLObject) obj), false);
                return;
            default:
                en6 en6Var = (en6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((k8d) obj).email_pattern);
                bundle.putString("password", en6Var.r);
                bundle.putString("requestPhone", en6Var.s);
                bundle.putString("phoneHash", en6Var.w);
                bundle.putString("phoneCode", en6Var.x);
                en6Var.H.a2(7, true, bundle, false);
                return;
        }
    }

    @Override
    public final boolean w(an3 an3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void b(int i, Drawable drawable) {
    }

    private final void d(int i, Drawable drawable) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
