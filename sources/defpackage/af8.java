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
public final class af8 implements ed, phc, yra, OnCompleteListener, xe3, uhc, bx4, Vector.TLDeserializer, NativeInstance.AudioLevelsCallback {
    public final byte a;

    public af8(byte b) {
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
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return m4b.b1(false, ue6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return ue6.E(num2.intValue(), ',');
    }

    @Override
    public final void i(o19 o19Var) {
        o19Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object j(Object obj) {
        Integer num = (Integer) obj;
        int i = hi9.b2;
        return 0;
    }

    @Override
    public final void l(int i) {
        wja.X0 = i;
        wja.x();
    }

    @Override
    public final void onComplete(Task task) {
        wja.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (r11.a) {
                zd4.b("Failed to get regid");
            }
            wja.g = "__FIREBASE_FAILED__";
            PushListenerController.sendRegistrationToServer(2, null);
            return;
        }
        String str = (String) task.getResult();
        if (!TextUtils.isEmpty(str)) {
            PushListenerController.sendRegistrationToServer(2, str);
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                return;
            case 1:
                hdVar.dismiss();
                return;
            case 2:
                hdVar.dismiss();
                return;
            case 3:
            case 4:
            case 7:
            default:
                hdVar.dismiss();
                return;
            case 5:
                RectF rectF = ProfileActivity.Z6;
                hdVar.dismiss();
                return;
            case 6:
                hdVar.dismiss();
                return;
            case 8:
                hdVar.dismiss();
                return;
        }
    }

    public af8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void n() {
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }
}
