package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import org.telegram.messenger.PushListenerController;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
public final class h58 implements lx7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, te, ax4, sjf, eqa, OnCompleteListener, lf3, xjf, qx4 {
    public final byte a;

    public h58(byte b) {
        this.a = b;
    }

    public static void d() {
        throw new IllegalArgumentException();
    }

    public static void e(Object obj, Object obj2, String str) {
        throw new RuntimeException(str + obj + obj2);
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        return qbg.b;
    }

    @Override
    public final void b(Object obj, yw4 yw4Var, int[] iArr) {
        ArrayList arrayList;
        ad8 ad8Var = (ad8) obj;
        sq sqVar = ad8Var.e;
        if (!sqVar.t(yw4Var, new wc8(ad8Var, (byte) 1)) && ad8Var.d != null) {
            return;
        }
        byte b = ad8Var.H;
        if (b != 1 && b != 2 && b != 10 && ad8Var.I) {
            arrayList = (ArrayList) sqVar.d;
        } else {
            arrayList = (ArrayList) sqVar.e;
        }
        ad8Var.d = arrayList;
        FrameLayout frameLayout = ad8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        rb9 rb9Var = ad8Var.r;
        if (rb9Var != null && rb9Var.getEmptyView() == null) {
            ad8Var.r.setEmptyView(ad8Var.x);
        }
        st stVar = ad8Var.s;
        if (stVar != null) {
            stVar.f();
        }
        ad8Var.h = false;
    }

    @Override
    public final Object call(long j) {
        Long lambda$getNativePeerConnectionFactory$13;
        lambda$getNativePeerConnectionFactory$13 = PeerConnectionFactory.lambda$getNativePeerConnectionFactory$13(j);
        return lambda$getNativePeerConnectionFactory$13;
    }

    @Override
    public final void dispose(long j) {
        switch (this.a) {
            case 2:
                PeerConnection.lambda$dispose$48(j);
                return;
            default:
                PeerConnectionFactory.lambda$dispose$12(j);
                return;
        }
    }

    @Override
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final void g(x19 x19Var) {
        x19Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return n2b.j1(false, rf6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return rf6.E(num2.intValue(), ',');
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = th9.i2;
        return 0;
    }

    @Override
    public final void m(int i) {
        oia.X0 = i;
        oia.z();
    }

    @Override
    public final void onComplete(Task task) {
        oia.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (n21.a) {
                qe4.b("Failed to get regid");
            }
            oia.g = "__FIREBASE_FAILED__";
            PushListenerController.sendRegistrationToServer(2, null);
            return;
        }
        String str = (String) task.getResult();
        if (!TextUtils.isEmpty(str)) {
            PushListenerController.sendRegistrationToServer(2, str);
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 6:
                bfVar.dismiss();
                return;
            case 7:
                bfVar.dismiss();
                return;
            case 8:
            case 12:
            case 13:
            default:
                bfVar.dismiss();
                return;
            case 9:
                Drawable[] drawableArr = PhotoViewer.m9;
                return;
            case 10:
                bfVar.dismiss();
                return;
            case 11:
                bfVar.dismiss();
                return;
            case 14:
                RectF rectF = ProfileActivity.o7;
                bfVar.dismiss();
                return;
            case 15:
                bfVar.dismiss();
                return;
        }
    }

    @Override
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public h58(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void p() {
    }
}
