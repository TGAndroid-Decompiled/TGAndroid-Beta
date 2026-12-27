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
public final class lf8 implements io0, s78, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, ve, q35, khe, d6b, OnCompleteListener, wj3, phe, g45 {
    public final byte a;

    public lf8(byte b) {
        this.a = b;
    }

    public static void d() {
        throw new IllegalArgumentException();
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        return w9f.b;
    }

    @Override
    public final void c(Object obj, o35 o35Var, int[] iArr) {
        ArrayList arrayList;
        no8 no8Var = (no8) obj;
        dr drVar = no8Var.e;
        if (!drVar.q(o35Var, new jo8(no8Var, (byte) 1)) && no8Var.d != null) {
            return;
        }
        byte b = no8Var.H;
        if (b != 1 && b != 2 && b != 10 && no8Var.I) {
            arrayList = (ArrayList) drVar.d;
        } else {
            arrayList = (ArrayList) drVar.e;
        }
        no8Var.d = arrayList;
        FrameLayout frameLayout = no8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        oo9 oo9Var = no8Var.r;
        if (oo9Var != null && oo9Var.getEmptyView() == null) {
            no8Var.r.setEmptyView(no8Var.x);
        }
        ma2 ma2Var = no8Var.s;
        if (ma2Var != null) {
            ma2Var.f();
        }
        no8Var.h = false;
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
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final int f(krd krdVar, boolean z) {
        Bitmap bitmap = ug9.a;
        return (((int) qz6.c(wof.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override
    public final void g(ke9 ke9Var) {
        ke9Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return wib.j1(false, qo6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return qo6.E(num2.intValue(), ',');
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = tu9.i2;
        return 0;
    }

    @Override
    public final void m(int i) {
        pxa.X0 = i;
        pxa.z();
    }

    @Override
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 7:
                dfVar.dismiss();
                return;
            case 8:
                dfVar.dismiss();
                return;
            case 9:
            case 13:
            case 14:
            default:
                dfVar.dismiss();
                return;
            case 10:
                Drawable[] drawableArr = PhotoViewer.i9;
                return;
            case 11:
                dfVar.dismiss();
                return;
            case 12:
                dfVar.dismiss();
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                dfVar.dismiss();
                return;
            case 16:
                dfVar.dismiss();
                return;
        }
    }

    @Override
    public final void onComplete(Task task) {
        pxa.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (a41.a) {
                mk4.b("Failed to get regid");
            }
            pxa.g = "__FIREBASE_FAILED__";
            PushListenerController.sendRegistrationToServer(2, null);
            return;
        }
        String str = (String) task.getResult();
        if (!TextUtils.isEmpty(str)) {
            PushListenerController.sendRegistrationToServer(2, str);
        }
    }

    @Override
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public lf8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void p() {
    }
}
