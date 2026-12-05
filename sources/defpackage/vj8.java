package defpackage;

import android.graphics.RectF;
import android.os.SystemClock;
import android.provider.Settings;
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
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.b0;
public final class vj8 implements Runnable {
    public final byte a;
    public final Object b;

    public vj8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        boolean z;
        FirebaseMessaging firebaseMessaging;
        Task task;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                wj8 wj8Var = (wj8) ((cq4) obj).c;
                wj8Var.d.p0(wj8Var.e, false);
                return;
            case 1:
                xi8 xi8Var = (xi8) obj;
                if (xi8Var.y) {
                    xi8Var.h("pollPosition();");
                }
                if (xi8Var.H) {
                    pl.f3(xi8Var.M, 500L);
                    return;
                }
                return;
            case 2:
                ee3 ee3Var = (ee3) obj;
                ArrayList arrayList = (ArrayList) ee3Var.c;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    zk8 zk8Var = (zk8) arrayList.get(i2);
                    zo4 zo4Var = zk8Var.e;
                    if (zo4Var != null && zk8Var.c == 1 && zo4Var.h && !zo4Var.N) {
                        if (!zo4Var.d && zo4Var.b.z() && Settings.canDrawOverlays(zo4Var.c)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != zo4Var.g) {
                            zo4Var.m();
                            zo4Var.a();
                        }
                    }
                }
                ee3Var.d();
                return;
            case 3:
                ((wk8) obj).c0();
                return;
            case 4:
                zk8 zk8Var2 = (zk8) obj;
                if (zk8Var2.c == 1) {
                    zk8Var2.a.l0();
                    return;
                }
                return;
            case 5:
                ((km8) obj).m--;
                return;
            case 6:
                ((cn8) obj).f();
                return;
            case 7:
                pl.G3(((kn8) obj).a);
                return;
            case 8:
                x89 x89Var = ((dr8) obj).G;
                x89Var.getAnimatedDrawable().J(0, true, false);
                x89Var.d();
                return;
            case 9:
                ((mr8) ((jr8) obj).c).y0();
                return;
            case 10:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new ai5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 11:
                ts8 ts8Var = (ts8) obj;
                int size = 1073741823 - (1073741823 % ts8Var.f3.size());
                g96 g96Var = ts8Var.g3;
                ts8Var.t3 = size;
                g96Var.g1(size, (ts8Var.getMeasuredHeight() - ts8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                ts8Var.F1(null, false);
                return;
            case 12:
                ((qib) obj).r();
                return;
            case 13:
                hv8 hv8Var = (hv8) obj;
                r76 r76Var = hv8Var.f;
                if (hv8Var.b == 0) {
                    hv8Var.c = true;
                    r76Var.e(f76.ON_PAUSE);
                }
                if (hv8Var.a == 0 && hv8Var.c) {
                    r76Var.e(f76.ON_STOP);
                    hv8Var.d = true;
                    return;
                }
                return;
            case 14:
                RectF rectF = ProfileActivity.a7;
                ((tv8) obj).a(0);
                return;
            case 15:
                qw8 qw8Var = (qw8) obj;
                qw8Var.G.getNotificationCenter().j(qw8Var.F);
                return;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) ((fu) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    zw8 zw8Var = profileActivity.o0;
                    while (zw8Var.E0.k(i) != zw8Var.getRealCount() - 1) {
                        i++;
                    }
                    zw8Var.x(i, true);
                    return;
                }
                return;
            case 17:
                ProfileActivity profileActivity2 = ((sx8) obj).b;
                RectF rectF2 = ProfileActivity.a7;
                profileActivity2.getMessagesController().s5(profileActivity2.e1, 0, true, new fq2(profileActivity2, true, (byte) 1));
                return;
            case 18:
                wx8 wx8Var = (wx8) obj;
                wx8Var.X0(wx8Var.getTabProgress());
                return;
            case 19:
                ((oy8) obj).c();
                return;
            case 20:
                ((fz8) obj).a();
                return;
            case 21:
                cz8 cz8Var = (cz8) obj;
                cz8Var.f.add(cz8Var.c);
                cz8Var.a();
                return;
            case 22:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 23:
                ((s19) obj).invalidate();
                return;
            case 24:
                t19 t19Var = (t19) obj;
                if (t19Var.getParent() instanceof td9) {
                    ((td9) t19Var.getParent()).getOnItemClickListener().c(RecyclerView.S(t19Var), t19Var);
                    return;
                } else {
                    t19Var.callOnClick();
                    return;
                }
            case 25:
                ((bdb) obj).f();
                return;
            case 26:
                int i3 = ProfileStoriesView.t0;
                pl.Y3((ProfileStoriesView) obj);
                return;
            case 27:
                try {
                    t39 t39Var = ((s39) obj).b;
                    if (t39Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) t39Var.getParent()).removeView(t39Var);
                    }
                    t39Var.R.run();
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 28:
                a49 a49Var = (a49) obj;
                a49Var.a = true;
                int i4 = nic.t0;
                int i5 = 0;
                boolean z2 = false;
                while (true) {
                    ArrayList arrayList2 = tla.u1;
                    if (i5 < arrayList2.size()) {
                        sla slaVar = (sla) arrayList2.get(i5);
                        if (!slaVar.c && SystemClock.elapsedRealtime() - slaVar.e >= 120000) {
                            slaVar.c = true;
                            ConnectionsManager.getInstance(i4).checkProxy(slaVar.a, new x39(slaVar, (byte) 1));
                            z2 = true;
                        }
                        i5++;
                    } else if (!z2) {
                        a49Var.a = false;
                        a49Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                break;
            default:
                b bVar = (b) obj;
                try {
                    tla.h = SystemClock.elapsedRealtime();
                    ml4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(ml4.c());
                    }
                    if (firebaseMessaging.d.q()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new vh4(firebaseMessaging, taskCompletionSource, (byte) 6));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new ab8(bVar, (byte) 15));
                    return;
                } catch (Throwable th) {
                    ef4.g(th, true);
                    return;
                }
        }
    }
}
