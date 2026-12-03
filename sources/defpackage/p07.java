package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.LaunchActivity;
public final class p07 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final il8 b;
    public String c;
    public final jqf d;
    public final Bundle e;
    public final Bundle f;
    public vk0 g;
    public final se9 h;
    public final se9 i;
    public final se9 j;
    public boolean k;

    public p07(LaunchActivity launchActivity, il8 il8Var) {
        jqf jqfVar = new jqf((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = il8Var;
        v2f.f(il8Var.N());
        this.c = "";
        this.d = jqfVar;
        this.e = new Bundle();
        this.f = new Bundle();
        gs5 gs5Var = is5.b;
        se9 se9Var = se9.e;
        this.h = se9Var;
        this.i = se9Var;
        this.j = se9Var;
    }

    public final v07 a() {
        v2f.p(!this.k);
        this.k = true;
        Object obj = v07.c;
        int intValue = ((Integer) u17.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        vk0 vk0Var = this.g;
        if (vk0Var == null) {
            ld ldVar = new ld(context, (byte) 5);
            ldVar.b = (intValue << 1) - 1;
            i93 i93Var = new i93(ldVar);
            this.g = i93Var;
            vk0Var = i93Var;
        }
        vk0 ldVar2 = new ld(vk0Var, intValue, (byte) 14);
        this.g = ldVar2;
        if (i == 29) {
            AtomicReference atomicReference = l;
            es5 es5Var = (es5) atomicReference.get();
            if (es5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                es5 es5Var2 = new es5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(es5Var2);
                es5Var = es5Var2;
            }
            vk0 dm4Var = new dm4(ldVar2, es5Var, (byte) 26);
            this.g = dm4Var;
            ldVar2 = dm4Var;
        }
        this.g = new aj2(ldVar2, (byte) 12);
        return new v07(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
