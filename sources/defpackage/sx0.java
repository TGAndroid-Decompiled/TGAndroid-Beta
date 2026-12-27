package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.webkit.PermissionRequest;
import java.util.Arrays;
public final class sx0 implements gy2 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public sx0(Object obj, Object obj2, Object obj3, byte b) {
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
                zx0 zx0Var = (zx0) obj4;
                PermissionRequest permissionRequest = (PermissionRequest) obj3;
                String[] strArr = (String[]) obj2;
                Boolean bool = (Boolean) obj;
                if (zx0Var.a != null) {
                    zx0Var.a = null;
                    if (bool.booleanValue()) {
                        sx0 sx0Var = new sx0(zx0Var, permissionRequest, strArr, (byte) 1);
                        boolean z = hy0.U0;
                        zx0Var.e.U.R(new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, sx0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                zx0 zx0Var2 = (zx0) obj4;
                PermissionRequest permissionRequest2 = (PermissionRequest) obj3;
                String[] strArr2 = (String[]) obj2;
                if (((Boolean) obj).booleanValue()) {
                    permissionRequest2.grant(new String[]{strArr2[0], strArr2[1]});
                    zx0Var2.e.U.a0 = true;
                    return;
                }
                permissionRequest2.deny();
                return;
            default:
                Path path = (Path) obj3;
                float[] fArr = (float[]) obj2;
                Canvas canvas = (Canvas) obj;
                o29 o29Var = ((r29) obj4).e;
                View pressedChildView = o29Var.getPressedChildView();
                if (pressedChildView == null) {
                    b = -1;
                } else {
                    b = o29Var.W(pressedChildView).b();
                }
                path.rewind();
                Rect selectorRect = o29Var.getSelectorRect();
                RectF rectF = an.P;
                rectF.set(selectorRect.left, selectorRect.top, selectorRect.right, selectorRect.bottom);
                Arrays.fill(fArr, 0.0f);
                if (b == 0) {
                    Arrays.fill(fArr, 0, 4, an.M(12.0f));
                }
                if (b == o29Var.getAdapter().b() - 1) {
                    Arrays.fill(fArr, 4, 8, an.M(12.0f));
                }
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.clipPath(path);
                return;
        }
    }
}
