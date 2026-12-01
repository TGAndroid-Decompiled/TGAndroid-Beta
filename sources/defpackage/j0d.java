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
public final class j0d extends e {
    public final String[] a;
    public final int[] b;
    public final kpc c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public o51 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public j0d(ArrayList arrayList, kpc kpcVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            ue6.j("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = kpcVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = of4.g(i2, i2, 1, arrayList2)) {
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
            z &= !((p0d) obj).getWord().isEmpty();
        }
        o51 o51Var = this.h;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        o51Var.setVisibility(i);
        o51 o51Var2 = this.h;
        if (z && !this.y) {
            z2 = true;
        }
        o51Var2.setEnabled(z2);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        vra vraVar = new vra(context, null);
        vraVar.setDelegate(new jw0(this, (byte) 3));
        aub.h(ctb.d6, this.resourceProvider, vraVar);
        this.fragmentView = vraVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, gl.M(96.0f), 0, 0);
        vraVar.addView(this.e, uxe.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(gl.M(36.0f), 0, gl.M(36.0f), gl.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i2 = ctb.G6;
        aub.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(2131231247);
        ImageView imageView3 = this.f;
        int i3 = ctb.i6;
        aub.R(imageView3, ctb.f0(ctb.v0(i3, this.resourceProvider), 3, -1), null, aub.M(i3), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final j0d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j0d j0dVar = this.b;
                switch (b) {
                    case 0:
                        j0dVar.finishFragment();
                        return;
                    default:
                        int[] iArr = j0dVar.b;
                        ArrayList arrayList = j0dVar.d;
                        if (!j0dVar.y && arrayList.size() == iArr.length) {
                            boolean z = r11.a;
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                if (((p0d) obj).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i5 = 0; i5 < iArr.length; i5++) {
                                p0d p0dVar = (p0d) arrayList.get(i5);
                                boolean equalsIgnoreCase = j0dVar.a[iArr[i5]].equalsIgnoreCase(p0dVar.getWord());
                                if (!equalsIgnoreCase && p0dVar.w) {
                                    gl.C3(p0dVar);
                                }
                                p0dVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                j0dVar.y = true;
                                j0dVar.Y();
                                gl.u1(j0dVar.fragmentView);
                                kpc kpcVar = j0dVar.c;
                                if (kpcVar != null) {
                                    kpcVar.run();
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
        vraVar.addView(this.f, uxe.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        ne0 ne0Var = new ne0(context);
        ne0Var.setAspectFit(true);
        ne0Var.getImageReceiver().d = gl.u0();
        ov6.d0(gl.u0()).f2(ne0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        ne0Var.getImageReceiver().N(1);
        linearLayout.addView(ne0Var, uxe.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        yo8.x(textView, i2, this.resourceProvider, null, 2131742569);
        TextView m = yo8.m(linearLayout, textView, uxe.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        aub.X(m, ctb.z6, this.resourceProvider);
        int[] iArr = this.b;
        mm9.q(null, null, 2131742568, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, uxe.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, uxe.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            arrayList.add(((p0d) obj).getWord());
        }
        arrayList2.clear();
        for (int i5 = 0; i5 < iArr.length; i5++) {
            p0d p0dVar = new p0d(iArr[i5], this.resourceProvider, context, false);
            if (i5 < arrayList.size()) {
                p0dVar.setText((String) arrayList.get(i5));
            }
            p0dVar.setOnTextChangedListener(new kpc(this, (byte) 21));
            p0dVar.setOnNextListener(new uuc(this, i5, p0dVar, (byte) 4));
            if (i5 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout2.addView(p0dVar, uxe.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(p0dVar);
        }
        linearLayout.addView(new View(context), uxe.l(1.0f, -1, 0));
        o51 o51Var = new o51(this.resourceProvider, context, true);
        this.h = o51Var;
        o51Var.f();
        this.h.setText(ve6.M0(2131742797, null));
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final j0d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j0d j0dVar = this.b;
                switch (b) {
                    case 0:
                        j0dVar.finishFragment();
                        return;
                    default:
                        int[] iArr2 = j0dVar.b;
                        ArrayList arrayList3 = j0dVar.d;
                        if (!j0dVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = r11.a;
                            int size2 = arrayList3.size();
                            int i42 = 0;
                            while (i42 < size2) {
                                Object obj2 = arrayList3.get(i42);
                                i42++;
                                if (((p0d) obj2).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i52 = 0; i52 < iArr2.length; i52++) {
                                p0d p0dVar2 = (p0d) arrayList3.get(i52);
                                boolean equalsIgnoreCase = j0dVar.a[iArr2[i52]].equalsIgnoreCase(p0dVar2.getWord());
                                if (!equalsIgnoreCase && p0dVar2.w) {
                                    gl.C3(p0dVar2);
                                }
                                p0dVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                j0dVar.y = true;
                                j0dVar.Y();
                                gl.u1(j0dVar.fragmentView);
                                kpc kpcVar = j0dVar.c;
                                if (kpcVar != null) {
                                    kpcVar.run();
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
        linearLayout.addView(this.h, uxe.t(-1, 48, 1, 0, 24, 0, 0));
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
            scrollView.setPadding(i, gl.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = gl.M(4.0f) + i;
            layoutParams.topMargin = gl.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
