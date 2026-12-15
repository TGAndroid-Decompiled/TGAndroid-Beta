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
public final class t27 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final uo8 b;
    public String c;
    public final iuf d;
    public final Bundle e;
    public final Bundle f;
    public il0 g;
    public final fi9 h;
    public final fi9 i;
    public final fi9 j;
    public boolean k;

    public t27(LaunchActivity launchActivity, uo8 uo8Var) {
        iuf iufVar = new iuf((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = uo8Var;
        a7f.f(uo8Var.N());
        this.c = "";
        this.d = iufVar;
        this.e = new Bundle();
        this.f = new Bundle();
        uu5 uu5Var = wu5.b;
        fi9 fi9Var = fi9.e;
        this.h = fi9Var;
        this.i = fi9Var;
        this.j = fi9Var;
    }

    public final z27 a() {
        a7f.p(!this.k);
        this.k = true;
        Object obj = z27.c;
        int intValue = ((Integer) a47.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        il0 il0Var = this.g;
        if (il0Var == null) {
            qd qdVar = new qd(context, (byte) 5);
            qdVar.b = (intValue << 1) - 1;
            ea3 ea3Var = new ea3(qdVar);
            this.g = ea3Var;
            il0Var = ea3Var;
        }
        il0 qdVar2 = new qd(il0Var, intValue, (byte) 14);
        this.g = qdVar2;
        if (i == 29) {
            AtomicReference atomicReference = l;
            su5 su5Var = (su5) atomicReference.get();
            if (su5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                su5 su5Var2 = new su5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(su5Var2);
                su5Var = su5Var2;
            }
            il0 vt4Var = new vt4(qdVar2, su5Var, (byte) 29);
            this.g = vt4Var;
            qdVar2 = vt4Var;
        }
        this.g = new vj2(qdVar2, (byte) 11);
        return new z27(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
