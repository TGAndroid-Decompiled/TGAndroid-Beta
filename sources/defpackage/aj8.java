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
public final class aj8 implements Runnable {
    public final byte a;
    public final Object b;

    public aj8(Object obj, byte b) {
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
                ((bj8) obj).f();
                return;
            case 1:
                hm.E3(((jj8) obj).a);
                return;
            case 2:
                t49 t49Var = ((an8) obj).G;
                t49Var.getAnimatedDrawable().I(0, true, false);
                t49Var.d();
                return;
            case 3:
                ((jn8) ((gn8) obj).c).E0();
                return;
            case 4:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new kh9(premiumPreviewFragment.getParentActivity(), false, premiumPreviewFragment.getResourceProvider(), null));
                return;
            case 5:
                qo8 qo8Var = (qo8) obj;
                int size = 1073741823 - (1073741823 % qo8Var.f3.size());
                v66 v66Var = qo8Var.g3;
                qo8Var.t3 = size;
                v66Var.g1(size, (qo8Var.getMeasuredHeight() - qo8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                qo8Var.B1(null, false);
                return;
            case 6:
                er8 er8Var = (er8) obj;
                h56 h56Var = er8Var.f;
                if (er8Var.b == 0) {
                    er8Var.c = true;
                    h56Var.e(v46.ON_PAUSE);
                }
                if (er8Var.a == 0 && er8Var.c) {
                    h56Var.e(v46.ON_STOP);
                    er8Var.d = true;
                    return;
                }
                return;
            case 7:
                RectF rectF = ProfileActivity.e7;
                ((rr8) obj).a(0);
                return;
            case 8:
                ps8 ps8Var = (ps8) obj;
                ps8Var.G.getNotificationCenter().j(ps8Var.F);
                return;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) ((su) obj).c;
                if (profileActivity.y5 != 1.0f) {
                    ys8 ys8Var = profileActivity.o0;
                    while (ys8Var.E0.k(i) != ys8Var.getRealCount() - 1) {
                        i++;
                    }
                    ys8Var.x(i, true);
                    return;
                }
                return;
            case 10:
                ProfileActivity profileActivity2 = ((rt8) obj).b;
                RectF rectF2 = ProfileActivity.e7;
                profileActivity2.getMessagesController().s5(profileActivity2.e1, 0, true, new up2(profileActivity2, true, (byte) 1));
                return;
            case 11:
                vt8 vt8Var = (vt8) obj;
                vt8Var.T0(vt8Var.getTabProgress());
                return;
            case 12:
                ((nu8) obj).c();
                return;
            case 13:
                ((cv8) obj).a();
                return;
            case 14:
                zu8 zu8Var = (zu8) obj;
                zu8Var.f.add(zu8Var.c);
                zu8Var.a();
                return;
            case 15:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 16:
                ((qx8) obj).invalidate();
                return;
            case 17:
                rx8 rx8Var = (rx8) obj;
                if (rx8Var.getParent() instanceof u99) {
                    ((u99) rx8Var.getParent()).getOnItemClickListener().d(RecyclerView.S(rx8Var), rx8Var);
                    return;
                } else {
                    rx8Var.callOnClick();
                    return;
                }
            case 18:
                ((o8b) obj).e();
                return;
            case 19:
                int i2 = ProfileStoriesView.t0;
                hm.W3((ProfileStoriesView) obj);
                return;
            case 20:
                try {
                    qz8 qz8Var = ((pz8) obj).b;
                    if (qz8Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) qz8Var.getParent()).removeView(qz8Var);
                    }
                    qz8Var.R.run();
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 21:
                xz8 xz8Var = (xz8) obj;
                xz8Var.a = true;
                int i3 = aec.t0;
                int i4 = 0;
                boolean z = false;
                while (true) {
                    ArrayList arrayList = rha.v1;
                    if (i4 < arrayList.size()) {
                        qha qhaVar = (qha) arrayList.get(i4);
                        if (!qhaVar.c && SystemClock.elapsedRealtime() - qhaVar.e >= 120000) {
                            qhaVar.c = true;
                            ConnectionsManager.getInstance(i3).checkProxy(qhaVar.a, new uz8(qhaVar, (byte) 1));
                            z = true;
                        }
                        i4++;
                    } else if (!z) {
                        xz8Var.a = false;
                        xz8Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 22:
                b bVar = (b) obj;
                try {
                    rha.h = SystemClock.elapsedRealtime();
                    oj4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(oj4.c());
                    }
                    if (firebaseMessaging.d.r()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new vf4(firebaseMessaging, taskCompletionSource, (byte) 6));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new vr8(bVar, (byte) 6));
                    return;
                } catch (Throwable th) {
                    fd4.g(th, true);
                    return;
                }
            case 23:
                ((kv0) obj).a(Boolean.FALSE);
                return;
            case 24:
                op7.f(((q39) obj).a).k(122, new Object[0]);
                return;
            case 25:
                ((RLottieNative) obj).d();
                return;
            case 26:
                x69 x69Var = (x69) obj;
                x69Var.y0 = null;
                x69Var.g();
                w69 w69Var = x69Var.h0;
                if (w69Var != null) {
                    w69Var.m();
                    return;
                }
                return;
            case 27:
                ((u69) obj).I.a.setVisibility(4);
                return;
            case 28:
                ((g89) obj).c.g3.O(true);
                return;
            default:
                ((f89) obj).a();
                return;
        }
    }
}
