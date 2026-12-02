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
public final class q07 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final jl8 b;
    public String c;
    public final kqf d;
    public final Bundle e;
    public final Bundle f;
    public vk0 g;
    public final te9 h;
    public final te9 i;
    public final te9 j;
    public boolean k;

    public q07(LaunchActivity launchActivity, jl8 jl8Var) {
        kqf kqfVar = new kqf((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = jl8Var;
        w2f.f(jl8Var.N());
        this.c = "";
        this.d = kqfVar;
        this.e = new Bundle();
        this.f = new Bundle();
        hs5 hs5Var = js5.b;
        te9 te9Var = te9.e;
        this.h = te9Var;
        this.i = te9Var;
        this.j = te9Var;
    }

    public final w07 a() {
        w2f.p(!this.k);
        this.k = true;
        Object obj = w07.c;
        int intValue = ((Integer) v17.C.get()).intValue();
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
            fs5 fs5Var = (fs5) atomicReference.get();
            if (fs5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                fs5 fs5Var2 = new fs5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(fs5Var2);
                fs5Var = fs5Var2;
            }
            vk0 em4Var = new em4(ldVar2, fs5Var, (byte) 26);
            this.g = em4Var;
            ldVar2 = em4Var;
        }
        this.g = new aj2(ldVar2, (byte) 12);
        return new w07(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
