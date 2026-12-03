package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.webkit.PermissionRequest;
import java.util.Arrays;
public final class bw0 implements mv2 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public bw0(Object obj, Object obj2, Object obj3, byte b) {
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
                iw0 iw0Var = (iw0) obj4;
                PermissionRequest permissionRequest = (PermissionRequest) obj3;
                String[] strArr = (String[]) obj2;
                Boolean bool = (Boolean) obj;
                if (iw0Var.a != null) {
                    iw0Var.a = null;
                    if (bool.booleanValue()) {
                        bw0 bw0Var = new bw0(iw0Var, permissionRequest, strArr, (byte) 1);
                        boolean z = pw0.R0;
                        iw0Var.e.R.R(new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, bw0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                iw0 iw0Var2 = (iw0) obj4;
                PermissionRequest permissionRequest2 = (PermissionRequest) obj3;
                String[] strArr2 = (String[]) obj2;
                if (((Boolean) obj).booleanValue()) {
                    permissionRequest2.grant(new String[]{strArr2[0], strArr2[1]});
                    iw0Var2.e.R.U = true;
                    return;
                }
                permissionRequest2.deny();
                return;
            default:
                Path path = (Path) obj3;
                float[] fArr = (float[]) obj2;
                Canvas canvas = (Canvas) obj;
                vq8 vq8Var = ((yq8) obj4).e;
                View pressedChildView = vq8Var.getPressedChildView();
                if (pressedChildView == null) {
                    b = -1;
                } else {
                    b = vq8Var.U(pressedChildView).b();
                }
                path.rewind();
                Rect selectorRect = vq8Var.getSelectorRect();
                RectF rectF = pl.P;
                rectF.set(selectorRect.left, selectorRect.top, selectorRect.right, selectorRect.bottom);
                Arrays.fill(fArr, 0.0f);
                if (b == 0) {
                    Arrays.fill(fArr, 0, 4, pl.M(12.0f));
                }
                if (b == vq8Var.getAdapter().b() - 1) {
                    Arrays.fill(fArr, 4, 8, pl.M(12.0f));
                }
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.clipPath(path);
                return;
        }
    }
}
