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
public final class u3d extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public o61 e;
    public Runnable f;
    public boolean h;

    public u3d() {
        super(null);
        this.a = new ArrayList();
    }

    public final void a0() {
        ArrayList arrayList = this.a;
        if (arrayList.size() != 12 && arrayList.size() != 24) {
            return;
        }
        f5d f5dVar = new f5d(arrayList, new q2d(this, (byte) 2));
        f5dVar.setCurrentAccount(this.currentAccount);
        presentFragment(f5dVar);
    }

    public final void b0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(n3d.k0(0, size, this.resourceProvider, context, arrayList), x2f.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), x2f.o(10, 0));
            this.d.addView(n3d.k0(size, arrayList.size(), this.resourceProvider, context, arrayList), x2f.p(0, -2, 1.0f, 48));
            o61 o61Var = this.e;
            if (o61Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                o61Var.setEnabled(z);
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
        xyb.h(vxb.X5, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, bm.M(96.0f), 0, 0);
        frameLayout.addView(this.b, x2f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i3 = vxb.A6;
        xyb.s(imageView2, i3, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(2131231247);
        ImageView imageView3 = this.c;
        int i4 = vxb.c6;
        xyb.R(imageView3, vxb.c0(vxb.u0(i4, this.resourceProvider), 3, -1), null, xyb.M(i4), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final u3d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u3d u3dVar = this.b;
                switch (b) {
                    case 0:
                        u3dVar.finishFragment();
                        return;
                    default:
                        u3dVar.a0();
                        return;
                }
            }
        });
        frameLayout.addView(this.c, x2f.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.setAspectFit(true);
        mf0Var.getImageReceiver().d = bm.u0();
        my6.d0(bm.u0()).f2(mf0Var, "RestrictedEmoji", "📝", "100_100");
        mf0Var.getImageReceiver().N(1);
        linearLayout.addView(mf0Var, x2f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        xyb.X(textView, i3, this.resourceProvider);
        if (this.h) {
            i = 2131742699;
        } else {
            i = 2131742622;
        }
        textView.setText(fi6.M0(i, null));
        TextView m = zs8.m(linearLayout, textView, x2f.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        xyb.X(m, vxb.t6, this.resourceProvider);
        if (this.h) {
            i2 = 2131742698;
        } else {
            i2 = 2131742621;
        }
        m.setText(fi6.M0(i2, null));
        linearLayout.addView(m, x2f.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, x2f.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), x2f.l(1.0f, -1, 0));
        o61 o61Var = new o61(this.resourceProvider, context, true);
        this.e = o61Var;
        o61Var.f();
        this.e.setText(fi6.M0(2131742707, null));
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final u3d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u3d u3dVar = this.b;
                switch (b) {
                    case 0:
                        u3dVar.finishFragment();
                        return;
                    default:
                        u3dVar.a0();
                        return;
                }
            }
        });
        linearLayout.addView(this.e, x2f.t(-1, 48, 1, 0, 24, 0, 0));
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
