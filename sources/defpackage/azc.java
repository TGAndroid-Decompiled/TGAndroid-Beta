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
public final class azc extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public o51 e;
    public Runnable f;
    public boolean h;

    public azc() {
        super(null);
        this.a = new ArrayList();
    }

    public final void Z() {
        ArrayList arrayList = this.a;
        if (arrayList.size() != 12 && arrayList.size() != 24) {
            return;
        }
        k0d k0dVar = new k0d(arrayList, new lpc(this, (byte) 21));
        k0dVar.setCurrentAccount(this.currentAccount);
        presentFragment(k0dVar);
    }

    public final void a0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(syc.j0(0, size, this.resourceProvider, context, arrayList), vxe.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), vxe.o(10, 0));
            this.d.addView(syc.j0(size, arrayList.size(), this.resourceProvider, context, arrayList), vxe.p(0, -2, 1.0f, 48));
            o51 o51Var = this.e;
            if (o51Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                o51Var.setEnabled(z);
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
        cub.h(etb.d6, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, gl.M(96.0f), 0, 0);
        frameLayout.addView(this.b, vxe.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(gl.M(36.0f), 0, gl.M(36.0f), gl.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i3 = etb.G6;
        cub.s(imageView2, i3, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(2131231247);
        ImageView imageView3 = this.c;
        int i4 = etb.i6;
        cub.R(imageView3, etb.f0(etb.v0(i4, this.resourceProvider), 3, -1), null, cub.M(i4), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final azc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                azc azcVar = this.b;
                switch (b) {
                    case 0:
                        azcVar.finishFragment();
                        return;
                    default:
                        azcVar.Z();
                        return;
                }
            }
        });
        frameLayout.addView(this.c, vxe.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        ne0 ne0Var = new ne0(context);
        ne0Var.setAspectFit(true);
        ne0Var.getImageReceiver().d = gl.u0();
        nv6.d0(gl.u0()).f2(ne0Var, "RestrictedEmoji", "📝", "100_100");
        ne0Var.getImageReceiver().N(1);
        linearLayout.addView(ne0Var, vxe.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        cub.X(textView, i3, this.resourceProvider);
        if (this.h) {
            i = 2131742784;
        } else {
            i = 2131742707;
        }
        textView.setText(ue6.M0(i, null));
        TextView m = zo8.m(linearLayout, textView, vxe.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        cub.X(m, etb.z6, this.resourceProvider);
        if (this.h) {
            i2 = 2131742783;
        } else {
            i2 = 2131742706;
        }
        m.setText(ue6.M0(i2, null));
        linearLayout.addView(m, vxe.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, vxe.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), vxe.l(1.0f, -1, 0));
        o51 o51Var = new o51(this.resourceProvider, context, true);
        this.e = o51Var;
        o51Var.f();
        this.e.setText(ue6.M0(2131742792, null));
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final azc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                azc azcVar = this.b;
                switch (b) {
                    case 0:
                        azcVar.finishFragment();
                        return;
                    default:
                        azcVar.Z();
                        return;
                }
            }
        });
        linearLayout.addView(this.e, vxe.t(-1, 48, 1, 0, 24, 0, 0));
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
            scrollView.setPadding(i, gl.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = gl.M(4.0f) + i;
            layoutParams.topMargin = gl.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
