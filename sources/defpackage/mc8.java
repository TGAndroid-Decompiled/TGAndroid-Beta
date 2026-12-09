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
public final class mc8 implements NativeLifecycleLock.NativePointerRunnable, vd, zx4, alc, jva, OnCompleteListener, ag3, flc, py4, Vector.TLDeserializer, hx9 {
    public final byte a;

    public mc8(byte b) {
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
        dx9 dx9Var;
        switch (this.a) {
            case 28:
                if (i == 0) {
                    dx9Var = dx9.P480;
                } else {
                    dx9Var = dx9.P360;
                }
                xqd.c.b(dx9Var);
                return;
            default:
                xqd.d.b(zw9.values()[i]);
                return;
        }
    }

    @Override
    public final void c(Object obj, xx4 xx4Var, int[] iArr) {
        ArrayList arrayList;
        qf8 qf8Var = (qf8) obj;
        dq dqVar = qf8Var.e;
        if (!dqVar.q(xx4Var, new mf8(qf8Var, (byte) 1)) && qf8Var.d != null) {
            return;
        }
        byte b = qf8Var.E;
        if (b != 1 && b != 2 && b != 10 && qf8Var.F) {
            arrayList = (ArrayList) dqVar.d;
        } else {
            arrayList = (ArrayList) dqVar.e;
        }
        qf8Var.d = arrayList;
        FrameLayout frameLayout = qf8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        hf9 hf9Var = qf8Var.r;
        if (hf9Var != null && hf9Var.getEmptyView() == null) {
            qf8Var.r.setEmptyView(qf8Var.x);
        }
        a40 a40Var = qf8Var.s;
        if (a40Var != null) {
            a40Var.f();
        }
        qf8Var.h = false;
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final void e(g59 g59Var) {
        g59Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return y7b.b1(false, kh6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return kh6.E(num2.intValue(), ',');
    }

    @Override
    public final Object h(Object obj) {
        Integer num = (Integer) obj;
        int i = il9.b2;
        return 0;
    }

    @Override
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final void k(int i) {
        bna.W0 = i;
        bna.x();
    }

    @Override
    public final void m(de deVar, int i) {
        switch (this.a) {
            case 1:
                deVar.dismiss();
                return;
            case 2:
                deVar.dismiss();
                return;
            case 3:
            case 7:
            case 8:
            default:
                deVar.dismiss();
                return;
            case 4:
                Drawable[] drawableArr = PhotoViewer.f9;
                return;
            case 5:
                deVar.dismiss();
                return;
            case 6:
                deVar.dismiss();
                return;
            case 9:
                RectF rectF = ProfileActivity.s7;
                deVar.dismiss();
                return;
            case 10:
                deVar.dismiss();
                return;
        }
    }

    @Override
    public final void onComplete(Task task) {
        bna.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (o21.a) {
                mf4.b("Failed to get regid");
            }
            bna.g = "__FIREBASE_FAILED__";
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

    public mc8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void n() {
    }
}
