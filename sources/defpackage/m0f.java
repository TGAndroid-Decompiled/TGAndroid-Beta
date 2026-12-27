package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class m0f extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public z71 e;
    public Runnable f;
    public boolean h;

    public m0f() {
        super(null);
        this.a = new ArrayList();
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        FrameLayout frameLayout = new FrameLayout(context);
        qsd.h(ord.X5, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, an.M(96.0f), 0, 0);
        frameLayout.addView(this.b, tzg.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(an.M(36.0f), 0, an.M(36.0f), an.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i3 = ord.A6;
        qsd.s(imageView2, i3, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(2131231250);
        ImageView imageView3 = this.c;
        int i4 = ord.c6;
        qsd.R(imageView3, ord.d0(ord.u0(i4, this.resourceProvider), 3, -1), null, qsd.M(i4), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final m0f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m0f m0fVar = this.b;
                switch (b) {
                    case 0:
                        m0fVar.finishFragment();
                        return;
                    default:
                        m0fVar.h0();
                        return;
                }
            }
        });
        frameLayout.addView(this.c, tzg.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        vg0Var.setAspectFit(true);
        vg0Var.getImageReceiver().d = an.u0();
        q57.e0(an.u0()).g2(vg0Var, "RestrictedEmoji", "📝", "100_100");
        vg0Var.getImageReceiver().M(1);
        linearLayout.addView(vg0Var, tzg.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity(1);
        qsd.X(textView, i3, this.resourceProvider);
        if (this.h) {
            i = 2131742589;
        } else {
            i = 2131742512;
        }
        textView.setText(qo6.M0(i, null));
        TextView l = de9.l(linearLayout, textView, tzg.t(-1, -2, 1, 32, 0, 32, 10), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(1);
        qsd.X(l, ord.t6, this.resourceProvider);
        if (this.h) {
            i2 = 2131742588;
        } else {
            i2 = 2131742511;
        }
        l.setText(qo6.M0(i2, null));
        linearLayout.addView(l, tzg.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, tzg.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), tzg.l(1.0f, -1, 0));
        z71 z71Var = new z71(this.resourceProvider, context, true);
        this.e = z71Var;
        z71Var.f();
        this.e.setText(qo6.M0(2131742597, null));
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final m0f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m0f m0fVar = this.b;
                switch (b) {
                    case 0:
                        m0fVar.finishFragment();
                        return;
                    default:
                        m0fVar.h0();
                        return;
                }
            }
        });
        linearLayout.addView(this.e, tzg.t(-1, 48, 1, 0, 24, 0, 0));
        i0();
        return this.fragmentView;
    }

    public final void h0() {
        ArrayList arrayList = this.a;
        if (arrayList.size() != 12 && arrayList.size() != 24) {
            return;
        }
        x1f x1fVar = new x1f(arrayList, new mre(this, (byte) 17));
        x1fVar.setCurrentAccount(this.currentAccount);
        presentFragment(x1fVar);
    }

    public final void i0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(f0f.r0(0, size, this.resourceProvider, context, arrayList), tzg.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), tzg.o(10, 0));
            this.d.addView(f0f.r0(size, arrayList.size(), this.resourceProvider, context, arrayList), tzg.p(0, -2, 1.0f, 48));
            z71 z71Var = this.e;
            if (z71Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                z71Var.setEnabled(z);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        ScrollView scrollView = this.b;
        if (scrollView != null) {
            scrollView.setPadding(i, an.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = an.M(4.0f) + i;
            layoutParams.topMargin = an.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
