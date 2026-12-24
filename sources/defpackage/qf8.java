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
public final class qf8 implements mo0, x78, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, we, v35, eyc, k6b, OnCompleteListener, fk3, jyc, l45 {
    public final byte a;

    public qf8(byte b) {
        this.a = b;
    }

    public static void d() {
        throw new IllegalArgumentException();
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        return rqd.b;
    }

    @Override
    public final void c(Object obj, t35 t35Var, int[] iArr) {
        ArrayList arrayList;
        ro8 ro8Var = (ro8) obj;
        fr frVar = ro8Var.e;
        if (!frVar.q(t35Var, new no8(ro8Var, (byte) 1)) && ro8Var.d != null) {
            return;
        }
        byte b = ro8Var.H;
        if (b != 1 && b != 2 && b != 10 && ro8Var.I) {
            arrayList = (ArrayList) frVar.d;
        } else {
            arrayList = (ArrayList) frVar.e;
        }
        ro8Var.d = arrayList;
        FrameLayout frameLayout = ro8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        uo9 uo9Var = ro8Var.r;
        if (uo9Var != null && uo9Var.getEmptyView() == null) {
            ro8Var.r.setEmptyView(ro8Var.x);
        }
        ta2 ta2Var = ro8Var.s;
        if (ta2Var != null) {
            ta2Var.f();
        }
        ro8Var.h = false;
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
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return djb.j1(false, xo6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return xo6.E(num2.intValue(), ',');
    }

    @Override
    public final void j(int i) {
        yxa.X0 = i;
        yxa.z();
    }

    @Override
    public final void k(ne9 ne9Var) {
        ne9Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object l(Object obj) {
        Integer num = (Integer) obj;
        int i = yu9.i2;
        return 0;
    }

    @Override
    public final int n(h8c h8cVar, boolean z) {
        Bitmap bitmap = zg9.a;
        return (((int) yz6.b(l5e.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override
    public final void onComplete(Task task) {
        yxa.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (g41.a) {
                tk4.b("Failed to get regid");
            }
            yxa.g = "__FIREBASE_FAILED__";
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
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 7:
                efVar.dismiss();
                return;
            case 8:
                efVar.dismiss();
                return;
            case 9:
            case 13:
            case 14:
            default:
                efVar.dismiss();
                return;
            case 10:
                Drawable[] drawableArr = PhotoViewer.i9;
                return;
            case 11:
                efVar.dismiss();
                return;
            case 12:
                efVar.dismiss();
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                efVar.dismiss();
                return;
            case 16:
                efVar.dismiss();
                return;
        }
    }

    public qf8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void o() {
    }
}
