package defpackage;

import android.content.Context;
import android.graphics.Path;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.PremiumPreviewFragment;
public final class v29 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final xg4 d;
    public final s29 e;
    public boolean f;
    public boolean h;
    public final PremiumPreviewFragment n;

    public v29(PremiumPreviewFragment premiumPreviewFragment, Context context) {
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
        addView(frameLayout, mgf.r(i, i, 1));
        boolean z2 = premiumPreviewFragment.l0;
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        xg4 xg4Var = new xg4(this, context, z2 ? 1 : 0, i2, context);
        this.d = xg4Var;
        frameLayout.addView(xg4Var, mgf.c(-1.0f, -1));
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
        addView(textView, mgf.q(-2, -2, 0.0f, 1, 16, i3, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        textView2.setGravity(1);
        addView(textView2, mgf.q(-1, -2, 0.0f, 1, 16, 7, 16, 0));
        s29 s29Var = new s29(this, context);
        this.e = s29Var;
        s29Var.setOverScrollMode(2);
        s29Var.setLayoutManager(new di6());
        s29Var.setAdapter(new u29(this, context));
        s29Var.setOnItemClickListener(new ep4(this, (byte) 24));
        s29Var.setSelectorTransformer(new xx0(this, new Path(), new float[8], (byte) 2));
        setClipChildren(false);
        setClipToPadding(false);
        addView(s29Var, mgf.k(12.0f, 16.0f, 12.0f, 4.0f, -1, -2));
        a();
        b();
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v29.a():void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v29.b():void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }
}
