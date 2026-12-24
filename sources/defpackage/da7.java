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
public final class da7 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final ex8 b;
    public String c;
    public final q6g d;
    public final Bundle e;
    public final Bundle f;
    public tm0 g;
    public final zq9 h;
    public final zq9 i;
    public final zq9 j;
    public boolean k;

    public da7(LaunchActivity launchActivity, ex8 ex8Var) {
        q6g q6gVar = new q6g((byte) 22);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = ex8Var;
        alf.f(ex8Var.N());
        this.c = "";
        this.d = q6gVar;
        this.e = new Bundle();
        this.f = new Bundle();
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        this.h = zq9Var;
        this.i = zq9Var;
        this.j = zq9Var;
    }

    public final ja7 a() {
        alf.q(!this.k);
        this.k = true;
        Object obj = ja7.c;
        int intValue = ((Integer) ib7.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        tm0 tm0Var = this.g;
        if (tm0Var == null) {
            u8g u8gVar = new u8g(context);
            u8gVar.a = (intValue << 1) - 1;
            oc3 oc3Var = new oc3(u8gVar);
            this.g = oc3Var;
            tm0Var = oc3Var;
        }
        tm0 reVar = new re(tm0Var, intValue, (byte) 13);
        this.g = reVar;
        if (i == 29) {
            AtomicReference atomicReference = l;
            y06 y06Var = (y06) atomicReference.get();
            if (y06Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                y06 y06Var2 = new y06(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(y06Var2);
                y06Var = y06Var2;
            }
            tm0 e6bVar = new e6b(reVar, y06Var, (byte) 0);
            this.g = e6bVar;
            reVar = e6bVar;
        }
        this.g = new bm2(reVar, (byte) 11);
        return new ja7(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
