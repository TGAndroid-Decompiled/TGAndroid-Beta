package defpackage;

import android.content.Context;
import android.graphics.Path;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.PremiumPreviewFragment;
public final class v19 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final vg4 d;
    public final s19 e;
    public boolean f;
    public boolean h;
    public final PremiumPreviewFragment n;

    public v19(PremiumPreviewFragment premiumPreviewFragment, Context context) {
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
        addView(frameLayout, eff.r(i, i, 1));
        boolean z2 = premiumPreviewFragment.l0;
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        vg4 vg4Var = new vg4(this, context, z2 ? 1 : 0, i2, context);
        this.d = vg4Var;
        frameLayout.addView(vg4Var, eff.c(-1.0f, -1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        if (z) {
            i3 = 8;
        } else {
            i3 = 20;
        }
        addView(textView, eff.q(-2, -2, 0.0f, 1, 16, i3, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        textView2.setGravity(1);
        addView(textView2, eff.q(-1, -2, 0.0f, 1, 16, 7, 16, 0));
        s19 s19Var = new s19(this, context);
        this.e = s19Var;
        s19Var.setOverScrollMode(2);
        s19Var.setLayoutManager(new bi6());
        s19Var.setAdapter(new u19(this, context));
        s19Var.setOnItemClickListener(new cp4(this, (byte) 24));
        s19Var.setSelectorTransformer(new wx0(this, new Path(), new float[8], (byte) 2));
        setClipChildren(false);
        setClipToPadding(false);
        addView(s19Var, eff.k(12.0f, 16.0f, 12.0f, 4.0f, -1, -2));
        a();
        b();
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v19.a():void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v19.b():void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }
}
