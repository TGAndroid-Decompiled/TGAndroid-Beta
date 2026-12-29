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
public final class suf extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public w61 e;
    public Runnable f;
    public boolean h;

    public suf() {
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
        ane.h(yle.X5, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, nm.M(96.0f), 0, 0);
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(36.0f), 0, nm.M(36.0f), nm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i3 = yle.A6;
        ane.s(imageView2, i3, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(2131231250);
        ImageView imageView3 = this.c;
        int i4 = yle.c6;
        ane.R(imageView3, yle.d0(yle.u0(i4, this.resourceProvider), 3, -1), null, ane.M(i4), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final suf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                suf sufVar = this.b;
                switch (b) {
                    case 0:
                        sufVar.finishFragment();
                        return;
                    default:
                        sufVar.h0();
                        return;
                }
            }
        });
        frameLayout.addView(this.c, euh.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        cg0Var.setAspectFit(true);
        cg0Var.getImageReceiver().d = nm.u0();
        zz6.e0(nm.u0()).g2(cg0Var, "RestrictedEmoji", "📝", "100_100");
        cg0Var.getImageReceiver().M(1);
        linearLayout.addView(cg0Var, euh.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(1);
        ane.X(textView, i3, this.resourceProvider);
        if (this.h) {
            i = 2131742554;
        } else {
            i = 2131742477;
        }
        textView.setText(fj6.M0(i, null));
        TextView l = y69.l(linearLayout, textView, euh.t(-1, -2, 1, 32, 0, 32, 10), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(1);
        ane.X(l, yle.t6, this.resourceProvider);
        if (this.h) {
            i2 = 2131742553;
        } else {
            i2 = 2131742476;
        }
        l.setText(fj6.M0(i2, null));
        linearLayout.addView(l, euh.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, euh.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), euh.l(1.0f, -1, 0));
        w61 w61Var = new w61(this.resourceProvider, context, true);
        this.e = w61Var;
        w61Var.f();
        this.e.setText(fj6.M0(2131742562, null));
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final suf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                suf sufVar = this.b;
                switch (b) {
                    case 0:
                        sufVar.finishFragment();
                        return;
                    default:
                        sufVar.h0();
                        return;
                }
            }
        });
        linearLayout.addView(this.e, euh.t(-1, 48, 1, 0, 24, 0, 0));
        i0();
        return this.fragmentView;
    }

    public final void h0() {
        ArrayList arrayList = this.a;
        if (arrayList.size() != 12 && arrayList.size() != 24) {
            return;
        }
        dwf dwfVar = new dwf(arrayList, new zff(this, (byte) 28));
        dwfVar.setCurrentAccount(this.currentAccount);
        presentFragment(dwfVar);
    }

    public final void i0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(luf.r0(0, size, this.resourceProvider, context, arrayList), euh.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), euh.o(10, 0));
            this.d.addView(luf.r0(size, arrayList.size(), this.resourceProvider, context, arrayList), euh.p(0, -2, 1.0f, 48));
            w61 w61Var = this.e;
            if (w61Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                w61Var.setEnabled(z);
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
            scrollView.setPadding(i, nm.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = nm.M(4.0f) + i;
            layoutParams.topMargin = nm.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
