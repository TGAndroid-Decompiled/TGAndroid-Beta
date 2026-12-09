package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import org.telegram.ui.LaunchActivity;
public final class ke5 extends Dialog {
    public final ep4 a;
    public final wb b;
    public Bitmap c;
    public Paint d;
    public BitmapShader e;
    public final Matrix f;
    public float h;
    public ValueAnimator n;
    public boolean r;

    public ke5(LaunchActivity launchActivity, wb wbVar) {
        super(launchActivity, 2131755352);
        this.f = new Matrix();
        this.b = wbVar;
        wbVar.setVisibility(4);
        bm.m2(new u75(this, wbVar, (byte) 7), 14.0f);
        ep4 ep4Var = new ep4(this, launchActivity, wbVar);
        this.a = ep4Var;
        ep4Var.setOnClickListener(new kh3(this, (byte) 29));
    }

    public final void a(float f, je5 je5Var) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h, f);
        this.n = ofFloat;
        ofFloat.addUpdateListener(new gc4(this, (byte) 17));
        this.n.addListener(new wn4(this, f, je5Var, (byte) 1));
        this.n.setDuration(420L);
        this.n.setInterpolator(t63.h);
        this.n.start();
    }

    public final void b() {
        super.dismiss();
    }

    @Override
    public final void dismiss() {
        if (this.r) {
            return;
        }
        this.r = true;
        a(0.0f, new je5(this, (byte) 0));
        try {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 16;
            getWindow().setAttributes(attributes);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        setContentView(this.a, new ViewGroup.LayoutParams(-1, -1));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = o21.a;
        attributes.flags = i | (-2013060864);
        bm.i2();
        attributes.flags |= 1152;
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
    }

    @Override
    public final void show() {
        super.show();
        a(1.0f, null);
        bm.g3(new je5(this, (byte) 1), 16L);
    }
}
