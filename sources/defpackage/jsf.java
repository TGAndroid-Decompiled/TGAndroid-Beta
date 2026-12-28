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
public final class jsf extends e {
    public final String[] a;
    public final int[] b;
    public final ehf c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public v61 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public jsf(ArrayList arrayList, ehf ehfVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            ji6.l("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = ehfVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = ss6.g(i2, i2, 1, arrayList2)) {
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
        zua zuaVar = new zua(context, null);
        zuaVar.setDelegate(new ox0(this, (byte) 3));
        cke.h(aje.X5, this.resourceProvider, zuaVar);
        this.fragmentView = zuaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, nm.M(96.0f), 0, 0);
        zuaVar.addView(this.e, nqh.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(36.0f), 0, nm.M(36.0f), nm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i2 = aje.A6;
        cke.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(2131231250);
        ImageView imageView3 = this.f;
        int i3 = aje.c6;
        cke.R(imageView3, aje.d0(aje.u0(i3, this.resourceProvider), 3, -1), null, cke.M(i3), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final jsf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                jsf jsfVar = this.b;
                switch (b) {
                    case 0:
                        jsfVar.finishFragment();
                        return;
                    default:
                        int[] iArr = jsfVar.b;
                        ArrayList arrayList = jsfVar.d;
                        if (!jsfVar.y && arrayList.size() == iArr.length) {
                            boolean z = y21.a;
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                if (((psf) obj).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i5 = 0; i5 < iArr.length; i5++) {
                                psf psfVar = (psf) arrayList.get(i5);
                                boolean equalsIgnoreCase = jsfVar.a[iArr[i5]].equalsIgnoreCase(psfVar.getWord());
                                if (!equalsIgnoreCase && psfVar.w) {
                                    nm.G3(psfVar);
                                }
                                psfVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                jsfVar.y = true;
                                jsfVar.h0();
                                nm.x1(jsfVar.fragmentView);
                                ehf ehfVar = jsfVar.c;
                                if (ehfVar != null) {
                                    ehfVar.run();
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
        zuaVar.addView(this.f, nqh.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        cg0Var.setAspectFit(true);
        cg0Var.getImageReceiver().d = nm.u0();
        sy6.e0(nm.u0()).g2(cg0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        cg0Var.getImageReceiver().M(1);
        linearLayout.addView(cg0Var, nqh.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(1);
        vs8.y(textView, i2, this.resourceProvider, null, 2131742365);
        TextView l = g59.l(linearLayout, textView, nqh.t(-1, -2, 1, 32, 0, 32, 10), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(1);
        cke.X(l, aje.t6, this.resourceProvider);
        int[] iArr = this.b;
        g59.q(null, null, 2131742364, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, l);
        linearLayout.addView(l, nqh.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, nqh.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            arrayList.add(((psf) obj).getWord());
        }
        arrayList2.clear();
        for (int i5 = 0; i5 < iArr.length; i5++) {
            psf psfVar = new psf(iArr[i5], this.resourceProvider, context, false);
            if (i5 < arrayList.size()) {
                psfVar.setText((String) arrayList.get(i5));
            }
            psfVar.setOnTextChangedListener(new ehf(this, (byte) 23));
            psfVar.setOnNextListener(new ame(this, i5, psfVar, (byte) 11));
            if (i5 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout2.addView(psfVar, nqh.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(psfVar);
        }
        linearLayout.addView(new View(context), nqh.l(1.0f, -1, 0));
        v61 v61Var = new v61(this.resourceProvider, context, true);
        this.h = v61Var;
        v61Var.f();
        this.h.setText(ki6.M0(2131742597, null));
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final jsf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                jsf jsfVar = this.b;
                switch (b) {
                    case 0:
                        jsfVar.finishFragment();
                        return;
                    default:
                        int[] iArr2 = jsfVar.b;
                        ArrayList arrayList3 = jsfVar.d;
                        if (!jsfVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = y21.a;
                            int size2 = arrayList3.size();
                            int i42 = 0;
                            while (i42 < size2) {
                                Object obj2 = arrayList3.get(i42);
                                i42++;
                                if (((psf) obj2).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i52 = 0; i52 < iArr2.length; i52++) {
                                psf psfVar2 = (psf) arrayList3.get(i52);
                                boolean equalsIgnoreCase = jsfVar.a[iArr2[i52]].equalsIgnoreCase(psfVar2.getWord());
                                if (!equalsIgnoreCase && psfVar2.w) {
                                    nm.G3(psfVar2);
                                }
                                psfVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                jsfVar.y = true;
                                jsfVar.h0();
                                nm.x1(jsfVar.fragmentView);
                                ehf ehfVar = jsfVar.c;
                                if (ehfVar != null) {
                                    ehfVar.run();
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
        linearLayout.addView(this.h, nqh.t(-1, 48, 1, 0, 24, 0, 0));
        h0();
        return this.fragmentView;
    }

    public final void h0() {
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
            z &= !((psf) obj).getWord().isEmpty();
        }
        v61 v61Var = this.h;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        v61Var.setVisibility(i);
        v61 v61Var2 = this.h;
        if (z && !this.y) {
            z2 = true;
        }
        v61Var2.setEnabled(z2);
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
            scrollView.setPadding(i, nm.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = nm.M(4.0f) + i;
            layoutParams.topMargin = nm.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
