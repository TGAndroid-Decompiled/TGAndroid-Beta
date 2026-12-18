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
public final class bgd extends e {
    public final String[] a;
    public final int[] b;
    public final m6d c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public f71 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public bgd(ArrayList arrayList, m6d m6dVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            nn6.k("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = m6dVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = ny6.e(i2, i2, 1, arrayList2)) {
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

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        l4b l4bVar = new l4b(context, null);
        l4bVar.setDelegate(new ux0(this, (byte) 3));
        m7c.h(j6c.X5, this.resourceProvider, l4bVar);
        this.fragmentView = l4bVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, cm.M(96.0f), 0, 0);
        l4bVar.addView(this.e, zdf.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cm.M(36.0f), 0, cm.M(36.0f), cm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i2 = j6c.A6;
        m7c.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(2131231249);
        ImageView imageView3 = this.f;
        int i3 = j6c.c6;
        m7c.R(imageView3, j6c.c0(j6c.u0(i3, this.resourceProvider), 3, -1), null, m7c.M(i3), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final bgd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bgd bgdVar = this.b;
                switch (b) {
                    case 0:
                        bgdVar.finishFragment();
                        return;
                    default:
                        int[] iArr = bgdVar.b;
                        ArrayList arrayList = bgdVar.d;
                        if (!bgdVar.y && arrayList.size() == iArr.length) {
                            boolean z = g31.a;
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                if (((igd) obj).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i5 = 0; i5 < iArr.length; i5++) {
                                igd igdVar = (igd) arrayList.get(i5);
                                boolean equalsIgnoreCase = bgdVar.a[iArr[i5]].equalsIgnoreCase(igdVar.getWord());
                                if (!equalsIgnoreCase && igdVar.w) {
                                    cm.E3(igdVar);
                                }
                                igdVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                bgdVar.y = true;
                                bgdVar.g0();
                                cm.w1(bgdVar.fragmentView);
                                m6d m6dVar = bgdVar.c;
                                if (m6dVar != null) {
                                    m6dVar.run();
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
        l4bVar.addView(this.f, zdf.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        xf0Var.setAspectFit(true);
        xf0Var.getImageReceiver().d = cm.u0();
        l47.d0(cm.u0()).f2(xf0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        xf0Var.getImageReceiver().M(1);
        linearLayout.addView(xf0Var, zdf.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(1);
        wz8.y(textView, i2, this.resourceProvider, null, 2131742438);
        TextView m = wz8.m(linearLayout, textView, zdf.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        m7c.X(m, j6c.t6, this.resourceProvider);
        int[] iArr = this.b;
        le9.r(null, null, 2131742437, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, zdf.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, zdf.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            arrayList.add(((igd) obj).getWord());
        }
        arrayList2.clear();
        for (int i5 = 0; i5 < iArr.length; i5++) {
            igd igdVar = new igd(iArr[i5], this.resourceProvider, context, false);
            if (i5 < arrayList.size()) {
                igdVar.setText((String) arrayList.get(i5));
            }
            igdVar.setOnTextChangedListener(new m6d(this, (byte) 16));
            igdVar.setOnNextListener(new xac(this, i5, igdVar, (byte) 9));
            if (i5 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout2.addView(igdVar, zdf.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(igdVar);
        }
        linearLayout.addView(new View(context), zdf.l(1.0f, -1, 0));
        f71 f71Var = new f71(this.resourceProvider, context, true);
        this.h = f71Var;
        f71Var.f();
        this.h.setText(on6.M0(2131742670, null));
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final bgd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bgd bgdVar = this.b;
                switch (b) {
                    case 0:
                        bgdVar.finishFragment();
                        return;
                    default:
                        int[] iArr2 = bgdVar.b;
                        ArrayList arrayList3 = bgdVar.d;
                        if (!bgdVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = g31.a;
                            int size2 = arrayList3.size();
                            int i42 = 0;
                            while (i42 < size2) {
                                Object obj2 = arrayList3.get(i42);
                                i42++;
                                if (((igd) obj2).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i52 = 0; i52 < iArr2.length; i52++) {
                                igd igdVar2 = (igd) arrayList3.get(i52);
                                boolean equalsIgnoreCase = bgdVar.a[iArr2[i52]].equalsIgnoreCase(igdVar2.getWord());
                                if (!equalsIgnoreCase && igdVar2.w) {
                                    cm.E3(igdVar2);
                                }
                                igdVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                bgdVar.y = true;
                                bgdVar.g0();
                                cm.w1(bgdVar.fragmentView);
                                m6d m6dVar = bgdVar.c;
                                if (m6dVar != null) {
                                    m6dVar.run();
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
        linearLayout.addView(this.h, zdf.t(-1, 48, 1, 0, 24, 0, 0));
        g0();
        return this.fragmentView;
    }

    public final void g0() {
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
            z &= !((igd) obj).getWord().isEmpty();
        }
        f71 f71Var = this.h;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        f71Var.setVisibility(i);
        f71 f71Var2 = this.h;
        if (z && !this.y) {
            z2 = true;
        }
        f71Var2.setEnabled(z2);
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
            scrollView.setPadding(i, cm.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = cm.M(4.0f) + i;
            layoutParams.topMargin = cm.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
