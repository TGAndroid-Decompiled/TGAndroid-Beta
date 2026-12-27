package defpackage;

import android.content.Context;
import android.graphics.Path;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.PremiumPreviewFragment;
public final class r29 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final qg4 d;
    public final o29 e;
    public boolean f;
    public boolean h;
    public final PremiumPreviewFragment n;

    public r29(PremiumPreviewFragment premiumPreviewFragment, Context context) {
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
        addView(frameLayout, tzg.r(i, i, 1));
        boolean z2 = premiumPreviewFragment.l0;
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        qg4 qg4Var = new qg4(this, context, z2 ? 1 : 0, i2, context);
        this.d = qg4Var;
        frameLayout.addView(qg4Var, tzg.c(-1.0f, -1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(an.o());
        textView.setGravity(1);
        if (z) {
            i3 = 8;
        } else {
            i3 = 20;
        }
        addView(textView, tzg.q(-2, -2, 0.0f, 1, 16, i3, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(an.M(2.0f), 1.0f);
        textView2.setGravity(1);
        addView(textView2, tzg.q(-1, -2, 0.0f, 1, 16, 7, 16, 0));
        o29 o29Var = new o29(this, context);
        this.e = o29Var;
        o29Var.setOverScrollMode(2);
        o29Var.setLayoutManager(new xh6());
        o29Var.setAdapter(new q29(this, context));
        o29Var.setOnItemClickListener(new uo4(this, (byte) 24));
        o29Var.setSelectorTransformer(new sx0(this, new Path(), new float[8], (byte) 2));
        setClipChildren(false);
        setClipToPadding(false);
        addView(o29Var, tzg.k(12.0f, 16.0f, 12.0f, 4.0f, -1, -2));
        a();
        b();
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r29.a():void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r29.b():void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }
}
