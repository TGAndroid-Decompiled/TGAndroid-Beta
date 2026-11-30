package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class vd8 implements fd, hgc, tqa, OnCompleteListener, ce3, mgc, fw4, Vector.TLDeserializer, NativeInstance.AudioLevelsCallback {
    public final byte a;

    public vd8(byte b) {
        this.a = b;
    }

    public static void d() {
        throw new IllegalArgumentException();
    }

    public static void f(Object obj, Object obj2, String str) {
        throw new RuntimeException(str + obj + obj2);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return h3b.a1(false, xd6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return xd6.E(num2.intValue(), ',');
    }

    @Override
    public final void i(k09 k09Var) {
        k09Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = dh9.f2;
        return 0;
    }

    @Override
    public final void l(int i) {
        qia.X0 = i;
        qia.x();
    }

    @Override
    public final void onComplete(Task task) {
        qia.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (g11.a) {
                ed4.b("Failed to get regid");
            }
            qia.g = "__FIREBASE_FAILED__";
            PushListenerController.sendRegistrationToServer(2, null);
            return;
        }
        String str = (String) task.getResult();
        if (!TextUtils.isEmpty(str)) {
            PushListenerController.sendRegistrationToServer(2, str);
        }
    }

    @Override
    public final void u(id idVar, int i) {
        switch (this.a) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                return;
            case 1:
                idVar.dismiss();
                return;
            case 2:
                idVar.dismiss();
                return;
            case 3:
            case 4:
            case 7:
            default:
                idVar.dismiss();
                return;
            case 5:
                RectF rectF = ProfileActivity.Z6;
                idVar.dismiss();
                return;
            case 6:
                idVar.dismiss();
                return;
            case 8:
                idVar.dismiss();
                return;
        }
    }

    public vd8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void o() {
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }
}
