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
public final class ce8 implements mn0, i68, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, wd, r25, svc, n4b, OnCompleteListener, aj3, xvc, h35 {
    public final byte a;

    public ce8(byte b) {
        this.a = b;
    }

    public static void d() {
        throw new IllegalArgumentException();
    }

    @Override
    public final cod J0(View view, cod codVar) {
        return cod.b;
    }

    @Override
    public final void c(Object obj, p25 p25Var, int[] iArr) {
        ArrayList arrayList;
        fn8 fn8Var = (fn8) obj;
        fq fqVar = fn8Var.e;
        if (!fqVar.q(p25Var, new bn8(fn8Var, (byte) 1)) && fn8Var.d != null) {
            return;
        }
        byte b = fn8Var.H;
        if (b != 1 && b != 2 && b != 10 && fn8Var.I) {
            arrayList = (ArrayList) fqVar.d;
        } else {
            arrayList = (ArrayList) fqVar.e;
        }
        fn8Var.d = arrayList;
        FrameLayout frameLayout = fn8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        bn9 bn9Var = fn8Var.r;
        if (bn9Var != null && bn9Var.getEmptyView() == null) {
            fn8Var.r.setEmptyView(fn8Var.x);
        }
        w92 w92Var = fn8Var.s;
        if (w92Var != null) {
            w92Var.f();
        }
        fn8Var.h = false;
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
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final void g(vc9 vc9Var) {
        vc9Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return fhb.j1(false, on6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return on6.E(num2.intValue(), ',');
    }

    @Override
    public final Object m(Object obj) {
        Integer num = (Integer) obj;
        int i = ht9.i2;
        return 0;
    }

    @Override
    public final void n(int i) {
        hwa.X0 = i;
        hwa.x();
    }

    @Override
    public final int o(f6c f6cVar, boolean z) {
        Bitmap bitmap = ff9.a;
        return (((int) ny6.b(w2e.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override
    public final void onComplete(Task task) {
        hwa.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (g31.a) {
                pj4.b("Failed to get regid");
            }
            hwa.g = "__FIREBASE_FAILED__";
            PushListenerController.sendRegistrationToServer(2, null);
            return;
        }
        String str = (String) task.getResult();
        if (!TextUtils.isEmpty(str)) {
            PushListenerController.sendRegistrationToServer(2, str);
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 7:
                eeVar.dismiss();
                return;
            case 8:
                eeVar.dismiss();
                return;
            case 9:
            case 13:
            case 14:
            default:
                eeVar.dismiss();
                return;
            case 10:
                Drawable[] drawableArr = PhotoViewer.i9;
                return;
            case 11:
                eeVar.dismiss();
                return;
            case 12:
                eeVar.dismiss();
                return;
            case 15:
                RectF rectF = ProfileActivity.v7;
                eeVar.dismiss();
                return;
            case 16:
                eeVar.dismiss();
                return;
        }
    }

    @Override
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public ce8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void q() {
    }
}
