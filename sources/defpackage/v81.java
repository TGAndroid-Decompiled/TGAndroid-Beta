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
public abstract class v81 extends FrameLayout implements evb, qp7 {
    public static final int H = 0;
    public boolean E;
    public final gb F;
    public k81 G;
    public final ee0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final lqc d;
    public final e e;
    public final ArrayList f;
    public c81 h;
    public final mqc n;
    public final t81[] r;
    public j81 s;
    public int w;
    public final tra x;
    public int y;

    public v81(Context context, e eVar, n25 n25Var, tra traVar) {
        super(context);
        mqc wd9Var;
        float f;
        this.b = new ArrayList();
        this.f = new ArrayList();
        t81[] t81VarArr = new t81[5];
        this.r = t81VarArr;
        this.F = new gb(this, (byte) 1);
        this.e = eVar;
        this.x = traVar;
        if (traVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        t81VarArr[0] = new t81(ag6.M0(2131750753, null), 0, new l81(this));
        t81VarArr[1] = new t81(ag6.M0(2131748394, null), 1, new q81(this));
        t81VarArr[2] = new t81(ag6.M0(2131745086, null), 2, new n81(this));
        t81VarArr[3] = new t81(ag6.M0(2131748062, null), 3, new s81(this));
        int i = 0;
        while (true) {
            t81[] t81VarArr2 = this.r;
            if (i >= t81VarArr2.length) {
                break;
            }
            t81 t81Var = t81VarArr2[i];
            if (t81Var != null) {
                this.f.add(i, t81Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        if (traVar == null) {
            wd9Var = new mqc(getContext(), null);
        } else {
            wd9Var = new wd9(context, eVar.getResourceProvider(), traVar);
        }
        this.n = wd9Var;
        wd9Var.setAllowDisallowInterceptTouch(false);
        if (n25Var != null) {
            n25Var.c(wd9Var);
        }
        if (n25Var == null && traVar == null) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        addView(wd9Var, j0f.d(-1, -1.0f, 48, 0.0f, f, 0.0f, 0.0f));
        lqc k = wd9Var.k(n25Var != null ? -2 : 3, true);
        this.d = k;
        frameLayout.addView(k, j0f.c(48.0f, -1));
        if (n25Var != null) {
            frameLayout.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        }
        addView(frameLayout, j0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        wd9Var.setAdapter(new g81(this, context, n25Var, eVar, traVar));
        LinearLayout linearLayout = new LinearLayout(context);
        jwb.h(lvb.d6, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, j0f.c(48.0f, -1));
        pl.V3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ee0 ee0Var = new ee0(true);
        this.a = ee0Var;
        imageView.setImageDrawable(ee0Var);
        int i2 = lvb.y8;
        ee0Var.a(lvb.w0(null, i2, false));
        int i3 = lvb.z8;
        fg0 f0 = lvb.f0(lvb.w0(null, i3, false), 1, -1);
        fwb M = jwb.M(i3);
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, M, null);
        imageView.setContentDescription(ag6.M0(2131751998, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(pl.M(54.0f), -1));
        this.b.add(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final v81 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                v81 v81Var = this.b;
                switch (b) {
                    case 0:
                        v81Var.G.G();
                        return;
                    default:
                        v81Var.G.clear();
                        return;
                }
            }
        });
        vn vnVar = new vn(context, true, true, true);
        vnVar.setTextSize(pl.M(18.0f));
        vnVar.setTypeface(pl.o());
        jwb.U(vnVar, i2, null);
        linearLayout.addView(vnVar, j0f.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(vnVar);
        s7 s7Var = new s7(context, null, lvb.w0(null, i3, false), lvb.w0(null, i2, false), false, null);
        s7Var.setIcon(2131232100);
        if (s7Var.getBackground() != null) {
            Drawable background = s7Var.getBackground();
            fwb M2 = jwb.M(i3);
            s7Var.setBackground(background);
            jwb.j(s7Var, background, null, M2, null);
        }
        if (s7Var.getIconView() != null) {
            jwb.s(s7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        s7Var.setContentDescription(ag6.M0(2131751555, null));
        s7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(s7Var, new LinearLayout.LayoutParams(pl.M(54.0f), -1));
        this.b.add(s7Var);
        s7Var.setOnClickListener(new View.OnClickListener(this) {
            public final v81 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                v81 v81Var = this.b;
                switch (b) {
                    case 0:
                        v81Var.G.G();
                        return;
                    default:
                        v81Var.G.clear();
                        return;
                }
            }
        });
    }

    public final td9 a(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof u81) {
            return ((u81) view).a;
        }
        return (td9) view;
    }

    public final void b(b81 b81Var, m81 m81Var) {
        boolean z;
        td9 listView = getListView();
        if (m81Var.e == 2) {
            if (listView.getAdapter() instanceof n81) {
                n81 n81Var = (n81) listView.getAdapter();
                PhotoViewer r0 = PhotoViewer.r0();
                e eVar = this.e;
                r0.T1(null, eVar, null);
                j81 j81Var = this.s;
                if (j81Var == null) {
                    j81Var = new j81(this);
                    this.s = j81Var;
                }
                j81Var.a = listView;
                File file = b81Var.a;
                File file2 = b81Var.a;
                String lowerCase = file.getName().toLowerCase();
                if (!file.getName().endsWith("mp4") && !file.getName().endsWith(".jpg") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".gif")) {
                    pl.u2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
                } else {
                    ArrayList arrayList = new ArrayList();
                    String path = file2.getPath();
                    if (b81Var.d == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new ws6(0, path, 0, z, 0, 0));
                    PhotoViewer.r0().o1(arrayList, 0, -1, false, this.s, null);
                }
            } else {
                return;
            }
        }
        if (m81Var.e == 3) {
            if (MediaController.z().H(b81Var.f)) {
                if (!MediaController.z().G()) {
                    MediaController.z().U(b81Var.f, true);
                    return;
                } else {
                    MediaController.z().V(b81Var.f);
                    return;
                }
            }
            MediaController.z().V(b81Var.f);
        }
    }

    public final void c(o81 o81Var, q81 q81Var, td9 td9Var) {
        ArrayList arrayList = q81Var.e;
        PhotoViewer.r0().T1(null, this.e, null);
        j81 j81Var = this.s;
        if (j81Var == null) {
            j81Var = new j81(this);
            this.s = j81Var;
        }
        j81Var.a = td9Var;
        if (arrayList.indexOf(o81Var) >= 0) {
            PhotoViewer.r0().o1(q81Var.r, arrayList.indexOf(o81Var), -1, false, this.s, null);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v81.d():void");
    }

    public final void e() {
        int i = 0;
        while (true) {
            mqc mqcVar = this.n;
            if (i < mqcVar.getViewPages().length) {
                td9 a = a(mqcVar.getViewPages()[i]);
                if (a != null) {
                    pl.X3(a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public td9 getListView() {
        return a(this.n.getCurrentView());
    }

    public mqc getViewPager() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.F);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.F);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    public void setCacheModel(c81 c81Var) {
        this.h = c81Var;
        d();
    }

    public void setDelegate(k81 k81Var) {
        this.G = k81Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.a.a(lvb.w0(null, lvb.y8, false));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
