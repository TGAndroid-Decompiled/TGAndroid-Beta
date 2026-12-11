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
public final class e64 implements OnCompleteListener, ne9, ud, ul3, asa, ss2, oe9, at5, li6, szb {
    public final byte a;
    public final Object b;
    public final Object c;

    public e64(Object obj, Object obj2, byte b) {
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
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap j0;
        pi6 pi6Var = (pi6) this.b;
        ki6 ki6Var = (ki6) this.c;
        if (z && !z2 && ki6Var.e != null && (j0 = pi6Var.j0(ki6Var)) != null) {
            ki6Var.e.a.a(d2e.a(j0));
        }
    }

    @Override
    public final void b(org.telegram.tgnet.TLRPC.MessageMedia r1, int r2, boolean r3, int r4, long r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e64.b(org.telegram.tgnet.TLRPC$MessageMedia, int, boolean, int, long):void");
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).f0((Context) this.c, view, i);
    }

    @Override
    public final boolean d(int i, View view) {
        pi6 pi6Var = (pi6) this.b;
        Context context = (Context) this.c;
        if (pi6Var.N0 == 2) {
            Object I = pi6Var.Q.I(i);
            if (I instanceof ki6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                c8 c8Var = new c8(0, pi6Var.getResourceProvider(), pi6Var.getParentActivity(), true, true);
                c8Var.setMinimumWidth(am.M(200.0f));
                c8Var.k(jh6.M0(2131750428, null), 2131231109, null);
                c8Var.setOnClickListener(new gx5(pi6Var, (ki6) I, (byte) 9));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                ji6 ji6Var = new ji6(pi6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                pi6Var.P0 = ji6Var;
                ji6Var.setOutsideTouchable(true);
                pi6Var.P0.setClippingEnabled(true);
                pi6Var.P0.setInputMethodMode(2);
                pi6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                pi6Var.P0.showAtLocation(view, 48, 0, iArr[1] - am.M(52.0f));
                pi6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override
    public final Object d0(ao2 ao2Var) {
        String str = (String) this.b;
        Context context = (Context) ao2Var.a(Context.class);
        String str2 = "";
        switch (((fu3) this.c).a) {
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
        return new ib0(str, str2);
    }

    @Override
    public final void e(cj6 cj6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.D1;
        int i = cj6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        pi6 pi6Var = new pi6(2);
        pi6Var.H0(cj6Var.h);
        pi6Var.M0 = new m12(iArr, ca7.B0(cj6Var.h.k), (byte) 8);
        launchActivity.t0(pi6Var);
    }

    @Override
    public final boolean o0(View view) {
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
                zd4 zd4Var = (zd4) obj;
                nn6 nn6Var = ((zk6) obj2).a0;
                if (nn6Var.getParentActivity() != null) {
                    nn6Var.getParentActivity().startActivityForResult(zd4Var.h(), 200);
                    return;
                }
                return;
            case 25:
                zd4 zd4Var2 = (zd4) obj;
                nn6 nn6Var2 = ((cm6) obj2).F;
                if (nn6Var2.getParentActivity() != null && !nn6Var2.getParentActivity().isFinishing()) {
                    nn6Var2.getParentActivity().startActivityForResult(zd4Var2.h(), 200);
                    return;
                }
                return;
            default:
                mn6 mn6Var = (mn6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                ce ceVar = mn6Var.c0;
                if (ceVar != null) {
                    ceVar.dismiss();
                    mn6Var.c0 = null;
                }
                if (mn6Var.b0 == cancellationTokenSource) {
                    mn6Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        ce ceVar2 = null;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                tk4 tk4Var = (tk4) obj2;
                qh7 qh7Var = (qh7) obj;
                FiltersSetupActivity filtersSetupActivity = tk4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    ce ceVar3 = new ce(3, null, filtersSetupActivity.getParentActivity());
                    ceVar3.j0 = false;
                    ceVar3.show();
                    ceVar2 = ceVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = qh7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new oo0(tk4Var, ceVar2, qh7Var, (byte) 25));
                return;
            case 5:
                xe5 xe5Var = (xe5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = xe5Var.j1;
                if (xe5Var.b1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        te2 te2Var = xe5Var.P2;
                        long j = user.id;
                        ArrayList arrayList = te2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            te2Var.B();
                            ru7.f(te2Var.C.a).k(168, Long.valueOf(te2Var.c), Long.valueOf(te2Var.b.id), Boolean.FALSE);
                        }
                        xe5Var.X0().k(0L, 102, user, null, null, null);
                        return;
                    }
                    return;
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    li7.s1(k5Var.a).d0(xe5Var.U0(), user2);
                    xe5Var.X0().k(0L, 32, user2, null, null, null);
                    return;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    li7.s1(k5Var.a).e0(xe5Var.U0(), null, chat, false, false);
                    xe5Var.X0().k(0L, 32, chat, null, null, null);
                    return;
                }
            case 6:
                ei5 ei5Var = (ei5) obj2;
                ei5Var.y.g((TLRPC.User) obj);
                if (ei5Var.f.r.length() > 0) {
                    ei5Var.f.r.setText((CharSequence) null);
                    return;
                }
                return;
            case 7:
                ei5 ei5Var2 = (ei5) obj2;
                ri2 ri2Var = ((ri2[]) obj)[0];
                if (ri2Var != null && ri2Var.b()) {
                    i2 = 100;
                }
                ei5Var2.r0(i2);
                return;
            case 8:
                ik5 ik5Var = (ik5) obj2;
                pk5 a = pk5.a(ik5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                ik5Var.f.O(true);
                return;
            case 10:
                ((LanguageSelectActivity) obj2).k0((gh6) obj);
                return;
            case 12:
                String str = LaunchActivity.D1;
                ((LaunchActivity) obj2).t0((nn6) obj);
                return;
            case 14:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.D1;
                jh6.D0().d(((gh6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                return;
            case 17:
                da6 da6Var = (da6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                da6Var.dismiss();
                while (i2 < arrayList3.size()) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = li7.i1((TLRPC.Chat) arrayList3.get(i2));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(da6Var.a).sendRequest(tL_channels_updateUsername, new m96(da6Var, (byte) 1), 64);
                    i2++;
                }
                return;
            case 23:
                ((el6) obj2).H.D1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                return;
            case 24:
                hl6 hl6Var = (hl6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", hl6Var.r);
                bundle.putString("requestPhone", hl6Var.s);
                bundle.putString("phoneHash", hl6Var.w);
                bundle.putString("phoneCode", hl6Var.x);
                hl6Var.E.L1(7, true, bundle, false);
                return;
            case 26:
                ((qm6) obj2).u((Context) obj);
                return;
            default:
                mn6 mn6Var = (mn6) obj2;
                ((boolean[]) obj)[0] = true;
                if (mn6Var.o()) {
                    sc scVar = new sc((byte) 0);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    mn6Var.b0 = cancellationTokenSource;
                    Context context = mn6Var.getContext();
                    int l1 = nn6.l1(mn6Var.h0);
                    CancellationToken token = cancellationTokenSource.getToken();
                    jn6 jn6Var = new jn6(mn6Var, cancellationTokenSource, (byte) 0);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    ok0 ok0Var = new ok0(context, (byte) 1);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new lw3(runnableArr, (byte) 22));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = o21.d;
                    tL_auth_initFirebasePnvLogin.api_hash = o21.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i3 = 0; i3 < 4; i3++) {
                        djc h = djc.h(i3);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new dv2(l1, ConnectionsManager.getInstance(l1).sendRequestTyped(tL_auth_initFirebasePnvLogin, new sc((byte) 0), new km4(token, taskCompletionSource, runnableArr, ok0Var, context, jn6Var, l1), 8), (byte) 2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(scVar, new e64(mn6Var, cancellationTokenSource, (byte) 28)).addOnSuccessListener(scVar, new hn6(mn6Var)).addOnFailureListener(scVar, new hn6(mn6Var));
                    return;
                }
                return;
        }
    }

    @Override
    public final void run() {
        ls6 ls6Var = (ls6) this.b;
        ls6Var.T.set(ls6Var.A((bq4) this.c, ls6Var.N, 0));
    }

    @Override
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                rz4 rz4Var = (rz4) obj2;
                String str = (String) obj;
                rz4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((yk7) arrayList.get(i3)).a;
                    rz4Var.e.getSendMessagesHelper().q0(gfa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                am3Var.finishFragment();
                ho0.h(j);
                return true;
            default:
                c36 c36Var = (c36) obj2;
                am3 am3Var2 = (am3) obj;
                d71 d71Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = c36Var.g0;
                    d71 d71Var2 = new d71(((yk7) arrayList.get(i3)).a, 3);
                    arrayList2.add(d71Var2);
                    i3++;
                    d71Var = d71Var2;
                }
                c36Var.e0.h(c36Var.d0, c36Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt("type", c36Var.d0);
                y26 y26Var = new y26(bundle, am3Var2);
                y26Var.d = c36Var.g0;
                y26Var.a0();
                c36Var.h0.presentFragment(y26Var);
                am.g3(new ti5(y26Var, d71Var, (byte) 20), 150L);
                return true;
        }
    }

    @Override
    public final boolean u(am3 am3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void y0(int i, Drawable drawable) {
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
