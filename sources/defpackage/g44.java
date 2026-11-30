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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class g44 implements OnCompleteListener, ga9, fd, ak3, vna, dr2, ha9, rp5, ze6, gvb {
    public final byte a;
    public final Object b;
    public final Object c;

    public g44(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(qf6 qf6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.C1;
        int i = qf6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        df6 df6Var = new df6(2);
        df6Var.F0(qf6Var.h);
        df6Var.M0 = new l02(iArr, a77.B0(qf6Var.h.k), (byte) 8);
        launchActivity.t0(df6Var);
    }

    @Override
    public final void b(org.telegram.tgnet.TLRPC.MessageMedia r1, int r2, boolean r3, int r4, long r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g44.b(org.telegram.tgnet.TLRPC$MessageMedia, int, boolean, int, long):void");
    }

    @Override
    public final Object b0(km2 km2Var) {
        String str = (String) this.b;
        Context context = (Context) km2Var.a(Context.class);
        String str2 = "";
        switch (((js3) this.c).a) {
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
        return new aa0(str, str2);
    }

    @Override
    public final boolean d(int i, View view) {
        df6 df6Var = (df6) this.b;
        Context context = (Context) this.c;
        if (df6Var.N0 == 2) {
            Object I = df6Var.Q.I(i);
            if (I instanceof ye6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                a8 a8Var = new a8(0, df6Var.getResourceProvider(), df6Var.getParentActivity(), true, true);
                a8Var.setMinimumWidth(hl.M(200.0f));
                a8Var.j(xd6.M0(2131750426, null), 2131231109, null);
                a8Var.setOnClickListener(new yx5(df6Var, (ye6) I, (byte) 6));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                xe6 xe6Var = new xe6(df6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                df6Var.P0 = xe6Var;
                xe6Var.setOutsideTouchable(true);
                df6Var.P0.setClippingEnabled(true);
                df6Var.P0.setInputMethodMode(2);
                df6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                df6Var.P0.showAtLocation(view, 48, 0, iArr[1] - hl.M(52.0f));
                df6Var.P0.b();
                return true;
            }
        }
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
                sb4 sb4Var = (sb4) obj;
                ak6 ak6Var = ((nh6) obj2).a0;
                if (ak6Var.getParentActivity() != null) {
                    ak6Var.getParentActivity().startActivityForResult(sb4Var.h(), 200);
                    return;
                }
                return;
            case 25:
                sb4 sb4Var2 = (sb4) obj;
                ak6 ak6Var2 = ((pi6) obj2).F;
                if (ak6Var2.getParentActivity() != null && !ak6Var2.getParentActivity().isFinishing()) {
                    ak6Var2.getParentActivity().startActivityForResult(sb4Var2.h(), 200);
                    return;
                }
                return;
            default:
                zj6 zj6Var = (zj6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                id idVar = zj6Var.c0;
                if (idVar != null) {
                    idVar.dismiss();
                    zj6Var.c0 = null;
                }
                if (zj6Var.b0 == cancellationTokenSource) {
                    zj6Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                jx4 jx4Var = (jx4) obj2;
                String str = (String) obj;
                jx4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((th7) arrayList.get(i3)).a;
                    jx4Var.e.getSendMessagesHelper().q0(iba.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                gk3Var.finishFragment();
                ym0.h(j);
                return true;
            default:
                sz5 sz5Var = (sz5) obj2;
                gk3 gk3Var2 = (gk3) obj;
                v51 v51Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = sz5Var.g0;
                    v51 v51Var2 = new v51(((th7) arrayList.get(i3)).a, 3);
                    arrayList2.add(v51Var2);
                    i3++;
                    v51Var = v51Var2;
                }
                sz5Var.e0.h(sz5Var.d0, sz5Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt("type", sz5Var.d0);
                oz5 oz5Var = new oz5(bundle, gk3Var2);
                oz5Var.d = sz5Var.g0;
                oz5Var.Y();
                sz5Var.h0.presentFragment(oz5Var);
                hl.e3(new qi5(oz5Var, v51Var, (byte) 16), 150L);
                return true;
        }
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final void run() {
        xo6 xo6Var = (xo6) this.b;
        xo6Var.T.set(xo6Var.A((ao4) this.c, xo6Var.N, 0));
    }

    @Override
    public final boolean s(gk3 gk3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        ConferenceCall conferenceCall;
        int i2;
        byte b = this.a;
        id idVar2 = null;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                mi4 mi4Var = (mi4) obj2;
                ke7 ke7Var = (ke7) obj;
                FiltersSetupActivity filtersSetupActivity = mi4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    id idVar3 = new id(3, null, filtersSetupActivity.getParentActivity());
                    idVar3.j0 = false;
                    idVar3.show();
                    idVar2 = idVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = ke7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new fn0(mi4Var, idVar2, ke7Var, (byte) 25));
                return;
            case 5:
                lb5 lb5Var = (lb5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = lb5Var.n1;
                if (lb5Var.h1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        ed2 ed2Var = lb5Var.T2;
                        long j = user.id;
                        ArrayList arrayList = ed2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            ed2Var.B();
                            lq7.f(ed2Var.C.a).k(166, Long.valueOf(ed2Var.c), Long.valueOf(ed2Var.b.id), Boolean.FALSE);
                        }
                        lb5Var.d1().k(0L, 102, user, null, null, null);
                        return;
                    }
                    return;
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    ef7.s1(k5Var.a).d0(lb5Var.a1(), user2);
                    lb5Var.d1().k(0L, 32, user2, null, null, null);
                    return;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    ef7.s1(k5Var.a).e0(lb5Var.a1(), null, chat, false, false);
                    lb5Var.d1().k(0L, 32, chat, null, null, null);
                    return;
                }
            case 6:
                te5 te5Var = (te5) obj2;
                te5Var.y.f((TLRPC.User) obj);
                if (te5Var.f.r.length() > 0) {
                    te5Var.f.r.setText((CharSequence) null);
                    return;
                }
                return;
            case 7:
                te5 te5Var2 = (te5) obj2;
                ch2 ch2Var = ((ch2[]) obj)[0];
                if (ch2Var != null && ch2Var.b()) {
                    i3 = 100;
                }
                te5Var2.p0(i3);
                return;
            case 8:
                yg5 yg5Var = (yg5) obj2;
                fh5 a = fh5.a(yg5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                yg5Var.f.O(true);
                return;
            case 10:
                ((LanguageSelectActivity) obj2).i0((ud6) obj);
                return;
            case 11:
                String str = LaunchActivity.C1;
                ((LaunchActivity) obj2).t0((ak6) obj);
                return;
            case 13:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.C1;
                xd6.D0().d(((ud6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                return;
            case 17:
                s66 s66Var = (s66) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                s66Var.dismiss();
                while (i3 < arrayList3.size()) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = ef7.i1((TLRPC.Chat) arrayList3.get(i3));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(s66Var.a).sendRequest(tL_channels_updateUsername, new a66(s66Var, (byte) 1), 64);
                    i3++;
                }
                return;
            case 23:
                ((sh6) obj2).H.B1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                return;
            case 24:
                vh6 vh6Var = (vh6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", vh6Var.r);
                bundle.putString("requestPhone", vh6Var.s);
                bundle.putString("phoneHash", vh6Var.w);
                bundle.putString("phoneCode", vh6Var.x);
                vh6Var.E.I1(7, true, bundle, false);
                return;
            case 26:
                ((dj6) obj2).u((Context) obj);
                return;
            default:
                zj6 zj6Var = (zj6) obj2;
                ((boolean[]) obj)[0] = true;
                if (zj6Var.o()) {
                    ic icVar = new ic((byte) 0);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    zj6Var.b0 = cancellationTokenSource;
                    Context context = zj6Var.getContext();
                    i2 = ((e) zj6Var.h0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    f66 f66Var = new f66(zj6Var, cancellationTokenSource, (byte) 25);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    vj0 vj0Var = new vj0(context, (byte) 1);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new yu3(runnableArr, (byte) 20));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = g11.d;
                    tL_auth_initFirebasePnvLogin.api_hash = g11.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i4 = 0; i4 < 4; i4++) {
                        wec h = wec.h(i4);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new jt2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(tL_auth_initFirebasePnvLogin, new ic((byte) 0), new ek4(token, taskCompletionSource, runnableArr, vj0Var, context, f66Var, i2), 8), (byte) 2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(icVar, new g44(zj6Var, cancellationTokenSource, (byte) 28)).addOnSuccessListener(icVar, new uj6(zj6Var)).addOnFailureListener(icVar, new uj6(zj6Var));
                    return;
                }
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap h0;
        df6 df6Var = (df6) this.b;
        ye6 ye6Var = (ye6) this.c;
        if (z && !z2 && ye6Var.e != null && (h0 = df6Var.h0(ye6Var)) != null) {
            ye6Var.e.a.a(txd.a(h0));
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final void m(View view, float f, float f2) {
    }
}
