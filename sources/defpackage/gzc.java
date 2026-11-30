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
public final class gzc extends e {
    public final String[] a;
    public final int[] b;
    public final zoc c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public d51 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public gzc(ArrayList arrayList, zoc zocVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            wd6.i("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = zocVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = se4.g(i2, i2, 1, arrayList2)) {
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

    public final void Y() {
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
            z &= !((mzc) obj).getWord().isEmpty();
        }
        d51 d51Var = this.h;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        d51Var.setVisibility(i);
        d51 d51Var2 = this.h;
        if (z && !this.y) {
            z2 = true;
        }
        d51Var2.setEnabled(z2);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        rqa rqaVar = new rqa(context, null);
        rqaVar.setDelegate(new yv0(this, (byte) 3));
        vsb.h(xrb.d6, this.resourceProvider, rqaVar);
        this.fragmentView = rqaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, hl.M(96.0f), 0, 0);
        rqaVar.addView(this.e, rwe.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hl.M(36.0f), 0, hl.M(36.0f), hl.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i2 = xrb.G6;
        vsb.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(2131231247);
        ImageView imageView3 = this.f;
        int i3 = xrb.i6;
        vsb.R(imageView3, xrb.f0(xrb.v0(i3, this.resourceProvider), 3, -1), null, vsb.M(i3), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final gzc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gzc gzcVar = this.b;
                switch (b) {
                    case 0:
                        gzcVar.finishFragment();
                        return;
                    default:
                        int[] iArr = gzcVar.b;
                        ArrayList arrayList = gzcVar.d;
                        if (!gzcVar.y && arrayList.size() == iArr.length) {
                            boolean z = g11.a;
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                if (((mzc) obj).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i5 = 0; i5 < iArr.length; i5++) {
                                mzc mzcVar = (mzc) arrayList.get(i5);
                                boolean equalsIgnoreCase = gzcVar.a[iArr[i5]].equalsIgnoreCase(mzcVar.getWord());
                                if (!equalsIgnoreCase && mzcVar.w) {
                                    hl.C3(mzcVar);
                                }
                                mzcVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                gzcVar.y = true;
                                gzcVar.Y();
                                hl.u1(gzcVar.fragmentView);
                                zoc zocVar = gzcVar.c;
                                if (zocVar != null) {
                                    zocVar.run();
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
        rqaVar.addView(this.f, rwe.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        de0 de0Var = new de0(context);
        de0Var.setAspectFit(true);
        de0Var.getImageReceiver().d = hl.u0();
        qu6.d0(hl.u0()).f2(de0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        de0Var.getImageReceiver().N(1);
        linearLayout.addView(de0Var, rwe.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(1);
        tn8.x(textView, i2, this.resourceProvider, null, 2131742569);
        TextView m = tn8.m(linearLayout, textView, rwe.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        vsb.X(m, xrb.z6, this.resourceProvider);
        int[] iArr = this.b;
        jl9.q(null, null, 2131742568, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, rwe.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, rwe.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            arrayList.add(((mzc) obj).getWord());
        }
        arrayList2.clear();
        for (int i5 = 0; i5 < iArr.length; i5++) {
            mzc mzcVar = new mzc(iArr[i5], this.resourceProvider, context, false);
            if (i5 < arrayList.size()) {
                mzcVar.setText((String) arrayList.get(i5));
            }
            mzcVar.setOnTextChangedListener(new zoc(this, (byte) 19));
            mzcVar.setOnNextListener(new rtc(this, i5, mzcVar, (byte) 4));
            if (i5 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout2.addView(mzcVar, rwe.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(mzcVar);
        }
        linearLayout.addView(new View(context), rwe.l(1.0f, -1, 0));
        d51 d51Var = new d51(this.resourceProvider, context, true);
        this.h = d51Var;
        d51Var.f();
        this.h.setText(xd6.M0(2131742797, null));
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final gzc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gzc gzcVar = this.b;
                switch (b) {
                    case 0:
                        gzcVar.finishFragment();
                        return;
                    default:
                        int[] iArr2 = gzcVar.b;
                        ArrayList arrayList3 = gzcVar.d;
                        if (!gzcVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = g11.a;
                            int size2 = arrayList3.size();
                            int i42 = 0;
                            while (i42 < size2) {
                                Object obj2 = arrayList3.get(i42);
                                i42++;
                                if (((mzc) obj2).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i52 = 0; i52 < iArr2.length; i52++) {
                                mzc mzcVar2 = (mzc) arrayList3.get(i52);
                                boolean equalsIgnoreCase = gzcVar.a[iArr2[i52]].equalsIgnoreCase(mzcVar2.getWord());
                                if (!equalsIgnoreCase && mzcVar2.w) {
                                    hl.C3(mzcVar2);
                                }
                                mzcVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                gzcVar.y = true;
                                gzcVar.Y();
                                hl.u1(gzcVar.fragmentView);
                                zoc zocVar = gzcVar.c;
                                if (zocVar != null) {
                                    zocVar.run();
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
        linearLayout.addView(this.h, rwe.t(-1, 48, 1, 0, 24, 0, 0));
        Y();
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
            scrollView.setPadding(i, hl.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = hl.M(4.0f) + i;
            layoutParams.topMargin = hl.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
