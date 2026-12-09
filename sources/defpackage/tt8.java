package defpackage;

import android.content.Context;
import android.graphics.Path;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.PremiumPreviewFragment;
public final class tt8 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final qb4 d;
    public final qt8 e;
    public boolean f;
    public boolean h;
    public final PremiumPreviewFragment n;

    public tt8(PremiumPreviewFragment premiumPreviewFragment, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        this.n = premiumPreviewFragment;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        boolean z = premiumPreviewFragment.h0;
        if (z) {
            i = 175;
        } else {
            i = 190;
        }
        addView(frameLayout, k1f.r(i, i, 1));
        boolean z2 = premiumPreviewFragment.i0;
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        qb4 qb4Var = new qb4(this, context, z2 ? 1 : 0, i2, context);
        this.d = qb4Var;
        frameLayout.addView(qb4Var, k1f.c(-1.0f, -1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        if (z) {
            i3 = 8;
        } else {
            i3 = 20;
        }
        addView(textView, k1f.q(-2, -2, 0.0f, 1, 16, i3, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        textView2.setGravity(1);
        addView(textView2, k1f.q(-1, -2, 0.0f, 1, 16, 7, 16, 0));
        qt8 qt8Var = new qt8(this, context);
        this.e = qt8Var;
        qt8Var.setOverScrollMode(2);
        qt8Var.setLayoutManager(new ra6());
        qt8Var.setAdapter(new st8(this, context));
        qt8Var.setOnItemClickListener(new lk4(this, (byte) 23));
        qt8Var.setSelectorTransformer(new lw0(this, new Path(), new float[8], (byte) 2));
        setClipChildren(false);
        setClipToPadding(false);
        addView(qt8Var, k1f.k(12.0f, 16.0f, 12.0f, 4.0f, -1, -2));
        a();
        b();
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt8.a():void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt8.b():void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }
}
