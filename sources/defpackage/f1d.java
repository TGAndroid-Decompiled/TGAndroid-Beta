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
public final class f1d extends e {
    public final String[] a;
    public final int[] b;
    public final hqc c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public b61 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public f1d(ArrayList arrayList, hqc hqcVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            pf6.i("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = hqcVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = en4.g(i2, i2, 1, arrayList2)) {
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
            z &= !((l1d) obj).getWord().isEmpty();
        }
        b61 b61Var = this.h;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        b61Var.setVisibility(i);
        b61 b61Var2 = this.h;
        if (z && !this.y) {
            z2 = true;
        }
        b61Var2.setEnabled(z2);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        psa psaVar = new psa(context, null);
        psaVar.setDelegate(new ww0(this, (byte) 3));
        uub.h(wtb.d6, this.resourceProvider, psaVar);
        this.fragmentView = psaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, pl.M(96.0f), 0, 0);
        psaVar.addView(this.e, sye.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pl.M(36.0f), 0, pl.M(36.0f), pl.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i2 = wtb.G6;
        uub.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(2131231247);
        ImageView imageView3 = this.f;
        int i3 = wtb.i6;
        uub.R(imageView3, wtb.f0(wtb.v0(i3, this.resourceProvider), 3, -1), null, uub.M(i3), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final f1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                f1d f1dVar = this.b;
                switch (b) {
                    case 0:
                        f1dVar.finishFragment();
                        return;
                    default:
                        int[] iArr = f1dVar.b;
                        ArrayList arrayList = f1dVar.d;
                        if (!f1dVar.y && arrayList.size() == iArr.length) {
                            boolean z = e21.a;
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                if (((l1d) obj).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i5 = 0; i5 < iArr.length; i5++) {
                                l1d l1dVar = (l1d) arrayList.get(i5);
                                boolean equalsIgnoreCase = f1dVar.a[iArr[i5]].equalsIgnoreCase(l1dVar.getWord());
                                if (!equalsIgnoreCase && l1dVar.w) {
                                    pl.D3(l1dVar);
                                }
                                l1dVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                f1dVar.y = true;
                                f1dVar.Z();
                                pl.v1(f1dVar.fragmentView);
                                hqc hqcVar = f1dVar.c;
                                if (hqcVar != null) {
                                    hqcVar.run();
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
        psaVar.addView(this.f, sye.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        bf0 bf0Var = new bf0(context);
        bf0Var.setAspectFit(true);
        bf0Var.getImageReceiver().d = pl.u0();
        iw6.d0(pl.u0()).f2(bf0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        bf0Var.getImageReceiver().N(1);
        linearLayout.addView(bf0Var, sye.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(1);
        op8.x(textView, i2, this.resourceProvider, null, 2131742560);
        TextView m = op8.m(linearLayout, textView, sye.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        uub.X(m, wtb.z6, this.resourceProvider);
        int[] iArr = this.b;
        ep9.q(null, null, 2131742559, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, sye.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, sye.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            arrayList.add(((l1d) obj).getWord());
        }
        arrayList2.clear();
        for (int i5 = 0; i5 < iArr.length; i5++) {
            l1d l1dVar = new l1d(iArr[i5], this.resourceProvider, context, false);
            if (i5 < arrayList.size()) {
                l1dVar.setText((String) arrayList.get(i5));
            }
            l1dVar.setOnTextChangedListener(new hqc(this, (byte) 22));
            l1dVar.setOnNextListener(new jhc(this, i5, l1dVar, (byte) 5));
            if (i5 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout2.addView(l1dVar, sye.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(l1dVar);
        }
        linearLayout.addView(new View(context), sye.l(1.0f, -1, 0));
        b61 b61Var = new b61(this.resourceProvider, context, true);
        this.h = b61Var;
        b61Var.f();
        this.h.setText(qf6.M0(2131742788, null));
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final f1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                f1d f1dVar = this.b;
                switch (b) {
                    case 0:
                        f1dVar.finishFragment();
                        return;
                    default:
                        int[] iArr2 = f1dVar.b;
                        ArrayList arrayList3 = f1dVar.d;
                        if (!f1dVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = e21.a;
                            int size2 = arrayList3.size();
                            int i42 = 0;
                            while (i42 < size2) {
                                Object obj2 = arrayList3.get(i42);
                                i42++;
                                if (((l1d) obj2).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i52 = 0; i52 < iArr2.length; i52++) {
                                l1d l1dVar2 = (l1d) arrayList3.get(i52);
                                boolean equalsIgnoreCase = f1dVar.a[iArr2[i52]].equalsIgnoreCase(l1dVar2.getWord());
                                if (!equalsIgnoreCase && l1dVar2.w) {
                                    pl.D3(l1dVar2);
                                }
                                l1dVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                f1dVar.y = true;
                                f1dVar.Z();
                                pl.v1(f1dVar.fragmentView);
                                hqc hqcVar = f1dVar.c;
                                if (hqcVar != null) {
                                    hqcVar.run();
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
        linearLayout.addView(this.h, sye.t(-1, 48, 1, 0, 24, 0, 0));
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
            scrollView.setPadding(i, pl.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = pl.M(4.0f) + i;
            layoutParams.topMargin = pl.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
