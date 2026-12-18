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
public final class r87 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final rv8 b;
    public String c;
    public final e4g d;
    public final Bundle e;
    public final Bundle f;
    public tl0 g;
    public final hp9 h;
    public final hp9 i;
    public final hp9 j;
    public boolean k;

    public r87(LaunchActivity launchActivity, rv8 rv8Var) {
        e4g e4gVar = new e4g((byte) 22);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = rv8Var;
        nif.f(rv8Var.N());
        this.c = "";
        this.d = e4gVar;
        this.e = new Bundle();
        this.f = new Bundle();
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        this.h = hp9Var;
        this.i = hp9Var;
        this.j = hp9Var;
    }

    public final x87 a() {
        nif.q(!this.k);
        this.k = true;
        Object obj = x87.c;
        int intValue = ((Integer) w97.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        tl0 tl0Var = this.g;
        if (tl0Var == null) {
            i6g i6gVar = new i6g(context);
            i6gVar.a = (intValue << 1) - 1;
            kb3 kb3Var = new kb3(i6gVar);
            this.g = kb3Var;
            tl0Var = kb3Var;
        }
        tl0 rdVar = new rd(tl0Var, intValue, (byte) 13);
        this.g = rdVar;
        if (i == 29) {
            AtomicReference atomicReference = l;
            rz5 rz5Var = (rz5) atomicReference.get();
            if (rz5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                rz5 rz5Var2 = new rz5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(rz5Var2);
                rz5Var = rz5Var2;
            }
            tl0 hsaVar = new hsa(rdVar, rz5Var, (byte) 1);
            this.g = hsaVar;
            rdVar = hsaVar;
        }
        ?? obj2 = new Object();
        obj2.a = rdVar;
        this.g = obj2;
        return new x87(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
