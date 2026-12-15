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
public final class u64 implements OnCompleteListener, sf9, vd, xt5, im3, mta, et2, tf9, jj6 {
    public final byte a;
    public final Object b;
    public final Object c;

    public u64(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        String str = (String) this.b;
        Context context = (Context) mo2Var.a(Context.class);
        String str2 = "";
        switch (((vu3) this.c).a) {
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
        return new jb0(str, str2);
    }

    @Override
    public final void a(ak6 ak6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.D1;
        int i = ak6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        nj6 nj6Var = new nj6(2);
        nj6Var.H0(ak6Var.h);
        nj6Var.M0 = new m12(iArr, ab7.B0(ak6Var.h.k), (byte) 8);
        launchActivity.t0(nj6Var);
    }

    @Override
    public final void b(org.telegram.tgnet.TLRPC.MessageMedia r1, int r2, boolean r3, int r4, long r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u64.b(org.telegram.tgnet.TLRPC$MessageMedia, int, boolean, int, long):void");
    }

    @Override
    public final boolean c(int i, View view) {
        nj6 nj6Var = (nj6) this.b;
        Context context = (Context) this.c;
        if (nj6Var.N0 == 2) {
            Object I = nj6Var.Q.I(i);
            if (I instanceof ij6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                c8 c8Var = new c8(0, nj6Var.getResourceProvider(), nj6Var.getParentActivity(), true, true);
                c8Var.setMinimumWidth(bm.M(200.0f));
                c8Var.k(hi6.M0(2131750424, null), 2131231109, null);
                c8Var.setOnClickListener(new ey5(nj6Var, (ij6) I, (byte) 9));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                hj6 hj6Var = new hj6(nj6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                nj6Var.P0 = hj6Var;
                hj6Var.setOutsideTouchable(true);
                nj6Var.P0.setClippingEnabled(true);
                nj6Var.P0.setInputMethodMode(2);
                nj6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                nj6Var.P0.showAtLocation(view, 48, 0, iArr[1] - bm.M(52.0f));
                nj6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).f0((Context) this.c, view, i);
    }

    @Override
    public final void o(de deVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        de deVar2 = null;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                hl4 hl4Var = (hl4) obj2;
                qi7 qi7Var = (qi7) obj;
                FiltersSetupActivity filtersSetupActivity = hl4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    de deVar3 = new de(3, null, filtersSetupActivity.getParentActivity());
                    deVar3.j0 = false;
                    deVar3.show();
                    deVar2 = deVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = qi7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new oo0(hl4Var, deVar2, qi7Var, (byte) 25));
                return;
            case 6:
                uf5 uf5Var = (uf5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = uf5Var.j1;
                if (uf5Var.b1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        ze2 ze2Var = uf5Var.P2;
                        long j = user.id;
                        ArrayList arrayList = ze2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            ze2Var.B();
                            rv7.f(ze2Var.C.a).k(168, Long.valueOf(ze2Var.c), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
                        }
                        uf5Var.X0().k(0L, 102, user, null, null, null);
                        return;
                    }
                    return;
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    lj7.s1(k5Var.a).d0(uf5Var.U0(), user2);
                    uf5Var.X0().k(0L, 32, user2, null, null, null);
                    return;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    lj7.s1(k5Var.a).e0(uf5Var.U0(), null, chat, false, false);
                    uf5Var.X0().k(0L, 32, chat, null, null, null);
                    return;
                }
            case 7:
                bj5 bj5Var = (bj5) obj2;
                bj5Var.y.e((TLRPC.User) obj);
                if (bj5Var.f.r.length() > 0) {
                    bj5Var.f.r.setText((CharSequence) null);
                    return;
                }
                return;
            case 8:
                bj5 bj5Var2 = (bj5) obj2;
                dj2 dj2Var = ((dj2[]) obj)[0];
                if (dj2Var != null && dj2Var.b()) {
                    i2 = 100;
                }
                bj5Var2.r0(i2);
                return;
            case 9:
                fl5 fl5Var = (fl5) obj2;
                ml5 a = ml5.a(fl5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                fl5Var.f.O(true);
                return;
            case 11:
                ((LanguageSelectActivity) obj2).k0((ei6) obj);
                return;
            case 13:
                String str = LaunchActivity.D1;
                ((LaunchActivity) obj2).t0((ko6) obj);
                return;
            case 15:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.D1;
                hi6.D0().d(((ei6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                return;
            case 18:
                bb6 bb6Var = (bb6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                bb6Var.dismiss();
                while (i2 < arrayList3.size()) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = lj7.i1((TLRPC.Chat) arrayList3.get(i2));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(bb6Var.a).sendRequest(tL_channels_updateUsername, new ka6(bb6Var, (byte) 1), 64);
                    i2++;
                }
                return;
            case 24:
                ((cm6) obj2).H.D1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                return;
            case 25:
                fm6 fm6Var = (fm6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", fm6Var.r);
                bundle.putString("requestPhone", fm6Var.s);
                bundle.putString("phoneHash", fm6Var.w);
                bundle.putString("phoneCode", fm6Var.x);
                fm6Var.E.L1(7, true, bundle, false);
                return;
            case 27:
                ((on6) obj2).u((Context) obj);
                return;
            default:
                jo6 jo6Var = (jo6) obj2;
                ((boolean[]) obj)[0] = true;
                if (jo6Var.o()) {
                    tc tcVar = new tc((byte) 0);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    jo6Var.b0 = cancellationTokenSource;
                    Context context = jo6Var.getContext();
                    int l1 = ko6.l1(jo6Var.h0);
                    CancellationToken token = cancellationTokenSource.getToken();
                    z76 z76Var = new z76(jo6Var, cancellationTokenSource, (byte) 29);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    b53 b53Var = new b53(context, (byte) 0);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new gx3(runnableArr, (byte) 21));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = o21.d;
                    tL_auth_initFirebasePnvLogin.api_hash = o21.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i3 = 0; i3 < 4; i3++) {
                        dlc h = dlc.h(i3);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new qv2(l1, ConnectionsManager.getInstance(l1).sendRequestTyped(tL_auth_initFirebasePnvLogin, new tc((byte) 0), new an4(token, taskCompletionSource, runnableArr, b53Var, context, z76Var, l1), 8), (byte) 2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(tcVar, new u64(jo6Var, cancellationTokenSource, (byte) 29)).addOnSuccessListener(tcVar, new fo6(jo6Var)).addOnFailureListener(tcVar, new fo6(jo6Var));
                    return;
                }
                return;
        }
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
            case 23:
                pe4 pe4Var = (pe4) obj;
                ko6 ko6Var = ((xl6) obj2).a0;
                if (ko6Var.getParentActivity() != null) {
                    ko6Var.getParentActivity().startActivityForResult(pe4Var.h(), 200);
                    return;
                }
                return;
            case 26:
                pe4 pe4Var2 = (pe4) obj;
                ko6 ko6Var2 = ((an6) obj2).F;
                if (ko6Var2.getParentActivity() != null && !ko6Var2.getParentActivity().isFinishing()) {
                    ko6Var2.getParentActivity().startActivityForResult(pe4Var2.h(), 200);
                    return;
                }
                return;
            default:
                jo6 jo6Var = (jo6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                de deVar = jo6Var.c0;
                if (deVar != null) {
                    deVar.dismiss();
                    jo6Var.c0 = null;
                }
                if (jo6Var.b0 == cancellationTokenSource) {
                    jo6Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z9c z9cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                j05 j05Var = (j05) obj2;
                String str = (String) obj;
                j05Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((yl7) arrayList.get(i3)).a;
                    j05Var.e.getSendMessagesHelper().q0(oga.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                om3Var.finishFragment();
                ho0.h(j);
                return true;
            default:
                a46 a46Var = (a46) obj2;
                om3 om3Var2 = (om3) obj;
                g71 g71Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = a46Var.g0;
                    g71 g71Var2 = new g71(((yl7) arrayList.get(i3)).a, 3);
                    arrayList2.add(g71Var2);
                    i3++;
                    g71Var = g71Var2;
                }
                a46Var.e0.h(a46Var.d0, a46Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt("type", a46Var.d0);
                w36 w36Var = new w36(bundle, om3Var2);
                w36Var.d = a46Var.g0;
                w36Var.a0();
                a46Var.h0.presentFragment(w36Var);
                bm.g3(new rj5(w36Var, g71Var, (byte) 19), 150L);
                return true;
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        db9 y;
        Bitmap j0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                g05 g05Var = (g05) obj2;
                vb2 vb2Var = (vb2) obj;
                if (z && (y = g05Var.e.y()) != null) {
                    ab7 ab7Var = g05Var.i;
                    if (ab7Var != null && !ab7Var.o1) {
                        ab7Var.o1 = true;
                        y.J(0, false, false);
                        bm.f3(new f05(y, (byte) 0));
                        if (ab7Var.n1 || g05Var.i0) {
                            ab7Var.n1 = false;
                            g05Var.i0 = false;
                            try {
                                vb2Var.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (vb2Var.getContext() instanceof LaunchActivity) {
                                ((LaunchActivity) vb2Var.getContext()).w0.c(false);
                            }
                            im1 delegate = vb2Var.getDelegate();
                            TLRPC.VideoSize videoSize = g05Var.h0;
                            if (videoSize != null && delegate != null) {
                                delegate.M(vb2Var, g05Var.g0, videoSize);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (y.b0 < 1) {
                        y.stop();
                        y.J(y.e[0] - 1, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                nj6 nj6Var = (nj6) obj2;
                ij6 ij6Var = (ij6) obj;
                if (z && !z2 && ij6Var.e != null && (j0 = nj6Var.j0(ij6Var)) != null) {
                    ij6Var.e.a.a(f4e.a(j0));
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean v(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    private final void f(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void d(int i, Drawable drawable) {
    }

    private final void e(int i, Drawable drawable) {
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
