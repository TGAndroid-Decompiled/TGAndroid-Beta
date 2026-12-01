package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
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
public final class c54 implements OnCompleteListener, fb9, ed, sk3, zoa, wr2, gb9, nq5, wf6, iwb {
    public final byte a;
    public final Object b;
    public final Object c;

    public c54(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override
    public final Object X(dn2 dn2Var) {
        String str = (String) this.b;
        Context context = (Context) dn2Var.a(Context.class);
        String str2 = "";
        switch (((dt3) this.c).a) {
            case 26:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    str2 = String.valueOf(applicationInfo.targetSdkVersion);
                    break;
                }
                break;
            case 27:
                str2 = FirebaseCommonRegistrar.a(context);
                break;
            case 28:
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
        return new ka0(str, str2);
    }

    @Override
    public final void a(ng6 ng6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.C1;
        int i = ng6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        ag6 ag6Var = new ag6(2);
        ag6Var.F0(ng6Var.h);
        ag6Var.M0 = new u02(iArr, z77.B0(ng6Var.h.k), (byte) 8);
        launchActivity.t0(ag6Var);
    }

    @Override
    public final void b(org.telegram.tgnet.TLRPC.MessageMedia r1, int r2, boolean r3, int r4, long r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c54.b(org.telegram.tgnet.TLRPC$MessageMedia, int, boolean, int, long):void");
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap h0;
        ag6 ag6Var = (ag6) this.b;
        vf6 vf6Var = (vf6) this.c;
        if (z && !z2 && vf6Var.e != null && (h0 = ag6Var.h0(vf6Var)) != null) {
            vf6Var.e.a.a(tyd.a(h0));
        }
    }

    @Override
    public final boolean c(int i, View view) {
        ag6 ag6Var = (ag6) this.b;
        Context context = (Context) this.c;
        if (ag6Var.N0 == 2) {
            Object I = ag6Var.Q.I(i);
            if (I instanceof vf6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                a8 a8Var = new a8(0, ag6Var.getResourceProvider(), ag6Var.getParentActivity(), true, true);
                a8Var.setMinimumWidth(gl.M(200.0f));
                a8Var.j(ue6.M0(2131750426, null), 2131231109, null);
                a8Var.setOnClickListener(new wy5(ag6Var, (vf6) I, (byte) 6));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                uf6 uf6Var = new uf6(ag6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                ag6Var.P0 = uf6Var;
                uf6Var.setOutsideTouchable(true);
                ag6Var.P0.setClippingEnabled(true);
                ag6Var.P0.setInputMethodMode(2);
                ag6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                ag6Var.P0.showAtLocation(view, 48, 0, iArr[1] - gl.M(52.0f));
                ag6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).d0((Context) this.c, view, i);
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((FirebaseMessagingService) obj2).a((Intent) obj);
                return;
            case 22:
                nc4 nc4Var = (nc4) obj;
                xk6 xk6Var = ((ki6) obj2).a0;
                if (xk6Var.getParentActivity() != null) {
                    xk6Var.getParentActivity().startActivityForResult(nc4Var.h(), 200);
                    return;
                }
                return;
            case 25:
                nc4 nc4Var2 = (nc4) obj;
                xk6 xk6Var2 = ((mj6) obj2).F;
                if (xk6Var2.getParentActivity() != null && !xk6Var2.getParentActivity().isFinishing()) {
                    xk6Var2.getParentActivity().startActivityForResult(nc4Var2.h(), 200);
                    return;
                }
                return;
            default:
                wk6 wk6Var = (wk6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                hd hdVar = wk6Var.c0;
                if (hdVar != null) {
                    hdVar.dismiss();
                    wk6Var.c0 = null;
                }
                if (wk6Var.b0 == cancellationTokenSource) {
                    wk6Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, t4c t4cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                fy4 fy4Var = (fy4) obj2;
                String str = (String) obj;
                fy4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((ti7) arrayList.get(i3)).a;
                    fy4Var.e.getSendMessagesHelper().q0(ica.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                yk3Var.finishFragment();
                jn0.h(j);
                return true;
            default:
                p06 p06Var = (p06) obj2;
                yk3 yk3Var2 = (yk3) obj;
                g61 g61Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = p06Var.g0;
                    g61 g61Var2 = new g61(((ti7) arrayList.get(i3)).a, 3);
                    arrayList2.add(g61Var2);
                    i3++;
                    g61Var = g61Var2;
                }
                p06Var.e0.h(p06Var.d0, p06Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt("type", p06Var.d0);
                l06 l06Var = new l06(bundle, yk3Var2);
                l06Var.d = p06Var.g0;
                l06Var.Y();
                p06Var.h0.presentFragment(l06Var);
                gl.e3(new tj5(l06Var, g61Var, (byte) 15), 150L);
                return true;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        hd hdVar2 = null;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                ij4 ij4Var = (ij4) obj2;
                lf7 lf7Var = (lf7) obj;
                FiltersSetupActivity filtersSetupActivity = ij4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    hd hdVar3 = new hd(3, null, filtersSetupActivity.getParentActivity());
                    hdVar3.j0 = false;
                    hdVar3.show();
                    hdVar2 = hdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = lf7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new qn0(ij4Var, hdVar2, lf7Var, (byte) 25));
                return;
            case 5:
                jc5 jc5Var = (jc5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = jc5Var.j1;
                if (jc5Var.b1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        yd2 yd2Var = jc5Var.P2;
                        long j = user.id;
                        ArrayList arrayList = yd2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            yd2Var.B();
                            kr7.f(yd2Var.C.a).k(166, Long.valueOf(yd2Var.c), Long.valueOf(yd2Var.b.id), Boolean.FALSE);
                        }
                        jc5Var.X0().k(0L, 102, user, null, null, null);
                        return;
                    }
                    return;
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    fg7.s1(k5Var.a).d0(jc5Var.U0(), user2);
                    jc5Var.X0().k(0L, 32, user2, null, null, null);
                    return;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    fg7.s1(k5Var.a).e0(jc5Var.U0(), null, chat, false, false);
                    jc5Var.X0().k(0L, 32, chat, null, null, null);
                    return;
                }
            case 6:
                rf5 rf5Var = (rf5) obj2;
                rf5Var.y.f((TLRPC.User) obj);
                if (rf5Var.f.r.length() > 0) {
                    rf5Var.f.r.setText((CharSequence) null);
                    return;
                }
                return;
            case 7:
                rf5 rf5Var2 = (rf5) obj2;
                vh2 vh2Var = ((vh2[]) obj)[0];
                if (vh2Var != null && vh2Var.b()) {
                    i2 = 100;
                }
                rf5Var2.p0(i2);
                return;
            case 8:
                vh5 vh5Var = (vh5) obj2;
                ci5 a = ci5.a(vh5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                vh5Var.f.O(true);
                return;
            case 10:
                ((LanguageSelectActivity) obj2).i0((re6) obj);
                return;
            case 11:
                String str = LaunchActivity.C1;
                ((LaunchActivity) obj2).t0((xk6) obj);
                return;
            case 13:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.C1;
                ue6.D0().d(((re6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                return;
            case 17:
                o76 o76Var = (o76) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                o76Var.dismiss();
                while (i2 < arrayList3.size()) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = fg7.i1((TLRPC.Chat) arrayList3.get(i2));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(o76Var.a).sendRequest(tL_channels_updateUsername, new x66(o76Var, (byte) 1), 64);
                    i2++;
                }
                return;
            case 23:
                ((pi6) obj2).H.B1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                return;
            case 24:
                si6 si6Var = (si6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", si6Var.r);
                bundle.putString("requestPhone", si6Var.s);
                bundle.putString("phoneHash", si6Var.w);
                bundle.putString("phoneCode", si6Var.x);
                si6Var.E.I1(7, true, bundle, false);
                return;
            case 26:
                ((ak6) obj2).u((Context) obj);
                return;
            default:
                wk6 wk6Var = (wk6) obj2;
                ((boolean[]) obj)[0] = true;
                if (wk6Var.o()) {
                    hc hcVar = new hc((byte) 0);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    wk6Var.b0 = cancellationTokenSource;
                    Context context = wk6Var.getContext();
                    int j1 = xk6.j1(wk6Var.h0);
                    CancellationToken token = cancellationTokenSource.getToken();
                    c96 c96Var = new c96(wk6Var, cancellationTokenSource, (byte) 24);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    m33 m33Var = new m33(context, (byte) 0);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new ov3(runnableArr, (byte) 21));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = r11.d;
                    tL_auth_initFirebasePnvLogin.api_hash = r11.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i3 = 0; i3 < 4; i3++) {
                        yfc h = yfc.h(i3);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new cu2(j1, ConnectionsManager.getInstance(j1).sendRequestTyped(tL_auth_initFirebasePnvLogin, new hc((byte) 0), new al4(token, taskCompletionSource, runnableArr, m33Var, context, c96Var, j1), 8), (byte) 2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(hcVar, new c54(wk6Var, cancellationTokenSource, (byte) 28)).addOnSuccessListener(hcVar, new rk6(wk6Var)).addOnFailureListener(hcVar, new rk6(wk6Var));
                    return;
                }
                return;
        }
    }

    @Override
    public final void run() {
        vp6 vp6Var = (vp6) this.b;
        vp6Var.T.set(vp6Var.A((jl4) this.c, vp6Var.N, 0));
    }

    @Override
    public final boolean s(yk3 yk3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
