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
public final class q2g extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public k61 e;
    public Runnable f;
    public boolean h;

    public q2g() {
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
        bwe.h(ave.X5, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, pm.M(96.0f), 0, 0);
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(36.0f), 0, pm.M(36.0f), pm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i3 = ave.A6;
        bwe.s(imageView2, i3, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(2131231250);
        ImageView imageView3 = this.c;
        int i4 = ave.c6;
        bwe.R(imageView3, ave.d0(ave.u0(i4, this.resourceProvider), 3, -1), null, bwe.M(i4), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final q2g b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q2g q2gVar = this.b;
                switch (b) {
                    case 0:
                        q2gVar.finishFragment();
                        return;
                    default:
                        q2gVar.e0();
                        return;
                }
            }
        });
        frameLayout.addView(this.c, g2i.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        wf0 wf0Var = new wf0(context);
        wf0Var.setAspectFit(true);
        wf0Var.getImageReceiver().d = pm.u0();
        cw6.e0(pm.u0()).g2(wf0Var, "RestrictedEmoji", "📝", "100_100");
        wf0Var.getImageReceiver().M(1);
        linearLayout.addView(wf0Var, g2i.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        bwe.X(textView, i3, this.resourceProvider);
        if (this.h) {
            i = 2131742552;
        } else {
            i = 2131742475;
        }
        textView.setText(rf6.M0(i, null));
        TextView l = dd8.l(linearLayout, textView, g2i.t(-1, -2, 1, 32, 0, 32, 10), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(1);
        bwe.X(l, ave.t6, this.resourceProvider);
        if (this.h) {
            i2 = 2131742551;
        } else {
            i2 = 2131742474;
        }
        l.setText(rf6.M0(i2, null));
        linearLayout.addView(l, g2i.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, g2i.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), g2i.l(1.0f, -1, 0));
        k61 k61Var = new k61(this.resourceProvider, context, true);
        this.e = k61Var;
        k61Var.f();
        this.e.setText(rf6.M0(2131742560, null));
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final q2g b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q2g q2gVar = this.b;
                switch (b) {
                    case 0:
                        q2gVar.finishFragment();
                        return;
                    default:
                        q2gVar.e0();
                        return;
                }
            }
        });
        linearLayout.addView(this.e, g2i.t(-1, 48, 1, 0, 24, 0, 0));
        f0();
        return this.fragmentView;
    }

    public final void e0() {
        ArrayList arrayList = this.a;
        if (arrayList.size() != 12 && arrayList.size() != 24) {
            return;
        }
        x3g x3gVar = new x3g(arrayList, new tof(this, (byte) 25));
        x3gVar.setCurrentAccount(this.currentAccount);
        presentFragment(x3gVar);
    }

    public final void f0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(j2g.q0(0, size, this.resourceProvider, context, arrayList), g2i.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), g2i.o(10, 0));
            this.d.addView(j2g.q0(size, arrayList.size(), this.resourceProvider, context, arrayList), g2i.p(0, -2, 1.0f, 48));
            k61 k61Var = this.e;
            if (k61Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                k61Var.setEnabled(z);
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
            scrollView.setPadding(i, pm.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = pm.M(4.0f) + i;
            layoutParams.topMargin = pm.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
