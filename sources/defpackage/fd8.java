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
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class fd8 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerRunnable, vd, ly4, kmc, lwa, OnCompleteListener, mg3, pmc, bz4, Vector.TLDeserializer, ey9 {
    public final byte a;

    public fd8(byte b) {
        this.a = b;
    }

    public static void h() {
        throw new IllegalArgumentException();
    }

    public static void j(Object obj, Object obj2, String str) {
        throw new RuntimeException(str + obj + obj2);
    }

    @Override
    public final void a(int i) {
        ay9 ay9Var;
        if (i == 0) {
            ay9Var = ay9.P480;
        } else {
            ay9Var = ay9.P360;
        }
        isd.b.b(ay9Var);
    }

    @Override
    public final void c(Object obj, jy4 jy4Var, int[] iArr) {
        ArrayList arrayList;
        jg8 jg8Var = (jg8) obj;
        eq eqVar = jg8Var.e;
        if (!eqVar.q(jy4Var, new fg8(jg8Var, (byte) 1)) && jg8Var.d != null) {
            return;
        }
        byte b = jg8Var.E;
        if (b != 1 && b != 2 && b != 10 && jg8Var.F) {
            arrayList = (ArrayList) eqVar.d;
        } else {
            arrayList = (ArrayList) eqVar.e;
        }
        jg8Var.d = arrayList;
        FrameLayout frameLayout = jg8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ag9 ag9Var = jg8Var.r;
        if (ag9Var != null && ag9Var.getEmptyView() == null) {
            jg8Var.r.setEmptyView(jg8Var.x);
        }
        t82 t82Var = jg8Var.s;
        if (t82Var != null) {
            t82Var.f();
        }
        jg8Var.h = false;
    }

    @Override
    public final void d(x59 x59Var) {
        x59Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final void dispose(long j) {
        PeerConnectionFactory.lambda$dispose$12(j);
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return g9b.c1(false, fi6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return fi6.E(num2.intValue(), ',');
    }

    @Override
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final void k(int i) {
        doa.X0 = i;
        doa.x();
    }

    @Override
    public final Object n(Object obj) {
        Integer num = (Integer) obj;
        int i = dm9.f2;
        return 0;
    }

    @Override
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 2:
                deVar.dismiss();
                return;
            case 3:
                deVar.dismiss();
                return;
            case 4:
            case 8:
            case 9:
            default:
                deVar.dismiss();
                return;
            case 5:
                Drawable[] drawableArr = PhotoViewer.f9;
                return;
            case 6:
                deVar.dismiss();
                return;
            case 7:
                deVar.dismiss();
                return;
            case 10:
                RectF rectF = ProfileActivity.s7;
                deVar.dismiss();
                return;
            case 11:
                deVar.dismiss();
                return;
        }
    }

    @Override
    public final void onComplete(Task task) {
        doa.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (o21.a) {
                zf4.b("Failed to get regid");
            }
            doa.g = "__FIREBASE_FAILED__";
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

    public fd8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void p() {
    }
}
