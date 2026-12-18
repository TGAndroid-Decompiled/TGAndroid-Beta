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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class p34 implements rm9, OnCompleteListener, qm9, wd, uy5, vo3, i1b, ju2, ro6 {
    public final byte a;
    public final Object b;
    public final Object c;

    public p34(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void E(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final void a(ip6 ip6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.G1;
        int i = ip6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        vo6 vo6Var = new vo6(2);
        vo6Var.O0(ip6Var.h);
        vo6Var.P0 = new o22(iArr, ug7.B0(ip6Var.h.k), (byte) 8);
        launchActivity.t0(vo6Var);
    }

    @Override
    public final void b(org.telegram.tgnet.TLRPC.MessageMedia r1, int r2, boolean r3, int r4, long r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p34.b(org.telegram.tgnet.TLRPC$MessageMedia, int, boolean, int, long):void");
    }

    @Override
    public final boolean d(int i, View view) {
        cn cnVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                h44 h44Var = (h44) obj2;
                Context context = (Context) obj;
                if (!(view instanceof a44) || (cnVar = ((a44) view).a) == null) {
                    return false;
                }
                c8 c8Var = new c8(h44Var.getContext(), true, true);
                c8Var.setItemHeight(48);
                c8Var.setPadding(cm.M(26.0f), 0, cm.M(26.0f), 0);
                c8Var.setText(on6.M0(2131751726, null));
                c8Var.getTextView().setTextSize(1, 14.4f);
                c8Var.getTextView().setTypeface(cm.o());
                c8Var.setOnClickListener(new tj3(h44Var, cnVar, (byte) 9));
                LinearLayout linearLayout = new LinearLayout(context);
                Drawable mutate = h44Var.getContext().getDrawable(2131232594).mutate();
                m7c.x(linearLayout, mutate, j6c.A8, h44Var.K0, PorterDuff.Mode.MULTIPLY);
                linearLayout.setBackground(mutate);
                linearLayout.addView(c8Var);
                o8 o8Var = new o8(linearLayout, -2, -2);
                h44Var.z1 = o8Var;
                o8Var.setClippingEnabled(true);
                h44Var.z1.g();
                h44Var.z1.setInputMethodMode(2);
                h44Var.z1.setSoftInputMode(0);
                h44Var.z1.setOutsideTouchable(true);
                h44Var.z1.setAnimationStyle(2131755191);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                h44Var.z1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - cm.M(49.0f)), iArr[1] - cm.M(52.0f));
                try {
                    view.performHapticFeedback(0, 1);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            default:
                vo6 vo6Var = (vo6) obj2;
                Context context2 = (Context) obj;
                if (vo6Var.Q0 == 2) {
                    Object I = vo6Var.T.I(i);
                    if (I instanceof qo6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                        c8 c8Var2 = new c8(0, vo6Var.getResourceProvider(), vo6Var.getParentActivity(), true, true);
                        c8Var2.setMinimumWidth(cm.M(200.0f));
                        c8Var2.k(on6.M0(2131750400, null), 2131231109, null);
                        c8Var2.setOnClickListener(new k36(vo6Var, (qo6) I, (byte) 9));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        po6 po6Var = new po6(vo6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        vo6Var.S0 = po6Var;
                        po6Var.setOutsideTouchable(true);
                        vo6Var.S0.setClippingEnabled(true);
                        vo6Var.S0.setInputMethodMode(2);
                        vo6Var.S0.setSoftInputMode(0);
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        vo6Var.S0.showAtLocation(view, 48, 0, iArr2[1] - cm.M(52.0f));
                        vo6Var.S0.b();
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
    public final void l(ImageReceiver imageReceiver) {
        byte b = this.a;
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
                di4 di4Var = (di4) obj;
                ut6 ut6Var = ((fr6) obj2).d0;
                if (ut6Var.getParentActivity() != null) {
                    ut6Var.getParentActivity().startActivityForResult(di4Var.h(), 200);
                    return;
                }
                return;
            default:
                di4 di4Var2 = (di4) obj;
                ut6 ut6Var2 = ((is6) obj2).I;
                if (ut6Var2.getParentActivity() != null && !ut6Var2.getParentActivity().isFinishing()) {
                    ut6Var2.getParentActivity().startActivityForResult(di4Var2.h(), 200);
                    return;
                }
                return;
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        ee eeVar2 = null;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                zo4 zo4Var = (zo4) obj2;
                ko7 ko7Var = (ko7) obj;
                FiltersSetupActivity filtersSetupActivity = zo4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    ee eeVar3 = new ee(3, null, filtersSetupActivity.getParentActivity());
                    eeVar3.m0 = false;
                    eeVar3.show();
                    eeVar2 = eeVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = ko7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new ep0(zo4Var, eeVar2, ko7Var, (byte) 25));
                return;
            case 7:
                rk5 rk5Var = (rk5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = rk5Var.m1;
                if (rk5Var.b1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        bg2 bg2Var = rk5Var.S2;
                        long j = user.id;
                        ArrayList arrayList = bg2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            bg2Var.B();
                            v18.f(bg2Var.C.a).k(168, Long.valueOf(bg2Var.c), Long.valueOf(bg2Var.b.id), Boolean.FALSE);
                        }
                        rk5Var.X0().k(0L, 102, user, null, null, null);
                        return;
                    }
                    return;
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    ep7.s1(k5Var.a).d0(rk5Var.U0(), user2);
                    rk5Var.X0().k(0L, 32, user2, null, null, null);
                    return;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    ep7.s1(k5Var.a).e0(rk5Var.U0(), null, chat, false, false);
                    rk5Var.X0().k(0L, 32, chat, null, null, null);
                    return;
                }
            case 8:
                xn5 xn5Var = (xn5) obj2;
                xn5Var.y.f((TLRPC.User) obj);
                if (xn5Var.f.r.length() > 0) {
                    xn5Var.f.r.setText((CharSequence) null);
                    return;
                }
                return;
            case 9:
                xn5 xn5Var2 = (xn5) obj2;
                gk2 gk2Var = ((gk2[]) obj)[0];
                if (gk2Var != null && gk2Var.b()) {
                    i2 = 100;
                }
                xn5Var2.x0(i2);
                return;
            case 10:
                aq5 aq5Var = (aq5) obj2;
                hq5 a = hq5.a(aq5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                aq5Var.f.O(true);
                return;
            case 13:
                ((LanguageSelectActivity) obj2).q0((ln6) obj);
                return;
            case 15:
                String str = LaunchActivity.G1;
                ((LaunchActivity) obj2).t0((ut6) obj);
                return;
            case 17:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.G1;
                on6.D0().d(((ln6[]) obj)[0], true, false, launchActivity.S);
                launchActivity.y0(true);
                return;
            case 20:
                ig6 ig6Var = (ig6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ig6Var.dismiss();
                while (i2 < arrayList3.size()) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = ep7.i1((TLRPC.Chat) arrayList3.get(i2));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(ig6Var.a).sendRequest(tL_channels_updateUsername, new rf6(ig6Var, (byte) 1), 64);
                    i2++;
                }
                return;
            case 26:
                ((kr6) obj2).K.K1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                return;
            case 27:
                nr6 nr6Var = (nr6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", nr6Var.r);
                bundle.putString("requestPhone", nr6Var.s);
                bundle.putString("phoneHash", nr6Var.w);
                bundle.putString("phoneCode", nr6Var.x);
                nr6Var.H.S1(7, true, bundle, false);
                return;
            default:
                ((ys6) obj2).u((Context) obj);
                return;
        }
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                n45 n45Var = (n45) obj2;
                String str = (String) obj;
                n45Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((rr7) arrayList.get(i3)).a;
                    n45Var.e.getSendMessagesHelper().q0(loa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                bp3Var.finishFragment();
                xo0.h(j);
                return true;
            default:
                h96 h96Var = (h96) obj2;
                bp3 bp3Var2 = (bp3) obj;
                x71 x71Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = h96Var.j0;
                    x71 x71Var2 = new x71(((rr7) arrayList.get(i3)).a, 3);
                    arrayList2.add(x71Var2);
                    i3++;
                    x71Var = x71Var2;
                }
                h96Var.h0.h(h96Var.g0, h96Var.j0);
                Bundle bundle = new Bundle();
                bundle.putInt("type", h96Var.g0);
                d96 d96Var = new d96(bundle, bp3Var2);
                d96Var.d = h96Var.j0;
                d96Var.g0();
                h96Var.k0.presentFragment(d96Var);
                cm.g3(new dg5(d96Var, x71Var, (byte) 26), 150L);
                return true;
        }
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        bi9 x;
        Bitmap p0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                k45 k45Var = (k45) obj2;
                yc2 yc2Var = (yc2) obj;
                if (z && (x = k45Var.e.x()) != null) {
                    ug7 ug7Var = k45Var.i;
                    if (ug7Var != null && !ug7Var.o1) {
                        ug7Var.o1 = true;
                        x.J(0, false, false);
                        cm.f3(new j45(x, (byte) 0));
                        if (ug7Var.n1 || k45Var.i0) {
                            ug7Var.n1 = false;
                            k45Var.i0 = false;
                            try {
                                yc2Var.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (yc2Var.getContext() instanceof LaunchActivity) {
                                ((LaunchActivity) yc2Var.getContext()).z0.c(false);
                            }
                            en1 delegate = yc2Var.getDelegate();
                            TLRPC.VideoSize videoSize = k45Var.h0;
                            if (videoSize != null && delegate != null) {
                                delegate.V0(yc2Var, k45Var.g0, videoSize);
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
                vo6 vo6Var = (vo6) obj2;
                qo6 qo6Var = (qo6) obj;
                if (z && !z2 && qo6Var.e != null && (p0 = vo6Var.p0(qo6Var)) != null) {
                    qo6Var.e.a.a(zee.a(p0));
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final Object x(pp2 pp2Var) {
        String str = (String) this.b;
        Context context = (Context) pp2Var.b(Context.class);
        String str2 = "";
        switch (((cq4) this.c).a) {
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
        return new ub0(str, str2);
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
    public final void y(View view, float f, float f2) {
    }
}
