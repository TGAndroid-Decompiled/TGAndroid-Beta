package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public abstract class ab1 extends FrameLayout implements e8c, hz7 {
    public static final int K = 0;
    public boolean H;
    public final jb I;
    public pa1 J;
    public final ag0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final y5d d;
    public final e e;
    public final ArrayList f;
    public ha1 h;
    public final z5d n;
    public final ya1[] r;
    public oa1 s;
    public int w;
    public final s3b x;
    public int y;

    public ab1(Context context, e eVar, ka5 ka5Var, s3b s3bVar) {
        super(context);
        z5d xo9Var;
        float f;
        this.b = new ArrayList();
        this.f = new ArrayList();
        ya1[] ya1VarArr = new ya1[5];
        this.r = ya1VarArr;
        this.I = new jb(this, (byte) 1);
        this.e = eVar;
        this.x = s3bVar;
        if (s3bVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        ya1VarArr[0] = new ya1(xo6.M0(2131750719, null), 0, new qa1(this));
        ya1VarArr[1] = new ya1(xo6.M0(2131748287, null), 1, new va1(this));
        ya1VarArr[2] = new ya1(xo6.M0(2131744967, null), 2, new sa1(this));
        ya1VarArr[3] = new ya1(xo6.M0(2131747950, null), 3, new xa1(this));
        int i = 0;
        while (true) {
            ya1[] ya1VarArr2 = this.r;
            if (i >= ya1VarArr2.length) {
                break;
            }
            ya1 ya1Var = ya1VarArr2[i];
            if (ya1Var != null) {
                this.f.add(i, ya1Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        if (s3bVar == null) {
            xo9Var = new z5d(getContext(), null);
        } else {
            xo9Var = new xo9(context, eVar.getResourceProvider(), s3bVar);
        }
        this.n = xo9Var;
        xo9Var.setAllowDisallowInterceptTouch(false);
        if (ka5Var != null) {
            ka5Var.c(xo9Var);
        }
        if (ka5Var == null && s3bVar == null) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        addView(xo9Var, mgf.d(-1, -1.0f, 48, 0.0f, f, 0.0f, 0.0f));
        y5d m = xo9Var.m(ka5Var != null ? -2 : 3, true);
        this.d = m;
        frameLayout.addView(m, mgf.c(48.0f, -1));
        if (ka5Var != null) {
            frameLayout.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        }
        addView(frameLayout, mgf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        xo9Var.setAdapter(new la1(this, context, ka5Var, eVar, s3bVar));
        LinearLayout linearLayout = new LinearLayout(context);
        n9c.h(l8c.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, mgf.c(48.0f, -1));
        cn.X3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ag0 ag0Var = new ag0(true);
        this.a = ag0Var;
        imageView.setImageDrawable(ag0Var);
        int i2 = l8c.s8;
        ag0Var.a(l8c.v0(null, i2, false));
        int i3 = l8c.t8;
        l4a d0 = l8c.d0(l8c.v0(null, i3, false), 1, -1);
        j9c M = n9c.M(i3);
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M, null);
        imageView.setContentDescription(xo6.M0(2131751964, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(cn.M(54.0f), -1));
        this.b.add(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ab1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ab1 ab1Var = this.b;
                switch (b) {
                    case 0:
                        ab1Var.J.A();
                        return;
                    default:
                        ab1Var.J.clear();
                        return;
                }
            }
        });
        kp kpVar = new kp(context, true, true, true);
        kpVar.setTextSize(cn.M(18.0f));
        kpVar.setTypeface(cn.o());
        n9c.U(kpVar, i2, null);
        linearLayout.addView(kpVar, mgf.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(kpVar);
        t7 t7Var = new t7(context, null, l8c.v0(null, i3, false), l8c.v0(null, i2, false), false, null);
        t7Var.setIcon(2131232107);
        if (t7Var.getBackground() != null) {
            Drawable background = t7Var.getBackground();
            j9c M2 = n9c.M(i3);
            t7Var.setBackground(background);
            n9c.j(t7Var, background, null, M2, null);
        }
        if (t7Var.getIconView() != null) {
            n9c.s(t7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        t7Var.setContentDescription(xo6.M0(2131751521, null));
        t7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(t7Var, new LinearLayout.LayoutParams(cn.M(54.0f), -1));
        this.b.add(t7Var);
        t7Var.setOnClickListener(new View.OnClickListener(this) {
            public final ab1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ab1 ab1Var = this.b;
                switch (b) {
                    case 0:
                        ab1Var.J.A();
                        return;
                    default:
                        ab1Var.J.clear();
                        return;
                }
            }
        });
    }

    public final uo9 a(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof za1) {
            return ((za1) view).a;
        }
        return (uo9) view;
    }

    public final void b(ga1 ga1Var, ra1 ra1Var) {
        boolean z;
        uo9 listView = getListView();
        if (ra1Var.e == 2) {
            if (listView.getAdapter() instanceof sa1) {
                sa1 sa1Var = (sa1) listView.getAdapter();
                PhotoViewer r0 = PhotoViewer.r0();
                e eVar = this.e;
                r0.U1(null, eVar, null);
                oa1 oa1Var = this.s;
                if (oa1Var == null) {
                    oa1Var = new oa1(this);
                    this.s = oa1Var;
                }
                oa1Var.a = listView;
                File file = ga1Var.a;
                File file2 = ga1Var.a;
                String lowerCase = file.getName().toLowerCase();
                if (!file.getName().endsWith("mp4") && !file.getName().endsWith(".jpg") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".gif")) {
                    cn.w2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
                } else {
                    ArrayList arrayList = new ArrayList();
                    String path = file2.getPath();
                    if (ga1Var.d == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new a27(0, path, 0, z, 0, 0));
                    PhotoViewer.r0().p1(arrayList, 0, -1, false, this.s, null);
                }
            } else {
                return;
            }
        }
        if (ra1Var.e == 3) {
            if (MediaController.x().H(ga1Var.f)) {
                if (!MediaController.x().G()) {
                    MediaController.x().P(ga1Var.f, true);
                    return;
                } else {
                    MediaController.x().Q(ga1Var.f);
                    return;
                }
            }
            MediaController.x().Q(ga1Var.f);
        }
    }

    public final void c(ta1 ta1Var, va1 va1Var, uo9 uo9Var) {
        ArrayList arrayList = va1Var.e;
        PhotoViewer.r0().U1(null, this.e, null);
        oa1 oa1Var = this.s;
        if (oa1Var == null) {
            oa1Var = new oa1(this);
            this.s = oa1Var;
        }
        oa1Var.a = uo9Var;
        if (arrayList.indexOf(ta1Var) >= 0) {
            PhotoViewer.r0().p1(va1Var.r, arrayList.indexOf(ta1Var), -1, false, this.s, null);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab1.d():void");
    }

    public final void e() {
        int i = 0;
        while (true) {
            z5d z5dVar = this.n;
            if (i < z5dVar.getViewPages().length) {
                uo9 a = a(z5dVar.getViewPages()[i]);
                if (a != null) {
                    cn.Z3(a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public uo9 getListView() {
        return a(this.n.getCurrentView());
    }

    public z5d getViewPager() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.I);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.I);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    public void setCacheModel(ha1 ha1Var) {
        this.h = ha1Var;
        d();
    }

    public void setDelegate(pa1 pa1Var) {
        this.J = pa1Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.a.a(l8c.v0(null, l8c.s8, false));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
