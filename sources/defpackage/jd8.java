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
public final class jd8 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerRunnable, vd, oy4, tmc, pwa, OnCompleteListener, mg3, ymc, ez4, Vector.TLDeserializer, iy9 {
    public final byte a;

    public jd8(byte b) {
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
        ey9 ey9Var;
        if (i == 0) {
            ey9Var = ey9.P480;
        } else {
            ey9Var = ey9.P360;
        }
        usd.b.b(ey9Var);
    }

    @Override
    public final void c(Object obj, my4 my4Var, int[] iArr) {
        ArrayList arrayList;
        ng8 ng8Var = (ng8) obj;
        eq eqVar = ng8Var.e;
        if (!eqVar.q(my4Var, new jg8(ng8Var, (byte) 1)) && ng8Var.d != null) {
            return;
        }
        byte b = ng8Var.E;
        if (b != 1 && b != 2 && b != 10 && ng8Var.F) {
            arrayList = (ArrayList) eqVar.d;
        } else {
            arrayList = (ArrayList) eqVar.e;
        }
        ng8Var.d = arrayList;
        FrameLayout frameLayout = ng8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        eg9 eg9Var = ng8Var.r;
        if (eg9Var != null && eg9Var.getEmptyView() == null) {
            ng8Var.r.setEmptyView(ng8Var.x);
        }
        t82 t82Var = ng8Var.s;
        if (t82Var != null) {
            t82Var.f();
        }
        ng8Var.h = false;
    }

    @Override
    public final void d(b69 b69Var) {
        b69Var.get().getClass();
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
            return k9b.c1(false, ii6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return ii6.E(num2.intValue(), ',');
    }

    @Override
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final void k(int i) {
        hoa.X0 = i;
        hoa.x();
    }

    @Override
    public final Object n(Object obj) {
        Integer num = (Integer) obj;
        int i = hm9.f2;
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
        hoa.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (o21.a) {
                cg4.b("Failed to get regid");
            }
            hoa.g = "__FIREBASE_FAILED__";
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

    public jd8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void p() {
    }
}
