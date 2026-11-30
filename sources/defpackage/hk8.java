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
public final class hk8 implements Runnable {
    public final byte a;
    public final Object b;

    public hk8(Object obj, byte b) {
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
                hl.F3(((ik8) obj).a);
                return;
            case 1:
                s59 s59Var = ((zn8) obj).G;
                s59Var.getAnimatedDrawable().I(0, true, false);
                s59Var.d();
                return;
            case 2:
                ((io8) ((fo8) obj).c).E0();
                return;
            case 3:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new zf5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 4:
                qp8 qp8Var = (qp8) obj;
                int size = 1073741823 - (1073741823 % qp8Var.f3.size());
                e76 e76Var = qp8Var.g3;
                qp8Var.t3 = size;
                e76Var.g1(size, (qp8Var.getMeasuredHeight() - qp8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                qp8Var.C1(null, false);
                return;
            case 5:
                fs8 fs8Var = (fs8) obj;
                p56 p56Var = fs8Var.f;
                if (fs8Var.b == 0) {
                    fs8Var.c = true;
                    p56Var.e(d56.ON_PAUSE);
                }
                if (fs8Var.a == 0 && fs8Var.c) {
                    p56Var.e(d56.ON_STOP);
                    fs8Var.d = true;
                    return;
                }
                return;
            case 6:
                RectF rectF = ProfileActivity.Z6;
                ((rs8) obj).a(0);
                return;
            case 7:
                ot8 ot8Var = (ot8) obj;
                ot8Var.G.getNotificationCenter().j(ot8Var.F);
                return;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) ((st) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    xt8 xt8Var = profileActivity.o0;
                    while (xt8Var.E0.k(i) != xt8Var.getRealCount() - 1) {
                        i++;
                    }
                    xt8Var.x(i, true);
                    return;
                }
                return;
            case 9:
                ProfileActivity profileActivity2 = ((ru8) obj).b;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity2.getMessagesController().r5(profileActivity2.e1, 0, true, new yo2(profileActivity2, true, (byte) 1));
                return;
            case 10:
                vu8 vu8Var = (vu8) obj;
                vu8Var.T0(vu8Var.getTabProgress());
                return;
            case 11:
                ((nv8) obj).c();
                return;
            case 12:
                ((cw8) obj).a();
                return;
            case 13:
                zv8 zv8Var = (zv8) obj;
                zv8Var.f.add(zv8Var.c);
                zv8Var.a();
                return;
            case 14:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 15:
                ((py8) obj).invalidate();
                return;
            case 16:
                qy8 qy8Var = (qy8) obj;
                if (qy8Var.getParent() instanceof ra9) {
                    ((ra9) qy8Var.getParent()).getOnItemClickListener().d(RecyclerView.S(qy8Var), qy8Var);
                    return;
                } else {
                    qy8Var.callOnClick();
                    return;
                }
            case 17:
                ((o9b) obj).e();
                return;
            case 18:
                int i2 = ProfileStoriesView.t0;
                hl.X3((ProfileStoriesView) obj);
                return;
            case 19:
                try {
                    q09 q09Var = ((p09) obj).b;
                    if (q09Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) q09Var.getParent()).removeView(q09Var);
                    }
                    q09Var.R.run();
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 20:
                x09 x09Var = (x09) obj;
                x09Var.a = true;
                int i3 = wec.t0;
                int i4 = 0;
                boolean z = false;
                while (true) {
                    ArrayList arrayList = qia.v1;
                    if (i4 < arrayList.size()) {
                        pia piaVar = (pia) arrayList.get(i4);
                        if (!piaVar.c && SystemClock.elapsedRealtime() - piaVar.e >= 120000) {
                            piaVar.c = true;
                            ConnectionsManager.getInstance(i3).checkProxy(piaVar.a, new u09(piaVar, (byte) 1));
                            z = true;
                        }
                        i4++;
                    } else if (!z) {
                        x09Var.a = false;
                        x09Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 21:
                b bVar = (b) obj;
                try {
                    qia.h = SystemClock.elapsedRealtime();
                    mj4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(mj4.c());
                    }
                    if (firebaseMessaging.d.r()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new vf4(firebaseMessaging, taskCompletionSource, (byte) 5));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new vd8(bVar, (byte) 11));
                    return;
                } catch (Throwable th) {
                    ed4.g(th, true);
                    return;
                }
            case 22:
                ((ku0) obj).a(Boolean.FALSE);
                return;
            case 23:
                lq7.f(((p49) obj).a).k(122, new Object[0]);
                return;
            case 24:
                ((RLottieNative) obj).d();
                return;
            case 25:
                w79 w79Var = (w79) obj;
                w79Var.y0 = null;
                w79Var.g();
                v79 v79Var = w79Var.h0;
                if (v79Var != null) {
                    v79Var.n();
                    return;
                }
                return;
            case 26:
                ((t79) obj).I.a.setVisibility(4);
                return;
            case 27:
                ((f99) obj).c.g3.O(true);
                return;
            case 28:
                ((e99) obj).a();
                return;
            default:
                i99 i99Var = (i99) ((dy0) obj).q;
                i99Var.R = System.currentTimeMillis();
                i99Var.S = 0L;
                i99Var.s0 = true;
                ((qeb) i99Var.a).a.K0.a(0L, true);
                i99Var.invalidate();
                return;
        }
    }
}
