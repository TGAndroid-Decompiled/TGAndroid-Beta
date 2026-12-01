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
public final class bj8 implements Runnable {
    public final byte a;
    public final Object b;

    public bj8(Object obj, byte b) {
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
                ((yi8) obj).d0();
                return;
            case 1:
                cj8 cj8Var = (cj8) obj;
                if (cj8Var.c == 1) {
                    cj8Var.a.m0();
                    return;
                }
                return;
            case 2:
                ((nk8) obj).m--;
                return;
            case 3:
                ((fl8) obj).f();
                return;
            case 4:
                gl.F3(((nl8) obj).a);
                return;
            case 5:
                w69 w69Var = ((fp8) obj).G;
                w69Var.getAnimatedDrawable().I(0, true, false);
                w69Var.d();
                return;
            case 6:
                ((op8) ((lp8) obj).c).y0();
                return;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new wg5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 8:
                vq8 vq8Var = (vq8) obj;
                int size = 1073741823 - (1073741823 % vq8Var.f3.size());
                a86 a86Var = vq8Var.g3;
                vq8Var.t3 = size;
                a86Var.g1(size, (vq8Var.getMeasuredHeight() - vq8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                vq8Var.F1(null, false);
                return;
            case 9:
                jt8 jt8Var = (jt8) obj;
                m66 m66Var = jt8Var.f;
                if (jt8Var.b == 0) {
                    jt8Var.c = true;
                    m66Var.e(a66.ON_PAUSE);
                }
                if (jt8Var.a == 0 && jt8Var.c) {
                    m66Var.e(a66.ON_STOP);
                    jt8Var.d = true;
                    return;
                }
                return;
            case 10:
                RectF rectF = ProfileActivity.Z6;
                ((vt8) obj).a(0);
                return;
            case 11:
                tu8 tu8Var = (tu8) obj;
                tu8Var.G.getNotificationCenter().j(tu8Var.F);
                return;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) ((rt) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    cv8 cv8Var = profileActivity.o0;
                    while (cv8Var.E0.k(i) != cv8Var.getRealCount() - 1) {
                        i++;
                    }
                    cv8Var.x(i, true);
                    return;
                }
                return;
            case 13:
                ProfileActivity profileActivity2 = ((vv8) obj).b;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity2.getMessagesController().r5(profileActivity2.e1, 0, true, new rp2(profileActivity2, true, (byte) 1));
                return;
            case 14:
                zv8 zv8Var = (zv8) obj;
                zv8Var.T0(zv8Var.getTabProgress());
                return;
            case 15:
                ((rw8) obj).c();
                return;
            case 16:
                ((gx8) obj).a();
                return;
            case 17:
                dx8 dx8Var = (dx8) obj;
                dx8Var.f.add(dx8Var.c);
                dx8Var.a();
                return;
            case 18:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 19:
                ((tz8) obj).invalidate();
                return;
            case 20:
                uz8 uz8Var = (uz8) obj;
                if (uz8Var.getParent() instanceof ub9) {
                    ((ub9) uz8Var.getParent()).getOnItemClickListener().c(RecyclerView.S(uz8Var), uz8Var);
                    return;
                } else {
                    uz8Var.callOnClick();
                    return;
                }
            case 21:
                ((tab) obj).e();
                return;
            case 22:
                int i2 = ProfileStoriesView.t0;
                gl.X3((ProfileStoriesView) obj);
                return;
            case 23:
                try {
                    u19 u19Var = ((t19) obj).b;
                    if (u19Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) u19Var.getParent()).removeView(u19Var);
                    }
                    u19Var.R.run();
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 24:
                b29 b29Var = (b29) obj;
                b29Var.a = true;
                int i3 = dgc.t0;
                int i4 = 0;
                boolean z = false;
                while (true) {
                    ArrayList arrayList = wja.v1;
                    if (i4 < arrayList.size()) {
                        vja vjaVar = (vja) arrayList.get(i4);
                        if (!vjaVar.c && SystemClock.elapsedRealtime() - vjaVar.e >= 120000) {
                            vjaVar.c = true;
                            ConnectionsManager.getInstance(i3).checkProxy(vjaVar.a, new y19(vjaVar, (byte) 1));
                            z = true;
                        }
                        i4++;
                    } else if (!z) {
                        b29Var.a = false;
                        b29Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 25:
                b bVar = (b) obj;
                try {
                    wja.h = SystemClock.elapsedRealtime();
                    ik4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(ik4.c());
                    }
                    if (firebaseMessaging.d.o()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new nh4(firebaseMessaging, taskCompletionSource, (byte) 4));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new af8(bVar, (byte) 11));
                    return;
                } catch (Throwable th) {
                    zd4.g(th, true);
                    return;
                }
            case 26:
                ((wu0) obj).a(Boolean.FALSE);
                return;
            case 27:
                or7.f(((t59) obj).a).k(122, new Object[0]);
                return;
            case 28:
                ((RLottieNative) obj).d();
                return;
            default:
                a99 a99Var = (a99) obj;
                a99Var.y0 = null;
                a99Var.g();
                z89 z89Var = a99Var.h0;
                if (z89Var != null) {
                    z89Var.r();
                    return;
                }
                return;
        }
    }
}
