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
public final class ab8 implements NativeLifecycleLock.NativePointerRunnable, nd, px4, zjc, dua, OnCompleteListener, qf3, ekc, fy4, Vector.TLDeserializer, aw9 {
    public final byte a;

    public ab8(byte b) {
        this.a = b;
    }

    public static void i() {
        throw new IllegalArgumentException();
    }

    public static void j(Object obj, Object obj2, String str) {
        throw new RuntimeException(str + obj + obj2);
    }

    @Override
    public final void a(int i) {
        wv9 wv9Var;
        if (i == 0) {
            wv9Var = wv9.P480;
        } else {
            wv9Var = wv9.P360;
        }
        aqd.d.b(wv9Var);
    }

    @Override
    public final void b(Object obj, nx4 nx4Var, int[] iArr) {
        ArrayList arrayList;
        ee8 ee8Var = (ee8) obj;
        rp rpVar = ee8Var.e;
        if (!rpVar.q(nx4Var, new ae8(ee8Var, (byte) 1)) && ee8Var.d != null) {
            return;
        }
        byte b = ee8Var.E;
        if (b != 1 && b != 2 && b != 10 && ee8Var.F) {
            arrayList = (ArrayList) rpVar.d;
        } else {
            arrayList = (ArrayList) rpVar.e;
        }
        ee8Var.d = arrayList;
        FrameLayout frameLayout = ee8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        td9 td9Var = ee8Var.r;
        if (td9Var != null && td9Var.getEmptyView() == null) {
            ee8Var.r.setEmptyView(ee8Var.x);
        }
        q30 q30Var = ee8Var.s;
        if (q30Var != null) {
            q30Var.f();
        }
        ee8Var.h = false;
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return t6b.b1(false, ag6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return ag6.E(num2.intValue(), ',');
    }

    @Override
    public final void h(m39 m39Var) {
        m39Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final void l(int i) {
        tla.W0 = i;
        tla.x();
    }

    @Override
    public final Object m(Object obj) {
        Integer num = (Integer) obj;
        int i = dk9.b2;
        return 0;
    }

    @Override
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 1:
                qdVar.dismiss();
                return;
            case 2:
                qdVar.dismiss();
                return;
            case 3:
            case 7:
            case 8:
            case 11:
            default:
                qdVar.dismiss();
                return;
            case 4:
                Drawable[] drawableArr = PhotoViewer.e9;
                return;
            case 5:
                qdVar.dismiss();
                return;
            case 6:
                qdVar.dismiss();
                return;
            case 9:
                RectF rectF = ProfileActivity.a7;
                qdVar.dismiss();
                return;
            case 10:
                qdVar.dismiss();
                return;
            case 12:
                qdVar.dismiss();
                return;
        }
    }

    @Override
    public final void onComplete(Task task) {
        tla.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (e21.a) {
                ef4.b("Failed to get regid");
            }
            tla.g = "__FIREBASE_FAILED__";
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

    public ab8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void p() {
    }
}
