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
public final class red extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public f71 e;
    public Runnable f;
    public boolean h;

    public red() {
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
        m7c.h(j6c.X5, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, cm.M(96.0f), 0, 0);
        frameLayout.addView(this.b, zdf.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cm.M(36.0f), 0, cm.M(36.0f), cm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i3 = j6c.A6;
        m7c.s(imageView2, i3, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(2131231249);
        ImageView imageView3 = this.c;
        int i4 = j6c.c6;
        m7c.R(imageView3, j6c.c0(j6c.u0(i4, this.resourceProvider), 3, -1), null, m7c.M(i4), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final red b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                red redVar = this.b;
                switch (b) {
                    case 0:
                        redVar.finishFragment();
                        return;
                    default:
                        redVar.g0();
                        return;
                }
            }
        });
        frameLayout.addView(this.c, zdf.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        xf0Var.setAspectFit(true);
        xf0Var.getImageReceiver().d = cm.u0();
        l47.d0(cm.u0()).f2(xf0Var, "RestrictedEmoji", "📝", "100_100");
        xf0Var.getImageReceiver().M(1);
        linearLayout.addView(xf0Var, zdf.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(1);
        m7c.X(textView, i3, this.resourceProvider);
        if (this.h) {
            i = 2131742662;
        } else {
            i = 2131742585;
        }
        textView.setText(on6.M0(i, null));
        TextView m = wz8.m(linearLayout, textView, zdf.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        m7c.X(m, j6c.t6, this.resourceProvider);
        if (this.h) {
            i2 = 2131742661;
        } else {
            i2 = 2131742584;
        }
        m.setText(on6.M0(i2, null));
        linearLayout.addView(m, zdf.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, zdf.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), zdf.l(1.0f, -1, 0));
        f71 f71Var = new f71(this.resourceProvider, context, true);
        this.e = f71Var;
        f71Var.f();
        this.e.setText(on6.M0(2131742670, null));
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final red b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                red redVar = this.b;
                switch (b) {
                    case 0:
                        redVar.finishFragment();
                        return;
                    default:
                        redVar.g0();
                        return;
                }
            }
        });
        linearLayout.addView(this.e, zdf.t(-1, 48, 1, 0, 24, 0, 0));
        h0();
        return this.fragmentView;
    }

    public final void g0() {
        ArrayList arrayList = this.a;
        if (arrayList.size() != 12 && arrayList.size() != 24) {
            return;
        }
        bgd bgdVar = new bgd(arrayList, new m6d(this, (byte) 14));
        bgdVar.setCurrentAccount(this.currentAccount);
        presentFragment(bgdVar);
    }

    public final void h0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(jed.q0(0, size, this.resourceProvider, context, arrayList), zdf.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), zdf.o(10, 0));
            this.d.addView(jed.q0(size, arrayList.size(), this.resourceProvider, context, arrayList), zdf.p(0, -2, 1.0f, 48));
            f71 f71Var = this.e;
            if (f71Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                f71Var.setEnabled(z);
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
            scrollView.setPadding(i, cm.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = cm.M(4.0f) + i;
            layoutParams.topMargin = cm.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
