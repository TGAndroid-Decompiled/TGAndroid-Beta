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
public final class dl8 implements Runnable {
    public final byte a;
    public final Object b;

    public dl8(Object obj, byte b) {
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
                ((el8) obj).f();
                return;
            case 1:
                gl.F3(((ml8) obj).a);
                return;
            case 2:
                u69 u69Var = ((ep8) obj).G;
                u69Var.getAnimatedDrawable().I(0, true, false);
                u69Var.d();
                return;
            case 3:
                ((np8) ((kp8) obj).c).y0();
                return;
            case 4:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new xg5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 5:
                uq8 uq8Var = (uq8) obj;
                int size = 1073741823 - (1073741823 % uq8Var.f3.size());
                b86 b86Var = uq8Var.g3;
                uq8Var.t3 = size;
                b86Var.g1(size, (uq8Var.getMeasuredHeight() - uq8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                uq8Var.F1(null, false);
                return;
            case 6:
                ((jgb) obj).r();
                return;
            case 7:
                it8 it8Var = (it8) obj;
                n66 n66Var = it8Var.f;
                if (it8Var.b == 0) {
                    it8Var.c = true;
                    n66Var.e(b66.ON_PAUSE);
                }
                if (it8Var.a == 0 && it8Var.c) {
                    n66Var.e(b66.ON_STOP);
                    it8Var.d = true;
                    return;
                }
                return;
            case 8:
                RectF rectF = ProfileActivity.Z6;
                ((ut8) obj).a(0);
                return;
            case 9:
                su8 su8Var = (su8) obj;
                su8Var.G.getNotificationCenter().j(su8Var.F);
                return;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) ((rt) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    bv8 bv8Var = profileActivity.o0;
                    while (bv8Var.E0.k(i) != bv8Var.getRealCount() - 1) {
                        i++;
                    }
                    bv8Var.x(i, true);
                    return;
                }
                return;
            case 11:
                ProfileActivity profileActivity2 = ((uv8) obj).b;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity2.getMessagesController().r5(profileActivity2.e1, 0, true, new rp2(profileActivity2, true, (byte) 1));
                return;
            case 12:
                yv8 yv8Var = (yv8) obj;
                yv8Var.T0(yv8Var.getTabProgress());
                return;
            case 13:
                ((qw8) obj).c();
                return;
            case 14:
                ((fx8) obj).a();
                return;
            case 15:
                cx8 cx8Var = (cx8) obj;
                cx8Var.f.add(cx8Var.c);
                cx8Var.a();
                return;
            case 16:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 17:
                ((sz8) obj).invalidate();
                return;
            case 18:
                tz8 tz8Var = (tz8) obj;
                if (tz8Var.getParent() instanceof tb9) {
                    ((tb9) tz8Var.getParent()).getOnItemClickListener().c(RecyclerView.S(tz8Var), tz8Var);
                    return;
                } else {
                    tz8Var.callOnClick();
                    return;
                }
            case 19:
                ((sab) obj).e();
                return;
            case 20:
                int i2 = ProfileStoriesView.t0;
                gl.X3((ProfileStoriesView) obj);
                return;
            case 21:
                try {
                    t19 t19Var = ((s19) obj).b;
                    if (t19Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) t19Var.getParent()).removeView(t19Var);
                    }
                    t19Var.R.run();
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 22:
                a29 a29Var = (a29) obj;
                a29Var.a = true;
                int i3 = bgc.t0;
                int i4 = 0;
                boolean z = false;
                while (true) {
                    ArrayList arrayList = vja.v1;
                    if (i4 < arrayList.size()) {
                        uja ujaVar = (uja) arrayList.get(i4);
                        if (!ujaVar.c && SystemClock.elapsedRealtime() - ujaVar.e >= 120000) {
                            ujaVar.c = true;
                            ConnectionsManager.getInstance(i3).checkProxy(ujaVar.a, new x19(ujaVar, (byte) 1));
                            z = true;
                        }
                        i4++;
                    } else if (!z) {
                        a29Var.a = false;
                        a29Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 23:
                b bVar = (b) obj;
                try {
                    vja.h = SystemClock.elapsedRealtime();
                    ik4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(ik4.c());
                    }
                    if (firebaseMessaging.d.o()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new oh4(firebaseMessaging, taskCompletionSource, (byte) 4));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new ze8(bVar, (byte) 11));
                    return;
                } catch (Throwable th) {
                    ae4.g(th, true);
                    return;
                }
            case 24:
                ((wu0) obj).a(Boolean.FALSE);
                return;
            case 25:
                nr7.f(((r59) obj).a).k(122, new Object[0]);
                return;
            case 26:
                ((RLottieNative) obj).d();
                return;
            case 27:
                y89 y89Var = (y89) obj;
                y89Var.y0 = null;
                y89Var.g();
                x89 x89Var = y89Var.h0;
                if (x89Var != null) {
                    x89Var.r();
                    return;
                }
                return;
            case 28:
                ((v89) obj).I.a.setVisibility(4);
                return;
            default:
                ((ia9) obj).c.g3.O(true);
                return;
        }
    }
}
