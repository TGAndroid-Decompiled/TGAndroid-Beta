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
public final class rj8 implements Runnable {
    public final byte a;
    public final Object b;

    public rj8(Object obj, byte b) {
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
                sj8 sj8Var = (sj8) obj;
                if (sj8Var.c == 1) {
                    sj8Var.a.n0();
                    return;
                }
                return;
            case 1:
                ((dl8) obj).m--;
                return;
            case 2:
                ((vl8) obj).f();
                return;
            case 3:
                ol.F3(((dm8) obj).a);
                return;
            case 4:
                o79 o79Var = ((up8) obj).G;
                o79Var.getAnimatedDrawable().I(0, true, false);
                o79Var.d();
                return;
            case 5:
                ((dq8) ((aq8) obj).c).y0();
                return;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new rh5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 7:
                kr8 kr8Var = (kr8) obj;
                int size = 1073741823 - (1073741823 % kr8Var.f3.size());
                v86 v86Var = kr8Var.g3;
                kr8Var.t3 = size;
                v86Var.g1(size, (kr8Var.getMeasuredHeight() - kr8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                kr8Var.G1(null, false);
                return;
            case 8:
                zt8 zt8Var = (zt8) obj;
                h76 h76Var = zt8Var.f;
                if (zt8Var.b == 0) {
                    zt8Var.c = true;
                    h76Var.e(v66.ON_PAUSE);
                }
                if (zt8Var.a == 0 && zt8Var.c) {
                    h76Var.e(v66.ON_STOP);
                    zt8Var.d = true;
                    return;
                }
                return;
            case 9:
                RectF rectF = ProfileActivity.Z6;
                ((mu8) obj).a(0);
                return;
            case 10:
                jv8 jv8Var = (jv8) obj;
                jv8Var.G.getNotificationCenter().j(jv8Var.F);
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) ((eu) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    sv8 sv8Var = profileActivity.o0;
                    while (sv8Var.E0.k(i) != sv8Var.getRealCount() - 1) {
                        i++;
                    }
                    sv8Var.x(i, true);
                    return;
                }
                return;
            case 12:
                ProfileActivity profileActivity2 = ((mw8) obj).b;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity2.getMessagesController().q5(profileActivity2.e1, 0, true, new eq2(profileActivity2, true, (byte) 1));
                return;
            case 13:
                qw8 qw8Var = (qw8) obj;
                qw8Var.T0(qw8Var.getTabProgress());
                return;
            case 14:
                ((ix8) obj).c();
                return;
            case 15:
                ((xx8) obj).a();
                return;
            case 16:
                ux8 ux8Var = (ux8) obj;
                ux8Var.f.add(ux8Var.c);
                ux8Var.a();
                return;
            case 17:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 18:
                ((k09) obj).invalidate();
                return;
            case 19:
                l09 l09Var = (l09) obj;
                if (l09Var.getParent() instanceof mc9) {
                    ((mc9) l09Var.getParent()).getOnItemClickListener().c(RecyclerView.S(l09Var), l09Var);
                    return;
                } else {
                    l09Var.callOnClick();
                    return;
                }
            case 20:
                ((mbb) obj).e();
                return;
            case 21:
                int i2 = ProfileStoriesView.t0;
                ol.X3((ProfileStoriesView) obj);
                return;
            case 22:
                try {
                    l29 l29Var = ((k29) obj).b;
                    if (l29Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) l29Var.getParent()).removeView(l29Var);
                    }
                    l29Var.R.run();
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 23:
                s29 s29Var = (s29) obj;
                s29Var.a = true;
                int i3 = ygc.t0;
                int i4 = 0;
                boolean z = false;
                while (true) {
                    ArrayList arrayList = mka.u1;
                    if (i4 < arrayList.size()) {
                        lka lkaVar = (lka) arrayList.get(i4);
                        if (!lkaVar.c && SystemClock.elapsedRealtime() - lkaVar.e >= 120000) {
                            lkaVar.c = true;
                            ConnectionsManager.getInstance(i3).checkProxy(lkaVar.a, new p29(lkaVar, (byte) 1));
                            z = true;
                        }
                        i4++;
                    } else if (!z) {
                        s29Var.a = false;
                        s29Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 24:
                b bVar = (b) obj;
                try {
                    mka.h = SystemClock.elapsedRealtime();
                    cl4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(cl4.c());
                    }
                    if (firebaseMessaging.d.r()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new ji4(firebaseMessaging, taskCompletionSource, (byte) 4));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new zf8(bVar, (byte) 10));
                    return;
                } catch (Throwable th) {
                    ve4.g(th, true);
                    return;
                }
            case 25:
                ((iv0) obj).a(Boolean.FALSE);
                return;
            case 26:
                es7.f(((l69) obj).a).k(122, new Object[0]);
                return;
            case 27:
                ((RLottieNative) obj).d();
                return;
            case 28:
                r99 r99Var = (r99) obj;
                r99Var.y0 = null;
                r99Var.g();
                q99 q99Var = r99Var.h0;
                if (q99Var != null) {
                    q99Var.r();
                    return;
                }
                return;
            default:
                ((o99) obj).I.a.setVisibility(4);
                return;
        }
    }
}
