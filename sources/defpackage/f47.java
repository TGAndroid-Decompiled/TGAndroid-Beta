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
public final class f47 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final hq8 b;
    public String c;
    public final fm5 d;
    public final Bundle e;
    public final Bundle f;
    public ul0 g;
    public final gj9 h;
    public final gj9 i;
    public final gj9 j;
    public boolean k;

    public f47(LaunchActivity launchActivity, hq8 hq8Var) {
        fm5 fm5Var = new fm5((byte) 23);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = hq8Var;
        wyh.f(hq8Var.N());
        this.c = "";
        this.d = fm5Var;
        this.e = new Bundle();
        this.f = new Bundle();
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        this.h = gj9Var;
        this.i = gj9Var;
        this.j = gj9Var;
    }

    public final l47 a() {
        wyh.q(!this.k);
        this.k = true;
        Object obj = l47.c;
        int intValue = ((Integer) l57.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        ul0 ul0Var = this.g;
        if (ul0Var == null) {
            cmi cmiVar = new cmi(context);
            cmiVar.a = (intValue << 1) - 1;
            k93 k93Var = new k93(cmiVar);
            this.g = k93Var;
            ul0Var = k93Var;
        }
        ul0 neVar = new ne(ul0Var, intValue, (byte) 14);
        this.g = neVar;
        if (i == 29) {
            AtomicReference atomicReference = l;
            cv5 cv5Var = (cv5) atomicReference.get();
            if (cv5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                cv5 cv5Var2 = new cv5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(cv5Var2);
                cv5Var = cv5Var2;
            }
            ul0 uk9Var = new uk9(neVar, cv5Var, false, (byte) 6);
            this.g = uk9Var;
            neVar = uk9Var;
        }
        this.g = new gj2(neVar, (byte) 12);
        return new l47(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
