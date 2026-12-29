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
public final class bg5 extends Dialog {
    public final zc a;
    public final ub b;
    public Bitmap c;
    public Paint d;
    public BitmapShader e;
    public final Matrix f;
    public float h;
    public ValueAnimator n;
    public boolean r;

    public bg5(LaunchActivity launchActivity, ub ubVar) {
        super(launchActivity, 2131755352);
        this.f = new Matrix();
        this.b = ubVar;
        ubVar.setVisibility(4);
        nm.n2(new ca5(this, ubVar, (byte) 8), 14.0f);
        zc zcVar = new zc(this, launchActivity, ubVar);
        this.a = zcVar;
        zcVar.setOnClickListener(new t35(this, (byte) 2));
    }

    public final void a(float f, ag5 ag5Var) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h, f);
        this.n = ofFloat;
        ofFloat.addUpdateListener(new od4(this, (byte) 18));
        this.n.addListener(new gp4(this, f, ag5Var, (byte) 1));
        this.n.setDuration(420L);
        this.n.setInterpolator(i63.h);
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
        a(0.0f, new ag5(this, (byte) 0));
        try {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 16;
            getWindow().setAttributes(attributes);
        } catch (Exception e) {
            ug4.g(e, true);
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
        boolean z = z21.a;
        attributes.flags = i | (-2013060864);
        nm.j2();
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
        nm.i3(new ag5(this, (byte) 1), 16L);
    }
}
