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
public final class ld8 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerRunnable, vd, qy4, wmc, rwa, OnCompleteListener, mg3, bnc, gz4, Vector.TLDeserializer, ky9 {
    public final byte a;

    public ld8(byte b) {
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
        gy9 gy9Var;
        if (i == 0) {
            gy9Var = gy9.P480;
        } else {
            gy9Var = gy9.P360;
        }
        wsd.b.b(gy9Var);
    }

    @Override
    public final void c(Object obj, oy4 oy4Var, int[] iArr) {
        ArrayList arrayList;
        pg8 pg8Var = (pg8) obj;
        eq eqVar = pg8Var.e;
        if (!eqVar.q(oy4Var, new lg8(pg8Var, (byte) 1)) && pg8Var.d != null) {
            return;
        }
        byte b = pg8Var.E;
        if (b != 1 && b != 2 && b != 10 && pg8Var.F) {
            arrayList = (ArrayList) eqVar.d;
        } else {
            arrayList = (ArrayList) eqVar.e;
        }
        pg8Var.d = arrayList;
        FrameLayout frameLayout = pg8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        gg9 gg9Var = pg8Var.r;
        if (gg9Var != null && gg9Var.getEmptyView() == null) {
            pg8Var.r.setEmptyView(pg8Var.x);
        }
        t82 t82Var = pg8Var.s;
        if (t82Var != null) {
            t82Var.f();
        }
        pg8Var.h = false;
    }

    @Override
    public final void d(d69 d69Var) {
        d69Var.get().getClass();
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
            return m9b.c1(false, ki6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return ki6.E(num2.intValue(), ',');
    }

    @Override
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final void k(int i) {
        joa.X0 = i;
        joa.x();
    }

    @Override
    public final Object n(Object obj) {
        Integer num = (Integer) obj;
        int i = jm9.f2;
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
        joa.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (o21.a) {
                cg4.b("Failed to get regid");
            }
            joa.g = "__FIREBASE_FAILED__";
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

    public ld8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void p() {
    }
}
