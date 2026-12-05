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
public final class b17 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final qm8 b;
    public String c;
    public final yrf d;
    public final Bundle e;
    public final Bundle f;
    public wk0 g;
    public final yf9 h;
    public final yf9 i;
    public final yf9 j;
    public boolean k;

    public b17(LaunchActivity launchActivity, qm8 qm8Var) {
        yrf yrfVar = new yrf((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = qm8Var;
        q4f.f(qm8Var.N());
        this.c = "";
        this.d = yrfVar;
        this.e = new Bundle();
        this.f = new Bundle();
        ps5 ps5Var = rs5.b;
        yf9 yf9Var = yf9.e;
        this.h = yf9Var;
        this.i = yf9Var;
        this.j = yf9Var;
    }

    public final h17 a() {
        q4f.p(!this.k);
        this.k = true;
        Object obj = h17.c;
        int intValue = ((Integer) g27.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        wk0 wk0Var = this.g;
        if (wk0Var == null) {
            md mdVar = new md(context, (byte) 5);
            mdVar.b = (intValue << 1) - 1;
            i93 i93Var = new i93(mdVar);
            this.g = i93Var;
            wk0Var = i93Var;
        }
        wk0 mdVar2 = new md(wk0Var, intValue, (byte) 14);
        this.g = mdVar2;
        if (i == 29) {
            AtomicReference atomicReference = l;
            ns5 ns5Var = (ns5) atomicReference.get();
            if (ns5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                ns5 ns5Var2 = new ns5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(ns5Var2);
                ns5Var = ns5Var2;
            }
            wk0 nm4Var = new nm4(mdVar2, ns5Var, (byte) 26);
            this.g = nm4Var;
            mdVar2 = nm4Var;
        }
        this.g = new aj2(mdVar2, (byte) 12);
        return new h17(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
