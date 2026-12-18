package defpackage;

import android.content.Context;
import android.graphics.Path;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.PremiumPreviewFragment;
public final class i19 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final tf4 d;
    public final f19 e;
    public boolean f;
    public boolean h;
    public final PremiumPreviewFragment n;

    public i19(PremiumPreviewFragment premiumPreviewFragment, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        this.n = premiumPreviewFragment;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        boolean z = premiumPreviewFragment.k0;
        if (z) {
            i = 175;
        } else {
            i = 190;
        }
        addView(frameLayout, zdf.r(i, i, 1));
        boolean z2 = premiumPreviewFragment.l0;
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        tf4 tf4Var = new tf4(this, context, z2 ? 1 : 0, i2, context);
        this.d = tf4Var;
        frameLayout.addView(tf4Var, zdf.c(-1.0f, -1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(1);
        if (z) {
            i3 = 8;
        } else {
            i3 = 20;
        }
        addView(textView, zdf.q(-2, -2, 0.0f, 1, 16, i3, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(cm.M(2.0f), 1.0f);
        textView2.setGravity(1);
        addView(textView2, zdf.q(-1, -2, 0.0f, 1, 16, 7, 16, 0));
        f19 f19Var = new f19(this, context);
        this.e = f19Var;
        f19Var.setOverScrollMode(2);
        f19Var.setLayoutManager(new ug6());
        f19Var.setAdapter(new h19(this, context));
        f19Var.setOnItemClickListener(new qo4(this, (byte) 23));
        f19Var.setSelectorTransformer(new yw0(this, new Path(), new float[8], (byte) 2));
        setClipChildren(false);
        setClipToPadding(false);
        addView(f19Var, zdf.k(12.0f, 16.0f, 12.0f, 4.0f, -1, -2));
        a();
        b();
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i19.a():void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i19.b():void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }
}
