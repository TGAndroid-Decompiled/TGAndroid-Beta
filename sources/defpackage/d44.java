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
public final class d44 implements OnCompleteListener, a99, ed, xj3, oma, cr2, b99, no5, ud6, ztb {
    public final byte a;
    public final Object b;
    public final Object c;

    public d44(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(le6 le6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.C1;
        int i = le6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        yd6 yd6Var = new yd6(2);
        yd6Var.F0(le6Var.h);
        yd6Var.M0 = new l02(iArr, y57.B0(le6Var.h.k), (byte) 8);
        launchActivity.t0(yd6Var);
    }

    @Override
    public final void b(org.telegram.tgnet.TLRPC.MessageMedia r1, int r2, boolean r3, int r4, long r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d44.b(org.telegram.tgnet.TLRPC$MessageMedia, int, boolean, int, long):void");
    }

    @Override
    public final Object b0(jm2 jm2Var) {
        String str = (String) this.b;
        Context context = (Context) jm2Var.a(Context.class);
        String str2 = "";
        switch (((bv3) this.c).a) {
            case 24:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    str2 = String.valueOf(applicationInfo.targetSdkVersion);
                    break;
                }
                break;
            case 25:
                str2 = FirebaseCommonRegistrar.a(context);
                break;
            case 26:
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
    public final void d(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).c0((Context) this.c, view, i);
    }

    @Override
    public final boolean e(int i, View view) {
        yd6 yd6Var = (yd6) this.b;
        Context context = (Context) this.c;
        if (yd6Var.N0 == 2) {
            Object I = yd6Var.Q.I(i);
            if (I instanceof td6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                a8 a8Var = new a8(0, yd6Var.getResourceProvider(), yd6Var.getParentActivity(), true, true);
                a8Var.setMinimumWidth(gl.M(200.0f));
                a8Var.j(sc6.M0(2131750426, null), 2131231109, null);
                a8Var.setOnClickListener(new vw5(yd6Var, (td6) I, (byte) 6));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                sd6 sd6Var = new sd6(yd6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                yd6Var.P0 = sd6Var;
                sd6Var.setOutsideTouchable(true);
                yd6Var.P0.setClippingEnabled(true);
                yd6Var.P0.setInputMethodMode(2);
                yd6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                yd6Var.P0.showAtLocation(view, 48, 0, iArr[1] - gl.M(52.0f));
                yd6Var.P0.b();
                return true;
            }
        }
        return false;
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
                mb4 mb4Var = (mb4) obj;
                vi6 vi6Var = ((ig6) obj2).a0;
                if (vi6Var.getParentActivity() != null) {
                    vi6Var.getParentActivity().startActivityForResult(mb4Var.h(), 200);
                    return;
                }
                return;
            case 25:
                mb4 mb4Var2 = (mb4) obj;
                vi6 vi6Var2 = ((kh6) obj2).F;
                if (vi6Var2.getParentActivity() != null && !vi6Var2.getParentActivity().isFinishing()) {
                    vi6Var2.getParentActivity().startActivityForResult(mb4Var2.h(), 200);
                    return;
                }
                return;
            default:
                ui6 ui6Var = (ui6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                hd hdVar = ui6Var.c0;
                if (hdVar != null) {
                    hdVar.dismiss();
                    ui6Var.c0 = null;
                }
                if (ui6Var.b0 == cancellationTokenSource) {
                    ui6Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                ow4 ow4Var = (ow4) obj2;
                String str = (String) obj;
                ow4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((qg7) arrayList.get(i3)).a;
                    ow4Var.e.getSendMessagesHelper().q0(caa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                dk3Var.finishFragment();
                ym0.h(j);
                return true;
            default:
                py5 py5Var = (py5) obj2;
                dk3 dk3Var2 = (dk3) obj;
                v51 v51Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = py5Var.g0;
                    v51 v51Var2 = new v51(((qg7) arrayList.get(i3)).a, 3);
                    arrayList2.add(v51Var2);
                    i3++;
                    v51Var = v51Var2;
                }
                py5Var.e0.h(py5Var.d0, py5Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt("type", py5Var.d0);
                ly5 ly5Var = new ly5(bundle, dk3Var2);
                ly5Var.d = py5Var.g0;
                ly5Var.X();
                py5Var.h0.presentFragment(ly5Var);
                gl.e3(new sh5(ly5Var, v51Var, (byte) 15), 150L);
                return true;
        }
    }

    @Override
    public final void run() {
        vn6 vn6Var = (vn6) this.b;
        vn6Var.T.set(vn6Var.A((vn4) this.c, vn6Var.N, 0));
    }

    @Override
    public final boolean s(dk3 dk3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap g0;
        yd6 yd6Var = (yd6) this.b;
        td6 td6Var = (td6) this.c;
        if (z && !z2 && td6Var.e != null && (g0 = yd6Var.g0(td6Var)) != null) {
            td6Var.e.a.a(rvd.a(g0));
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        hd hdVar2 = null;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                fi4 fi4Var = (fi4) obj2;
                id7 id7Var = (id7) obj;
                FiltersSetupActivity filtersSetupActivity = fi4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    hd hdVar3 = new hd(3, null, filtersSetupActivity.getParentActivity());
                    hdVar3.j0 = false;
                    hdVar3.show();
                    hdVar2 = hdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = id7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new fn0(fi4Var, hdVar2, id7Var, (byte) 25));
                return;
            case 5:
                ha5 ha5Var = (ha5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = ha5Var.n1;
                if (ha5Var.h1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        dd2 dd2Var = ha5Var.T2;
                        long j = user.id;
                        ArrayList arrayList = dd2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            dd2Var.B();
                            ep7.f(dd2Var.C.a).k(167, Long.valueOf(dd2Var.c), Long.valueOf(dd2Var.b.id), Boolean.FALSE);
                        }
                        ha5Var.d1().k(0L, 102, user, null, null, null);
                        return;
                    }
                    return;
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    ce7.s1(k5Var.a).d0(ha5Var.a1(), user2);
                    ha5Var.d1().k(0L, 32, user2, null, null, null);
                    return;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    ce7.s1(k5Var.a).e0(ha5Var.a1(), null, chat, false, false);
                    ha5Var.d1().k(0L, 32, chat, null, null, null);
                    return;
                }
            case 6:
                pd5 pd5Var = (pd5) obj2;
                pd5Var.y.d((TLRPC.User) obj);
                if (pd5Var.f.r.length() > 0) {
                    pd5Var.f.r.setText((CharSequence) null);
                    return;
                }
                return;
            case 7:
                pd5 pd5Var2 = (pd5) obj2;
                bh2 bh2Var = ((bh2[]) obj)[0];
                if (bh2Var != null && bh2Var.b()) {
                    i2 = 100;
                }
                pd5Var2.o0(i2);
                return;
            case 8:
                uf5 uf5Var = (uf5) obj2;
                bg5 a = bg5.a(uf5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                uf5Var.f.O(true);
                return;
            case 10:
                ((LanguageSelectActivity) obj2).h0((qc6) obj);
                return;
            case 11:
                String str = LaunchActivity.C1;
                ((LaunchActivity) obj2).t0((vi6) obj);
                return;
            case 13:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.C1;
                sc6.D0().d(((qc6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                return;
            case 17:
                o56 o56Var = (o56) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                o56Var.dismiss();
                while (i2 < arrayList3.size()) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = ce7.i1((TLRPC.Chat) arrayList3.get(i2));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(o56Var.a).sendRequest(tL_channels_updateUsername, new x46(o56Var, (byte) 1), 64);
                    i2++;
                }
                return;
            case 23:
                ((ng6) obj2).H.B1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                return;
            case 24:
                qg6 qg6Var = (qg6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", qg6Var.r);
                bundle.putString("requestPhone", qg6Var.s);
                bundle.putString("phoneHash", qg6Var.w);
                bundle.putString("phoneCode", qg6Var.x);
                qg6Var.E.I1(7, true, bundle, false);
                return;
            case 26:
                ((yh6) obj2).u((Context) obj);
                return;
            default:
                ui6 ui6Var = (ui6) obj2;
                ((boolean[]) obj)[0] = true;
                if (ui6Var.o()) {
                    hc hcVar = new hc((byte) 0);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    ui6Var.b0 = cancellationTokenSource;
                    Context context = ui6Var.getContext();
                    int j1 = vi6.j1(ui6Var.h0);
                    CancellationToken token = cancellationTokenSource.getToken();
                    c76 c76Var = new c76(ui6Var, cancellationTokenSource, (byte) 24);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    vj0 vj0Var = new vj0(context, (byte) 1);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new ou3(runnableArr, (byte) 21));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = g11.d;
                    tL_auth_initFirebasePnvLogin.api_hash = g11.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i3 = 0; i3 < 4; i3++) {
                        pdc h = pdc.h(i3);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new it2(j1, ConnectionsManager.getInstance(j1).sendRequestTyped(tL_auth_initFirebasePnvLogin, new hc((byte) 0), new yj4(token, taskCompletionSource, runnableArr, vj0Var, context, c76Var, j1), 8), (byte) 2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(hcVar, new d44(ui6Var, cancellationTokenSource, (byte) 28)).addOnSuccessListener(hcVar, new pi6(ui6Var)).addOnFailureListener(hcVar, new pi6(ui6Var));
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z(int i, Drawable drawable) {
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
