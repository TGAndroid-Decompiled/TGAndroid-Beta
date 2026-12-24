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
public final class c47 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final qq8 b;
    public String c;
    public final eyf d;
    public final Bundle e;
    public final Bundle f;
    public hl0 g;
    public final gk9 h;
    public final gk9 i;
    public final gk9 j;
    public boolean k;

    public c47(LaunchActivity launchActivity, qq8 qq8Var) {
        eyf eyfVar = new eyf((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = qq8Var;
        uaf.f(qq8Var.N());
        this.c = "";
        this.d = eyfVar;
        this.e = new Bundle();
        this.f = new Bundle();
        jv5 jv5Var = lv5.b;
        gk9 gk9Var = gk9.e;
        this.h = gk9Var;
        this.i = gk9Var;
        this.j = gk9Var;
    }

    public final i47 a() {
        uaf.p(!this.k);
        this.k = true;
        Object obj = i47.c;
        int intValue = ((Integer) i57.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        hl0 hl0Var = this.g;
        if (hl0Var == null) {
            qd qdVar = new qd(context, (byte) 5);
            qdVar.b = (intValue << 1) - 1;
            z93 z93Var = new z93(qdVar);
            this.g = z93Var;
            hl0Var = z93Var;
        }
        hl0 qdVar2 = new qd(hl0Var, intValue, (byte) 13);
        this.g = qdVar2;
        if (i == 29) {
            AtomicReference atomicReference = l;
            hv5 hv5Var = (hv5) atomicReference.get();
            if (hv5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                hv5 hv5Var2 = new hv5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(hv5Var2);
                hv5Var = hv5Var2;
            }
            hl0 fn4Var = new fn4(qdVar2, hv5Var, (byte) 26);
            this.g = fn4Var;
            qdVar2 = fn4Var;
        }
        this.g = new a57(qdVar2);
        return new i47(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
