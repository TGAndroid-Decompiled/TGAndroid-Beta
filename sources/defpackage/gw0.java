package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.webkit.PermissionRequest;
import java.util.Arrays;
public final class gw0 implements pv2 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public gw0(Object obj, Object obj2, Object obj3, byte b) {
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
                nw0 nw0Var = (nw0) obj4;
                PermissionRequest permissionRequest = (PermissionRequest) obj3;
                String[] strArr = (String[]) obj2;
                Boolean bool = (Boolean) obj;
                if (nw0Var.a != null) {
                    nw0Var.a = null;
                    if (bool.booleanValue()) {
                        gw0 gw0Var = new gw0(nw0Var, permissionRequest, strArr, (byte) 1);
                        boolean z = uw0.R0;
                        nw0Var.e.R.R(new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, gw0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                nw0 nw0Var2 = (nw0) obj4;
                PermissionRequest permissionRequest2 = (PermissionRequest) obj3;
                String[] strArr2 = (String[]) obj2;
                if (((Boolean) obj).booleanValue()) {
                    permissionRequest2.grant(new String[]{strArr2[0], strArr2[1]});
                    nw0Var2.e.R.U = true;
                    return;
                }
                permissionRequest2.deny();
                return;
            default:
                Path path = (Path) obj3;
                float[] fArr = (float[]) obj2;
                Canvas canvas = (Canvas) obj;
                ls8 ls8Var = ((os8) obj4).e;
                View pressedChildView = ls8Var.getPressedChildView();
                if (pressedChildView == null) {
                    b = -1;
                } else {
                    b = ls8Var.U(pressedChildView).b();
                }
                path.rewind();
                Rect selectorRect = ls8Var.getSelectorRect();
                RectF rectF = ul.P;
                rectF.set(selectorRect.left, selectorRect.top, selectorRect.right, selectorRect.bottom);
                Arrays.fill(fArr, 0.0f);
                if (b == 0) {
                    Arrays.fill(fArr, 0, 4, ul.M(12.0f));
                }
                if (b == ls8Var.getAdapter().b() - 1) {
                    Arrays.fill(fArr, 4, 8, ul.M(12.0f));
                }
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.clipPath(path);
                return;
        }
    }
}
