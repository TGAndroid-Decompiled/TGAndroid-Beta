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
public final class dk8 implements Runnable {
    public final byte a;
    public final Object b;

    public dk8(Object obj, byte b) {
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
                ((ek8) obj).h = null;
                return;
            case 1:
                ek8 ek8Var = (ek8) ((et4) obj).c;
                ek8Var.d.p0(ek8Var.e, false);
                return;
            case 2:
                fj8 fj8Var = (fj8) obj;
                if (fj8Var.y) {
                    fj8Var.h("pollPosition();");
                }
                if (fj8Var.H) {
                    ul.f3(fj8Var.M, 500L);
                    return;
                }
                return;
            case 3:
                ke3 ke3Var = (ke3) obj;
                ArrayList arrayList = (ArrayList) ke3Var.c;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    gl8 gl8Var = (gl8) arrayList.get(i2);
                    ap4 ap4Var = gl8Var.e;
                    if (ap4Var != null && gl8Var.c == 1 && ap4Var.h && !ap4Var.N) {
                        if (!ap4Var.d && ap4Var.b.I() && Settings.canDrawOverlays(ap4Var.c)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != ap4Var.g) {
                            ap4Var.m();
                            ap4Var.a();
                        }
                    }
                }
                ke3Var.d();
                return;
            case 4:
                ((dl8) obj).m0();
                return;
            case 5:
                gl8 gl8Var2 = (gl8) obj;
                if (gl8Var2.c == 1) {
                    gl8Var2.a.v0();
                    return;
                }
                return;
            case 6:
                ((rm8) obj).m--;
                return;
            case 7:
                ((jn8) obj).f();
                return;
            case 8:
                ul.G3(((rn8) obj).a);
                return;
            case 9:
                g99 g99Var = ((kr8) obj).G;
                g99Var.getAnimatedDrawable().J(0, true, false);
                g99Var.d();
                return;
            case 10:
                ((tr8) ((qr8) obj).c).y0();
                return;
            case 11:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new gi5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 12:
                at8 at8Var = (at8) obj;
                int size = 1073741823 - (1073741823 % at8Var.g3.size());
                l96 l96Var = at8Var.h3;
                at8Var.u3 = size;
                l96Var.g1(size, (at8Var.getMeasuredHeight() - at8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                at8Var.G1(null, false);
                return;
            case 13:
                mv8 mv8Var = (mv8) obj;
                w76 w76Var = mv8Var.f;
                if (mv8Var.b == 0) {
                    mv8Var.c = true;
                    w76Var.e(k76.ON_PAUSE);
                }
                if (mv8Var.a == 0 && mv8Var.c) {
                    w76Var.e(k76.ON_STOP);
                    mv8Var.d = true;
                    return;
                }
                return;
            case 14:
                RectF rectF = ProfileActivity.s7;
                ((yv8) obj).a(0);
                return;
            case 15:
                vw8 vw8Var = (vw8) obj;
                vw8Var.X0(vw8Var.getTabProgress());
                return;
            case 16:
                yw8 yw8Var = (yw8) obj;
                yw8Var.G.getNotificationCenter().j(yw8Var.F);
                return;
            case 17:
                ProfileActivity profileActivity = (ProfileActivity) ((ku) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    hx8 hx8Var = profileActivity.o0;
                    while (hx8Var.E0.k(i) != hx8Var.getRealCount() - 1) {
                        i++;
                    }
                    hx8Var.x(i, true);
                    return;
                }
                return;
            case 18:
                ProfileActivity profileActivity2 = ((cy8) obj).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getMessagesController().s5(profileActivity2.e1, 0, true, new jq2(profileActivity2, true, (byte) 1));
                return;
            case 19:
                ((xy8) obj).c();
                return;
            case 20:
                ((pz8) obj).a();
                return;
            case 21:
                mz8 mz8Var = (mz8) obj;
                mz8Var.f.add(mz8Var.c);
                mz8Var.a();
                return;
            case 22:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 23:
                ((b29) obj).invalidate();
                return;
            case 24:
                c29 c29Var = (c29) obj;
                if (c29Var.getParent() instanceof ce9) {
                    ((ce9) c29Var.getParent()).getOnItemClickListener().d(RecyclerView.S(c29Var), c29Var);
                    return;
                } else {
                    c29Var.callOnClick();
                    return;
                }
            case 25:
                ((kdb) obj).f();
                return;
            case 26:
                int i3 = ProfileStoriesView.t0;
                ul.Y3((ProfileStoriesView) obj);
                return;
            case 27:
                try {
                    c49 c49Var = ((b49) obj).b;
                    if (c49Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) c49Var.getParent()).removeView(c49Var);
                    }
                    c49Var.R.run();
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 28:
                j49 j49Var = (j49) obj;
                j49Var.a = true;
                int i4 = uic.t0;
                int i5 = 0;
                boolean z2 = false;
                while (true) {
                    ArrayList arrayList2 = fma.u1;
                    if (i5 < arrayList2.size()) {
                        ema emaVar = (ema) arrayList2.get(i5);
                        if (!emaVar.c && SystemClock.elapsedRealtime() - emaVar.e >= 120000) {
                            emaVar.c = true;
                            ConnectionsManager.getInstance(i4).checkProxy(emaVar.a, new g49(emaVar, (byte) 1));
                            z2 = true;
                        }
                        i5++;
                    } else if (!z2) {
                        j49Var.a = false;
                        j49Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                break;
            default:
                b bVar = (b) obj;
                try {
                    fma.h = SystemClock.elapsedRealtime();
                    ol4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(ol4.c());
                    }
                    if (firebaseMessaging.d.s()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new zh4(firebaseMessaging, taskCompletionSource, (byte) 6));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new hb8(bVar, (byte) 14));
                    return;
                } catch (Throwable th) {
                    if4.g(th, true);
                    return;
                }
        }
    }
}
