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
public final class a9d extends e {
    public final String[] a;
    public final int[] b;
    public final j6d c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public l61 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public a9d(ArrayList arrayList, j6d j6dVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            vi6.i("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = j6dVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = ho4.g(i2, i2, 1, arrayList2)) {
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

    public final void Z() {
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
            z &= !((h9d) obj).getWord().isEmpty();
        }
        l61 l61Var = this.h;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        l61Var.setVisibility(i);
        l61 l61Var2 = this.h;
        if (z && !this.y) {
            z2 = true;
        }
        l61Var2.setEnabled(z2);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        oya oyaVar = new oya(context, null);
        oyaVar.setDelegate(new cx0(this, (byte) 3));
        r1c.h(p0c.X5, this.resourceProvider, oyaVar);
        this.fragmentView = oyaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, bm.M(96.0f), 0, 0);
        oyaVar.addView(this.e, n6f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i2 = p0c.A6;
        r1c.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(2131231249);
        ImageView imageView3 = this.f;
        int i3 = p0c.c6;
        r1c.R(imageView3, p0c.d0(p0c.u0(i3, this.resourceProvider), 3, -1), null, r1c.M(i3), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final a9d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a9d a9dVar = this.b;
                switch (b) {
                    case 0:
                        a9dVar.finishFragment();
                        return;
                    default:
                        int[] iArr = a9dVar.b;
                        ArrayList arrayList = a9dVar.d;
                        if (!a9dVar.y && arrayList.size() == iArr.length) {
                            boolean z = l21.a;
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                if (((h9d) obj).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i5 = 0; i5 < iArr.length; i5++) {
                                h9d h9dVar = (h9d) arrayList.get(i5);
                                boolean equalsIgnoreCase = a9dVar.a[iArr[i5]].equalsIgnoreCase(h9dVar.getWord());
                                if (!equalsIgnoreCase && h9dVar.w) {
                                    bm.F3(h9dVar);
                                }
                                h9dVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                a9dVar.y = true;
                                a9dVar.Z();
                                bm.x1(a9dVar.fragmentView);
                                j6d j6dVar = a9dVar.c;
                                if (j6dVar != null) {
                                    j6dVar.run();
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
        oyaVar.addView(this.f, n6f.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.setAspectFit(true);
        mf0Var.getImageReceiver().d = bm.u0();
        uz6.e0(bm.u0()).g2(mf0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        mf0Var.getImageReceiver().M(1);
        linearLayout.addView(mf0Var, n6f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        vu8.y(textView, i2, this.resourceProvider, null, 2131742393);
        TextView j = nu9.j(linearLayout, textView, n6f.t(-1, -2, 1, 32, 0, 32, 10), context);
        j.setTextSize(1, 14.0f);
        j.setGravity(1);
        r1c.X(j, p0c.t6, this.resourceProvider);
        int[] iArr = this.b;
        nu9.r(null, null, 2131742392, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, j);
        linearLayout.addView(j, n6f.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, n6f.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            arrayList.add(((h9d) obj).getWord());
        }
        arrayList2.clear();
        for (int i5 = 0; i5 < iArr.length; i5++) {
            h9d h9dVar = new h9d(iArr[i5], this.resourceProvider, context, false);
            if (i5 < arrayList.size()) {
                h9dVar.setText((String) arrayList.get(i5));
            }
            h9dVar.setOnTextChangedListener(new j6d(this, (byte) 5));
            h9dVar.setOnNextListener(new h6c(this, i5, h9dVar, (byte) 8));
            if (i5 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout2.addView(h9dVar, n6f.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(h9dVar);
        }
        linearLayout.addView(new View(context), n6f.l(1.0f, -1, 0));
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.h = l61Var;
        l61Var.f();
        this.h.setText(wi6.M0(2131742625, null));
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final a9d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a9d a9dVar = this.b;
                switch (b) {
                    case 0:
                        a9dVar.finishFragment();
                        return;
                    default:
                        int[] iArr2 = a9dVar.b;
                        ArrayList arrayList3 = a9dVar.d;
                        if (!a9dVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = l21.a;
                            int size2 = arrayList3.size();
                            int i42 = 0;
                            while (i42 < size2) {
                                Object obj2 = arrayList3.get(i42);
                                i42++;
                                if (((h9d) obj2).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i52 = 0; i52 < iArr2.length; i52++) {
                                h9d h9dVar2 = (h9d) arrayList3.get(i52);
                                boolean equalsIgnoreCase = a9dVar.a[iArr2[i52]].equalsIgnoreCase(h9dVar2.getWord());
                                if (!equalsIgnoreCase && h9dVar2.w) {
                                    bm.F3(h9dVar2);
                                }
                                h9dVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                a9dVar.y = true;
                                a9dVar.Z();
                                bm.x1(a9dVar.fragmentView);
                                j6d j6dVar = a9dVar.c;
                                if (j6dVar != null) {
                                    j6dVar.run();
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
        linearLayout.addView(this.h, n6f.t(-1, 48, 1, 0, 24, 0, 0));
        Z();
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
