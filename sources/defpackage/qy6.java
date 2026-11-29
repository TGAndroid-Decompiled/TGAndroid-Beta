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
public final class qy6 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final oi8 b;
    public String c;
    public final bnf d;
    public final Bundle e;
    public final Bundle f;
    public xk0 g;
    public final bc9 h;
    public final bc9 i;
    public final bc9 j;
    public boolean k;

    public qy6(LaunchActivity launchActivity, oi8 oi8Var) {
        bnf bnfVar = new bnf((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = oi8Var;
        kze.f(oi8Var.N());
        this.c = "";
        this.d = bnfVar;
        this.e = new Bundle();
        this.f = new Bundle();
        iq5 iq5Var = kq5.b;
        bc9 bc9Var = bc9.e;
        this.h = bc9Var;
        this.i = bc9Var;
        this.j = bc9Var;
    }

    public final wy6 a() {
        kze.p(!this.k);
        this.k = true;
        Object obj = wy6.c;
        int intValue = ((Integer) vz6.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        xk0 xk0Var = this.g;
        if (xk0Var == null) {
            ee eeVar = new ee(context, (byte) 5);
            eeVar.b = (intValue << 1) - 1;
            r83 r83Var = new r83(eeVar);
            this.g = r83Var;
            xk0Var = r83Var;
        }
        xk0 eeVar2 = new ee(xk0Var, intValue, (byte) 15);
        this.g = eeVar2;
        if (i == 29) {
            AtomicReference atomicReference = l;
            gq5 gq5Var = (gq5) atomicReference.get();
            if (gq5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                gq5 gq5Var2 = new gq5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(gq5Var2);
                gq5Var = gq5Var2;
            }
            xk0 pk4Var = new pk4(eeVar2, gq5Var, (byte) 26);
            this.g = pk4Var;
            eeVar2 = pk4Var;
        }
        this.g = new nz6(eeVar2, (byte) 11);
        return new wy6(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
