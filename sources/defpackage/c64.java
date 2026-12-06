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
public final class c64 implements OnCompleteListener, rd9, td, rl3, mra, os2, sd9, xr5, hh6, dzb {
    public final byte a;
    public final Object b;
    public final Object c;

    public c64(Object obj, Object obj2, byte b) {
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
    public final void b(org.telegram.tgnet.TLRPC.MessageMedia r1, int r2, boolean r3, int r4, long r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c64.b(org.telegram.tgnet.TLRPC$MessageMedia, int, boolean, int, long):void");
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).e0((Context) this.c, view, i);
    }

    @Override
    public final boolean d(int i, View view) {
        lh6 lh6Var = (lh6) this.b;
        Context context = (Context) this.c;
        if (lh6Var.N0 == 2) {
            Object I = lh6Var.Q.I(i);
            if (I instanceof gh6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                c8 c8Var = new c8(0, lh6Var.getResourceProvider(), lh6Var.getParentActivity(), true, true);
                c8Var.setMinimumWidth(ul.M(200.0f));
                c8Var.k(fg6.M0(2131750427, null), 2131231109, null);
                c8Var.setOnClickListener(new hy5(lh6Var, (gh6) I, (byte) 7));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                fh6 fh6Var = new fh6(lh6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                lh6Var.P0 = fh6Var;
                fh6Var.setOutsideTouchable(true);
                lh6Var.P0.setClippingEnabled(true);
                lh6Var.P0.setInputMethodMode(2);
                lh6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                lh6Var.P0.showAtLocation(view, 48, 0, iArr[1] - ul.M(52.0f));
                lh6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override
    public final Object d0(vn2 vn2Var) {
        String str = (String) this.b;
        Context context = (Context) vn2Var.b(Context.class);
        String str2 = "";
        switch (((du3) this.c).a) {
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
        return new db0(str, str2);
    }

    @Override
    public final void e(yh6 yh6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.C1;
        int i = yh6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        lh6 lh6Var = new lh6(2);
        lh6Var.G0(yh6Var.h);
        lh6Var.M0 = new m12(iArr, k97.B0(yh6Var.h.k), (byte) 8);
        launchActivity.t0(lh6Var);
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
                wd4 wd4Var = (wd4) obj;
                im6 im6Var = ((vj6) obj2).a0;
                if (im6Var.getParentActivity() != null) {
                    im6Var.getParentActivity().startActivityForResult(wd4Var.h(), 200);
                    return;
                }
                return;
            case 25:
                wd4 wd4Var2 = (wd4) obj;
                im6 im6Var2 = ((xk6) obj2).F;
                if (im6Var2.getParentActivity() != null && !im6Var2.getParentActivity().isFinishing()) {
                    im6Var2.getParentActivity().startActivityForResult(wd4Var2.h(), 200);
                    return;
                }
                return;
            default:
                hm6 hm6Var = (hm6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                wd wdVar = hm6Var.c0;
                if (wdVar != null) {
                    wdVar.dismiss();
                    hm6Var.c0 = null;
                }
                if (hm6Var.b0 == cancellationTokenSource) {
                    hm6Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        wd wdVar2 = null;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                pk4 pk4Var = (pk4) obj2;
                wg7 wg7Var = (wg7) obj;
                FiltersSetupActivity filtersSetupActivity = pk4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    wd wdVar3 = new wd(3, null, filtersSetupActivity.getParentActivity());
                    wdVar3.j0 = false;
                    wdVar3.show();
                    wdVar2 = wdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = wg7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new io0(pk4Var, wdVar2, wg7Var, (byte) 25));
                return;
            case 5:
                td5 td5Var = (td5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = td5Var.j1;
                if (td5Var.b1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        qe2 qe2Var = td5Var.P2;
                        long j = user.id;
                        ArrayList arrayList = qe2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            qe2Var.B();
                            yt7.f(qe2Var.C.a).k(168, Long.valueOf(qe2Var.c), Long.valueOf(qe2Var.b.id), Boolean.FALSE);
                        }
                        td5Var.X0().k(0L, 102, user, null, null, null);
                        return;
                    }
                    return;
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    qh7.s1(k5Var.a).d0(td5Var.U0(), user2);
                    td5Var.X0().k(0L, 32, user2, null, null, null);
                    return;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    qh7.s1(k5Var.a).e0(td5Var.U0(), null, chat, false, false);
                    td5Var.X0().k(0L, 32, chat, null, null, null);
                    return;
                }
            case 6:
                ah5 ah5Var = (ah5) obj2;
                ah5Var.y.f((TLRPC.User) obj);
                if (ah5Var.f.r.length() > 0) {
                    ah5Var.f.r.setText((CharSequence) null);
                    return;
                }
                return;
            case 7:
                ah5 ah5Var2 = (ah5) obj2;
                ni2 ni2Var = ((ni2[]) obj)[0];
                if (ni2Var != null && ni2Var.b()) {
                    i2 = 100;
                }
                ah5Var2.q0(i2);
                return;
            case 8:
                fj5 fj5Var = (fj5) obj2;
                mj5 a = mj5.a(fj5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                fj5Var.f.O(true);
                return;
            case 10:
                ((LanguageSelectActivity) obj2).j0((cg6) obj);
                return;
            case 11:
                String str = LaunchActivity.C1;
                ((LaunchActivity) obj2).t0((im6) obj);
                return;
            case 13:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.C1;
                fg6.D0().d(((cg6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                return;
            case 17:
                z86 z86Var = (z86) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                z86Var.dismiss();
                while (i2 < arrayList3.size()) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = qh7.i1((TLRPC.Chat) arrayList3.get(i2));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(z86Var.a).sendRequest(tL_channels_updateUsername, new h86(z86Var, (byte) 1), 64);
                    i2++;
                }
                return;
            case 23:
                ((ak6) obj2).H.C1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                return;
            case 24:
                dk6 dk6Var = (dk6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", dk6Var.r);
                bundle.putString("requestPhone", dk6Var.s);
                bundle.putString("phoneHash", dk6Var.w);
                bundle.putString("phoneCode", dk6Var.x);
                dk6Var.E.J1(7, true, bundle, false);
                return;
            case 26:
                ((ll6) obj2).u((Context) obj);
                return;
            default:
                hm6 hm6Var = (hm6) obj2;
                ((boolean[]) obj)[0] = true;
                if (hm6Var.o()) {
                    sc scVar = new sc((byte) 0);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    hm6Var.b0 = cancellationTokenSource;
                    Context context = hm6Var.getContext();
                    int k1 = im6.k1(hm6Var.h0);
                    CancellationToken token = cancellationTokenSource.getToken();
                    j86 j86Var = new j86(hm6Var, cancellationTokenSource, (byte) 26);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    ik0 ik0Var = new ik0(context, (byte) 1);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new ow3(runnableArr, (byte) 21));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = j21.d;
                    tL_auth_initFirebasePnvLogin.api_hash = j21.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i3 = 0; i3 < 4; i3++) {
                        uic h = uic.h(i3);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new av2(k1, ConnectionsManager.getInstance(k1).sendRequestTyped(tL_auth_initFirebasePnvLogin, new sc((byte) 0), new gm4(token, taskCompletionSource, runnableArr, ik0Var, context, j86Var, k1), 8), (byte) 2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(scVar, new c64(hm6Var, cancellationTokenSource, (byte) 28)).addOnSuccessListener(scVar, new cm6(hm6Var)).addOnFailureListener(scVar, new cm6(hm6Var));
                    return;
                }
                return;
        }
    }

    @Override
    public final void run() {
        hr6 hr6Var = (hr6) this.b;
        hr6Var.T.set(hr6Var.A((xp4) this.c, hr6Var.N, 0));
    }

    @Override
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                pz4 pz4Var = (pz4) obj2;
                String str = (String) obj;
                pz4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((fk7) arrayList.get(i3)).a;
                    pz4Var.e.getSendMessagesHelper().q0(tea.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                xl3Var.finishFragment();
                bo0.h(j);
                return true;
            default:
                z16 z16Var = (z16) obj2;
                xl3 xl3Var2 = (xl3) obj;
                y61 y61Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = z16Var.g0;
                    y61 y61Var2 = new y61(((fk7) arrayList.get(i3)).a, 3);
                    arrayList2.add(y61Var2);
                    i3++;
                    y61Var = y61Var2;
                }
                z16Var.e0.h(z16Var.d0, z16Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt("type", z16Var.d0);
                v16 v16Var = new v16(bundle, xl3Var2);
                v16Var.d = z16Var.g0;
                v16Var.Z();
                z16Var.h0.presentFragment(v16Var);
                ul.f3(new uh5(v16Var, y61Var, (byte) 17), 150L);
                return true;
        }
    }

    @Override
    public final boolean u(xl3 xl3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap i0;
        lh6 lh6Var = (lh6) this.b;
        gh6 gh6Var = (gh6) this.c;
        if (z && !z2 && gh6Var.e != null && (i0 = lh6Var.i0(gh6Var)) != null) {
            gh6Var.e.a.a(r1e.a(i0));
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
