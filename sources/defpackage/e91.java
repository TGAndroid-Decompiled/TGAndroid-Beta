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
public abstract class e91 extends FrameLayout implements tue, xo7 {
    public static final int K = 0;
    public boolean H;
    public final jb I;
    public t81 J;
    public final ze0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final trf d;
    public final e e;
    public final ArrayList f;
    public l81 h;
    public final urf n;
    public final c91[] r;
    public s81 s;
    public int w;
    public final ona x;
    public int y;

    public e91(Context context, e eVar, j35 j35Var, ona onaVar) {
        super(context);
        urf tb9Var;
        float f;
        this.b = new ArrayList();
        this.f = new ArrayList();
        c91[] c91VarArr = new c91[5];
        this.r = c91VarArr;
        this.I = new jb(this, (byte) 1);
        this.e = eVar;
        this.x = onaVar;
        if (onaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        c91VarArr[0] = new c91(rf6.M0(2131750719, null), 0, new u81(this));
        c91VarArr[1] = new c91(rf6.M0(2131748257, null), 1, new z81(this));
        c91VarArr[2] = new c91(rf6.M0(2131744937, null), 2, new w81(this));
        c91VarArr[3] = new c91(rf6.M0(2131747920, null), 3, new b91(this));
        int i = 0;
        while (true) {
            c91[] c91VarArr2 = this.r;
            if (i >= c91VarArr2.length) {
                break;
            }
            c91 c91Var = c91VarArr2[i];
            if (c91Var != null) {
                this.f.add(i, c91Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        if (onaVar == null) {
            tb9Var = new urf(getContext(), null);
        } else {
            tb9Var = new tb9(context, eVar.getResourceProvider(), onaVar);
        }
        this.n = tb9Var;
        tb9Var.setAllowDisallowInterceptTouch(false);
        if (j35Var != null) {
            j35Var.c(tb9Var);
        }
        if (j35Var == null && onaVar == null) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        addView(tb9Var, g2i.d(-1, -1.0f, 48, 0.0f, f, 0.0f, 0.0f));
        trf k = tb9Var.k(j35Var != null ? -2 : 3, true);
        this.d = k;
        frameLayout.addView(k, g2i.c(48.0f, -1));
        if (j35Var != null) {
            frameLayout.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        }
        addView(frameLayout, g2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        tb9Var.setAdapter(new p81(this, context, j35Var, eVar, onaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        bwe.h(ave.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, g2i.c(48.0f, -1));
        pm.Y3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ze0 ze0Var = new ze0(true);
        this.a = ze0Var;
        imageView.setImageDrawable(ze0Var);
        int i2 = ave.s8;
        ze0Var.a(ave.v0(null, i2, false));
        int i3 = ave.t8;
        rq9 d0 = ave.d0(ave.v0(null, i3, false), 1, -1);
        xve M = bwe.M(i3);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, null);
        imageView.setContentDescription(rf6.M0(2131751964, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(pm.M(54.0f), -1));
        this.b.add(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final e91 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e91 e91Var = this.b;
                switch (b) {
                    case 0:
                        e91Var.J.B1();
                        return;
                    default:
                        e91Var.J.clear();
                        return;
                }
            }
        });
        xo xoVar = new xo(context, true, true, true);
        xoVar.setTextSize(pm.M(18.0f));
        xoVar.setTypeface(pm.o());
        bwe.U(xoVar, i2, null);
        linearLayout.addView(xoVar, g2i.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(xoVar);
        t7 t7Var = new t7(context, null, ave.v0(null, i3, false), ave.v0(null, i2, false), false, null);
        t7Var.setIcon(2131232107);
        if (t7Var.getBackground() != null) {
            Drawable background = t7Var.getBackground();
            xve M2 = bwe.M(i3);
            t7Var.setBackground(background);
            bwe.j(t7Var, background, null, M2, null);
        }
        if (t7Var.getIconView() != null) {
            bwe.s(t7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        t7Var.setContentDescription(rf6.M0(2131751521, null));
        t7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(t7Var, new LinearLayout.LayoutParams(pm.M(54.0f), -1));
        this.b.add(t7Var);
        t7Var.setOnClickListener(new View.OnClickListener(this) {
            public final e91 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e91 e91Var = this.b;
                switch (b) {
                    case 0:
                        e91Var.J.B1();
                        return;
                    default:
                        e91Var.J.clear();
                        return;
                }
            }
        });
    }

    public final rb9 a(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof d91) {
            return ((d91) view).a;
        }
        return (rb9) view;
    }

    public final void b(k81 k81Var, v81 v81Var) {
        boolean z;
        rb9 listView = getListView();
        if (v81Var.e == 2) {
            if (listView.getAdapter() instanceof w81) {
                w81 w81Var = (w81) listView.getAdapter();
                PhotoViewer q0 = PhotoViewer.q0();
                e eVar = this.e;
                q0.U1(null, eVar, null);
                s81 s81Var = this.s;
                if (s81Var == null) {
                    s81Var = new s81(this);
                    this.s = s81Var;
                }
                s81Var.a = listView;
                File file = k81Var.a;
                File file2 = k81Var.a;
                String lowerCase = file.getName().toLowerCase();
                if (!file.getName().endsWith("mp4") && !file.getName().endsWith(".jpg") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".gif")) {
                    pm.w2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
                } else {
                    ArrayList arrayList = new ArrayList();
                    String path = file2.getPath();
                    if (k81Var.d == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new ds6(0, path, 0, z, 0, 0));
                    PhotoViewer.q0().p1(arrayList, 0, -1, false, this.s, null);
                }
            } else {
                return;
            }
        }
        if (v81Var.e == 3) {
            if (MediaController.x().H(k81Var.f)) {
                if (!MediaController.x().G()) {
                    MediaController.x().P(k81Var.f, true);
                    return;
                } else {
                    MediaController.x().Q(k81Var.f);
                    return;
                }
            }
            MediaController.x().Q(k81Var.f);
        }
    }

    public final void c(x81 x81Var, z81 z81Var, rb9 rb9Var) {
        ArrayList arrayList = z81Var.e;
        PhotoViewer.q0().U1(null, this.e, null);
        s81 s81Var = this.s;
        if (s81Var == null) {
            s81Var = new s81(this);
            this.s = s81Var;
        }
        s81Var.a = rb9Var;
        if (arrayList.indexOf(x81Var) >= 0) {
            PhotoViewer.q0().p1(z81Var.r, arrayList.indexOf(x81Var), -1, false, this.s, null);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e91.d():void");
    }

    public final void e() {
        int i = 0;
        while (true) {
            urf urfVar = this.n;
            if (i < urfVar.getViewPages().length) {
                rb9 a = a(urfVar.getViewPages()[i]);
                if (a != null) {
                    pm.a4(a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public rb9 getListView() {
        return a(this.n.getCurrentView());
    }

    public urf getViewPager() {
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

    public void setCacheModel(l81 l81Var) {
        this.h = l81Var;
        d();
    }

    public void setDelegate(t81 t81Var) {
        this.J = t81Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.a.a(ave.v0(null, ave.s8, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
