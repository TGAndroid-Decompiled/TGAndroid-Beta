package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.webkit.PermissionRequest;
import java.util.Arrays;
public final class lw0 implements vv2 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public lw0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void accept(Object obj) {
        int b;
        byte b2 = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b2) {
            case 0:
                sw0 sw0Var = (sw0) obj4;
                PermissionRequest permissionRequest = (PermissionRequest) obj3;
                String[] strArr = (String[]) obj2;
                Boolean bool = (Boolean) obj;
                if (sw0Var.a != null) {
                    sw0Var.a = null;
                    if (bool.booleanValue()) {
                        lw0 lw0Var = new lw0(sw0Var, permissionRequest, strArr, (byte) 1);
                        boolean z = zw0.R0;
                        sw0Var.e.R.R(new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, lw0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                sw0 sw0Var2 = (sw0) obj4;
                PermissionRequest permissionRequest2 = (PermissionRequest) obj3;
                String[] strArr2 = (String[]) obj2;
                if (((Boolean) obj).booleanValue()) {
                    permissionRequest2.grant(new String[]{strArr2[0], strArr2[1]});
                    sw0Var2.e.R.U = true;
                    return;
                }
                permissionRequest2.deny();
                return;
            default:
                Path path = (Path) obj3;
                float[] fArr = (float[]) obj2;
                Canvas canvas = (Canvas) obj;
                qt8 qt8Var = ((tt8) obj4).e;
                View pressedChildView = qt8Var.getPressedChildView();
                if (pressedChildView == null) {
                    b = -1;
                } else {
                    b = qt8Var.U(pressedChildView).b();
                }
                path.rewind();
                Rect selectorRect = qt8Var.getSelectorRect();
                RectF rectF = bm.P;
                rectF.set(selectorRect.left, selectorRect.top, selectorRect.right, selectorRect.bottom);
                Arrays.fill(fArr, 0.0f);
                if (b == 0) {
                    Arrays.fill(fArr, 0, 4, bm.M(12.0f));
                }
                if (b == qt8Var.getAdapter().b() - 1) {
                    Arrays.fill(fArr, 4, 8, bm.M(12.0f));
                }
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.clipPath(path);
                return;
        }
    }
}
