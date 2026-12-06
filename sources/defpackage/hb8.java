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
public final class hb8 implements NativeLifecycleLock.NativePointerRunnable, td, vx4, gkc, mua, OnCompleteListener, wf3, lkc, ly4, Vector.TLDeserializer, lw9 {
    public final byte a;

    public hb8(byte b) {
        this.a = b;
    }

    public static void i() {
        throw new IllegalArgumentException();
    }

    public static void k(Object obj, Object obj2, String str) {
        throw new RuntimeException(str + obj + obj2);
    }

    @Override
    public final void a(int i) {
        hw9 hw9Var;
        switch (this.a) {
            case 28:
                if (i == 0) {
                    hw9Var = hw9.P480;
                } else {
                    hw9Var = hw9.P360;
                }
                eqd.c.b(hw9Var);
                return;
            default:
                eqd.d.b(dw9.values()[i]);
                return;
        }
    }

    @Override
    public final void b(Object obj, tx4 tx4Var, int[] iArr) {
        ArrayList arrayList;
        le8 le8Var = (le8) obj;
        wp wpVar = le8Var.e;
        if (!wpVar.q(tx4Var, new he8(le8Var, (byte) 1)) && le8Var.d != null) {
            return;
        }
        byte b = le8Var.E;
        if (b != 1 && b != 2 && b != 10 && le8Var.F) {
            arrayList = (ArrayList) wpVar.d;
        } else {
            arrayList = (ArrayList) wpVar.e;
        }
        le8Var.d = arrayList;
        FrameLayout frameLayout = le8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ce9 ce9Var = le8Var.r;
        if (ce9Var != null && ce9Var.getEmptyView() == null) {
            le8Var.r.setEmptyView(le8Var.x);
        }
        v30 v30Var = le8Var.s;
        if (v30Var != null) {
            v30Var.f();
        }
        le8Var.h = false;
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return c7b.b1(false, fg6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return fg6.E(num2.intValue(), ',');
    }

    @Override
    public final void g(v39 v39Var) {
        v39Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final void j(int i) {
        fma.W0 = i;
        fma.x();
    }

    @Override
    public final Object l(Object obj) {
        Integer num = (Integer) obj;
        int i = ok9.b2;
        return 0;
    }

    @Override
    public final void onComplete(Task task) {
        fma.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (j21.a) {
                if4.b("Failed to get regid");
            }
            fma.g = "__FIREBASE_FAILED__";
            PushListenerController.sendRegistrationToServer(2, null);
            return;
        }
        String str = (String) task.getResult();
        if (!TextUtils.isEmpty(str)) {
            PushListenerController.sendRegistrationToServer(2, str);
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        switch (this.a) {
            case 1:
                wdVar.dismiss();
                return;
            case 2:
                wdVar.dismiss();
                return;
            case 3:
            case 7:
            case 8:
            default:
                wdVar.dismiss();
                return;
            case 4:
                Drawable[] drawableArr = PhotoViewer.e9;
                return;
            case 5:
                wdVar.dismiss();
                return;
            case 6:
                wdVar.dismiss();
                return;
            case 9:
                RectF rectF = ProfileActivity.s7;
                wdVar.dismiss();
                return;
            case 10:
                wdVar.dismiss();
                return;
        }
    }

    @Override
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public hb8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void n() {
    }
}
