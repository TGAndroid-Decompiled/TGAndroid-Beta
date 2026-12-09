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
public final class k2d extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public l61 e;
    public Runnable f;
    public boolean h;

    public k2d() {
        super(null);
        this.a = new ArrayList();
    }

    public final void Z() {
        ArrayList arrayList = this.a;
        if (arrayList.size() != 12 && arrayList.size() != 24) {
            return;
        }
        w3d w3dVar = new w3d(arrayList, new e2d(this, (byte) 1));
        w3dVar.setCurrentAccount(this.currentAccount);
        presentFragment(w3dVar);
    }

    public final void a0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(c2d.j0(0, size, this.resourceProvider, context, arrayList), k1f.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), k1f.o(10, 0));
            this.d.addView(c2d.j0(size, arrayList.size(), this.resourceProvider, context, arrayList), k1f.p(0, -2, 1.0f, 48));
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
        lxb.h(nwb.d6, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, bm.M(96.0f), 0, 0);
        frameLayout.addView(this.b, k1f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i3 = nwb.G6;
        lxb.s(imageView2, i3, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(2131231247);
        ImageView imageView3 = this.c;
        int i4 = nwb.i6;
        lxb.R(imageView3, nwb.f0(nwb.w0(i4, this.resourceProvider), 3, -1), null, lxb.M(i4), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final k2d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k2d k2dVar = this.b;
                switch (b) {
                    case 0:
                        k2dVar.finishFragment();
                        return;
                    default:
                        k2dVar.Z();
                        return;
                }
            }
        });
        frameLayout.addView(this.c, k1f.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        lf0Var.setAspectFit(true);
        lf0Var.getImageReceiver().d = bm.u0();
        dy6.d0(bm.u0()).f2(lf0Var, "RestrictedEmoji", "📝", "100_100");
        lf0Var.getImageReceiver().N(1);
        linearLayout.addView(lf0Var, k1f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        lxb.X(textView, i3, this.resourceProvider);
        if (this.h) {
            i = 2131742730;
        } else {
            i = 2131742653;
        }
        textView.setText(kh6.M0(i, null));
        TextView m = js8.m(linearLayout, textView, k1f.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        lxb.X(m, nwb.z6, this.resourceProvider);
        if (this.h) {
            i2 = 2131742729;
        } else {
            i2 = 2131742652;
        }
        m.setText(kh6.M0(i2, null));
        linearLayout.addView(m, k1f.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, k1f.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), k1f.l(1.0f, -1, 0));
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.e = l61Var;
        l61Var.f();
        this.e.setText(kh6.M0(2131742738, null));
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final k2d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k2d k2dVar = this.b;
                switch (b) {
                    case 0:
                        k2dVar.finishFragment();
                        return;
                    default:
                        k2dVar.Z();
                        return;
                }
            }
        });
        linearLayout.addView(this.e, k1f.t(-1, 48, 1, 0, 24, 0, 0));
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
            scrollView.setPadding(i, bm.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = bm.M(4.0f) + i;
            layoutParams.topMargin = bm.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
