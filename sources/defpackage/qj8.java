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
public final class qj8 implements Runnable {
    public final byte a;
    public final Object b;

    public qj8(Object obj, byte b) {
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
                rj8 rj8Var = (rj8) obj;
                if (rj8Var.c == 1) {
                    rj8Var.a.n0();
                    return;
                }
                return;
            case 1:
                ((cl8) obj).m--;
                return;
            case 2:
                ((ul8) obj).f();
                return;
            case 3:
                ol.F3(((cm8) obj).a);
                return;
            case 4:
                n79 n79Var = ((tp8) obj).G;
                n79Var.getAnimatedDrawable().J(0, true, false);
                n79Var.d();
                return;
            case 5:
                ((cq8) ((zp8) obj).c).y0();
                return;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new qh5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 7:
                jr8 jr8Var = (jr8) obj;
                int size = 1073741823 - (1073741823 % jr8Var.f3.size());
                u86 u86Var = jr8Var.g3;
                jr8Var.t3 = size;
                u86Var.g1(size, (jr8Var.getMeasuredHeight() - jr8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                jr8Var.G1(null, false);
                return;
            case 8:
                yt8 yt8Var = (yt8) obj;
                g76 g76Var = yt8Var.f;
                if (yt8Var.b == 0) {
                    yt8Var.c = true;
                    g76Var.e(u66.ON_PAUSE);
                }
                if (yt8Var.a == 0 && yt8Var.c) {
                    g76Var.e(u66.ON_STOP);
                    yt8Var.d = true;
                    return;
                }
                return;
            case 9:
                RectF rectF = ProfileActivity.Z6;
                ((lu8) obj).a(0);
                return;
            case 10:
                iv8 iv8Var = (iv8) obj;
                iv8Var.G.getNotificationCenter().j(iv8Var.F);
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) ((eu) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    rv8 rv8Var = profileActivity.o0;
                    while (rv8Var.E0.k(i) != rv8Var.getRealCount() - 1) {
                        i++;
                    }
                    rv8Var.x(i, true);
                    return;
                }
                return;
            case 12:
                ProfileActivity profileActivity2 = ((lw8) obj).b;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity2.getMessagesController().q5(profileActivity2.e1, 0, true, new eq2(profileActivity2, true, (byte) 1));
                return;
            case 13:
                pw8 pw8Var = (pw8) obj;
                pw8Var.T0(pw8Var.getTabProgress());
                return;
            case 14:
                ((hx8) obj).c();
                return;
            case 15:
                ((wx8) obj).a();
                return;
            case 16:
                tx8 tx8Var = (tx8) obj;
                tx8Var.f.add(tx8Var.c);
                tx8Var.a();
                return;
            case 17:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 18:
                ((j09) obj).invalidate();
                return;
            case 19:
                k09 k09Var = (k09) obj;
                if (k09Var.getParent() instanceof lc9) {
                    ((lc9) k09Var.getParent()).getOnItemClickListener().c(RecyclerView.S(k09Var), k09Var);
                    return;
                } else {
                    k09Var.callOnClick();
                    return;
                }
            case 20:
                ((lbb) obj).e();
                return;
            case 21:
                int i2 = ProfileStoriesView.t0;
                ol.X3((ProfileStoriesView) obj);
                return;
            case 22:
                try {
                    k29 k29Var = ((j29) obj).b;
                    if (k29Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) k29Var.getParent()).removeView(k29Var);
                    }
                    k29Var.R.run();
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 23:
                r29 r29Var = (r29) obj;
                r29Var.a = true;
                int i3 = xgc.t0;
                int i4 = 0;
                boolean z = false;
                while (true) {
                    ArrayList arrayList = lka.u1;
                    if (i4 < arrayList.size()) {
                        kka kkaVar = (kka) arrayList.get(i4);
                        if (!kkaVar.c && SystemClock.elapsedRealtime() - kkaVar.e >= 120000) {
                            kkaVar.c = true;
                            ConnectionsManager.getInstance(i3).checkProxy(kkaVar.a, new o29(kkaVar, (byte) 1));
                            z = true;
                        }
                        i4++;
                    } else if (!z) {
                        r29Var.a = false;
                        r29Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 24:
                b bVar = (b) obj;
                try {
                    lka.h = SystemClock.elapsedRealtime();
                    bl4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(bl4.c());
                    }
                    if (firebaseMessaging.d.r()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new ii4(firebaseMessaging, taskCompletionSource, (byte) 4));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new yf8(bVar, (byte) 10));
                    return;
                } catch (Throwable th) {
                    ue4.g(th, true);
                    return;
                }
            case 25:
                ((iv0) obj).a(Boolean.FALSE);
                return;
            case 26:
                ds7.f(((k69) obj).a).k(122, new Object[0]);
                return;
            case 27:
                ((RLottieNative) obj).d();
                return;
            case 28:
                q99 q99Var = (q99) obj;
                q99Var.y0 = null;
                q99Var.g();
                p99 p99Var = q99Var.h0;
                if (p99Var != null) {
                    p99Var.r();
                    return;
                }
                return;
            default:
                ((n99) obj).I.a.setVisibility(4);
                return;
        }
    }
}
