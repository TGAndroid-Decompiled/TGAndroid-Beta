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
public final class uzc extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public a61 e;
    public Runnable f;
    public boolean h;

    public uzc() {
        super(null);
        this.a = new ArrayList();
    }

    public final void Z() {
        ArrayList arrayList = this.a;
        if (arrayList.size() != 12 && arrayList.size() != 24) {
            return;
        }
        e1d e1dVar = new e1d(arrayList, new hqc(this, (byte) 19));
        e1dVar.setCurrentAccount(this.currentAccount);
        presentFragment(e1dVar);
    }

    public final void a0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(mzc.j0(0, size, this.resourceProvider, context, arrayList), sye.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), sye.o(10, 0));
            this.d.addView(mzc.j0(size, arrayList.size(), this.resourceProvider, context, arrayList), sye.p(0, -2, 1.0f, 48));
            a61 a61Var = this.e;
            if (a61Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                a61Var.setEnabled(z);
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        FrameLayout frameLayout = new FrameLayout(context);
        uub.h(wtb.d6, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, ol.M(96.0f), 0, 0);
        frameLayout.addView(this.b, sye.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ol.M(36.0f), 0, ol.M(36.0f), ol.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i3 = wtb.G6;
        uub.s(imageView2, i3, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(2131231247);
        ImageView imageView3 = this.c;
        int i4 = wtb.i6;
        uub.R(imageView3, wtb.f0(wtb.v0(i4, this.resourceProvider), 3, -1), null, uub.M(i4), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final uzc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uzc uzcVar = this.b;
                switch (b) {
                    case 0:
                        uzcVar.finishFragment();
                        return;
                    default:
                        uzcVar.Z();
                        return;
                }
            }
        });
        frameLayout.addView(this.c, sye.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        af0 af0Var = new af0(context);
        af0Var.setAspectFit(true);
        af0Var.getImageReceiver().d = ol.u0();
        gw6.d0(ol.u0()).f2(af0Var, "RestrictedEmoji", "📝", "100_100");
        af0Var.getImageReceiver().N(1);
        linearLayout.addView(af0Var, sye.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(1);
        uub.X(textView, i3, this.resourceProvider);
        if (this.h) {
            i = 2131742783;
        } else {
            i = 2131742706;
        }
        textView.setText(of6.M0(i, null));
        TextView m = np8.m(linearLayout, textView, sye.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        uub.X(m, wtb.z6, this.resourceProvider);
        if (this.h) {
            i2 = 2131742782;
        } else {
            i2 = 2131742705;
        }
        m.setText(of6.M0(i2, null));
        linearLayout.addView(m, sye.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, sye.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), sye.l(1.0f, -1, 0));
        a61 a61Var = new a61(this.resourceProvider, context, true);
        this.e = a61Var;
        a61Var.f();
        this.e.setText(of6.M0(2131742791, null));
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final uzc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uzc uzcVar = this.b;
                switch (b) {
                    case 0:
                        uzcVar.finishFragment();
                        return;
                    default:
                        uzcVar.Z();
                        return;
                }
            }
        });
        linearLayout.addView(this.e, sye.t(-1, 48, 1, 0, 24, 0, 0));
        a0();
        return this.fragmentView;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        ScrollView scrollView = this.b;
        if (scrollView != null) {
            scrollView.setPadding(i, ol.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = ol.M(4.0f) + i;
            layoutParams.topMargin = ol.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
