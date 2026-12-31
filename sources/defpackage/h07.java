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
public final class h07 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final nl8 b;
    public String c;
    public final fk7 d;
    public final Bundle e;
    public final Bundle f;
    public ol0 g;
    public final wd9 h;
    public final wd9 i;
    public final wd9 j;
    public boolean k;

    public h07(LaunchActivity launchActivity, nl8 nl8Var) {
        fk7 fk7Var = new fk7((byte) 23);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = nl8Var;
        a7i.f(nl8Var.N());
        this.c = "";
        this.d = fk7Var;
        this.e = new Bundle();
        this.f = new Bundle();
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        this.h = wd9Var;
        this.i = wd9Var;
        this.j = wd9Var;
    }

    public final n07 a() {
        a7i.q(!this.k);
        this.k = true;
        Object obj = n07.c;
        int intValue = ((Integer) n17.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        ol0 ol0Var = this.g;
        if (ol0Var == null) {
            nti ntiVar = new nti(context);
            ntiVar.a = (intValue << 1) - 1;
            v73 v73Var = new v73(ntiVar);
            this.g = v73Var;
            ol0Var = v73Var;
        }
        ol0 peVar = new pe(ol0Var, intValue, (byte) 15);
        this.g = peVar;
        if (i == 29) {
            AtomicReference atomicReference = l;
            sr5 sr5Var = (sr5) atomicReference.get();
            if (sr5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                sr5 sr5Var2 = new sr5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(sr5Var2);
                sr5Var = sr5Var2;
            }
            ol0 xc9Var = new xc9(peVar, sr5Var, (byte) 9);
            this.g = xc9Var;
            peVar = xc9Var;
        }
        this.g = new uh2(peVar, (byte) 11);
        return new n07(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
