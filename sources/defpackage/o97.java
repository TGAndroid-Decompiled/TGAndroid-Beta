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
public final class o97 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final ew8 b;
    public String c;
    public final h5g d;
    public final Bundle e;
    public final Bundle f;
    public tm0 g;
    public final zp9 h;
    public final zp9 i;
    public final zp9 j;
    public boolean k;

    public o97(LaunchActivity launchActivity, ew8 ew8Var) {
        h5g h5gVar = new h5g((byte) 22);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = ew8Var;
        tjf.f(ew8Var.N());
        this.c = "";
        this.d = h5gVar;
        this.e = new Bundle();
        this.f = new Bundle();
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        this.h = zp9Var;
        this.i = zp9Var;
        this.j = zp9Var;
    }

    public final u97 a() {
        tjf.q(!this.k);
        this.k = true;
        Object obj = u97.c;
        int intValue = ((Integer) ta7.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        tm0 tm0Var = this.g;
        if (tm0Var == null) {
            l7g l7gVar = new l7g(context);
            l7gVar.a = (intValue << 1) - 1;
            mc3 mc3Var = new mc3(l7gVar);
            this.g = mc3Var;
            tm0Var = mc3Var;
        }
        tm0 reVar = new re(tm0Var, intValue, (byte) 13);
        this.g = reVar;
        if (i == 29) {
            AtomicReference atomicReference = l;
            u06 u06Var = (u06) atomicReference.get();
            if (u06Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                u06 u06Var2 = new u06(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(u06Var2);
                u06Var = u06Var2;
            }
            tm0 f5bVar = new f5b(reVar, u06Var, (byte) 0);
            this.g = f5bVar;
            reVar = f5bVar;
        }
        this.g = new zl2(reVar, (byte) 11);
        return new u97(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
