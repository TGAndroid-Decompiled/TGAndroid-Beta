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
public final class h17 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final xm8 b;
    public String c;
    public final esf d;
    public final Bundle e;
    public final Bundle f;
    public cl0 g;
    public final ig9 h;
    public final ig9 i;
    public final ig9 j;
    public boolean k;

    public h17(LaunchActivity launchActivity, xm8 xm8Var) {
        esf esfVar = new esf((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = xm8Var;
        u4f.f(xm8Var.N());
        this.c = "";
        this.d = esfVar;
        this.e = new Bundle();
        this.f = new Bundle();
        ws5 ws5Var = ys5.b;
        ig9 ig9Var = ig9.e;
        this.h = ig9Var;
        this.i = ig9Var;
        this.j = ig9Var;
    }

    public final n17 a() {
        u4f.p(!this.k);
        this.k = true;
        Object obj = n17.c;
        int intValue = ((Integer) m27.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        cl0 cl0Var = this.g;
        if (cl0Var == null) {
            rd rdVar = new rd(context, (byte) 5);
            rdVar.b = (intValue << 1) - 1;
            n93 n93Var = new n93(rdVar);
            this.g = n93Var;
            cl0Var = n93Var;
        }
        cl0 rdVar2 = new rd(cl0Var, intValue, (byte) 14);
        this.g = rdVar2;
        if (i == 29) {
            AtomicReference atomicReference = l;
            us5 us5Var = (us5) atomicReference.get();
            if (us5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                us5 us5Var2 = new us5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(us5Var2);
                us5Var = us5Var2;
            }
            cl0 et4Var = new et4(rdVar2, us5Var, (byte) 29);
            this.g = et4Var;
            rdVar2 = et4Var;
        }
        this.g = new fj2(rdVar2, (byte) 11);
        return new n17(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
