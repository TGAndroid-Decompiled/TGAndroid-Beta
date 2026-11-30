package defpackage;

import android.graphics.RectF;
import android.os.SystemClock;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.b0;
public final class om8 implements Runnable {
    public final byte a;
    public final Object b;

    public om8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        FirebaseMessaging firebaseMessaging;
        Task task;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                m49 m49Var = ((rm8) obj).G;
                m49Var.getAnimatedDrawable().I(0, true, false);
                m49Var.d();
                return;
            case 1:
                ((an8) ((xm8) obj).c).E0();
                return;
            case 2:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new ve5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 3:
                io8 io8Var = (io8) obj;
                int size = 1073741823 - (1073741823 % io8Var.f3.size());
                a66 a66Var = io8Var.g3;
                io8Var.t3 = size;
                a66Var.g1(size, (io8Var.getMeasuredHeight() - io8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                io8Var.C1(null, false);
                return;
            case 4:
                ((ydb) obj).r();
                return;
            case 5:
                wq8 wq8Var = (wq8) obj;
                m46 m46Var = wq8Var.f;
                if (wq8Var.b == 0) {
                    wq8Var.c = true;
                    m46Var.e(a46.ON_PAUSE);
                }
                if (wq8Var.a == 0 && wq8Var.c) {
                    m46Var.e(a46.ON_STOP);
                    wq8Var.d = true;
                    return;
                }
                return;
            case 6:
                RectF rectF = ProfileActivity.Z6;
                ((ir8) obj).a(0);
                return;
            case 7:
                fs8 fs8Var = (fs8) obj;
                fs8Var.G.getNotificationCenter().j(fs8Var.F);
                return;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) ((st) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    os8 os8Var = profileActivity.o0;
                    while (os8Var.E0.k(i) != os8Var.getRealCount() - 1) {
                        i++;
                    }
                    os8Var.x(i, true);
                    return;
                }
                return;
            case 9:
                ProfileActivity profileActivity2 = ((it8) obj).b;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity2.getMessagesController().r5(profileActivity2.e1, 0, true, new xo2(profileActivity2, true, (byte) 1));
                return;
            case 10:
                mt8 mt8Var = (mt8) obj;
                mt8Var.T0(mt8Var.getTabProgress());
                return;
            case 11:
                ((eu8) obj).c();
                return;
            case 12:
                ((tu8) obj).a();
                return;
            case 13:
                qu8 qu8Var = (qu8) obj;
                qu8Var.f.add(qu8Var.c);
                qu8Var.a();
                return;
            case 14:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 15:
                ((gx8) obj).invalidate();
                return;
            case 16:
                hx8 hx8Var = (hx8) obj;
                if (hx8Var.getParent() instanceof l99) {
                    ((l99) hx8Var.getParent()).getOnItemClickListener().e(RecyclerView.S(hx8Var), hx8Var);
                    return;
                } else {
                    hx8Var.callOnClick();
                    return;
                }
            case 17:
                ((h8b) obj).e();
                return;
            case 18:
                int i2 = ProfileStoriesView.t0;
                gl.X3((ProfileStoriesView) obj);
                return;
            case 19:
                try {
                    hz8 hz8Var = ((gz8) obj).b;
                    if (hz8Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) hz8Var.getParent()).removeView(hz8Var);
                    }
                    hz8Var.R.run();
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 20:
                oz8 oz8Var = (oz8) obj;
                oz8Var.a = true;
                int i3 = pdc.t0;
                int i4 = 0;
                boolean z = false;
                while (true) {
                    ArrayList arrayList = kha.v1;
                    if (i4 < arrayList.size()) {
                        jha jhaVar = (jha) arrayList.get(i4);
                        if (!jhaVar.c && SystemClock.elapsedRealtime() - jhaVar.e >= 120000) {
                            jhaVar.c = true;
                            ConnectionsManager.getInstance(i3).checkProxy(jhaVar.a, new lz8(jhaVar, (byte) 1));
                            z = true;
                        }
                        i4++;
                    } else if (!z) {
                        oz8Var.a = false;
                        oz8Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 21:
                b bVar = (b) obj;
                try {
                    kha.h = SystemClock.elapsedRealtime();
                    gj4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(gj4.c());
                    }
                    if (firebaseMessaging.d.r()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new pf4(firebaseMessaging, taskCompletionSource, (byte) 5));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new q09(bVar, (byte) 0));
                    return;
                } catch (Throwable th) {
                    yc4.g(th, true);
                    return;
                }
            case 22:
                ((ku0) obj).a(Boolean.FALSE);
                return;
            case 23:
                ep7.f(((j39) obj).a).k(122, new Object[0]);
                return;
            case 24:
                ((RLottieNative) obj).d();
                return;
            case 25:
                q69 q69Var = (q69) obj;
                q69Var.y0 = null;
                q69Var.g();
                p69 p69Var = q69Var.h0;
                if (p69Var != null) {
                    p69Var.k();
                    return;
                }
                return;
            case 26:
                ((n69) obj).I.a.setVisibility(4);
                return;
            case 27:
                ((z79) obj).c.g3.O(true);
                return;
            case 28:
                ((y79) obj).a();
                return;
            default:
                c89 c89Var = (c89) ((dy0) obj).q;
                c89Var.R = System.currentTimeMillis();
                c89Var.S = 0L;
                c89Var.s0 = true;
                ((jdb) c89Var.a).a.K0.a(0L, true);
                c89Var.invalidate();
                return;
        }
    }
}
