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
public final class dc8 implements NativeLifecycleLock.NativePointerRunnable, ud, xx4, rkc, dva, OnCompleteListener, zf3, wkc, ny4, Vector.TLDeserializer, yw9 {
    public final byte a;

    public dc8(byte b) {
        this.a = b;
    }

    public static void i() {
        throw new IllegalArgumentException();
    }

    public static void l(Object obj, Object obj2, String str) {
        throw new RuntimeException(str + obj + obj2);
    }

    @Override
    public final void a(int i) {
        uw9 uw9Var;
        switch (this.a) {
            case 28:
                if (i == 0) {
                    uw9Var = uw9.P480;
                } else {
                    uw9Var = uw9.P360;
                }
                qqd.b.b(uw9Var);
                return;
            default:
                qqd.c.b(qw9.values()[i]);
                return;
        }
    }

    @Override
    public final void c(Object obj, vx4 vx4Var, int[] iArr) {
        ArrayList arrayList;
        hf8 hf8Var = (hf8) obj;
        dq dqVar = hf8Var.e;
        if (!dqVar.q(vx4Var, new df8(hf8Var, (byte) 1)) && hf8Var.d != null) {
            return;
        }
        byte b = hf8Var.E;
        if (b != 1 && b != 2 && b != 10 && hf8Var.F) {
            arrayList = (ArrayList) dqVar.d;
        } else {
            arrayList = (ArrayList) dqVar.e;
        }
        hf8Var.d = arrayList;
        FrameLayout frameLayout = hf8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ye9 ye9Var = hf8Var.r;
        if (ye9Var != null && ye9Var.getEmptyView() == null) {
            hf8Var.r.setEmptyView(hf8Var.x);
        }
        t82 t82Var = hf8Var.s;
        if (t82Var != null) {
            t82Var.f();
        }
        hf8Var.h = false;
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final void e(v49 v49Var) {
        v49Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return t7b.c1(false, jh6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return jh6.E(num2.intValue(), ',');
    }

    @Override
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final Object j(Object obj) {
        Integer num = (Integer) obj;
        int i = al9.b2;
        return 0;
    }

    @Override
    public final void k(int i) {
        uma.W0 = i;
        uma.x();
    }

    @Override
    public final void onComplete(Task task) {
        uma.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (o21.a) {
                lf4.b("Failed to get regid");
            }
            uma.g = "__FIREBASE_FAILED__";
            PushListenerController.sendRegistrationToServer(2, null);
            return;
        }
        String str = (String) task.getResult();
        if (!TextUtils.isEmpty(str)) {
            PushListenerController.sendRegistrationToServer(2, str);
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        switch (this.a) {
            case 1:
                ceVar.dismiss();
                return;
            case 2:
                ceVar.dismiss();
                return;
            case 3:
            case 7:
            case 8:
            default:
                ceVar.dismiss();
                return;
            case 4:
                Drawable[] drawableArr = PhotoViewer.f9;
                return;
            case 5:
                ceVar.dismiss();
                return;
            case 6:
                ceVar.dismiss();
                return;
            case 9:
                RectF rectF = ProfileActivity.s7;
                ceVar.dismiss();
                return;
            case 10:
                ceVar.dismiss();
                return;
        }
    }

    @Override
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public dc8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void n() {
    }
}
