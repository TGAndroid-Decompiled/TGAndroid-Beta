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
import java.util.Arrays;
import java.util.Collections;
import org.telegram.ui.ActionBar.e;
public final class p5d extends e {
    public final String[] a;
    public final int[] b;
    public final z2d c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public o61 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public p5d(ArrayList arrayList, z2d z2dVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            gi6.j("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = z2dVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = io4.g(i2, i2, 1, arrayList2)) {
        }
        Collections.shuffle(arrayList2);
        while (true) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                iArr[i] = ((Integer) arrayList2.get(i)).intValue();
                i++;
            } else {
                Arrays.sort(iArr);
                return;
            }
        }
    }

    public final void a0() {
        boolean z;
        int i;
        if (this.h == null) {
            return;
        }
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (arrayList.size() == this.b.length) {
            z = true;
        } else {
            z = false;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            z &= !((w5d) obj).getWord().isEmpty();
        }
        o61 o61Var = this.h;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        o61Var.setVisibility(i);
        o61 o61Var2 = this.h;
        if (z && !this.y) {
            z2 = true;
        }
        o61Var2.setEnabled(z2);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        mwa mwaVar = new mwa(context, null);
        mwaVar.setDelegate(new gx0(this, (byte) 3));
        ezb.h(cyb.X5, this.resourceProvider, mwaVar);
        this.fragmentView = mwaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, bm.M(96.0f), 0, 0);
        mwaVar.addView(this.e, h3f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i2 = cyb.A6;
        ezb.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(2131231247);
        ImageView imageView3 = this.f;
        int i3 = cyb.c6;
        ezb.R(imageView3, cyb.c0(cyb.u0(i3, this.resourceProvider), 3, -1), null, ezb.M(i3), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final p5d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p5d p5dVar = this.b;
                switch (b) {
                    case 0:
                        p5dVar.finishFragment();
                        return;
                    default:
                        int[] iArr = p5dVar.b;
                        ArrayList arrayList = p5dVar.d;
                        if (!p5dVar.y && arrayList.size() == iArr.length) {
                            boolean z = o21.a;
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                if (((w5d) obj).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i5 = 0; i5 < iArr.length; i5++) {
                                w5d w5dVar = (w5d) arrayList.get(i5);
                                boolean equalsIgnoreCase = p5dVar.a[iArr[i5]].equalsIgnoreCase(w5dVar.getWord());
                                if (!equalsIgnoreCase && w5dVar.w) {
                                    bm.E3(w5dVar);
                                }
                                w5dVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                p5dVar.y = true;
                                p5dVar.a0();
                                bm.w1(p5dVar.fragmentView);
                                z2d z2dVar = p5dVar.c;
                                if (z2dVar != null) {
                                    z2dVar.run();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        mwaVar.addView(this.f, h3f.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.setAspectFit(true);
        mf0Var.getImageReceiver().d = bm.u0();
        py6.d0(bm.u0()).f2(mf0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        mf0Var.getImageReceiver().N(1);
        linearLayout.addView(mf0Var, h3f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        ct8.y(textView, i2, this.resourceProvider, null, 2131742476);
        TextView m = ct8.m(linearLayout, textView, h3f.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        ezb.X(m, cyb.t6, this.resourceProvider);
        int[] iArr = this.b;
        ps9.q(null, null, 2131742475, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, h3f.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, h3f.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            arrayList.add(((w5d) obj).getWord());
        }
        arrayList2.clear();
        for (int i5 = 0; i5 < iArr.length; i5++) {
            w5d w5dVar = new w5d(iArr[i5], this.resourceProvider, context, false);
            if (i5 < arrayList.size()) {
                w5dVar.setText((String) arrayList.get(i5));
            }
            w5dVar.setOnTextChangedListener(new z2d(this, (byte) 4));
            w5dVar.setOnNextListener(new k2c(this, i5, w5dVar, (byte) 8));
            if (i5 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout2.addView(w5dVar, h3f.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(w5dVar);
        }
        linearLayout.addView(new View(context), h3f.l(1.0f, -1, 0));
        o61 o61Var = new o61(this.resourceProvider, context, true);
        this.h = o61Var;
        o61Var.f();
        this.h.setText(hi6.M0(2131742707, null));
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final p5d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p5d p5dVar = this.b;
                switch (b) {
                    case 0:
                        p5dVar.finishFragment();
                        return;
                    default:
                        int[] iArr2 = p5dVar.b;
                        ArrayList arrayList3 = p5dVar.d;
                        if (!p5dVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = o21.a;
                            int size2 = arrayList3.size();
                            int i42 = 0;
                            while (i42 < size2) {
                                Object obj2 = arrayList3.get(i42);
                                i42++;
                                if (((w5d) obj2).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i52 = 0; i52 < iArr2.length; i52++) {
                                w5d w5dVar2 = (w5d) arrayList3.get(i52);
                                boolean equalsIgnoreCase = p5dVar.a[iArr2[i52]].equalsIgnoreCase(w5dVar2.getWord());
                                if (!equalsIgnoreCase && w5dVar2.w) {
                                    bm.E3(w5dVar2);
                                }
                                w5dVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                p5dVar.y = true;
                                p5dVar.a0();
                                bm.w1(p5dVar.fragmentView);
                                z2d z2dVar = p5dVar.c;
                                if (z2dVar != null) {
                                    z2dVar.run();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout.addView(this.h, h3f.t(-1, 48, 1, 0, 24, 0, 0));
        a0();
        return this.fragmentView;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.r = i;
        this.s = i2;
        this.w = i3;
        this.x = i4;
        ScrollView scrollView = this.e;
        if (scrollView != null) {
            scrollView.setPadding(i, bm.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = bm.M(4.0f) + i;
            layoutParams.topMargin = bm.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
