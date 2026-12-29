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
public final class s98 implements t18, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, re, qz4, obf, wwa, OnCompleteListener, ch3, tbf, g05 {
    public final byte a;

    public s98(byte b) {
        this.a = b;
    }

    public static void d() {
        throw new IllegalArgumentException();
    }

    public static void e(Object obj, Object obj2, String str) {
        throw new RuntimeException(str + obj + obj2);
    }

    @Override
    public final void b(Object obj, oz4 oz4Var, int[] iArr) {
        ArrayList arrayList;
        wh8 wh8Var = (wh8) obj;
        qq qqVar = wh8Var.e;
        if (!qqVar.s(oz4Var, new sh8(wh8Var, (byte) 1)) && wh8Var.d != null) {
            return;
        }
        byte b = wh8Var.H;
        if (b != 1 && b != 2 && b != 10 && wh8Var.I) {
            arrayList = (ArrayList) qqVar.d;
        } else {
            arrayList = (ArrayList) qqVar.e;
        }
        wh8Var.d = arrayList;
        FrameLayout frameLayout = wh8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ch9 ch9Var = wh8Var.r;
        if (ch9Var != null && ch9Var.getEmptyView() == null) {
            wh8Var.r.setEmptyView(wh8Var.x);
        }
        n82 n82Var = wh8Var.s;
        if (n82Var != null) {
            n82Var.f();
        }
        wh8Var.h = false;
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
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final void g(f79 f79Var) {
        f79Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return l9b.j1(false, fj6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return fj6.E(num2.intValue(), ',');
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = gn9.i2;
        return 0;
    }

    @Override
    public final void m(int i) {
        apa.X0 = i;
        apa.z();
    }

    @Override
    public final void onComplete(Task task) {
        apa.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (z21.a) {
                ug4.b("Failed to get regid");
            }
            apa.g = "__FIREBASE_FAILED__";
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

    @Override
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 6:
                zeVar.dismiss();
                return;
            case 7:
                zeVar.dismiss();
                return;
            case 8:
            case 12:
            case 13:
            default:
                zeVar.dismiss();
                return;
            case 9:
                Drawable[] drawableArr = PhotoViewer.m9;
                return;
            case 10:
                zeVar.dismiss();
                return;
            case 11:
                zeVar.dismiss();
                return;
            case 14:
                RectF rectF = ProfileActivity.o7;
                zeVar.dismiss();
                return;
            case 15:
                zeVar.dismiss();
                return;
        }
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        return b4g.b;
    }

    public s98(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void o() {
    }
}
