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
public final class ix3 implements re, af9, OnCompleteListener, ze9, du5, tm3, qra, ps2, mj6 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ix3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        pa9 x;
        Bitmap q0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                i15 i15Var = (i15) obj2;
                ob2 ob2Var = (ob2) obj;
                if (z && (x = i15Var.e.x()) != null) {
                    xa7 xa7Var = i15Var.i;
                    if (xa7Var != null && !xa7Var.o1) {
                        xa7Var.o1 = true;
                        x.J(0, false, false);
                        nm.h3(new h15(x, (byte) 0));
                        if (xa7Var.n1 || i15Var.i0) {
                            xa7Var.n1 = false;
                            i15Var.i0 = false;
                            try {
                                ob2Var.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (ob2Var.getContext() instanceof LaunchActivity) {
                                ((LaunchActivity) ob2Var.getContext()).z0.c(false);
                            }
                            lm1 delegate = ob2Var.getDelegate();
                            TLRPC.VideoSize videoSize = i15Var.h0;
                            if (videoSize != null && delegate != null) {
                                delegate.B0(ob2Var, i15Var.g0, videoSize);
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
                qj6 qj6Var = (qj6) obj2;
                lj6 lj6Var = (lj6) obj;
                if (z && !z2 && lj6Var.e != null && (q0 = qj6Var.q0(lj6Var)) != null) {
                    lj6Var.e.a.a(zrg.a(q0));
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
    public final void a(dk6 dk6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.I1;
        int i = dk6Var.h.K1;
        iArr[0] = i;
        launchActivity.P0(i);
        qj6 qj6Var = new qj6(2);
        qj6Var.O0(dk6Var.h);
        qj6Var.P0 = new j12(iArr, xa7.E0(dk6Var.h.k), (byte) 8);
        launchActivity.u0(qj6Var);
    }

    @Override
    public final void c(org.telegram.tgnet.TLRPC.MessageMedia r1, int r2, boolean r3, int r4, long r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix3.c(org.telegram.tgnet.TLRPC$MessageMedia, int, boolean, int, long):void");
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
                e24 e24Var = (e24) obj2;
                Context context = (Context) obj;
                if (!(view instanceof x14) || (nnVar = ((x14) view).a) == null) {
                    return false;
                }
                a8 a8Var = new a8(e24Var.getContext(), true, true);
                a8Var.setItemHeight(48);
                a8Var.setPadding(nm.M(26.0f), 0, nm.M(26.0f), 0);
                a8Var.setText(ki6.M0(2131751690, null));
                a8Var.getTextView().setTextSize(1, 14.4f);
                a8Var.getTextView().setTypeface(nm.o());
                a8Var.setOnClickListener(new uh3(e24Var, nnVar, (byte) 9));
                LinearLayout linearLayout = new LinearLayout(context);
                Drawable mutate = e24Var.getContext().getDrawable(2131232595).mutate();
                cke.x(linearLayout, mutate, aje.A8, e24Var.K0, PorterDuff.Mode.MULTIPLY);
                linearLayout.setBackground(mutate);
                linearLayout.addView(a8Var);
                m8 m8Var = new m8(linearLayout, -2, -2);
                e24Var.z1 = m8Var;
                m8Var.setClippingEnabled(true);
                e24Var.z1.g();
                e24Var.z1.setInputMethodMode(2);
                e24Var.z1.setSoftInputMode(0);
                e24Var.z1.setOutsideTouchable(true);
                e24Var.z1.setAnimationStyle(2131755191);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                e24Var.z1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - nm.M(49.0f)), iArr[1] - nm.M(52.0f));
                try {
                    view.performHapticFeedback(0, 1);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            default:
                qj6 qj6Var = (qj6) obj2;
                Context context2 = (Context) obj;
                if (qj6Var.Q0 == 2) {
                    Object I = qj6Var.T.I(i);
                    if (I instanceof lj6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                        a8 a8Var2 = new a8(0, qj6Var.getResourceProvider(), qj6Var.getParentActivity(), true, true);
                        a8Var2.setMinimumWidth(nm.M(200.0f));
                        a8Var2.k(ki6.M0(2131750353, null), 2131231110, null);
                        a8Var2.setOnClickListener(new vy5(qj6Var, (lj6) I, (byte) 9));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                        kj6 kj6Var = new kj6(qj6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        qj6Var.S0 = kj6Var;
                        kj6Var.setOutsideTouchable(true);
                        qj6Var.S0.setClippingEnabled(true);
                        qj6Var.S0.setInputMethodMode(2);
                        qj6Var.S0.setSoftInputMode(0);
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        qj6Var.S0.showAtLocation(view, 48, 0, iArr2[1] - nm.M(52.0f));
                        qj6Var.S0.b();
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
            case 26:
                hf4 hf4Var = (hf4) obj;
                po6 po6Var = ((bm6) obj2).d0;
                if (po6Var.getParentActivity() != null) {
                    po6Var.getParentActivity().startActivityForResult(hf4Var.h(), 200);
                    return;
                }
                return;
            default:
                hf4 hf4Var2 = (hf4) obj;
                po6 po6Var2 = ((en6) obj2).I;
                if (po6Var2.getParentActivity() != null && !po6Var2.getParentActivity().isFinishing()) {
                    po6Var2.getParentActivity().startActivityForResult(hf4Var2.h(), 200);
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
    public final Object r0(un2 un2Var) {
        String str = (String) this.b;
        Context context = (Context) un2Var.b(Context.class);
        String str2 = "";
        switch (((fn4) this.c).a) {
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
        return new cc0(str, str2);
    }

    @Override
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                n15 n15Var = (n15) obj2;
                String str = (String) obj;
                n15Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((wl7) arrayList.get(i3)).a;
                    n15Var.e.getSendMessagesHelper().q0(tfa.c(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                zm3Var.finishFragment();
                xo0.h(j);
                return true;
            default:
                k46 k46Var = (k46) obj2;
                zm3 zm3Var2 = (zm3) obj;
                n71 n71Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = k46Var.j0;
                    n71 n71Var2 = new n71(((wl7) arrayList.get(i3)).a, 3);
                    arrayList2.add(n71Var2);
                    i3++;
                    n71Var = n71Var2;
                }
                k46Var.h0.h(k46Var.g0, k46Var.j0);
                Bundle bundle = new Bundle();
                bundle.putInt("type", k46Var.g0);
                g46 g46Var = new g46(bundle, zm3Var2);
                g46Var.d = k46Var.j0;
                g46Var.h0();
                k46Var.k0.presentFragment(g46Var);
                nm.i3(new va5(g46Var, n71Var, (byte) 28), 150L);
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
                ((mx3) obj2).a(((wc) obj).getText().toString().trim());
                return;
            case 5:
                dm4 dm4Var = (dm4) obj2;
                ni7 ni7Var = (ni7) obj;
                FiltersSetupActivity filtersSetupActivity = dm4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    ze zeVar3 = new ze(3, null, filtersSetupActivity.getParentActivity());
                    zeVar3.m0 = false;
                    zeVar3.show();
                    zeVar2 = zeVar3;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.id = ni7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tLMethod, new dp0(dm4Var, zeVar2, ni7Var, (byte) 25));
                return;
            case 8:
                mg5 mg5Var = (mg5) obj2;
                TLObject tLObject = (TLObject) obj;
                j5 j5Var = mg5Var.m1;
                if (mg5Var.c1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof qzc)) {
                        qzc qzcVar = (qzc) tLObject;
                        conferenceCall.kick(qzcVar.id);
                        ne2 ne2Var = mg5Var.S2;
                        long j = qzcVar.id;
                        ArrayList arrayList = ne2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            ne2Var.B();
                            yv7.f(ne2Var.C.a).k(168, Long.valueOf(ne2Var.c), Long.valueOf(ne2Var.b.id), Boolean.FALSE);
                        }
                        mg5Var.Y0().k(0L, 102, qzcVar, null, null, null);
                        return;
                    }
                    return;
                } else if (tLObject instanceof qzc) {
                    qzc qzcVar2 = (qzc) tLObject;
                    gj7.w1(j5Var.a).e0(mg5Var.V0(), qzcVar2);
                    mg5Var.Y0().k(0L, 32, qzcVar2, null, null, null);
                    return;
                } else {
                    tub tubVar = (tub) tLObject;
                    gj7.w1(j5Var.a).f0(mg5Var.V0(), null, tubVar, false, false);
                    mg5Var.Y0().k(0L, 32, tubVar, null, null, null);
                    return;
                }
            case 9:
                jj5 jj5Var = (jj5) obj2;
                jj5Var.y.e((qzc) obj);
                if (jj5Var.f.r.length() > 0) {
                    jj5Var.f.r.setText((CharSequence) null);
                    return;
                }
                return;
            case 10:
                jj5 jj5Var2 = (jj5) obj2;
                ni2 ni2Var = ((ni2[]) obj)[0];
                if (ni2Var != null && ni2Var.b()) {
                    i2 = 100;
                }
                jj5Var2.y0(i2);
                return;
            case 11:
                kl5 kl5Var = (kl5) obj2;
                rl5 a = rl5.a(kl5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                kl5Var.f.O(true);
                return;
            case 14:
                ((LanguageSelectActivity) obj2).r0((hi6) obj);
                return;
            case 16:
                String str = LaunchActivity.I1;
                ((LaunchActivity) obj2).u0((po6) obj);
                return;
            case 17:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.I1;
                ki6.D0().d(((hi6[]) obj)[0], true, false, launchActivity.S);
                launchActivity.z0(true);
                return;
            case 21:
                gb6 gb6Var = (gb6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                gb6Var.dismiss();
                while (i2 < arrayList3.size()) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.channel = gj7.k1((tub) arrayList3.get(i2));
                    tLMethod2.username = "";
                    ConnectionsManager.getInstance(gb6Var.a).sendRequest(tLMethod2, new ra6(gb6Var, (byte) 1), 64);
                    i2++;
                }
                return;
            case 27:
                ((gm6) obj2).K.S1((j5d) ((TLObject) obj), false);
                return;
            default:
                jm6 jm6Var = (jm6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((q5d) obj).email_pattern);
                bundle.putString("password", jm6Var.r);
                bundle.putString("requestPhone", jm6Var.s);
                bundle.putString("phoneHash", jm6Var.w);
                bundle.putString("phoneCode", jm6Var.x);
                jm6Var.H.a2(7, true, bundle, false);
                return;
        }
    }

    @Override
    public final boolean w(zm3 zm3Var) {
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
