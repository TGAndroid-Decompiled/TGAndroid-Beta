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
public final class l27 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final eo8 b;
    public String c;
    public final xsf d;
    public final Bundle e;
    public final Bundle f;
    public hl0 g;
    public final mh9 h;
    public final mh9 i;
    public final mh9 j;
    public boolean k;

    public l27(LaunchActivity launchActivity, eo8 eo8Var) {
        xsf xsfVar = new xsf((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = eo8Var;
        p5f.f(eo8Var.N());
        this.c = "";
        this.d = xsfVar;
        this.e = new Bundle();
        this.f = new Bundle();
        au5 au5Var = cu5.b;
        mh9 mh9Var = mh9.e;
        this.h = mh9Var;
        this.i = mh9Var;
        this.j = mh9Var;
    }

    public final r27 a() {
        p5f.p(!this.k);
        this.k = true;
        Object obj = r27.c;
        int intValue = ((Integer) q37.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        hl0 hl0Var = this.g;
        if (hl0Var == null) {
            qd qdVar = new qd(context, (byte) 5);
            qdVar.b = (intValue << 1) - 1;
            s93 s93Var = new s93(qdVar);
            this.g = s93Var;
            hl0Var = s93Var;
        }
        hl0 qdVar2 = new qd(hl0Var, intValue, (byte) 14);
        this.g = qdVar2;
        if (i == 29) {
            AtomicReference atomicReference = l;
            yt5 yt5Var = (yt5) atomicReference.get();
            if (yt5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                yt5 yt5Var2 = new yt5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(yt5Var2);
                yt5Var = yt5Var2;
            }
            hl0 kt4Var = new kt4(qdVar2, yt5Var, (byte) 29);
            this.g = kt4Var;
            qdVar2 = kt4Var;
        }
        this.g = new jj2(qdVar2, (byte) 11);
        return new r27(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
