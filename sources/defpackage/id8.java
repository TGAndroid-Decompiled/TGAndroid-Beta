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
public final class id8 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerRunnable, vd, ny4, rmc, owa, OnCompleteListener, mg3, wmc, dz4, Vector.TLDeserializer, hy9 {
    public final byte a;

    public id8(byte b) {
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
        dy9 dy9Var;
        if (i == 0) {
            dy9Var = dy9.P480;
        } else {
            dy9Var = dy9.P360;
        }
        ssd.b.b(dy9Var);
    }

    @Override
    public final void c(Object obj, ly4 ly4Var, int[] iArr) {
        ArrayList arrayList;
        mg8 mg8Var = (mg8) obj;
        eq eqVar = mg8Var.e;
        if (!eqVar.q(ly4Var, new ig8(mg8Var, (byte) 1)) && mg8Var.d != null) {
            return;
        }
        byte b = mg8Var.E;
        if (b != 1 && b != 2 && b != 10 && mg8Var.F) {
            arrayList = (ArrayList) eqVar.d;
        } else {
            arrayList = (ArrayList) eqVar.e;
        }
        mg8Var.d = arrayList;
        FrameLayout frameLayout = mg8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        dg9 dg9Var = mg8Var.r;
        if (dg9Var != null && dg9Var.getEmptyView() == null) {
            mg8Var.r.setEmptyView(mg8Var.x);
        }
        t82 t82Var = mg8Var.s;
        if (t82Var != null) {
            t82Var.f();
        }
        mg8Var.h = false;
    }

    @Override
    public final void d(a69 a69Var) {
        a69Var.get().getClass();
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
            return j9b.c1(false, hi6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return hi6.E(num2.intValue(), ',');
    }

    @Override
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final void k(int i) {
        goa.X0 = i;
        goa.x();
    }

    @Override
    public final Object n(Object obj) {
        Integer num = (Integer) obj;
        int i = gm9.f2;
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
        goa.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (o21.a) {
                bg4.b("Failed to get regid");
            }
            goa.g = "__FIREBASE_FAILED__";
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

    public id8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void p() {
    }
}
