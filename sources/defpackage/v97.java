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
public final class v97 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final zw8 b;
    public String c;
    public final wph d;
    public final Bundle e;
    public final Bundle f;
    public qm0 g;
    public final tq9 h;
    public final tq9 i;
    public final tq9 j;
    public boolean k;

    public v97(LaunchActivity launchActivity, zw8 zw8Var) {
        wph wphVar = new wph((byte) 22);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = zw8Var;
        i4h.f(zw8Var.N());
        this.c = "";
        this.d = wphVar;
        this.e = new Bundle();
        this.f = new Bundle();
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        this.h = tq9Var;
        this.i = tq9Var;
        this.j = tq9Var;
    }

    public final ba7 a() {
        i4h.q(!this.k);
        this.k = true;
        Object obj = ba7.c;
        int intValue = ((Integer) ab7.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        qm0 qm0Var = this.g;
        if (qm0Var == null) {
            bsh bshVar = new bsh(context);
            bshVar.a = (intValue << 1) - 1;
            gc3 gc3Var = new gc3(bshVar);
            this.g = gc3Var;
            qm0Var = gc3Var;
        }
        qm0 reVar = new re(qm0Var, intValue, (byte) 13);
        this.g = reVar;
        if (i == 29) {
            AtomicReference atomicReference = l;
            q06 q06Var = (q06) atomicReference.get();
            if (q06Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                q06 q06Var2 = new q06(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(q06Var2);
                q06Var = q06Var2;
            }
            qm0 x5bVar = new x5b(reVar, q06Var, (byte) 0);
            this.g = x5bVar;
            reVar = x5bVar;
        }
        this.g = new sl2(reVar, (byte) 11);
        return new ba7(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
