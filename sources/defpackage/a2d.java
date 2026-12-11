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
public final class a2d extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public l61 e;
    public Runnable f;
    public boolean h;

    public a2d() {
        super(null);
        this.a = new ArrayList();
    }

    public final void a0() {
        ArrayList arrayList = this.a;
        if (arrayList.size() != 12 && arrayList.size() != 24) {
            return;
        }
        m3d m3dVar = new m3d(arrayList, new jnc(this, (byte) 29));
        m3dVar.setCurrentAccount(this.currentAccount);
        presentFragment(m3dVar);
    }

    public final void b0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(t1d.k0(0, size, this.resourceProvider, context, arrayList), b1f.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), b1f.o(10, 0));
            this.d.addView(t1d.k0(size, arrayList.size(), this.resourceProvider, context, arrayList), b1f.p(0, -2, 1.0f, 48));
            l61 l61Var = this.e;
            if (l61Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                l61Var.setEnabled(z);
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
        hxb.h(jwb.d6, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, am.M(96.0f), 0, 0);
        frameLayout.addView(this.b, b1f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(am.M(36.0f), 0, am.M(36.0f), am.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i3 = jwb.G6;
        hxb.s(imageView2, i3, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(2131231247);
        ImageView imageView3 = this.c;
        int i4 = jwb.i6;
        hxb.R(imageView3, jwb.f0(jwb.w0(i4, this.resourceProvider), 3, -1), null, hxb.M(i4), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final a2d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a2d a2dVar = this.b;
                switch (b) {
                    case 0:
                        a2dVar.finishFragment();
                        return;
                    default:
                        a2dVar.a0();
                        return;
                }
            }
        });
        frameLayout.addView(this.c, b1f.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        lf0Var.setAspectFit(true);
        lf0Var.getImageReceiver().d = am.u0();
        rx6.d0(am.u0()).f2(lf0Var, "RestrictedEmoji", "📝", "100_100");
        lf0Var.getImageReceiver().N(1);
        linearLayout.addView(lf0Var, b1f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        textView.setGravity(1);
        hxb.X(textView, i3, this.resourceProvider);
        if (this.h) {
            i = 2131742716;
        } else {
            i = 2131742639;
        }
        textView.setText(jh6.M0(i, null));
        TextView m = zr8.m(linearLayout, textView, b1f.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        hxb.X(m, jwb.z6, this.resourceProvider);
        if (this.h) {
            i2 = 2131742715;
        } else {
            i2 = 2131742638;
        }
        m.setText(jh6.M0(i2, null));
        linearLayout.addView(m, b1f.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, b1f.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), b1f.l(1.0f, -1, 0));
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.e = l61Var;
        l61Var.f();
        this.e.setText(jh6.M0(2131742724, null));
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final a2d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a2d a2dVar = this.b;
                switch (b) {
                    case 0:
                        a2dVar.finishFragment();
                        return;
                    default:
                        a2dVar.a0();
                        return;
                }
            }
        });
        linearLayout.addView(this.e, b1f.t(-1, 48, 1, 0, 24, 0, 0));
        b0();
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
            scrollView.setPadding(i, am.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = am.M(4.0f) + i;
            layoutParams.topMargin = am.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
