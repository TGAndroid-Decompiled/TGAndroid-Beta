package defpackage;

import android.graphics.Bitmap;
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
public final class q78 implements mn0, c08, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, re, pz4, x7f, bva, OnCompleteListener, bh3, c8f, f05 {
    public final byte a;

    public q78(byte b) {
        this.a = b;
    }

    public static void d() {
        throw new IllegalArgumentException();
    }

    @Override
    public final void a(Object obj, nz4 nz4Var, int[] iArr) {
        ArrayList arrayList;
        eg8 eg8Var = (eg8) obj;
        qq qqVar = eg8Var.e;
        if (!qqVar.s(nz4Var, new ag8(eg8Var, (byte) 1)) && eg8Var.d != null) {
            return;
        }
        byte b = eg8Var.H;
        if (b != 1 && b != 2 && b != 10 && eg8Var.I) {
            arrayList = (ArrayList) qqVar.d;
        } else {
            arrayList = (ArrayList) qqVar.e;
        }
        eg8Var.d = arrayList;
        FrameLayout frameLayout = eg8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        kf9 kf9Var = eg8Var.r;
        if (kf9Var != null && kf9Var.getEmptyView() == null) {
            eg8Var.r.setEmptyView(eg8Var.x);
        }
        m82 m82Var = eg8Var.s;
        if (m82Var != null) {
            m82Var.f();
        }
        eg8Var.h = false;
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
            case 3:
                PeerConnection.lambda$dispose$48(j);
                return;
            default:
                PeerConnectionFactory.lambda$dispose$12(j);
                return;
        }
    }

    @Override
    public final int e(wie wieVar, boolean z) {
        Bitmap bitmap = u79.a;
        return (((int) ss6.d(dfg.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final void g(n59 n59Var) {
        n59Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return s7b.j1(false, ki6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return ki6.E(num2.intValue(), ',');
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = nl9.i2;
        return 0;
    }

    @Override
    public final void m(int i) {
        fna.X0 = i;
        fna.z();
    }

    @Override
    public final void onComplete(Task task) {
        fna.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (y21.a) {
                tg4.b("Failed to get regid");
            }
            fna.g = "__FIREBASE_FAILED__";
            PushListenerController.sendRegistrationToServer(2, null);
            return;
        }
        String str = (String) task.getResult();
        if (!TextUtils.isEmpty(str)) {
            PushListenerController.sendRegistrationToServer(2, str);
        }
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        return g0g.b;
    }

    @Override
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    @Override
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 7:
                zeVar.dismiss();
                return;
            case 8:
                zeVar.dismiss();
                return;
            case 9:
            case 13:
            case 14:
            default:
                zeVar.dismiss();
                return;
            case 10:
                Drawable[] drawableArr = PhotoViewer.i9;
                return;
            case 11:
                zeVar.dismiss();
                return;
            case 12:
                zeVar.dismiss();
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                zeVar.dismiss();
                return;
            case 16:
                zeVar.dismiss();
                return;
        }
    }

    public q78(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void o() {
    }
}
